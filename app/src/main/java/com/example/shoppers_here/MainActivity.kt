package com.example.shoppers_here

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.shoppers_here.navigation.AppNavGraph
import com.example.shoppers_here.ui.theme.Shoppers_hereTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Shoppers_hereTheme {
                AppNavGraph()
            }
        }
    }
}
