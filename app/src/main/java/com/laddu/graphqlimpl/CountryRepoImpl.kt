package com.laddu.graphqlimpl

import android.util.Log
import com.apollographql.apollo.ApolloClient
import com.laddu.graphqlimpl.countries.GetCountriesQuery
import com.laddu.graphqlimpl.countries.GetCountryQuery
import com.laddu.graphqlimpl.graphqlzero.CreatePostMutation
import com.laddu.graphqlimpl.graphqlzero.GetPostQuery
import com.laddu.graphqlimpl.graphqlzero.type.CreatePostInput


class CountryRepoImpl(private val apolloClient: ApolloClient,val mutationClient: ApolloClient) : CountryRepository {

    override suspend fun getCountries(): List<Country> {
        val response = apolloClient.query(GetCountriesQuery()).execute()
        return response.data?.countries?.map {
            Country(
                code = it.code,
                name = it.name,
                capital = it.capital,
                currency = it.currency,
                emoji = it.emoji
            )
        } ?: emptyList()
    }

    override suspend fun getCountryByCode(code: String): Country? {
        val response = apolloClient.query(GetCountryQuery(code)).execute()
        val countryData = response.data?.country ?: return null
        return Country(
            code = countryData.code,
            name = countryData.name,
            capital = countryData.capital,
            currency = countryData.currency,
            emoji = countryData.emoji
        )
    }

    override suspend fun createPost(
        title: String,
        content: String
    ): Post? {
        val response = mutationClient.mutation(CreatePostMutation(CreatePostInput(title, content))).execute()
        return response.data?.createPost?.toPost()
    }

    override suspend fun getPost(id: String): Post {
        Log.d("TAG", "getPost: Fetching post with id: $id")
        val reponse = mutationClient.query(GetPostQuery(id)).execute()
        val postData = reponse.data?.post ?: throw Exception("Post not found")
        Log.d(
            "TAG",
            "getPost: Fetched post data: id=${postData.id}, title=${postData.title}, body=${postData.body}"
        )
        return Post(
            id = postData.id ?: "",
            title = postData.title ?: "",
            body = postData.body ?: ""
        )
    }
}