package com.example.aplikasi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class transaksi : AppCompatActivity() {

    private lateinit var etSoto: EditText
    private lateinit var etTimlo: EditText
    private lateinit var etAyam: EditText
    private lateinit var etIndomie: EditText
    private lateinit var etEsTeh: EditText
    private lateinit var etEsJeruk: EditText
    private lateinit var etNutrisari: EditText
    private lateinit var etKopi: EditText
    private lateinit var etNamaPelanggan: EditText
    private lateinit var btnHitung: Button

    // Harga menu
    private val HARGA_SOTO = 8000
    private val HARGA_TIMLO = 10000
    private val HARGA_AYAM = 12000
    private val HARGA_INDOMIE = 10000
    private val HARGA_ES_TEH = 3000
    private val HARGA_ES_JERUK = 4000
    private val HARGA_NUTRISARI = 3000
    private val HARGA_KOPI = 5000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaksi)

        // Inisialisasi view
        etSoto = findViewById(R.id.etSoto)
        etTimlo = findViewById(R.id.etTimlo)
        etAyam = findViewById(R.id.etAyam)
        etIndomie = findViewById(R.id.etIndomie)
        etEsTeh = findViewById(R.id.etEsTeh)
        etEsJeruk = findViewById(R.id.etEsJeruk)
        etNutrisari = findViewById(R.id.etNutrisari)
        etKopi = findViewById(R.id.etKopi)
        etNamaPelanggan = findViewById(R.id.etNamaPelanggan)
        btnHitung = findViewById(R.id.btnHitung)

        btnHitung.setOnClickListener {
            hitungTransaksi()
        }
    }

    private fun hitungTransaksi() {
        val namaPelanggan = etNamaPelanggan.text.toString().trim()

        if (namaPelanggan.isEmpty()) {
            Toast.makeText(this, "Nama pelanggan harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        // Ambil jumlah pesanan
        val jmlSoto = etSoto.text.toString().toIntOrNull() ?: 0
        val jmlTimlo = etTimlo.text.toString().toIntOrNull() ?: 0
        val jmlAyam = etAyam.text.toString().toIntOrNull() ?: 0
        val jmlIndomie = etIndomie.text.toString().toIntOrNull() ?: 0
        val jmlEsTeh = etEsTeh.text.toString().toIntOrNull() ?: 0
        val jmlEsJeruk = etEsJeruk.text.toString().toIntOrNull() ?: 0
        val jmlNutrisari = etNutrisari.text.toString().toIntOrNull() ?: 0
        val jmlKopi = etKopi.text.toString().toIntOrNull() ?: 0

        // Cek apakah ada pesanan
        val totalItem = jmlSoto + jmlTimlo + jmlAyam + jmlIndomie +
                jmlEsTeh + jmlEsJeruk + jmlNutrisari + jmlKopi

        if (totalItem == 0) {
            Toast.makeText(this, "Pilih minimal 1 menu!", Toast.LENGTH_SHORT).show()
            return
        }

        // Hitung total
        var totalBayar = 0
        val detailPesanan = ArrayList<HashMap<String, Any>>()

        if (jmlSoto > 0) {
            val subtotal = jmlSoto * HARGA_SOTO
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Soto",
                "jumlah" to jmlSoto,
                "harga" to HARGA_SOTO,
                "subtotal" to subtotal
            ))
        }

        if (jmlTimlo > 0) {
            val subtotal = jmlTimlo * HARGA_TIMLO
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Timlo",
                "jumlah" to jmlTimlo,
                "harga" to HARGA_TIMLO,
                "subtotal" to subtotal
            ))
        }

        if (jmlAyam > 0) {
            val subtotal = jmlAyam * HARGA_AYAM
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Nasi Ayam",
                "jumlah" to jmlAyam,
                "harga" to HARGA_AYAM,
                "subtotal" to subtotal
            ))
        }

        if (jmlIndomie > 0) {
            val subtotal = jmlIndomie * HARGA_INDOMIE
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Indomie",
                "jumlah" to jmlIndomie,
                "harga" to HARGA_INDOMIE,
                "subtotal" to subtotal
            ))
        }

        if (jmlEsTeh > 0) {
            val subtotal = jmlEsTeh * HARGA_ES_TEH
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Es Teh",
                "jumlah" to jmlEsTeh,
                "harga" to HARGA_ES_TEH,
                "subtotal" to subtotal
            ))
        }

        if (jmlEsJeruk > 0) {
            val subtotal = jmlEsJeruk * HARGA_ES_JERUK
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Es Jeruk",
                "jumlah" to jmlEsJeruk,
                "harga" to HARGA_ES_JERUK,
                "subtotal" to subtotal
            ))
        }

        if (jmlNutrisari > 0) {
            val subtotal = jmlNutrisari * HARGA_NUTRISARI
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Nutrisari",
                "jumlah" to jmlNutrisari,
                "harga" to HARGA_NUTRISARI,
                "subtotal" to subtotal
            ))
        }

        if (jmlKopi > 0) {
            val subtotal = jmlKopi * HARGA_KOPI
            totalBayar += subtotal
            detailPesanan.add(hashMapOf(
                "nama" to "Kopi",
                "jumlah" to jmlKopi,
                "harga" to HARGA_KOPI,
                "subtotal" to subtotal
            ))
        }

        // Pindah ke NotaActivity
        val intent = Intent(this, activity_nota::class.java)
        intent.putExtra("NAMA_PELANGGAN", namaPelanggan)
        intent.putExtra("TOTAL_BAYAR", totalBayar)
        intent.putExtra("DETAIL_PESANAN", detailPesanan)
        startActivity(intent)
    }
}