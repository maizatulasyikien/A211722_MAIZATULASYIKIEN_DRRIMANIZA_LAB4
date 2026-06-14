package com.example.a211722_maizatulasyikien_drrimaniza_lab4.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.components.PageTitle
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.viewmodel.StoreViewModel

@Composable
fun MenuDetailsScreen(navController: NavHostController, vm: StoreViewModel) {
    val menu = vm.selectedMenu.value
    val qty = vm.quantity.value
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 10.dp)
        ) {
            IconButton(
                onClick = { navController.navigateUp() },
                modifier = Modifier.offset(x = (-12).dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            PageTitle("Menu Details")
        }

        Card(
            modifier = Modifier.fillMaxWidth().height(280.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(menu.image),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Column(modifier = Modifier.padding(vertical = 16.dp)) {
            Text(menu.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(vm.formatPrice(menu.price), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)

                Spacer(Modifier.height(32.dp))

                Text(
                    "Select Quantity",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedIconButton(
                        onClick = { vm.decreaseQuantity() },
                        modifier = Modifier.size(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("-", style = MaterialTheme.typography.headlineSmall)
                    }

                    Text(
                        text = "$qty",
                        modifier = Modifier.padding(horizontal = 32.dp),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Button(
                        onClick = { vm.increaseQuantity() },
                        modifier = Modifier.size(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("+", style = MaterialTheme.typography.headlineSmall)
                    }
                }

                Spacer(Modifier.height(40.dp))

                Button(
                    onClick = {
                        vm.addToCart()
                        navController.navigate("cart")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        "Add to Cart - ${vm.formatPrice(menu.price * qty)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
