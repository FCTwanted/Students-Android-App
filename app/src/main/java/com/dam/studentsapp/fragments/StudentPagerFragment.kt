package com.dam.studentsapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import androidx.fragment.app.Fragment
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.bundleOf
import com.dam.studentsapp.databinding.FragmentStudentPageBinding
import com.dam.studentsapp.loadImage
import com.dam.studentsapp.model.Student

class StudentPagerFragment : Fragment() {
    private var binding: FragmentStudentPageBinding? = null

    companion object {
        fun newInstance(student: Student) = StudentPagerFragment().apply {
            arguments = bundleOf(STUDENT to student)
        }
        private const val WEBMAIL = "@alten.es"
        private const val STUDENT = "student"
        private const val EMPTY = ""
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): ConstraintLayout? {
        binding = FragmentStudentPageBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val student = arguments?.getParcelable<Student>(STUDENT)

        student?.let {
            with(binding) {
                this?.studentImgProfile?.loadImage(it.photoUrl)
                this?.studentLabelName?.text = "${it.name} ${it.lastName}"
                this?.studentLabelEmail?.text = it.email.replace(WEBMAIL, EMPTY)
                this?.studentLabelCenter?.text = it.center
                this?.studentLabelCity?.text = it.city
                this?.studentLabelTutor?.text = "${it.tutor.name} ${it.tutor.lastName}"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}
