package com.endroid.clawd

import com.endroid.clawd.data.ClawdMode
import com.endroid.clawd.data.ClawdMood
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MoodTest {
    @Test
    fun fromOrdinalWraps() {
        val n = ClawdMood.entries.size
        assertEquals(ClawdMood.Idle, ClawdMood.fromOrdinalSafe(0))
        assertEquals(ClawdMood.Idle, ClawdMood.fromOrdinalSafe(n))
        assertTrue(ClawdMood.fromOrdinalSafe(-1) in ClawdMood.entries)
    }

    @Test
    fun allMoodsHaveLabelsAndDrawables() {
        ClawdMood.entries.forEach {
            assertTrue(it.label.isNotBlank())
            assertTrue(it.drawableRes != 0)
        }
    }

    @Test
    fun modesHavePlaylistsOrManual() {
        ClawdMode.entries.forEach { mode ->
            assertTrue(mode.label.isNotBlank())
            if (mode == ClawdMode.Manual) {
                assertTrue(mode.playlist().isEmpty())
            } else {
                assertTrue(mode.playlist().isNotEmpty())
            }
        }
    }
}
