package com.example.lab8_1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Заменяем разметку на наш класс для рисования
        val draw2D = Draw2D(this)
        setContentView(draw2D)
    }
}