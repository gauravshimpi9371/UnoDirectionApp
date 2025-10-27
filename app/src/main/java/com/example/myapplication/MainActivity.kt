package com.example.myapplication

import android.os.Bundle
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isClockwise = true
    private lateinit var arrow1: ImageView
    private lateinit var arrow2: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        arrow1 = findViewById(R.id.arrow1)
        arrow2 = findViewById(R.id.arrow2)

        // Start rotation
        startRotation(isClockwise)

        // Tap either arrow to reverse direction
        val toggleListener = {
            isClockwise = !isClockwise
            startRotation(isClockwise)
        }

        arrow1.setOnClickListener { toggleListener() }
        arrow2.setOnClickListener { toggleListener() }
    }

    private fun startRotation(clockwise: Boolean) {
        val fromDeg = 0f
        val toDeg = if (clockwise) 360f else -360f

        // Flip arrows based on direction
        val scaleXValue = if (clockwise) 1f else -1f
        arrow1.scaleX = scaleXValue
        arrow2.scaleX = scaleXValue

        // Create smooth rotation animations
        val rotate1 = RotateAnimation(
            fromDeg, toDeg,
            RotateAnimation.RELATIVE_TO_SELF, 0.5f,
            RotateAnimation.RELATIVE_TO_SELF, 0.5f
        ).apply {
            duration = 2000
            repeatCount = RotateAnimation.INFINITE
            interpolator = LinearInterpolator()
        }

        val rotate2 = RotateAnimation(
            fromDeg, toDeg,
            RotateAnimation.RELATIVE_TO_SELF, 0.5f,
            RotateAnimation.RELATIVE_TO_SELF, 0.5f
        ).apply {
            duration = 2000
            repeatCount = RotateAnimation.INFINITE
            interpolator = LinearInterpolator()
        }

        arrow1.startAnimation(rotate1)
        arrow2.startAnimation(rotate2)
    }
}
