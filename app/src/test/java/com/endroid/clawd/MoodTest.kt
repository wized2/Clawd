package com.endroid.clawd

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
    fun allMoodsHaveLabels() {
        ClawdMood.entries.forEach {
            assertTrue(it.label.isNotBlank())
        }
    }
}
