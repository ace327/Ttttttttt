package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.TarotBottomNavBar
import com.example.ui.components.TarotTab
import com.example.ui.screens.DecksScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MeaningsScreen
import com.example.ui.screens.ReadingsScreen
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.TarotViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                TarotAppMainScreen()
            }
        }
    }
}

@Composable
fun TarotAppMainScreen(
    viewModel: TarotViewModel = viewModel()
) {
    // Default to 'meanings' tab to show the 3-column grid matching user screenshot!
    var currentRoute by remember { mutableStateOf(TarotTab.Meanings.route) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            TarotBottomNavBar(
                currentRoute = currentRoute,
                onTabSelected = { route -> currentRoute = route }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(DarkBackground)
        ) {
            when (currentRoute) {
                TarotTab.Home.route -> {
                    HomeScreen(
                        viewModel = viewModel,
                        onNavigateToReadings = { currentRoute = TarotTab.Collection.route },
                        onNavigateToMeanings = { currentRoute = TarotTab.Meanings.route }
                    )
                }
                TarotTab.Meanings.route -> {
                    MeaningsScreen(viewModel = viewModel)
                }
                TarotTab.Collection.route -> {
                    ReadingsScreen(viewModel = viewModel)
                }
                TarotTab.Decks.route -> {
                    DecksScreen(viewModel = viewModel)
                }
            }
        }
    }
}

