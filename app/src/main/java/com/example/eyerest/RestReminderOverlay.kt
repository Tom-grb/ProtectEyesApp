package com.example.eyerest

import android.content.Context
import android.graphics.PixelFormat
import android.os.Build
import android.view.Gravity
import android.view.LayoutInflater
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView

class RestReminderOverlay(
    private val context: Context,
    private val continuousMs: Long,
    private val onDismiss: () -> Unit
) {

    private var windowManager: WindowManager? = null
    private var view: android.view.View? = null

    fun show(): Boolean {
        val wm = context.getSystemService(WindowManager::class.java)
        windowManager = wm

        val v = LayoutInflater.from(context).inflate(R.layout.overlay_reminder, null)
        v.findViewById<TextView>(R.id.tvContinuous).text =
            "你已经连续看了 ${formatDuration(continuousMs)} 手机了"
        v.findViewById<TextView>(R.id.tvSlogan).text =
            SLOGANS.random()

        v.findViewById<Button>(R.id.btnOk).setOnClickListener {
            dismiss(); onDismiss()
        }

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            type,
            WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.CENTER }

        return try {
            wm.addView(v, params)
            view = v
            true
        } catch (e: Exception) {
            view = null
            false
        }
    }

    fun dismiss() {
        view?.let { runCatching { windowManager?.removeView(it) } }
        view = null
    }

    private fun formatDuration(ms: Long): String {
        val totalMin = ms / 60000
        val h = totalMin / 60
        val m = totalMin % 60
        return when {
            h > 0 -> "${h}小时${m}分钟"
            m > 0 -> "${m}分钟"
            else -> "一会儿"
        }
    }

    companion object {
        private val SLOGANS = listOf(
            "看手机这么久，起来活动活动，眼睛和身体都歇歇",
            "手机放一放，抬头看看周围，世界不只在屏幕里",
            "一直盯着屏幕，眼睛会累，先休息一下",
            "看久了就放下，伸个懒腰，比刷什么都解压",
            "放下手机歇两分钟，回来精神更好",
            "眼睛和肩颈都在喊你：别看啦，起来动动",
            "闭目养神一会儿，手机不会跑掉的",
            "你已经看了很久啦，起来喝口水、走两步",
            "放下手机，去看看窗外的风景，比屏幕更养眼",
            "看手机是享受，别让它变成对身体的消耗",
            "休息五分钟，回来接着看，状态反而更好",
            "眼睛酸了吧？放下手机，闭眼歇一会儿",
            "屏幕之外的世界也很精彩，出去透透气",
            "看手机一时爽，护眼一直爽，先停一下",
            "你已经很投入了，给自己放个小假吧",
            "手机再好看，也不如你好好的，起来动动",
            "别让眼睛替你扛下所有，歇一歇再看",
            "抬头、挺胸、深呼吸，让眼睛放个假",
            "看累了就停一停，这是对自己最好的照顾",
            "外面的阳光和风景，都比屏幕更值得看"
        )
    }
}
