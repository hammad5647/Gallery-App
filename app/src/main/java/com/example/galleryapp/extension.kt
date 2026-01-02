package com.example.galleryapp

import android.animation.ValueAnimator
import android.widget.TextView

    fun TextView.animateCharacterByCharacter(
    fullText: String,
    totalDuration: Long = 1500L
) {
    if (fullText.isEmpty()) return

    val animator = ValueAnimator.ofInt(0, fullText.length)
    animator.duration = totalDuration
    animator.addUpdateListener {
        val charCount = it.animatedValue as Int
        text = fullText.take(charCount)
    }
    animator.start()
}
