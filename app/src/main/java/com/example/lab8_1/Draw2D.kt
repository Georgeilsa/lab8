package com.example.lab8_1

import android.content.Context
import android.graphics.*
import android.view.View

class Draw2D(context: Context) : View(context) {

    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = canvas.width.toFloat()
        val height = canvas.height.toFloat()

        // 1. Рисуем небо (голубой прямоугольник)
        paint.color = Color.rgb(135, 206, 235) // Голубой
        paint.style = Paint.Style.FILL
        canvas.drawRect(0f, 0f, width, height / 2, paint)

        // 2. Рисуем траву (зеленый прямоугольник)
        paint.color = Color.GREEN
        canvas.drawRect(0f, height / 2, width, height, paint)

        // 3. Рисуем солнце (желтый круг)
        paint.color = Color.YELLOW
        canvas.drawCircle(100f, 100f, 50f, paint)

        // 4. Рисуем домик
        // Стена (квадрат)
        paint.color = Color.rgb(255, 200, 150) // Бежевый
        canvas.drawRect(300f, height - 250, 500f, height - 50, paint)

        // Крыша (треугольник)
        paint.color = Color.RED
        val roof = Path()
        roof.moveTo(280f, height - 250)
        roof.lineTo(400f, height - 350)
        roof.lineTo(520f, height - 250)
        roof.close()
        canvas.drawPath(roof, paint)

        // Дверь
        paint.color = Color.rgb(139, 69, 19) // Коричневый
        canvas.drawRect(380f, height - 150, 420f, height - 50, paint)

        // Окно
        paint.color = Color.CYAN
        canvas.drawRect(330f, height - 200, 370f, height - 160, paint)

        // 5. Рисуем дерево
        // Ствол
        paint.color = Color.rgb(139, 69, 19) // Коричневый
        canvas.drawRect(600f, height - 200, 630f, height - 50, paint)
        // Крона
        paint.color = Color.rgb(34, 139, 34) // Зеленый
        canvas.drawCircle(615f, height - 250, 50f, paint)

        // 6. Рисуем название
        paint.color = Color.BLUE
        paint.textSize = 40f
        canvas.drawText("Мой рисунок", 50f, 50f, paint)
    }
}