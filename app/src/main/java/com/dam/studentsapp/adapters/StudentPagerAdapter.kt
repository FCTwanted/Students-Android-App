package com.dam.studentsapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.dam.studentsapp.databinding.RowStudentIndicatorBinding
import com.dam.studentsapp.model.Student

class StudentPagerAdapter(
    private val students: List<Student>,
    private var selected: Int,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<StudentPagerAdapter.ViewHolder>() {

    companion object {
        private const val DELIMITER_EMAIL = "@"
    }

    inner class ViewHolder(private val binding: RowStudentIndicatorBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: String, isSelected: Boolean) {
            binding.indicatorLabelUser.apply {
                text = user
                this.isSelected = isSelected
            }
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onClick(position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RowStudentIndicatorBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val user = students[position].email.split(DELIMITER_EMAIL)[0]
        holder.bind(user, position == selected)
    }

    fun updateSelected(newPosition: Int) {
        val old = selected
        selected = newPosition
        notifyItemChanged(old)
        notifyItemChanged(newPosition)
    }

    override fun getItemCount(): Int = students.size
}