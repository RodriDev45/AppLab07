package com.tecsup.applab07

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.tecsup.applab07.data.Contact
import com.tecsup.applab07.data.ContactDatabase
import com.tecsup.applab07.data.ContactRepository
import kotlinx.coroutines.launch

class ContactListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ContactRepository
    val allContacts: LiveData<List<Contact>>

    init {
        val dao = ContactDatabase.getDatabase(application).contactDao()
        repository = ContactRepository(dao)
        allContacts = repository.allContacts
    }

    fun delete(contact: Contact) = viewModelScope.launch {
        repository.delete(contact)
    }
}
