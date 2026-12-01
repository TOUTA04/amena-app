package com.example.amena

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Lecture des fichiers JSON du dossier assets. */
object LecteurJson {

    private fun lireTableau(context: Context, fichier: String, cle: String): JSONArray {
        val json = context.assets.open(fichier).bufferedReader().use { it.readText() }
        return JSONObject(json).getJSONArray(cle)
    }

    fun gardiens(context: Context): List<Gardien> {
        val array = lireTableau(context, "gardiens.json", "gardiens")
        val liste = ArrayList<Gardien>()
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            liste.add(
                Gardien(
                    o.getString("nom"), o.getString("ville"), o.getString("especes"),
                    o.getInt("tarif"), o.getBoolean("verifie")
                )
            )
        }
        return liste
    }

    fun animaux(context: Context): List<Animal> {
        val array = lireTableau(context, "animaux.json", "animaux")
        val liste = ArrayList<Animal>()
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            liste.add(
                Animal(
                    o.getString("nom"), o.getString("espece"),
                    o.getString("age"), o.getString("association")
                )
            )
        }
        return liste
    }
}
