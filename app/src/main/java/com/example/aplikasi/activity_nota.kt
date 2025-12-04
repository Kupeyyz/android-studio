package com.example.aplikasi

import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class activity_nota : AppCompatActivity() {

    private lateinit var tvNamaPelanggan: TextView
    private lateinit var tvTanggal: TextView
    private lateinit var tvTotalBayar: TextView
    private lateinit var layoutDetailPesanan: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nota)

        // Inisialisasi view
        tvNamaPelanggan = findViewById(R.id.tvNamaPelanggan)
        tvTanggal = findViewById(R.id.tvTanggal)
        tvTotalBayar = findViewById(R.id.tvTotalBayar)
        layoutDetailPesanan = findViewById(R.id.layoutDetailPesanan)

        // Ambil data dari intent
        val namaPelanggan = intent.getStringExtra("NAMA_PELANGGAN") ?: "-"
        val totalBayar = intent.getIntExtra("TOTAL_BAYAR", 0)
        val detailPesanan = intent.getSerializableExtra("DETAIL_PESANAN") as? ArrayList<HashMap<String, Any>>

        // Set data
        tvNamaPelanggan.text = namaPelanggan

        // Format tanggal
        val sdf = SimpleDateFormat("dd MMMM yyyy, HH:mm", Locale("id", "ID"))
        tvTanggal.text = sdf.format(Date())

        // Format rupiah
        val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        tvTotalBayar.text = formatRupiah.format(totalBayar)

        // Tampilkan detail pesanan
        detailPesanan?.forEach { item ->
            val namaMenu = item["nama"] as String
            val jumlah = item["jumlah"] as Int
            val harga = item["harga"] as Int
            val subtotal = item["subtotal"] as Int

            addDetailPesanan(namaMenu, jumlah, harga, subtotal)
        }
    }

    private fun addDetailPesanan(namaMenu: String, jumlah: Int, harga: Int, subtotal: Int) {
        val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

        // Container untuk satu item
        val itemLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, 24)
            }
        }

        // Nama menu
        val tvNamaMenu = TextView(this).apply {
            text = namaMenu
            textSize = 16f
            setTypeface(null, Typeface.BOLD)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, 8)
            }
        }

        // Layout untuk jumlah dan harga
        val detailLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val tvJumlahHarga = TextView(this).apply {
            text = "$jumlah x ${formatRupiah.format(harga)}"
            textSize = 14f
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            )
        }

        val tvSubtotal = TextView(this).apply {
            text = formatRupiah.format(subtotal)
            textSize = 14f
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.END
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        detailLayout.addView(tvJumlahHarga)
        detailLayout.addView(tvSubtotal)

        itemLayout.addView(tvNamaMenu)
        itemLayout.addView(detailLayout)

        layoutDetailPesanan.addView(itemLayout)
    }
}