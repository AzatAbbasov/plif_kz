package com.abbasov.pilfkz

import android.annotation.SuppressLint
import android.view.MotionEvent
import android.view.View
import android.view.animation.OvershootInterpolator

@SuppressLint("ClickableViewAccessibility")
fun View.enablePressMotion(liftY: Float = -4f, scaleTo: Float = 0.96f) {
    setOnTouchListener { v, event ->
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                v.animate()
                    .translationY(liftY)
                    .scaleX(scaleTo)
                    .scaleY(scaleTo)
                    .setDuration(110)
                    .setInterpolator(OvershootInterpolator(1.2f))
                    .start()
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                v.animate()
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(160)
                    .setInterpolator(OvershootInterpolator(1.4f))
                    .start()
            }
        }
        false
    }
}
