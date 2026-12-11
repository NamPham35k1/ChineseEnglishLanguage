package com.screenguard.privacy.screenfilter.learning.ui.hanzi

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class HanziCanvasView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val strokes = mutableListOf<Path>()
    private var currentPath: Path? = null
    private var lastX = 0f
    private var lastY = 0f

    var templateChar: String = "你"
        set(value) {
            field = value
            clearCanvas()
        }

    var showTemplate: Boolean = true
        set(value) {
            field = value
            invalidate()
        }

    var onStrokeCountChanged: ((Int) -> Unit)? = null

    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#CBD5E1")
        style = Paint.Style.STROKE
        strokeWidth = 5f
    }

    private val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FCA5A5")
        style = Paint.Style.STROKE
        strokeWidth = 2.5f
        pathEffect = DashPathEffect(floatArrayOf(14f, 10f), 0f)
    }

    private val templatePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#221E293B")
        textAlign = Paint.Align.CENTER
    }

    private val inkPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#1E293B")
        style = Paint.Style.STROKE
        strokeWidth = 22f
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    private val textBounds = Rect()

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)
        val size = if (height > 0) minOf(width, height) else width
        setMeasuredDimension(size, size)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return

        // Background
        canvas.drawColor(Color.WHITE)

        // Mi-zi-ge (米字格) practice grid
        val pad = 4f
        canvas.drawLine(pad, pad, w - pad, h - pad, gridPaint)
        canvas.drawLine(w - pad, pad, pad, h - pad, gridPaint)
        canvas.drawLine(w / 2f, pad, w / 2f, h - pad, gridPaint)
        canvas.drawLine(pad, h / 2f, w - pad, h / 2f, gridPaint)
        canvas.drawRect(pad, pad, w - pad, h - pad, borderPaint)

        // Faded Hanzi template
        if (showTemplate && templateChar.isNotBlank()) {
            templatePaint.textSize = w * 0.72f
            templatePaint.getTextBounds(templateChar, 0, templateChar.length, textBounds)
            val centerY = h / 2f - textBounds.exactCenterY()
            canvas.drawText(templateChar, w / 2f, centerY, templatePaint)
        }

        // User ink strokes
        strokes.forEach { path ->
            canvas.drawPath(path, inkPaint)
        }
        currentPath?.let { path ->
            canvas.drawPath(path, inkPaint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val x = event.x
        val y = event.y
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                parent?.requestDisallowInterceptTouchEvent(true)
                val path = Path()
                path.moveTo(x, y)
                currentPath = path
                lastX = x
                lastY = y
                invalidate()
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                currentPath?.quadTo(lastX, lastY, (x + lastX) / 2f, (y + lastY) / 2f)
                lastX = x
                lastY = y
                invalidate()
                return true
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                currentPath?.let {
                    it.lineTo(x, y)
                    strokes.add(it)
                }
                currentPath = null
                onStrokeCountChanged?.invoke(strokes.size)
                invalidate()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    fun undoStroke() {
        if (strokes.isNotEmpty()) {
            strokes.removeAt(strokes.lastIndex)
            onStrokeCountChanged?.invoke(strokes.size)
            invalidate()
        }
    }

    fun clearCanvas() {
        strokes.clear()
        currentPath = null
        onStrokeCountChanged?.invoke(0)
        invalidate()
    }

    fun getStrokeCount(): Int = strokes.size
}
