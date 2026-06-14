package com.example.a211722_maizatulasyikien_drrimaniza_lab4.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.components.PageTitle
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.data.UserProfile
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.viewmodel.StoreViewModel

@Composable
fun ProfileScreen(vm: StoreViewModel) {
    val profileState by vm.profile
    val scrollState = rememberScrollState()

    var firstName by rememberSaveable { mutableStateOf(profileState.firstName) }
    var lastName by rememberSaveable { mutableStateOf(profileState.lastName) }
    var email by rememberSaveable { mutableStateOf(profileState.email) }
    var phone by rememberSaveable { mutableStateOf(profileState.phone) }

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

            PageTitle("Profile")
        }

        Spacer(Modifier.height(20.dp))

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.padding(20.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(Modifier.height(32.dp))

        // Input Fields
        val fieldModifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)

        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("First Name") },
            modifier = fieldModifier,
            shape = RoundedCornerShape(12.dp)
        )

        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Last Name") },
            modifier = fieldModifier,
            shape = RoundedCornerShape(12.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            modifier = fieldModifier,
            shape = RoundedCornerShape(12.dp)
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = fieldModifier,
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                vm.profile.value = UserProfile(firstName, lastName, email, phone)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Update Profile", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(24.dp))
    }
}