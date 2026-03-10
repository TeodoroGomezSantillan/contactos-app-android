package com.example.contactos_app.data

data class Contact(
    val id: Int,
    val name: String,
    val phone: String,
    val email: String,
    val photoUri: String? = null
)