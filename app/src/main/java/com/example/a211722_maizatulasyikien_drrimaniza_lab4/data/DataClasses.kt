package com.example.a211722_maizatulasyikien_drrimaniza_lab4.data

data class Store(
    val id: Int,
    val name: String,
    val address: String,
    val image: Int
)

data class MenuItem(
    val id: Int,
    val title: String,
    val price: Double,
    val image: Int,
    val storeId: Int
)
data class OrderItem(
    val menu: MenuItem,
    val quantity: Int
)

data class UserProfile(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = ""
)