package com.example.contact_data

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {

    val contacts = MutableLiveData<MutableList<ContactData>>(mutableListOf())
    val currentIndex = MutableLiveData(0)

    fun addContact(contact: ContactData) {
        val list = contacts.value ?: mutableListOf()
        list.add(contact)
        contacts.value = list.toMutableList()
    }

    fun updateContact(contact: ContactData) {
        val list = contacts.value ?: return
        val index = currentIndex.value ?: 0

        if (index in list.indices) {
            list[index] = contact
            contacts.value = list.toMutableList()
        }
    }

    fun next() {
        val list = contacts.value ?: return
        val index = currentIndex.value ?: 0
        if (index < list.size - 1) {
            currentIndex.value = index + 1
        }
    }

    fun prev() {
        val index = currentIndex.value ?: 0
        if (index > 0) {
            currentIndex.value = index - 1
        }
    }
}
