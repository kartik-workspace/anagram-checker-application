package com.example.anagramchecker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.anagramchecker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCheck.setOnClickListener {
            val a = binding.etFirst.text.toString()
            val b = binding.etSecond.text.toString()

            if (a.isBlank() || b.isBlank()) {
                Toast.makeText(this, "Please enter both phrases", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val are = AnagramUtils.areAnagrams(a, b)
            if (are) {
                binding.tvResult.text = "✅ Anagram!"
            } else {
                binding.tvResult.text = "❌ Not an anagram"
            }
        }
    }
}
