package com.droiddeck.launcher.hud

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Typeface

internal object WordmarkArt {
    private const val NAME = "DeckBridge"
    private const val HEIGHT = 100f
    private const val TEXT_X = 93f
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = Typeface.create("sans-serif", Typeface.BOLD)
        textSize = 84f
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val width = TEXT_X + paint.measureText(NAME)
    private val baseline = HEIGHT / 2f - (paint.ascent() + paint.descent()) / 2f
    private val bridge = Path().apply {
        moveTo(5f, 56f)
        lineTo(22f, 56f)
        lineTo(40f, 31f)
        lineTo(61f, 31f)
        lineTo(76f, 43f)
    }
    private val returnPath = Path().apply {
        moveTo(5f, 71f)
        lineTo(28f, 71f)
        lineTo(47f, 46f)
        lineTo(58f, 46f)
        lineTo(76f, 59f)
    }

    fun widthFor(height: Float): Float = height * width / HEIGHT

    fun draw(canvas: Canvas, left: Float, top: Float, height: Float, inkColor: Int, ballColor: Int) {
        val scale = height / HEIGHT
        canvas.save()
        canvas.translate(left, top)
        canvas.scale(scale, scale)
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 8f
        paint.color = ballColor
        canvas.drawPath(bridge, paint)
        paint.strokeWidth = 5f
        paint.color = inkColor
        canvas.drawPath(returnPath, paint)
        paint.style = Paint.Style.FILL
        canvas.drawText(NAME, TEXT_X, baseline, paint)
        canvas.restore()
    }
}
