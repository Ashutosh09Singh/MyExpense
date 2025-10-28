package com.ashutosh.myexpense.domain.utils

fun Int?.orZero(): Int {
    return this ?: 0
}
