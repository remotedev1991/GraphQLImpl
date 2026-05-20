package com.laddu.graphqlimpl


interface CountryRepository {

    suspend fun getCountries(): List<Country>
    suspend fun getCountryByCode(code: String): Country?

    suspend fun createPost(title: String, content: String): Post?

    suspend fun getPost(id: String): Post

}