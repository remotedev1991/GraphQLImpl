package com.laddu.graphqlimpl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CountriesViewModel: ViewModel() {
     private val repository: CountryRepository = CountryRepoImpl(ApolloClient.countryClient,
         ApolloClient.mutationClient)

    private val _countriesStateFlow = MutableStateFlow<List<Country>>(emptyList())
    val countriesStateFlow = _countriesStateFlow.asStateFlow()

    private val _countryStateFlow = MutableStateFlow<List<Country>>(emptyList())
    val countryStateFlow = _countryStateFlow.asStateFlow()

    private val _postStateFlow = MutableStateFlow<Post?>(null)
    val postStateFlow = _postStateFlow.asStateFlow()


    private val _getPostStateFlow = MutableStateFlow<Post?>(null)
    val getPostStateFlow = _getPostStateFlow.asStateFlow()

     fun getCountries() {
         viewModelScope.launch {
                val countries = repository.getCountries()
                _countriesStateFlow.value = countries
         }
     }

    fun getCountryByCode(code: String) {
         viewModelScope.launch {
                val country = repository.getCountryByCode(code)
                country?.let {
                    _countryStateFlow.value = listOf(it)
                } ?: run {
                    Log.d("TAG", "getCountryByCode: No country found with code $code")
                }
         }
     }

    fun createPost(title: String, content: String) {
        viewModelScope.launch {
            val post = repository.createPost(title, content)
            _postStateFlow.value = post
        }
    }

    fun getPost() {
        viewModelScope.launch {
            try {
                val post = repository.getPost(_postStateFlow.value?.id ?: throw Exception("No post created yet"))
                _getPostStateFlow.value = post
            } catch (e: Exception) {
                Log.d("TAG", "getPost: ${e.message}")
            }
        }
    }
}