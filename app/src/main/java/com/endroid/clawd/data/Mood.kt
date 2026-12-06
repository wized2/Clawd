package com.endroid.clawd.data

import com.endroid.clawd.R

enum class ClawdMood(val label: String, val drawableRes: Int) {
    Idle("Idle", R.drawable.clawd_idle),
    Happy("Happy", R.drawable.clawd_happy),
    Blink("Blink", R.drawable.clawd_blink),
    Sleepy("Sleepy", R.drawable.clawd_sleepy),
    Wave("Wave", R.drawable.clawd_wave),
    Typing("Typing", R.drawable.clawd_typing);

    companion object {
        fun fromOrdinalSafe(i: Int): ClawdMood {
            val values = entries.toTypedArray()
            return values[i.mod(values.size)]
        }
    }
}
