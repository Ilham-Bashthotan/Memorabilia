package com.ilhamzale.memorabilia.common.utils

import java.text.NumberFormat
import java.util.Locale

fun formatPrice(price: Double): String {
    val format = NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("id-ID")
    )
    return format.format(price)
}
