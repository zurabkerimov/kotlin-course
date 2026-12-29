package com.zurabkerimov.watertracker.util

import android.content.Context
import android.content.Intent
import com.zurabkerimov.watertracker.model.WaterAction

fun shareWater(context: Context, action: WaterAction, goalMl: Int) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, "${action.title} воды — ${action.amountMl} мл. Моя цель на день — $goalMl мл.")
    }
    context.startActivity(Intent.createChooser(intent, "Поделиться"))
}
