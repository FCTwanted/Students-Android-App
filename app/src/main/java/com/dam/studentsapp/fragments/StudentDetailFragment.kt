package com.dam.studentsapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.dam.studentsapp.R
import com.dam.studentsapp.adapters.AttendanceDayAdapter
import com.dam.studentsapp.databinding.FragmentStudentDetailBinding
import com.dam.studentsapp.loadImage
import com.dam.studentsapp.model.AttendanceStatus
import com.dam.studentsapp.model.DayAttendance
import com.dam.studentsapp.model.Student
import com.dam.studentsapp.model.StudentDataSource
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class StudentDetailFragment : Fragment() {
    private var binding: FragmentStudentDetailBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): CoordinatorLayout? {
        binding = FragmentStudentDetailBinding.inflate(inflater, container, false)
        return binding?.root
    }

    private var isListView = true

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.toolbar?.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        val args: StudentDetailFragmentArgs by navArgs()
        val student = StudentDataSource.STUDENTS.find { it.id == args.studentId }

        student?.let {
            binding?.studentDetailImgProfile?.loadImage(it.photoUrl)
            binding?.collapsingToolbar?.title = "${it.name} ${it.lastName}"
            binding?.collapsingToolbar?.setCollapsedTitleTextColor(resources.getColor(R.color.white, null))
            binding?.collapsingToolbar?.setExpandedTitleColor(resources.getColor(R.color.white, null))
        }

        setupAttendanceList(student)

        binding?.buttonChangeView?.setOnClickListener {
            isListView = !isListView
            updateLayoutManager()
        }
    }

    private fun setupAttendanceList(student: Student?) {
        val groupedDays = StudentDataSource.ATTENDANCE_DAYS.groupBy { it.month }

        binding?.attendanceRecyclerView?.adapter = AttendanceDayAdapter(
            groupedDays,
            isListView = true,
            onDayClicked = { day -> showDayDetailsDialog(day, student) }
        )
        binding?.attendanceRecyclerView?.layoutManager = LinearLayoutManager(context)
    }

    private fun updateLayoutManager() {
        val adapter = binding?.attendanceRecyclerView?.adapter as AttendanceDayAdapter
        adapter.isListView = isListView

        binding?.attendanceRecyclerView?.layoutManager = if (isListView) {
            LinearLayoutManager(context)
        } else {
            GridLayoutManager(context, 5).apply {
                spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                    override fun getSpanSize(position: Int): Int {
                        return if (adapter.getItemViewType(position) == AttendanceDayAdapter.TYPE_HEADER) 5 else 1
                    }
                }
            }
        }
        adapter.notifyDataSetChanged()

        val iconRes = if (isListView) R.drawable.ic__student__month else R.drawable.ic__student__week
        binding?.buttonChangeView?.setImageResource(iconRes)
    }

    private fun showDayDetailsDialog(day: DayAttendance, student: Student?) {
        val statusText = when (day.status) {
            AttendanceStatus.TRAINING -> getString(R.string.student_detail__formation)
            AttendanceStatus.CENTER -> getString(R.string.student_detail__center)
            AttendanceStatus.VACATION -> getString(R.string.student_detail__vacation)
            else -> getString(R.string.student_detail__unknown)
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(student?.name?.split(getString(R.string.student_page__blank_space))?.first())
            .setMessage(
                "${statusText}\n"+
                "${day.dayOfWeek}, ${day.dayNumber} "+getString(R.string.student_page__of_preposition)+" ${day.month}\n"
            )
            .setPositiveButton(getString(R.string.student_detail__close)) { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(true)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}
