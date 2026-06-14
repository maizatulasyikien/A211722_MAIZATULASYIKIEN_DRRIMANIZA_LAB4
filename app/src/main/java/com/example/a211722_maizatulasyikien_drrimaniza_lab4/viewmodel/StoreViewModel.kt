package com.example.a211722_maizatulasyikien_drrimaniza_lab4.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.R
import com.example.a211722_maizatulasyikien_drrimaniza_lab4.data.*

class StoreViewModel : ViewModel() {

    //simpan hardcoded untuk apps
    //val store simpan ID name address image
    val stores = listOf(
        Store(1, "Cafe Chef Wan", "IOI City Mall", R.drawable.store1),
        Store(2, "Sunset Terrace", "Sunway Resort", R.drawable.store2),
        Store(3, "Miss Shortcakes", "Ampang", R.drawable.store3),
        Store(4, "EM'S Cookies", "Kajang", R.drawable.store4),
        Store(5, "Bread & Butter", "Bandar Sunway", R.drawable.store5),
        Store(6, "Sweet Tooth", "Bangi", R.drawable.store6)
    )

    //all menus simpan senarai menu
    val allMenus = listOf(
        // STORE 1 (ID, Title, Price, Image, StoreId)
        MenuItem(1, "Cempedak Baked Cheese Cake", 18.98, R.drawable.s1img1, 1),
        MenuItem(2, "Pandan Gula Melaka Cheese Cake", 14.97, R.drawable.s1img2, 1),
        MenuItem(3, "Almond Tiramisu Cake", 12.95, R.drawable.s1img3, 1),
        MenuItem(4, "Apple Pie Slice", 5.77, R.drawable.s1img4, 1),
        MenuItem(5, "Chicken Mushroom Pie", 4.99, R.drawable.s1img5, 1),

        // STORE 2
        MenuItem(6, "WESTERN SET LUNCH BOX A", 24.66, R.drawable.s2western1, 2),
        MenuItem(7, "INDIAN SET LUNCH BOX A", 29.47, R.drawable.s2western2, 2),
        MenuItem(8, "MALAY SET LUNCH BOX A", 19.99, R.drawable.s2western3, 2),
        MenuItem(9, "WESTERN SET LUNCH BOX B", 21.22, R.drawable.s2western4, 2),
        MenuItem(10, "INDIAN SET LUNCH BOX A", 11.46, R.drawable.s2western5, 2),

        // STORE 3
        MenuItem(11, "4 pcs Regular Assorted Cupcakes", 7.17, R.drawable.s3cupcake1, 3),
        MenuItem(12, "4 pcs Assorted Premium Cupcakes", 8.94, R.drawable.s3cupcake2, 3),
        MenuItem(13, "12 pcs Assorted Regular Cupcakes", 9.25, R.drawable.s3cupcake3, 3),
        MenuItem(14, "6 pcs Assorted Premium Cupcakes", 10.55, R.drawable.s3cupcake4, 3),
        MenuItem(15, "Orange Cream Cheese Frosting", 8.35, R.drawable.s3cookies1, 3),

        // STORE 4
        MenuItem(16, "Salted Honey Pistachio", 15.99, R.drawable.s4saltedhoneypistachio1, 4),
        MenuItem(17, "Burnt Butter Macadamia", 16.67, R.drawable.s4burntbuttermacadamia2, 4),
        MenuItem(18, "Signature Red Velvet", 17.17, R.drawable.s4signatureredvelvet3, 4),
        MenuItem(19, "OG Choc Chip", 12.99, R.drawable.s4ogchocchip4, 4),
        MenuItem(20, "Raspberry White Choc", 18.99, R.drawable.s4raspberrywhitechoc5, 4),

        // STORE 5
        MenuItem(21, "Korean Chicken Baguette", 13.55, R.drawable.s5koreanchickenbaguette1, 5),
        MenuItem(22, "Mushroom Chicken Baguette", 14.38, R.drawable.s5mushroomchickenbaguette2, 5),
        MenuItem(23, "Spicy Garlic Sausage Bread", 11.88, R.drawable.s5spicygarlicsausagebread3, 5),
        MenuItem(24, "Chicken Toast Pretzel", 10.97, R.drawable.s5chickentoastpretzel4, 5),
        MenuItem(25, "Lemon Cheese Pretzel", 9.99, R.drawable.s5lemoncheesepretzel5, 5),

        // STORE 6
        MenuItem(26, "Matilda Cake", 19.99, R.drawable.s6matildacake1, 6),
        MenuItem(27, "Tiramisu Cake", 18.95, R.drawable.s6tiramisucake2, 6),
        MenuItem(28, "Signature Tiramisu", 20.97, R.drawable.s6signaturetiramisu3, 6),
        MenuItem(29, "Berry Pavlova", 17.99, R.drawable.s6berrypavlova4, 6),
        MenuItem(30, "Cheese Cake", 16.99, R.drawable.s6cheesecake5, 6)
    )

    //data yang boleh ubah based on user input
    var selectedStore = mutableStateOf(stores[0])
    var selectedMenu = mutableStateOf(allMenus[0])
    var quantity = mutableStateOf(1)
    var profile = mutableStateOf(UserProfile())


    //dynamic list, list boleh add
    val cartItems = mutableStateListOf<OrderItem>()
    val orders = mutableStateListOf<OrderItem>()



    fun addToCart() {
        cartItems.add(
            OrderItem(
                selectedMenu.value,
                quantity.value
            )
        )
    }

    //pindah item dari cart ke orders screen dan cart item kosong
    fun checkout() {
        orders.addAll(cartItems)
        cartItems.clear()
        quantity.value = 1
    }

    //logic format RM
    fun formatPrice(value: Double): String {
        return "RM %.2f".format(value)
    }

    //logic yang dipanggil by button
    fun increaseQuantity() { quantity.value++ }

    fun decreaseQuantity() {
        if (quantity.value > 1) { quantity.value-- }
    }

}