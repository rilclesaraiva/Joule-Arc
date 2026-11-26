package com.joulearc.app.data

import android.app.ActivityManager
import android.app.ApplicationExitInfo
import android.content.Context
import android.content.SharedPreferences
import android.os.Build

/** One thing that happened to the monitor service: a start, a restart by the system, a stop, an error. */
data class ServiceEvent(val timeMs: Long, val kind: String, val detail: String)

/** Why an earlier process of the app ended, as Android recorded it (Android 11+). */
data class ProcessExit(
    val timeMs: Long,
    val reason: String,
    val status: Int,
    val importance: Int,
    val description: String?,
)

/**
 * A short log of the monitor service's life, kept on the device (never sent) and listed in the
 * export, plus the process exit reasons Android keeps. It exists to find out why the monitor stops.
 */
object ServiceDiagnostics {
    const val MAX_EVENTS = 60
    private const val MAX_DETAIL = 120
    private const val PREFS = "diagnostics"
    private const val KEY_EVENTS = "service_events"

    private var prefs: SharedPreferences? = null

    @Synchronized
    private fun prefs(context: Context): SharedPreferences =
        prefs ?: context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE).also { prefs = it }

    /** Adds an event. [detail] is cut and cleaned so one entry stays on one line. */
    @Synchronized
    fun record(context: Context, kind: String, detail: String = "", nowMs: Long = System.currentTimeMillis()) {
        val p = prefs(context)
        val current = decode(p.getString(KEY_EVENTS, null).orEmpty())
        val event = ServiceEvent(nowMs, kind, clean(detail))
        // A failure that repeats every few seconds is logged once, so it does not push out the starts.
        if (kind == "error" && current.lastOrNull()?.let { it.kind == kind && it.detail == event.detail } == true) return
        val updated = append(current, event)
        p.edit().putString(KEY_EVENTS, encode(updated)).apply()
    }

    @Synchronized
    fun events(context: Context): List<ServiceEvent> =
        decode(prefs(context).getString(KEY_EVENTS, null).orEmpty())

    /** Process exit reasons Android still has for this app, newest first. Empty before Android 11. */
    fun processExits(context: Context): List<ProcessExit> {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return emptyList()
        val manager = context.getSystemService(ActivityManager::class.java) ?: return emptyList()
        return try {
            manager.getHistoricalProcessExitReasons(context.packageName, 0, 0).map {
                ProcessExit(it.timestamp, reasonName(it.reason), it.status, it.importance, it.description)
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    internal fun append(list: List<ServiceEvent>, event: ServiceEvent): List<ServiceEvent> =
        (list + event.copy(detail = clean(event.detail))).takeLast(MAX_EVENTS)

    internal fun clean(detail: String): String =
        detail.replace('|', '/').replace('\n', ' ').replace('\r', ' ').take(MAX_DETAIL)

    internal fun encode(list: List<ServiceEvent>): String =
        list.joinToString("\n") { "${it.timeMs}|${it.kind}|${it.detail}" }

    internal fun decode(text: String): List<ServiceEvent> = text.lineSequence().mapNotNull { line ->
        val parts = line.split('|', limit = 3)
        val t = parts.getOrNull(0)?.toLongOrNull()
        val kind = parts.getOrNull(1)
        if (t == null || kind.isNullOrEmpty()) null else ServiceEvent(t, kind, parts.getOrElse(2) { "" })
    }.toList()

    private fun reasonName(reason: Int): String = when (reason) {
        ApplicationExitInfo.REASON_EXIT_SELF -> "EXIT_SELF"
        ApplicationExitInfo.REASON_SIGNALED -> "SIGNALED"
        ApplicationExitInfo.REASON_LOW_MEMORY -> "LOW_MEMORY"
        ApplicationExitInfo.REASON_CRASH -> "CRASH"
        ApplicationExitInfo.REASON_CRASH_NATIVE -> "CRASH_NATIVE"
        ApplicationExitInfo.REASON_ANR -> "ANR"
        ApplicationExitInfo.REASON_INITIALIZATION_FAILURE -> "INITIALIZATION_FAILURE"
        ApplicationExitInfo.REASON_PERMISSION_CHANGE -> "PERMISSION_CHANGE"
        ApplicationExitInfo.REASON_EXCESSIVE_RESOURCE_USAGE -> "EXCESSIVE_RESOURCE_USAGE"
        ApplicationExitInfo.REASON_USER_REQUESTED -> "USER_REQUESTED"
        ApplicationExitInfo.REASON_USER_STOPPED -> "USER_STOPPED"
        ApplicationExitInfo.REASON_DEPENDENCY_DIED -> "DEPENDENCY_DIED"
        ApplicationExitInfo.REASON_OTHER -> "OTHER"
        ApplicationExitInfo.REASON_FREEZER -> "FREEZER"
        ApplicationExitInfo.REASON_PACKAGE_STATE_CHANGE -> "PACKAGE_STATE_CHANGE"
        ApplicationExitInfo.REASON_PACKAGE_UPDATED -> "PACKAGE_UPDATED"
        else -> "UNKNOWN($reason)"
    }
}
