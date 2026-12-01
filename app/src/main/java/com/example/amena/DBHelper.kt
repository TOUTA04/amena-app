package com.example.amena

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "amena.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE reservation(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                gardien TEXT,
                tarif INTEGER,
                jours INTEGER
            )
            """
        )
        db.execSQL(
            """
            CREATE TABLE adoption(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                animal TEXT
            )
            """
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS reservation")
        db.execSQL("DROP TABLE IF EXISTS adoption")
        onCreate(db)
    }

    // ---------- Réservations : CRUD ----------

    /** Create */
    fun ajouterReservation(gardien: Gardien) {
        val values = ContentValues().apply {
            put("gardien", gardien.nom)
            put("tarif", gardien.tarif)
            put("jours", 1)
        }
        writableDatabase.use { it.insert("reservation", null, values) }
    }

    /** Read */
    fun lireReservations(): List<Reservation> {
        val liste = ArrayList<Reservation>()
        readableDatabase.use { db ->
            db.rawQuery("SELECT id, gardien, tarif, jours FROM reservation ORDER BY id", null).use { c ->
                while (c.moveToNext()) {
                    liste.add(Reservation(c.getLong(0), c.getString(1), c.getInt(2), c.getInt(3)))
                }
            }
        }
        return liste
    }

    /** Update */
    fun modifierJours(id: Long, jours: Int) {
        val values = ContentValues().apply { put("jours", jours) }
        writableDatabase.use { it.update("reservation", values, "id = ?", arrayOf(id.toString())) }
    }

    /** Delete */
    fun supprimerReservation(id: Long) {
        writableDatabase.use { it.delete("reservation", "id = ?", arrayOf(id.toString())) }
    }

    fun viderReservations() {
        writableDatabase.use { it.delete("reservation", null, null) }
    }

    /** Règle métier : un gardien ne peut être réservé qu'une seule fois. */
    fun estReserve(gardien: String): Boolean = lireReservations().any { it.gardien == gardien }

    // ---------- Adoption ----------

    fun demanderAdoption(animal: String) {
        val values = ContentValues().apply { put("animal", animal) }
        writableDatabase.use { it.insert("adoption", null, values) }
    }

    fun lireAdoptions(): List<String> {
        val liste = ArrayList<String>()
        readableDatabase.use { db ->
            db.rawQuery("SELECT animal FROM adoption", null).use { c ->
                while (c.moveToNext()) liste.add(c.getString(0))
            }
        }
        return liste
    }
}
