package com.saferoot.app

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.io.File

class MainActivity : Activity() {
    private val background = 0xFF07110D.toInt()
    private val panel = 0xFF102019.toInt()
    private val accent = 0xFF59D98E.toInt()
    private val primaryText = 0xFFE8F5EC.toInt()
    private val secondaryText = 0xFFA9BBAF.toInt()
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun render() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(background)
            isFillViewport = true
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(28))
        }
        scroll.addView(content)
        setContentView(scroll)

        content.addText("SAFEROOT", 13, accent, true)
        content.addText("设备与 Root 状态检查", 25, primaryText, true, 8)
        content.addText("本版本仅进行本地只读检查，不会尝试提权或修改系统。", 14, secondaryText, false, 8)

        addPanel {
            addText("设备信息", 17, accent, true)
            addText("品牌：${Build.MANUFACTURER}", 15, primaryText, false, 8)
            addText("型号：${Build.MODEL}", 15, primaryText, false, 5)
            addText("Android：${Build.VERSION.RELEASE}（API ${Build.VERSION.SDK_INT}）", 15, primaryText, false, 5)
            addText("Build 标签：${Build.TAGS ?: "无"}", 15, primaryText, false, 5)
        }

        val findings = collectFindings()
        addPanel {
            addText("Root 线索扫描", 17, accent, true)
            val hasClue = findings.any { it.second }
            addText(
                if (hasClue) "发现部分可疑线索" else "未发现列出的常见线索",
                19,
                if (hasClue) 0xFFFFC46B.toInt() else accent,
                true,
                10
            )
            findings.forEach { (label, found) ->
                addText("${if (found) "● 发现" else "○ 未发现"} · $label", 14, primaryText, false, 7)
            }
            addText(
                "注意：检测结果不是 Root 状态的最终证明。系统定制、权限限制或隐藏机制都可能影响检测。",
                12,
                secondaryText,
                false,
                12
            )
        }

        val refresh = Button(this).apply {
            text = "重新扫描"
            setTextColor(0xFF06140C.toInt())
            setBackgroundColor(accent)
            textSize = 15f
            setOnClickListener { render() }
        }
        content.addView(refresh, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(8) })
        content.addText("SafeRoot v0.1.0 · 只读原型", 12, secondaryText, false, 22)
    }

    private fun collectFindings(): List<Pair<String, Boolean>> {
        val paths = listOf(
            "/system/bin/su",
            "/system/xbin/su",
            "/sbin/su",
            "/system/app/Superuser.apk",
            "/data/adb/magisk",
            "/debug_ramdisk/.magisk"
        )
        val results = paths.map { path -> "路径存在：$path" to File(path).exists() }.toMutableList()
        results.add("Build 标签包含 test-keys" to (Build.TAGS?.contains("test-keys") == true))
        return results
    }

    private fun addPanel(block: LinearLayout.() -> Unit) {
        val panelLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            setBackgroundColor(panel)
            block()
        }
        content.addView(panelLayout, LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = dp(16)
        })
    }

    private fun LinearLayout.addText(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean = false,
        top: Int = 0
    ) {
        val view = TextView(this@MainActivity).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            if (top > 0) setPadding(0, dp(top), 0, 0)
            gravity = Gravity.START
        }
        addView(view, LinearLayout.LayoutParams(-1, -2))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
