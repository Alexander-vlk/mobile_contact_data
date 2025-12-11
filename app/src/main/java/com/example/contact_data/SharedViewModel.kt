package com.example.contact_data

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    val contacts = MutableLiveData<MutableList<ContactData>>(mutableListOf())
    val currentIndex = MutableLiveData(0)

    fun addContact(contact: ContactData) {
        contacts.value?.add(contact)
        contacts.postValue(contacts.value)
    }

    fun updateContact(contact: ContactData) {
        val list = contacts.value ?: return
        val index = currentIndex.value ?: 0
        if (index in list.indices) {
            list[index] = contact
            contacts.postValue(list)
        }
    }

    fun next() {
        val list = contacts.value ?: return
        val index = currentIndex.value ?: 0
        if (index < list.size - 1) currentIndex.value = index + 1
    }

    fun prev() {
        val index = currentIndex.value ?: 0
        if (index > 0) currentIndex.value = index - 1
    }
}
