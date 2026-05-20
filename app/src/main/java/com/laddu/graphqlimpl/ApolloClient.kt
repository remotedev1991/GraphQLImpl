package com.laddu.graphqlimpl

import com.apollographql.apollo.ApolloClient

object ApolloClient {

    val countryClient = ApolloClient.Builder()
        .serverUrl("https://countries.trevorblades.com/graphql")
        .build()

    val mutationClient = ApolloClient.Builder()
        .serverUrl("https://graphqlzero.almansi.me/api")
        .build()
}