package com.example.theartapp.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.theartapp.R
import com.example.theartapp.ui.screens.HomeScreen
import com.example.theartapp.viewmodel.ArtViewModel



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtApp(){
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { ArtTopBar(scrollBehavior = scrollBehavior) }
    ){
        Surface(
            modifier = Modifier. fillMaxSize()){
            val artViewModel: ArtViewModel = viewModel(factory = ArtViewModel.Factory)
            HomeScreen(artUiState = artViewModel.artUiState, contentPadding = it)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtTopBar(scrollBehavior: TopAppBarScrollBehavior, modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                text = stringResource(R.string.theartphotoapp),
                style = MaterialTheme.typography.headlineMedium
            )
        }
    )
}