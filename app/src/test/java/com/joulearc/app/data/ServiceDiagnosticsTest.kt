package com.joulearc.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ServiceDiagnosticsTest {
    @Test
    fun encodesAndDecodesEvents() {
        val list = listOf(ServiceEvent(1000L, "start", "fresh"), ServiceEvent(2000L, "restart", ""))
        assertEquals(list, ServiceDiagnostics.decode(ServiceDiagnostics.encode(list)))
    }

    @Test
    fun keepsOnlyTheNewestEvents() {
        var list = emptyList<ServiceEvent>()
        for (i in 1..(ServiceDiagnostics.MAX_EVENTS + 10)) {
            list = ServiceDiagnostics.append(list, ServiceEvent(i.toLong(), "start", ""))
        }
        assertEquals(ServiceDiagnostics.MAX_EVENTS, list.size)
        assertEquals(11L, list.first().timeMs)
    }

    @Test
    fun detailStaysOnOneLineAndShort() {
        val cleaned = ServiceDiagnostics.clean("a|b\nc" + "x".repeat(300))
        assertEquals(120, cleaned.length)
        assertEquals("a/b c", cleaned.take(5))
    }

    @Test
    fun skipsBrokenLines() {
        assertEquals(1, ServiceDiagnostics.decode("oops\n5|start|\n|x|y").size)
    }
}
