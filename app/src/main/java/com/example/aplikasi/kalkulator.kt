package com.example.aplikasi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class kalkulator : AppCompatActivity() {

    private lateinit var etHasil: EditText
    private lateinit var etView: TextView
    private lateinit var btnHapus: Button
    private lateinit var btnC: Button
    private lateinit var btnPersen: Button
    private lateinit var btnBagi: Button
    private lateinit var btnKali: Button
    private lateinit var btn7: Button
    private lateinit var btn8: Button
    private lateinit var btn9: Button
    private lateinit var btnKurang: Button
    private lateinit var btn4: Button
    private lateinit var btn5: Button
    private lateinit var btn6: Button
    private lateinit var btnTambah: Button
    private lateinit var btn1: Button
    private lateinit var btn2: Button
    private lateinit var btn3: Button
    private lateinit var btnSamaDgn: Button
    private lateinit var btn00: Button
    private lateinit var btn0: Button
    private lateinit var btnTitik: Button

    private var currentNumber = ""
    private var operation = ""
    private var firstNumber = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_kalkulator)

        // Inisialisasi views
        initViews()

        // Setup number buttons
        setupNumberButtons()

        // Setup operation buttons
        setupOperationButtons()

        // Setup special buttons
        setupSpecialButtons()
    }

    private fun initViews() {
        etHasil = findViewById(R.id.etHasil)
        etView = findViewById(R.id.etView)

        btn0 = findViewById(R.id.btn0)
        btn1 = findViewById(R.id.btn1)
        btn2 = findViewById(R.id.btn2)
        btn3 = findViewById(R.id.btn3)
        btn4 = findViewById(R.id.btn4)
        btn5 = findViewById(R.id.btn5)
        btn6 = findViewById(R.id.btn6)
        btn7 = findViewById(R.id.btn7)
        btn8 = findViewById(R.id.btn8)
        btn9 = findViewById(R.id.btn9)
        btn00 = findViewById(R.id.btn00)
        btnTitik = findViewById(R.id.btnTitik)

        btnTambah = findViewById(R.id.btnTambah)
        btnKurang = findViewById(R.id.btnKurang)
        btnKali = findViewById(R.id.btnKali)
        btnBagi = findViewById(R.id.btnBagi)
        btnPersen = findViewById(R.id.btnPersen)
        btnSamaDgn = findViewById(R.id.buttonSamaDgn)
        btnC = findViewById(R.id.btnC)
    }

    private fun setupNumberButtons() {
        val numberClickListener = { number: String ->
            if (isNewOperation) {
                currentNumber = ""
                isNewOperation = false
            }
            currentNumber += number
            etHasil.setText(currentNumber)
        }

        btn0.setOnClickListener { numberClickListener("0") }
        btn1.setOnClickListener { numberClickListener("1") }
        btn2.setOnClickListener { numberClickListener("2") }
        btn3.setOnClickListener { numberClickListener("3") }
        btn4.setOnClickListener { numberClickListener("4") }
        btn5.setOnClickListener { numberClickListener("5") }
        btn6.setOnClickListener { numberClickListener("6") }
        btn7.setOnClickListener { numberClickListener("7") }
        btn8.setOnClickListener { numberClickListener("8") }
        btn9.setOnClickListener { numberClickListener("9") }
        btn00.setOnClickListener { numberClickListener("00") }

        btnTitik.setOnClickListener {
            if (isNewOperation) {
                currentNumber = "0"
                isNewOperation = false
            }
            if (!currentNumber.contains(".")) {
                currentNumber += "."
                etHasil.setText(currentNumber)
            }
        }
    }

    private fun setupOperationButtons() {
        val operationClickListener = { op: String ->
            if (currentNumber.isNotEmpty()) {
                if (operation.isNotEmpty() && !isNewOperation) {
                    calculateResult()
                }
                firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
                operation = op
                etView.text = "${formatNumber(firstNumber)} $operation"
                isNewOperation = true
            }
        }

        btnTambah.setOnClickListener { operationClickListener("+") }
        btnKurang.setOnClickListener { operationClickListener("-") }
        btnKali.setOnClickListener { operationClickListener("×") }
        btnBagi.setOnClickListener { operationClickListener("÷") }

        btnSamaDgn.setOnClickListener {
            calculateResult()
        }
    }

    private fun setupSpecialButtons() {
        btnPersen.setOnClickListener {
            if (currentNumber.isNotEmpty()) {
                val value = currentNumber.toDoubleOrNull() ?: 0.0
                val result = value / 100
                currentNumber = result.toString()
                etHasil.setText(formatNumber(result))
                isNewOperation = true
            }
        }

        btnC.setOnClickListener {
            currentNumber = ""
            operation = ""
            firstNumber = 0.0
            isNewOperation = true
            etHasil.setText("0")
            etView.text = ""
        }
    }

    private fun calculateResult() {
        if (operation.isNotEmpty() && currentNumber.isNotEmpty()) {
            val secondNumber = currentNumber.toDoubleOrNull() ?: 0.0
            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "×" -> firstNumber * secondNumber
                "÷" -> {
                    if (secondNumber != 0.0) {
                        firstNumber / secondNumber
                    } else {
                        etView.text = "Error: Tidak bisa dibagi 0"
                        return
                    }
                }
                else -> secondNumber
            }

            etView.text = "${formatNumber(firstNumber)} $operation ${formatNumber(secondNumber)} ="
            etHasil.setText(formatNumber(result))
            currentNumber = result.toString()
            operation = ""
            isNewOperation = true
        }
    }

    private fun formatNumber(number: Double): String {
        return if (number % 1.0 == 0.0) {
            number.toInt().toString()
        } else {
            number.toString()
        }
    }
}