package com.example.suitmediamobileinterntest

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.suitmediamobileinterntest.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    private val selectUserLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val selectedName = result.data?.getStringExtra(EXTRA_SELECTED_USER_NAME)
            if (!selectedName.isNullOrBlank()) {
                binding.tvSelectedUser.text = selectedName
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME)?.trim().orEmpty()
        binding.tvName.text = name.ifEmpty { "John Doe" }

        binding.btnBack.setOnClickListener { finish() }

        binding.btnChooseUser.setOnClickListener {
            selectUserLauncher.launch(Intent(this, ThirdActivity::class.java))
        }
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_SELECTED_USER_NAME = "extra_selected_user_name"
    }
}