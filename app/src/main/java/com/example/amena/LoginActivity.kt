package com.example.amena

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class LoginActivity : AppCompatActivity() {

    companion object {
        const val PREFS = "AmenaPrefs"
        const val KEY_USER = "USER"
        const val KEY_REMEMBER = "REMEMBER"
        const val EXTRA_USER = "EXTRA_USER"
    }

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUserName = findViewById<EditText>(R.id.etUserName)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE)

        // Charger les préférences sauvegardées
        etUserName.setText(prefs.getString(KEY_USER, ""))
        cbRemember.isChecked = prefs.getBoolean(KEY_REMEMBER, false)

        btnLogin.setOnClickListener {
            val nom = etUserName.text.toString().trim()

            // Validation des entrées
            if (nom.isEmpty()) {
                etUserName.error = getString(R.string.erreur_nom_vide)
                return@setOnClickListener
            }
            if (nom.length < 2) {
                etUserName.error = getString(R.string.erreur_nom_court)
                return@setOnClickListener
            }

            prefs.edit {
                if (cbRemember.isChecked) {
                    putString(KEY_USER, nom)
                    putBoolean(KEY_REMEMBER, true)
                } else {
                    clear()
                }
            }

            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(EXTRA_USER, nom)
            startActivity(intent)
            finish()
        }
    }
}
