package com.dam.studentsapp

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop

fun ImageView.loadImage(url: String?, placeholder: Int = R.drawable.ic__student__user_placeholder) {
    Glide.with(context)
        .load(url)
        .transform(CircleCrop())
        .placeholder(placeholder)
        .into(this)
}