package com.example.quiz2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quiz2.databinding.ItemComplaintBinding

class ComplaintAdapter(
    private var complaints: List<Complaint>,
    private val onEditClick: (Complaint) -> Unit,
    private val onDeleteClick: (Complaint) -> Unit
) : RecyclerView.Adapter<ComplaintAdapter.ComplaintViewHolder>() {

    inner class ComplaintViewHolder(private val binding: ItemComplaintBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(complaint: Complaint) {
            binding.tvTitle.text = complaint.title
            binding.tvDescription.text = complaint.description
            binding.tvStatus.text = complaint.status
            binding.btnEdit.setOnClickListener { onEditClick(complaint) }
            binding.btnDelete.setOnClickListener { onDeleteClick(complaint) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComplaintViewHolder {
        val binding = ItemComplaintBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ComplaintViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ComplaintViewHolder, position: Int) {
        holder.bind(complaints[position])
    }

    override fun getItemCount(): Int = complaints.size

    fun updateList(newList: List<Complaint>) {
        complaints = newList
        notifyDataSetChanged()
    }
}
