package com.example.fathur_carry.data

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fathur_carry.databinding.ItemHealthRecordBinding

class HealthRecordAdapter(private var records: List<HealthRecord>) :
    RecyclerView.Adapter<HealthRecordAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemHealthRecordBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHealthRecordBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val record = records[position]
        holder.binding.tvDate.text = "Pemeriksaan ${record.date}"
        holder.binding.tvDetails.text = "BB: ${record.weight} kg | TB: ${record.height} cm"
        holder.binding.tvStatus.text = record.status
    }

    override fun getItemCount() = records.size

    fun updateData(newRecords: List<HealthRecord>) {
        records = newRecords
        notifyDataSetChanged()
    }
}
