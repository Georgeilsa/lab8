package com.example.lab8_2

import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val sun = findViewById<ImageView>(R.id.sun)
        val cloud = findViewById<ImageView>(R.id.cloud)
        val ball = findViewById<ImageView>(R.id.ball)
        val btnStart = findViewById<Button>(R.id.btn_start)


        val sunRise = AnimationUtils.loadAnimation(this, R.anim.sun_rise)
        val cloudMove = AnimationUtils.loadAnimation(this, R.anim.cloud_move)
        val ballBounce = AnimationUtils.loadAnimation(this, R.anim.bounce)


        btnStart.setOnClickListener {
            sun.startAnimation(sunRise)
            cloud.startAnimation(cloudMove)
            ball.startAnimation(ballBounce)
        }


    }
}