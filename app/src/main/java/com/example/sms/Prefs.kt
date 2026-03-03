package com.example.sms

import android.content.Context

class Prefs(context: Context) {

    private val prefs =
        context.getSharedPreferences("autosms_prefs", Context.MODE_PRIVATE)

    fun saveNumber(number: String) {
        prefs.edit().putString("number", number).apply()
    }

    fun saveMessage(message: String) {
        prefs.edit().putString("message", message).apply()
    }

    fun getNumber(): String {
        return prefs.getString("number", "") ?: ""
    }

    fun getMessage(): String {
        return prefs.getString("message", "") ?: ""
    }
}