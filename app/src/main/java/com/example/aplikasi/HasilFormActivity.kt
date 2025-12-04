package com.example.aplikasi

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HasilFormActivity : AppCompatActivity() {
    // UBAH NAMA VARIABEL SESUAI DENGAN ID DI XML
    private lateinit var tvHasilNama: TextView
    private lateinit var tvHasilAlamat: TextView
    private lateinit var tvHasilNoHP: TextView
    private lateinit var tvHasilAgama: TextView
    private lateinit var tvHasilJenisKelamin: TextView
    private lateinit var tvHasilHobi: TextView
    private lateinit var btnKembali: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hasil_form)

        init()
        getData()

        btnKembali.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun init() {
        // SESUAIKAN DENGAN ID DI XML
        tvHasilNama = findViewById(R.id.tvHasilNama)
        tvHasilAlamat = findViewById(R.id.tvHasilAlamat)
        tvHasilNoHP = findViewById(R.id.tvHasilNoHP)
        tvHasilAgama = findViewById(R.id.tvHasilAgama)
        tvHasilJenisKelamin = findViewById(R.id.tvHasilJenisKelamin)
        tvHasilHobi = findViewById(R.id.tvHasilHobi)
        btnKembali = findViewById(R.id.btnKembali)
    }

    private fun getData() {
        val nama = intent.getStringExtra("nama") ?: "-"
        val alamat = intent.getStringExtra("alamat") ?: "-"
        val nohp = intent.getStringExtra("nohp") ?: "-"
        val agama = intent.getStringExtra("agama") ?: "-"
        val jenisKelamin = intent.getStringExtra("jeniskelamin") ?: "-"
        val hobi = intent.getStringExtra("hobi") ?: "-"

        tvHasilNama.text = nama
        tvHasilAlamat.text = alamat
        tvHasilNoHP.text = nohp
        tvHasilAgama.text = agama
        tvHasilJenisKelamin.text = jenisKelamin
        tvHasilHobi.text = hobi
    }
}