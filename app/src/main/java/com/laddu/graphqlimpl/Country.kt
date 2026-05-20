package com.laddu.graphqlimpl

data class Country(
    val code: String,
    val name: String,
    val capital: String?,
    val currency: String?,
    val emoji: String? = null
)
