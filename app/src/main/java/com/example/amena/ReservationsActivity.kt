package com.example.amena

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReservationsActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var adapter: ReservationAdapter
    private lateinit var listView: ListView
    private var reservations: List<Reservation> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservations)

        dbHelper = DBHelper(this)
        listView = findViewById(R.id.listViewReservations)
        adapter = ReservationAdapter(this, reservations) { r, jours -> changerJours(r, jours) }
        listView.adapter = adapter

        // Appui long = annuler une réservation
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val r = reservations[position]
            dbHelper.supprimerReservation(r.id)
            Toast.makeText(this, getString(R.string.reservation_annulee, r.gardien), Toast.LENGTH_SHORT).show()
            rafraichir()
            true
        }

        findViewById<Button>(R.id.btnVider).setOnClickListener {
            dbHelper.viderReservations()
            Toast.makeText(this, R.string.liste_videe, Toast.LENGTH_SHORT).show()
            rafraichir()
        }

        rafraichir()
    }

    /** Validation métier : une garde dure entre 1 et 30 jours. */
    private fun changerJours(r: Reservation, jours: Int) {
        if (jours !in 1..30) {
            Toast.makeText(this, R.string.erreur_jours, Toast.LENGTH_SHORT).show()
            return
        }
        dbHelper.modifierJours(r.id, jours)
        rafraichir()
    }

    private fun rafraichir() {
        reservations = dbHelper.lireReservations()
        adapter.update(reservations)
        val vide = reservations.isEmpty()
        findViewById<TextView>(R.id.tvVide).visibility = if (vide) View.VISIBLE else View.GONE
        listView.visibility = if (vide) View.GONE else View.VISIBLE
        findViewById<TextView>(R.id.tvTotal).text =
            getString(R.string.total, reservations.sumOf { it.total })
    }
}
