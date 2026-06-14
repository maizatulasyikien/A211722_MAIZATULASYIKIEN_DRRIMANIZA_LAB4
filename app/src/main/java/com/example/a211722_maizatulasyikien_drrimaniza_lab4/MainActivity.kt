package com.example.a211722_maizatulasyikien_drrimaniza_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.components.BottomNavBar
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.screens.*
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.ui.theme.AppTheme
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.viewmodel.StoreViewModel


//SDG 12 – Responsible Consumption & Production

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            AppTheme {

                FoodStoreApp()
            }
        }
    }
}

@Composable
fun FoodStoreApp() {

    val navController = rememberNavController()

    val vm: StoreViewModel = viewModel()

    Scaffold(

        bottomBar = {
            BottomNavBar(navController)
        }

    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {

            composable("home") {
                HomeScreen(navController, vm)
            }

            composable("store_details") {
                StoreDetailsScreen(navController, vm)
            }

            composable("menu_details") {
                MenuDetailsScreen(navController, vm)
            }

            composable("cart") {
                CartScreen(navController, vm)
            }

            composable("orders") {
                OrdersScreen(vm)
            }

            composable("profile") {
                ProfileScreen(vm)
            }
        }
    }
}