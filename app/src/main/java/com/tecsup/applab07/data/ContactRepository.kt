package com.tecsup.applab07.data

import androidx.lifecycle.LiveData

class ContactRepository(private val dao: ContactDao) {

    val allContacts: LiveData<List<Contact>> = dao.getAllContacts()

    suspend fun insert(contact: Contact) {
        dao.insert(contact)
    }

    suspend fun update(contact: Contact) {
        dao.update(contact)
    }

    suspend fun delete(contact: Contact) {
        dao.delete(contact)
    }
}
