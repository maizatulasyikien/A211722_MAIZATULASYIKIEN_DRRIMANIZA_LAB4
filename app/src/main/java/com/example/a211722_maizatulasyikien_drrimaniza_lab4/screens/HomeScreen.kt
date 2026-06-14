package com.example.a211722_maizatulasyikien_drrimaniza_lab4.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.R
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.components.ExpandableStoreCard
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.components.PageTitle
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.data.Store
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.viewmodel.StoreViewModel

@Composable
fun HomeScreen(navController: NavHostController, vm: StoreViewModel) {
    var searchText by remember { mutableStateOf("") }
    val filtered = vm.stores.filter { it.name.contains(searchText, true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 10.dp)
        ) {
            PageTitle("MakanJimat")
        }

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Search, null) },
            placeholder = { Text("Search Store") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(filtered) { store ->
                ExpandableStoreCard(store = store, onClick = {
                    vm.selectedStore.value = store
                    navController.navigate("store_details")
                })
            }
        }
    }
}