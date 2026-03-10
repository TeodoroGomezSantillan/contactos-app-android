package com.example.contactos_app.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import com.example.contactos_app.data.Contact
import com.example.contactos_app.data.DatabaseHelper

class ContactViewModel(application: Application) : AndroidViewModel(application) {

    private val dbHelper = DatabaseHelper(application)

    var contacts = mutableStateListOf<Contact>()
        private set

    init {
        loadContacts()
    }

    fun loadContacts() {
        contacts.clear()
        contacts.addAll(dbHelper.getAllContacts())
    }

    fun addContact(name: String, phone: String, email: String, photoUri: String?) {
        dbHelper.insertContact(name, phone, email, photoUri)
        loadContacts()
    }

    fun getContactById(id: Int): Contact? {
        return dbHelper.getContactById(id)
    }

    fun updateContact(contact: Contact) {
        dbHelper.updateContact(contact)
        loadContacts()
    }

    fun deleteContact(id: Int) {
        dbHelper.deleteContact(id)
        loadContacts()
    }
}