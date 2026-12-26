package com.kaveh.app.core.util

import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.icu.util.ULocale
import java.util.Date

object JalaliDateHelper {

    private const val MILLIS_PER_DAY = 86_400_000L

    private fun getPersianCalendar(): Calendar {
        return Calendar.getInstance(ULocale("fa_IR@calendar=persian"))
    }

    /**
     * Anchors the given timestamp to local noon (12:00:00) to prevent DST or timezone shifts
     * from slipping records into an adjacent calendar day, then returns epochDay.
     */
    fun toNoonEpochDay(timestampMillis: Long = System.currentTimeMillis()): Long {
        val cal = getPersianCalendar()
        cal.timeInMillis = timestampMillis
        cal.set(Calendar.HOUR_OF_DAY, 12)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis / MILLIS_PER_DAY
    }

    /**
     * Converts specific Jalali date components (Year, Month 1-12, Day 1-31) to a noon-anchored epochDay.
     */
    fun jalaliToEpochDay(year: Int, month: Int, day: Int): Long {
        val cal = getPersianCalendar()
        cal.clear()
        cal.set(Calendar.YEAR, year)
        cal.set(Calendar.MONTH, month - 1) // ICU months are 0-indexed
        cal.set(Calendar.DAY_OF_MONTH, day)
        cal.set(Calendar.HOUR_OF_DAY, 12)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis / MILLIS_PER_DAY
    }

    /**
     * Formats an epochDay into a Jalali Persian date string (e.g., "۱۴۰۵/۱۰/۰۵").
     */
    fun formatEpochDayToJalali(epochDay: Long): String {
        val cal = getPersianCalendar()
        cal.timeInMillis = epochDay * MILLIS_PER_DAY
        val formatter = SimpleDateFormat("yyyy/MM/dd", ULocale("fa_IR@calendar=persian"))
        return formatter.format(Date(cal.timeInMillis))
    }

    /**
     * Returns the Persian day name of the week for an epochDay (Saturday through Friday).
     */
    fun getPersianDayOfWeekName(epochDay: Long): String {
        val cal = getPersianCalendar()
        cal.timeInMillis = epochDay * MILLIS_PER_DAY
        return when (cal.get(Calendar.DAY_OF_WEEK)) {
            Calendar.SATURDAY -> "شنبه"
            Calendar.SUNDAY -> "یکشنبه"
            Calendar.MONDAY -> "دوشنبه"
            Calendar.TUESDAY -> "سه‌شنبه"
            Calendar.WEDNESDAY -> "چهارشنبه"
            Calendar.THURSDAY -> "پنج‌شنبه"
            Calendar.FRIDAY -> "جمعه"
            else -> ""
        }
    }

    /**
     * Extracts Jalali Year, Month (1-12), and Day (1-31) as a Triple from epochDay.
     */
    fun epochDayToJalaliComponents(epochDay: Long): Triple<Int, Int, Int> {
        val cal = getPersianCalendar()
        cal.timeInMillis = epochDay * MILLIS_PER_DAY
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH) + 1
        val day = cal.get(Calendar.DAY_OF_MONTH)
        return Triple(year, month, day)
    }
}
