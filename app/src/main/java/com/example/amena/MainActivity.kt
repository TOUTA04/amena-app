package com.example.amena

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nom = intent.getStringExtra(LoginActivity.EXTRA_USER) ?: ""
        findViewById<TextView>(R.id.tvWelcome).text = getString(R.string.bienvenue, nom)

        findViewById<Button>(R.id.btnGardiens).setOnClickListener {
            Toast.makeText(this, getString(R.string.bonjour, nom), Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, GardiensActivity::class.java))
        }
        findViewById<Button>(R.id.btnAdoption).setOnClickListener {
            startActivity(Intent(this, AdoptionActivity::class.java))
        }
        findViewById<Button>(R.id.btnReservations).setOnClickListener {
            startActivity(Intent(this, ReservationsActivity::class.java))
        }
        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            val i = Intent(this, ProfileActivity::class.java)
            i.putExtra(LoginActivity.EXTRA_USER, nom)
            startActivity(i)
        }
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            getSharedPreferences(LoginActivity.PREFS, MODE_PRIVATE).edit { clear() }
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        Log.d("LIFECYCLE", "onCreate appelé")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "onStart appelé")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume appelé")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "onPause appelé")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "onStop appelé")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "onDestroy appelé")
    }
}
