package com.dam.studentsapp.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.dam.studentsapp.fragments.StudentPagerFragment
import com.dam.studentsapp.model.StudentDataSource

class StudentSlideAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = StudentDataSource.STUDENTS.size

    override fun createFragment(position: Int): Fragment {
        return StudentPagerFragment.newInstance(StudentDataSource.STUDENTS[position])
    }
}