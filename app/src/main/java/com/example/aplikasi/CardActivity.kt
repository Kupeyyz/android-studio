package com.example.aplikasi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CardActivity : AppCompatActivity() {

    // Variabel untuk setiap CardView
    lateinit var ProfileCard: CardView
    lateinit var KalkulatorCard: CardView
    lateinit var KonversiCard: CardView
    lateinit var FormCard: CardView
    lateinit var FoodCard: CardView
    lateinit var exitCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_card)

        // Inisialisasi view
        init()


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

    // dialog konfirmasi keluar
    private fun showExitDialog() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Keluar")
            .setMessage("Apakah Anda yakin ingin keluar dari aplikasi?")
            .setPositiveButton("Ya") { dialog, _ ->
                // Tutup aplikasi
                finishAffinity() // Menutup semua activity
                // atau gunakan finish() jika hanya ingin menutup activity ini
            }
            .setNegativeButton("Tidak") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false) // Tidak bisa ditutup dengan tap di luar dialog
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
