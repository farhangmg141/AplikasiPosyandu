package com.example.fathur_carry.Home.pertemuan_7

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fathur_carry.BaseActivity
import com.example.fathur_carry.data.AppDatabase
import com.example.fathur_carry.data.Schedule
import com.example.fathur_carry.data.ScheduleAdapter
import com.example.fathur_carry.databinding.ActivityJadwalP6Binding
import com.example.fathur_carry.databinding.DialogAddScheduleBinding
import kotlinx.coroutines.launch

class JadwalActivity : BaseActivity() {

    private lateinit var binding: ActivityJadwalP6Binding
    private lateinit var database: AppDatabase
    private lateinit var adapter: ScheduleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJadwalP6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        setupEdgeToEdge(binding.root)

        database = AppDatabase.getDatabase(this)
        setupRecyclerView()

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        binding.fabAddSchedule.setOnClickListener {
            showAddScheduleDialog()
        }

        observeSchedules()
    }

    private fun setupRecyclerView() {
        adapter = ScheduleAdapter(emptyList())
        binding.rvSchedules.layoutManager = LinearLayoutManager(this)
        binding.rvSchedules.adapter = adapter
    }

    private fun observeSchedules() {
        lifecycleScope.launch {
            database.scheduleDao().getAllSchedules().collect { schedules ->
                adapter.updateData(schedules)
            }
        }
    }

    private fun showAddScheduleDialog() {
        val dialogBinding = DialogAddScheduleBinding.inflate(LayoutInflater.from(this))
        val dialog = AlertDialog.Builder(this)
            .setTitle("Tambah Jadwal Baru")
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { _, _ ->
                val location = dialogBinding.etLocation.text.toString()
                val date = dialogBinding.etDate.text.toString()
                val time = dialogBinding.etTime.text.toString()

                if (location.isNotEmpty() && date.isNotEmpty() && time.isNotEmpty()) {
                    val schedule = Schedule(
                        location = location,
                        date = date,
                        time = time
                    )
                    
                    lifecycleScope.launch {
                        database.scheduleDao().insertSchedule(schedule)
                        Toast.makeText(this@JadwalActivity, "Jadwal ditambahkan", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Mohon isi semua data", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .create()
        dialog.show()
    }
}
