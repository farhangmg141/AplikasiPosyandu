package com.example.fathur_carry.Home.pertemuan_6

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fathur_carry.databinding.ActivitySettingsP6Binding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsP6Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsP6Binding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupListView()
        setupLogout()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupListView() {
        // Data for ListView
        val settingsItems = arrayOf(
            "Tentang Aplikasi",
            "Kebijakan Privasi",
            "Syarat & Ketentuan",
            "Pusat Bantuan",
            "Versi Aplikasi"
        )

        // Using ArrayAdapter for a simple ListView
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            settingsItems
        )

        binding.listViewSettings.adapter = adapter

        // Handle clicks on ListView items
        binding.listViewSettings.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = settingsItems[position]
            Toast.makeText(this, "Membuka: $selectedItem", Toast.LENGTH_SHORT).show()
            
            // Example of handling specific item
            if (selectedItem == "Tentang Aplikasi") {
                // Navigate or show dialog
            }
        }
    }

    private fun setupLogout() {
        binding.btnLogout.setOnClickListener {
            Toast.makeText(this, "Keluar dari akun...", Toast.LENGTH_SHORT).show()
            // Implementation of logout logic
            finish()
        }
    }
}