package com.example.recipes.utils

import android.content.Context
import androidx.annotation.StringRes

class StringResHelper(private val context: Context) {
    fun getString(@StringRes stringResId: Int) = context.getString(stringResId)
}
