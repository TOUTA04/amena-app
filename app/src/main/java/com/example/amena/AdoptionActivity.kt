package com.example.amena

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AdoptionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adoption)

        val dbHelper = DBHelper(this)
        val animaux = LecteurJson.animaux(this)
        val adapter = AnimalAdapter(this, animaux, dbHelper.lireAdoptions())

        val listView = findViewById<ListView>(R.id.listViewAnimaux)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val animal = animaux[position]
            // Validation métier : une seule demande par animal
            if (animal.nom in dbHelper.lireAdoptions()) {
                Toast.makeText(this, getString(R.string.adoption_deja, animal.nom), Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.demanderAdoption(animal.nom)
                adapter.update(dbHelper.lireAdoptions())
                Toast.makeText(this, getString(R.string.adoption_envoyee, animal.nom), Toast.LENGTH_SHORT).show()
            }
        }
    }
}
