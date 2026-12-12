package com.endroid.clawd.data

import com.endroid.clawd.R

enum class ClawdMood(val label: String, val drawableRes: Int) {
    Idle("Idle", R.drawable.clawd_idle),
    Happy("Happy", R.drawable.clawd_idle),
    Blink("Blink", R.drawable.clawd_idle),
    Sleepy("Sleepy", R.drawable.clawd_idle),
    Wave("Wave", R.drawable.clawd_idle),
    Typing("Typing", R.drawable.clawd_idle),
    Curious("Curious", R.drawable.clawd_idle),
    Think("Think", R.drawable.clawd_idle),
    Celebrate("Celebrate", R.drawable.clawd_idle),
    Love("Love", R.drawable.clawd_idle);

    companion object {
        fun fromOrdinalSafe(i: Int): ClawdMood {
            val values = entries.toTypedArray()
            return values[i.mod(values.size)]
        }
    }
}

/**
 * Companion modes — each drives a mood playlist and stage feel.
 */
enum class ClawdMode(
    val label: String,
    val subtitle: String,
    val moods: List<ClawdMood>,
) {
    Live(
        "Live",
        "Natural idle loop",
        listOf(
            ClawdMood.Idle, ClawdMood.Blink, ClawdMood.Idle, ClawdMood.Wave,
            ClawdMood.Curious, ClawdMood.Typing, ClawdMood.Happy, ClawdMood.Sleepy,
        ),
    ),
    Focus(
        "Focus",
        "Deep work vibes",
        listOf(ClawdMood.Typing, ClawdMood.Think, ClawdMood.Typing, ClawdMood.Blink),
    ),
    Chill(
        "Chill",
        "Soft & sleepy",
        listOf(ClawdMood.Idle, ClawdMood.Sleepy, ClawdMood.Blink, ClawdMood.Idle),
    ),
    Cheer(
        "Cheer",
        "Hype energy",
        listOf(ClawdMood.Happy, ClawdMood.Wave, ClawdMood.Celebrate, ClawdMood.Love),
    ),
    Night(
        "Night",
        "Wind-down mode",
        listOf(ClawdMood.Sleepy, ClawdMood.Blink, ClawdMood.Idle, ClawdMood.Sleepy),
    ),
    Curious(
        "Curious",
        "Explorer mood",
        listOf(ClawdMood.Curious, ClawdMood.Think, ClawdMood.Wave, ClawdMood.Blink),
    ),
    Manual(
        "Manual",
        "You pick the mood",
        emptyList(),
    );

    fun playlist(): List<Pair<ClawdMood, Long>> {
        if (moods.isEmpty()) return emptyList()
        val dwell = when (this) {
            Focus -> 2000L
            Chill, Night -> 2200L
            Cheer -> 1200L
            else -> 1600L
        }
        return moods.map { mood ->
            val d = when (mood) {
                ClawdMood.Blink -> 160L
                ClawdMood.Celebrate -> 1400L
                ClawdMood.Typing -> dwell + 200L
                else -> dwell
            }
            mood to d
        }
    }
}
