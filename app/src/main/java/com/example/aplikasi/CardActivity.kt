package com.example.aplikasi

import android.content.Context
import android.content.Intent
import android.widget.TextView
import android.content.SharedPreferences
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.SwitchCompat
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale
class CardActivity : AppCompatActivity() {

    // Variabel untuk setiap CardView
    lateinit var ProfileCard: CardView
    lateinit var KalkulatorCard: CardView
    lateinit var KonversiCard: CardView
    lateinit var FormCard: CardView
    lateinit var FoodCard: CardView
    lateinit var exitCard: CardView

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var languageSwitch: SwitchCompat
    private lateinit var tvLanguageCode: TextView
    private lateinit var tvLanguageCode2: TextView

    companion object {
        private const val PREFS_NAME = "LanguagePrefs"
        private const val KEY_LANGUAGE = "language"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedLanguage = sharedPreferences.getString(KEY_LANGUAGE, "id") ?: "id"
        setLocale(savedLanguage)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_card)

        // Inisialisasi view
        init()
        setupLanguageSwitch()

        // Event klik
        ProfileCard.setOnClickListener {
            val intent = Intent (this@CardActivity, activityprofil::class.java)
            startActivity(intent)
        }
        KalkulatorCard.setOnClickListener {
            val intent = Intent (this@CardActivity, kalkulator::class.java)
            startActivity(intent)
        }
        KonversiCard.setOnClickListener {
            val intent = Intent (this@CardActivity, konversi_suhu::class.java)
            startActivity(intent)
        }
        FormCard.setOnClickListener {
            val intent = Intent (this@CardActivity, FormActivity::class.java)
            startActivity(intent)
        }
        FoodCard.setOnClickListener {
            val intent = Intent (this@CardActivity, transaksi::class.java)
            startActivity(intent)
        }
        exitCard.setOnClickListener {
            showExitDialog()

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupLanguageSwitch() {
        languageSwitch = findViewById(R.id.languageSwitch)
        tvLanguageCode = findViewById(R.id.tvLanguageCode)
        tvLanguageCode2 = findViewById(R.id.tvLanguageCode2)

        // Set initial state berdasarkan bahasa yang tersimpan
        val currentLanguage = sharedPreferences.getString(KEY_LANGUAGE, "id") ?: "id"
        val isEnglish = currentLanguage == "en"
        languageSwitch.isChecked = isEnglish
        tvLanguageCode.text = if (isEnglish) "EN" else "ID"


        languageSwitch.setOnCheckedChangeListener { _, isChecked ->
            val newLanguage = if (isChecked) "en" else "id"
            tvLanguageCode.text = if (isChecked) "EN" else "ID"

            sharedPreferences.edit()
                .putString(KEY_LANGUAGE, newLanguage)
                .apply()

            setLocale(newLanguage)

            recreate()
        }
    }

    private fun setLocale(languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val resources = resources
        val config = Configuration(resources.configuration)
        config.setLocale(locale)

        resources.updateConfiguration(config, resources.displayMetrics)
    }

    // dialog konfirmasi keluar
// Di dalam class CardActivity : AppCompatActivity()

    private fun showExitDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.exit_title)) // Jangan tulis manual "Konfirmasi Keluar"
            .setMessage(getString(R.string.exit_message))
            .setPositiveButton(getString(R.string.yes)) { _, _ -> finishAffinity() }
            .setNegativeButton(getString(R.string.no)) { d, _ -> d.dismiss() }
            .show()
    }


    // Inisialisasi semua CardView dari layout
    private fun init() {
        ProfileCard = findViewById(R.id.ProfileCard)
        KalkulatorCard = findViewById(R.id.KalkulatorCard)
        KonversiCard = findViewById(R.id.KonversiCard)
        FormCard = findViewById(R.id.FormCard)
        FoodCard = findViewById(R.id.FoodCard)
        exitCard = findViewById(R.id.exitCard)
    }
}
