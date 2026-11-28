package com.ichi2.anki

import android.content.Context
import java.text.SimpleDateFormat
import java.util.*

object StreakHelper {
    fun getStreak(context: Context): Int {
        val prefs = context.getSharedPreferences("streak_prefs", Context.MODE_PRIVATE)
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val lastDate = prefs.getString("last_date", "")
        var streak = prefs.getInt("streak", 0)

        if (lastDate != today) {
            val yesterday = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(System.currentTimeMillis() - 86400000))
            if (lastDate == yesterday) {
                streak += 1
            } else if (lastDate != "") {
                streak = 1
            } else {
                streak = 1
            }
            prefs.edit().putString("last_date", today).putInt("streak", streak).apply()
        }
        return streak
    }
}
