package com.example.amena

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GardiensActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gardiens)

        val dbHelper = DBHelper(this)
        val gardiens = LecteurJson.gardiens(this)

        val listView = findViewById<ListView>(R.id.listViewGardiens)
        listView.adapter = GardienAdapter(this, gardiens)

        listView.setOnItemClickListener { _, _, position, _ ->
            val gardien = gardiens[position]
            // Validation métier : pas deux réservations du même gardien
            if (dbHelper.estReserve(gardien.nom)) {
                Toast.makeText(this, getString(R.string.deja_reserve, gardien.nom), Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.ajouterReservation(gardien)
                Toast.makeText(this, getString(R.string.garde_reservee, gardien.nom), Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnVoirReservations).setOnClickListener {
            startActivity(Intent(this, ReservationsActivity::class.java))
        }
    }
}
