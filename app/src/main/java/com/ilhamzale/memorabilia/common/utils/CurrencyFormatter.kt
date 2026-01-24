package com.ilhamzale.memorabilia.common.utils

import java.text.NumberFormat
import java.util.Locale

fun formatCurrency(value: Double): String {
    val locale = Locale.Builder().setLanguage("id").setRegion("ID").build()
    return if (value >= 1_000_000_000) {
        "Rp ${String.format(locale, "%.1f", value / 1_000_000_000)}M"
    } else if (value >= 1_000_000) {
        "Rp ${String.format(locale, "%.1f", value / 1_000_000)}jt"
    } else if (value >= 1_000) {
        "Rp ${String.format(locale, "%.0f", value / 1_000)}rb"
    } else {
        val format = NumberFormat.getCurrencyInstance(locale)
        format.format(value)
    }
}
