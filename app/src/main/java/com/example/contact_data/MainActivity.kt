package com.example.contact_data

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.contact_data.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel = ViewModelHolder.sharedViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.contacts.observe(this) { updateText() }
        viewModel.currentIndex.observe(this) { updateText() }

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, EditActivity::class.java))
        }

        binding.btnEdit.setOnClickListener {
            startActivity(Intent(this, EditActivity::class.java).apply {
                putExtra("edit", true)
            })
        }

        binding.btnNext.setOnClickListener {
            viewModel.next()
        }

        binding.btnPrev.setOnClickListener {
            viewModel.prev()
        }
    }

    private fun updateText() {
        val list = viewModel.contacts.value ?: return

        if (list.isEmpty()) {
            binding.textView.text = "Нет данных"
            return
        }

        val index = viewModel.currentIndex.value ?: 0
        val c = list[index]

        binding.textView.text = """
            Имя: ${c.name}
            Телефон: ${c.phone}
            Email: ${c.email}
        """.trimIndent()
    }
}
