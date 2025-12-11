package com.example.contact_data

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.contact_data.databinding.ActivityEditBinding

class EditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditBinding
    private val viewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isEdit = intent.getBooleanExtra("edit", false)

        if (isEdit) {
            val index = viewModel.currentIndex.value ?: 0
            val contact = viewModel.contacts.value?.getOrNull(index)
            contact?.let {
                binding.etName.setText(it.name)
                binding.etPhone.setText(it.phone)
                binding.etEmail.setText(it.email)
            }
        }

        binding.btnSave.setOnClickListener {
            val contact = ContactData(
                binding.etName.text.toString(),
                binding.etPhone.text.toString(),
                binding.etEmail.text.toString()
            )

            if (isEdit) viewModel.updateContact(contact)
            else viewModel.addContact(contact)

            finish()
        }
    }
}
