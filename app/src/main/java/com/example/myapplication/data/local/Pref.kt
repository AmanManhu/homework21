package com.example.myapplication.data.local

import android.content.Context

class Pref(context: Context) {
    private val pref = context.getSharedPreferences("key_name", Context.MODE_PRIVATE)

    fun saveOnboardingState(isShown: Boolean) {
        pref.edit().putBoolean("is_onboarding_shown", isShown).apply()
    }

    fun isOnboardingShown(): Boolean {
        return pref.getBoolean("is_onboarding_shown", false)
    }
}