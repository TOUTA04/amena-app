package com.example.amena

/** Un gardien lu dans assets/gardiens.json */
data class Gardien(
    val nom: String,
    val ville: String,
    val especes: String,
    val tarif: Int,
    val verifie: Boolean
)

/** Un animal à adopter lu dans assets/animaux.json */
data class Animal(
    val nom: String,
    val espece: String,
    val age: String,
    val association: String
)

/** Une ligne de la table SQLite "reservation" */
data class Reservation(
    val id: Long,
    val gardien: String,
    val tarif: Int,
    val jours: Int
) {
    val total: Int get() = tarif * jours
}
