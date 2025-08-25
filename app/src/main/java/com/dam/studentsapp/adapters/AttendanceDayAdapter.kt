package com.dam.studentsapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.dam.studentsapp.R
import com.dam.studentsapp.databinding.ItemAttendanceDayBinding
import com.dam.studentsapp.databinding.ItemMonthHeaderBinding
import com.dam.studentsapp.model.AttendanceStatus
import com.dam.studentsapp.model.DayAttendance

class AttendanceDayAdapter(
    private val groupedDays: Map<String, List<DayAttendance>>,
    var isListView: Boolean,
    private val onDayClicked: (DayAttendance) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TEXT_SIZE_MEDIUM = 16f
        const val TEXT_SIZE_LARGE = 20f
        const val TYPE_HEADER = 0
        private const val TYPE_ITEM = 1
    }

    private val flatItems: MutableList<Any> = mutableListOf()

    init {
        groupedDays.forEach { (month, days) ->
            flatItems.add(month)
            flatItems.addAll(days)
        }
    }

    inner class HeaderViewHolder(private val binding: ItemMonthHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(month: String) {
            binding.attendanceLabelMonthHeader.text = month
        }
    }

    inner class DayViewHolder(private val binding: ItemAttendanceDayBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(day: DayAttendance) {
            if (isListView) {
                binding.attendanceImgStatus.visibility = View.VISIBLE
                binding.attendanceLabelDate.text = "${day.dayOfWeek} ${day.dayNumber}"
                binding.attendanceLabelDate.textSize = TEXT_SIZE_MEDIUM
                binding.attendanceLabelDate.textAlignment = View.TEXT_ALIGNMENT_VIEW_START
            } else {
                binding.attendanceImgStatus.visibility = View.GONE
                binding.attendanceLabelDate.text = day.shortCode
                binding.attendanceLabelDate.textSize = TEXT_SIZE_LARGE
            }

            if (isListView) {
                val (iconRes, colorRes) = when (day.status) {
                    AttendanceStatus.TRAINING -> Pair(R.drawable.ic__student__book, R.color.training_color)
                    AttendanceStatus.CENTER -> Pair(R.drawable.ic__student__center, R.color.center_color)
                    AttendanceStatus.VACATION -> Pair(R.drawable.ic__student__boat, R.color.vacation_color)
                    else -> Pair(R.drawable.ic__student__unknown, R.color.default_color)
                }
                binding.attendanceImgStatus.setImageResource(iconRes)
                binding.attendanceImgStatus.setColorFilter(
                    ContextCompat.getColor(binding.root.context, colorRes)
                )
            }

            binding.root.setOnClickListener {
                onDayClicked(day)
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (flatItems[position] is String) TYPE_HEADER else TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_HEADER -> {
                val binding = ItemMonthHeaderBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                HeaderViewHolder(binding)
            }
            else -> {
                val binding = ItemAttendanceDayBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                DayViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is HeaderViewHolder -> {
                val month = flatItems[position] as String
                holder.bind(month)
            }
            is DayViewHolder -> {
                val day = flatItems[position] as DayAttendance
                holder.bind(day)
            }
        }
    }

    override fun getItemCount(): Int = flatItems.size
}