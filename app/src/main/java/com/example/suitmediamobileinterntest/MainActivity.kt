package com.example.suitmediamobileinterntest

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.suitmediamobileinterntest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCheckButton()
        setupNextButton()
    }

    private fun setupCheckButton() {
        binding.btnCheck.setOnClickListener {
            val sentence = binding.etPalindrome.text.toString()
            if (sentence.isBlank()) {
                Toast.makeText(this, "Masukkan teks untuk dicek", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val message = if (PalindromeChecker.isPalindrome(sentence)) {
                "is palindrome"
            } else {
                "not palindrome"
            }

            val dialog = AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .create()

            dialog.setOnShowListener {
                dialog.window?.setBackgroundDrawableResource(R.drawable.bg_dialog_rounded)
                dialog.getButton(AlertDialog.BUTTON_POSITIVE)?.setTextColor(getColor(R.color.primary_button))
            }
            dialog.show()
        }
    }

    private fun setupNextButton() {
        binding.btnNext.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            if (name.isEmpty()) {
                binding.etName.error = "Nama wajib diisi"
                return@setOnClickListener
            }

//            val intent = Intent(this, SecondActivity::class.java).apply {
//                putExtra(SecondActivity.EXTRA_NAME, name)
//            }
            startActivity(intent)
        }
    }
}