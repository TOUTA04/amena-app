package com.example.amena

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val nom = intent.getStringExtra(LoginActivity.EXTRA_USER) ?: ""
        val dbHelper = DBHelper(this)
        val reservations = dbHelper.lireReservations()

        findViewById<TextView>(R.id.tvProfileName).text = getString(R.string.profil_nom, nom)
        findViewById<TextView>(R.id.tvProfileReservations).text =
            getString(R.string.profil_reservations, reservations.size)
        findViewById<TextView>(R.id.tvProfileAdoptions).text =
            getString(R.string.profil_adoptions, dbHelper.lireAdoptions().size)
        findViewById<TextView>(R.id.tvProfileTotal).text =
            getString(R.string.total, reservations.sumOf { it.total })
    }
}
