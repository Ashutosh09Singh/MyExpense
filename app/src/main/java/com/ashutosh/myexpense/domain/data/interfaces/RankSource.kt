package com.ashutosh.myexpense.domain.data.interfaces

import java.util.Locale

interface RankSource : SortSource, FloatSource, IdentitySource {
    fun displayName(): String

    fun displayValue(locale: Locale): String
}
