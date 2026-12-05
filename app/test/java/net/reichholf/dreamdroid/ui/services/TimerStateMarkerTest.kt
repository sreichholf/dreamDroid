package net.reichholf.dreamdroid.ui.services

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TimerStateMarkerTest {
    @Test
    fun lightMarkersAreFiveDistinctStateColors() {
        assertEquals(0xFFA67C00.toInt(), timerStateMarkerArgb(0, dark = false))
        assertEquals(0xFFE65100.toInt(), timerStateMarkerArgb(1, dark = false))
        assertEquals(0xFF2E7D32.toInt(), timerStateMarkerArgb(2, dark = false))
        assertEquals(0xFF1565C0.toInt(), timerStateMarkerArgb(3, dark = false))
        assertEquals(0xFF616161.toInt(), timerStateMarkerArgb(4, dark = false))
        assertEquals(5, (0..4).map { timerStateMarkerArgb(it, dark = false) }.toSet().size)
    }

    @Test
    fun darkMarkersAreFiveDistinctStateColors() {
        assertEquals(0xFFFFEB3B.toInt(), timerStateMarkerArgb(0, dark = true))
        assertEquals(0xFFFFB74D.toInt(), timerStateMarkerArgb(1, dark = true))
        assertEquals(0xFF81C784.toInt(), timerStateMarkerArgb(2, dark = true))
        assertEquals(0xFF64B5F6.toInt(), timerStateMarkerArgb(3, dark = true))
        assertEquals(0xFFBDBDBD.toInt(), timerStateMarkerArgb(4, dark = true))
        assertEquals(5, (0..4).map { timerStateMarkerArgb(it, dark = true) }.toSet().size)
    }

    @Test
    fun unknownStateUsesTheDisabledMarker() {
        assertEquals(
            timerStateMarkerArgb(4, dark = false),
            timerStateMarkerArgb(9, dark = false)
        )
        assertEquals(timerStateMarkerArgb(4, dark = true), timerStateMarkerArgb(-1, dark = true))
    }
}
