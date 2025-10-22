package com.tecsup.applab07
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.applab07.data.Contact
import com.tecsup.applab07.data.ContactDatabase
import com.tecsup.applab07.data.ContactRepository
import kotlinx.coroutines.launch

class ContactFormViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ContactRepository

    init {
        val dao = ContactDatabase.getDatabase(application).contactDao()
        repository = ContactRepository(dao)
    }

    fun insert(contact: Contact) = viewModelScope.launch {
        repository.insert(contact)
    }

    fun update(contact: Contact) = viewModelScope.launch {
        repository.update(contact)
    }
}
