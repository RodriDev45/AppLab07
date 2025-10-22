package com.tecsup.applab07

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tecsup.applab07.data.Contact

class AddContactActivity : AppCompatActivity() {

    private lateinit var viewModel: ContactFormViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)

        viewModel = ViewModelProvider(this)[ContactFormViewModel::class.java]

        val name = findViewById<EditText>(R.id.etName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val email = findViewById<EditText>(R.id.etEmail)
        val address = findViewById<EditText>(R.id.etAddress)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            if (name.text.isNotEmpty() && phone.text.isNotEmpty()) {
                val contact = Contact(
                    name = name.text.toString(),
                    phone = phone.text.toString(),
                    email = email.text.toString(),
                    address = address.text.toString()
                )

                viewModel.insert(contact)
                finish()
            } else {
                Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
