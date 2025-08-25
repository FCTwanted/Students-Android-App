package com.dam.studentsapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.dam.studentsapp.adapters.StudentPagerAdapter
import com.dam.studentsapp.adapters.StudentSlideAdapter
import com.dam.studentsapp.databinding.FragmentStudentListBinding
import com.dam.studentsapp.model.StudentDataSource

class StudentSlideFragment : Fragment() {
    private var binding: FragmentStudentListBinding? = null
    private lateinit var pagerAdapter: StudentSlideAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): ConstraintLayout? {
        binding = FragmentStudentListBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.let { safeBinding ->
            setupViewPager(safeBinding)
            setupIndicators(safeBinding)
        }
    }

    private fun setupViewPager(binding: FragmentStudentListBinding) {
        pagerAdapter = StudentSlideAdapter(this)
        binding.studentPager.apply {
            adapter = pagerAdapter
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    updateIndicators(position)
                }
            })
        }

        binding.studentButtonAttendance.setOnClickListener {
            val currentPosition = binding.studentPager.currentItem
            val currentStudent = StudentDataSource.STUDENTS[currentPosition]
            navigateToStudentDetail(currentStudent.id)
        }
    }

    private fun setupIndicators(binding: FragmentStudentListBinding) {
        binding.studentPagerIndicators.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.studentPagerIndicators.adapter = StudentPagerAdapter(
            StudentDataSource.STUDENTS,
            binding.studentPager.currentItem
        ) { position ->
            binding.studentPager.currentItem = position
        }
    }

    private fun navigateToStudentDetail(studentId: String) {
        val action = StudentSlideFragmentDirections.actionNavigationFragmentStudentListToNavigationFragmentStudentDetail(studentId)
        findNavController().navigate(action)
    }

    private fun updateIndicators(position: Int) {
        (binding?.studentPagerIndicators?.adapter as? StudentPagerAdapter)?.updateSelected(position)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}