package com.laddu.graphqlimpl

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.laddu.graphqlimpl.ui.theme.GraphQLImplTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GraphQLImplTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel = CountriesViewModel()
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, viewModel: CountriesViewModel) {

    val coroutineScope = rememberCoroutineScope()
    val countriesState = viewModel.countriesStateFlow.collectAsState()
    val countryStateFlow = viewModel.countryStateFlow.collectAsState()
    val postStateFlow = viewModel.postStateFlow.collectAsState()
    val getPostFlow = viewModel.getPostStateFlow.collectAsState()

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Column {
            AnimatedVisibility(countriesState.value.isNotEmpty()) {
                Text(
                    text = "Hello ${countriesState.value.first().name}!",
                    modifier = Modifier
                        .padding(16.dp)
                )
            }

            Text(
                text = "click me to fetch countries",
                modifier = Modifier
                    .padding(16.dp)
                    .clickable {
                        viewModel.getCountries()
                    }
            )

            AnimatedVisibility(countryStateFlow.value.isNotEmpty()) {
                Text(
                    text = "Hello ${countryStateFlow.value.first().name}!",
                    modifier = Modifier
                        .padding(16.dp)
                )
            }

            Text(
                text = "click me to fetch country by code",
                modifier = Modifier.clickable {
                    viewModel.getCountryByCode("US")
                }
            )

            AnimatedVisibility(postStateFlow.value != null) {
                Text(
                    text = "Hello ${postStateFlow.value?.title}!",
                    modifier = Modifier
                        .padding(16.dp)
                )
            }

            Text(
                text = "click me to create the post",
                modifier = Modifier.clickable {
                    viewModel.createPost("Introduction, Apollo GraphQL", "This is a post created using GraphQL mutation")
                }
            )


            AnimatedVisibility(getPostFlow.value != null) {
                Text(
                    text = "Hello ${getPostFlow.value?.title}!",
                    modifier = Modifier
                        .padding(16.dp)
                )
            }

            Text(
                text = "click me to get the latest post",
                modifier = Modifier.clickable {
                    viewModel.getPost()
                }
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GraphQLImplTheme {
        val viewModel = CountriesViewModel()
        Greeting(
            "Android",
            viewModel = viewModel
        )
    }
}