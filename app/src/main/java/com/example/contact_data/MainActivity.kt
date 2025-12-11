package com.example.contact_data

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import com.example.contact_data.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.currentIndex.observe(this) { updateText() }
        viewModel.contacts.observe(this) { updateText() }

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, EditActivity::class.java))
        }

        binding.btnEdit.setOnClickListener {
            startActivity(Intent(this, EditActivity::class.java).apply {
                putExtra("edit", true)
            })
        }

        binding.btnNext.setOnClickListener { viewModel.next() }
        binding.btnPrev.setOnClickListener { viewModel.prev() }
    }

    @SuppressLint("SetTextI18n")
    private fun updateText() {
        val list = viewModel.contacts.value ?: return
        val index = viewModel.currentIndex.value ?: 0

        if (list.isEmpty()) {
            binding.textView.text = "Нет данных"
            return
        }

        val c = list[index]
        binding.textView.text = "Имя: ${c.name}\nТелефон: ${c.phone}\nEmail: ${c.email}"
    }
}
