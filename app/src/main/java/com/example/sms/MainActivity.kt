package com.example.sms

import android.Manifest
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    private lateinit var prefs: Prefs

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = Prefs(this)

        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val edtMessage = findViewById<EditText>(R.id.edtMessage)
        val btnSave = findViewById<Button>(R.id.btnSave)

        requestPermissions()

        btnSave.setOnClickListener {
            prefs.saveNumber(edtNumber.text.toString())
            prefs.saveMessage(edtMessage.text.toString())
            Toast.makeText(this, "Datos guardados", Toast.LENGTH_SHORT).show()
        }
    }

    private fun requestPermissions() {
        val permissions = arrayOf(
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.SEND_SMS,
            Manifest.permission.READ_CALL_LOG
        )

        val missing = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != 0
        }

        if (missing.isNotEmpty()) {
            permissionLauncher.launch(missing.toTypedArray())
        }
    }
}