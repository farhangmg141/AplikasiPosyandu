package com.example.fathur_carry.Home.pertemuan_7

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fathur_carry.BaseActivity
import com.example.fathur_carry.data.AppDatabase
import com.example.fathur_carry.data.HealthRecord
import com.example.fathur_carry.data.HealthRecordAdapter
import com.example.fathur_carry.databinding.ActivityCatatanP6Binding
import com.example.fathur_carry.databinding.DialogAddRecordBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class CatatanActivity : BaseActivity() {

    private lateinit var binding: ActivityCatatanP6Binding
    private lateinit var database: AppDatabase
    private lateinit var adapter: HealthRecordAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatatanP6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        setupEdgeToEdge(binding.root)

        database = AppDatabase.getDatabase(this)
        setupRecyclerView()

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.fabAddRecord.setOnClickListener {
            showAddRecordDialog()
        }

        observeRecords()
    }

    private fun setupRecyclerView() {
        adapter = HealthRecordAdapter(emptyList())
        binding.rvRecords.layoutManager = LinearLayoutManager(this)
        binding.rvRecords.adapter = adapter
    }

    private fun observeRecords() {
        lifecycleScope.launch {
            database.healthRecordDao().getAllRecords().collect { records ->
                adapter.updateData(records)
            }
        }
    }

    private fun showAddRecordDialog() {
        val dialogBinding = DialogAddRecordBinding.inflate(LayoutInflater.from(this))
        val dialog = AlertDialog.Builder(this)
            .setTitle("Tambah Catatan Baru")
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { _, _ ->
                val weight = dialogBinding.etWeight.text.toString()
                val height = dialogBinding.etHeight.text.toString()
                
                if (weight.isNotEmpty() && height.isNotEmpty()) {
                    val date = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID")).format(Date())
                    val status = calculateStatus(weight.toDoubleOrNull() ?: 0.0)
                    
                    val record = HealthRecord(
                        date = date,
                        weight = weight,
                        height = height,
                        status = status
                    )
                    
                    lifecycleScope.launch {
                        database.healthRecordDao().insertRecord(record)
                        Toast.makeText(this@CatatanActivity, "Catatan disimpan", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Mohon isi semua data", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .create()
        dialog.show()
    }

    private fun calculateStatus(weight: Double): String {
        return if (weight < 5.0) "Perlu Perhatian" else "Normal"
    }
}
