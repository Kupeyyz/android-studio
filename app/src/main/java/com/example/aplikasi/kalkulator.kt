package com.example.aplikasi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.util.*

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

    private var expression = ""
    private var currentNumber = ""
    private var isNewCalculation = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_kalkulator)

        initViews()
        setupNumberButtons()
        setupOperationButtons()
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
        btnHapus = findViewById(R.id.btnHapus)
    }

    private fun setupNumberButtons() {
        val numberClickListener = { number: String ->
            if (isNewCalculation) {
                expression = ""
                currentNumber = ""
                isNewCalculation = false
            }

            currentNumber += number
            updateDisplay()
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
            if (isNewCalculation) {
                expression = ""
                currentNumber = "0"
                isNewCalculation = false
            }

            if (currentNumber.isEmpty()) {
                currentNumber = "0"
            }

            if (!currentNumber.contains(".")) {
                currentNumber += "."
                updateDisplay()
            }
        }
    }

    private fun setupOperationButtons() {
        val operationClickListener = { op: String ->
            if (currentNumber.isNotEmpty()) {
                expression += currentNumber
                currentNumber = ""
            }

            if (expression.isNotEmpty()) {
                // Ganti operator terakhir jika user menekan operator berturut-turut
                if (expression.last() in listOf('+', '-', '×', '÷')) {
                    expression = expression.dropLast(1)
                }
                expression += op
                updateDisplay()
            }

            isNewCalculation = false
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
                updateDisplay()
            }
        }

        btnC.setOnClickListener {
            expression = ""
            currentNumber = ""
            isNewCalculation = false
            etHasil.setText("0")
            etView.text = ""
        }

        btnHapus.setOnClickListener {
            if (isNewCalculation) {
                expression = ""
                currentNumber = ""
                isNewCalculation = false
            }

            if (currentNumber.isNotEmpty()) {
                // Hapus karakter terakhir dari currentNumber
                currentNumber = currentNumber.dropLast(1)
            } else if (expression.isNotEmpty()) {
                // Hapus karakter terakhir dari expression
                expression = expression.dropLast(1)
            }

            updateDisplay()

            // Jika semuanya kosong, tampilkan 0
            if (expression.isEmpty() && currentNumber.isEmpty()) {
                etHasil.setText("0")
            }
        }
    }

    private fun updateDisplay() {
        val displayText = expression + currentNumber
        etHasil.setText(displayText.ifEmpty { "0" })
    }

    private fun calculateResult() {
        try {
            if (currentNumber.isNotEmpty()) {
                expression += currentNumber
            }

            if (expression.isEmpty()) return

            // Evaluasi ekspresi matematika
            val result = evaluateExpression(expression)

            etView.text = "$expression ="
            etHasil.setText(formatNumber(result))

            // Set untuk kalkulasi berikutnya
            expression = result.toString()
            currentNumber = ""
            isNewCalculation = true

        } catch (e: Exception) {
            etView.text = "Error"
            etHasil.setText("0")
            expression = ""
            currentNumber = ""
        }
    }

    private fun evaluateExpression(expr: String): Double {
        // Konversi simbol ke operator standar
        var expression = expr.replace("×", "*").replace("÷", "/")

        // Stack untuk angka dan operator
        val numbers = Stack<Double>()
        val operators = Stack<Char>()

        var i = 0
        while (i < expression.length) {
            val char = expression[i]

            when {
                char.isDigit() || char == '.' -> {
                    var num = ""
                    while (i < expression.length && (expression[i].isDigit() || expression[i] == '.')) {
                        num += expression[i]
                        i++
                    }
                    numbers.push(num.toDouble())
                    i--
                }
                char in listOf('+', '-', '*', '/') -> {
                    while (operators.isNotEmpty() && hasPrecedence(char, operators.peek())) {
                        numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()))
                    }
                    operators.push(char)
                }
            }
            i++
        }

        while (operators.isNotEmpty()) {
            numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()))
        }

        return numbers.pop()
    }

    private fun hasPrecedence(op1: Char, op2: Char): Boolean {
        if (op2 == '(' || op2 == ')') return false
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) return false
        return true
    }

    private fun applyOperation(operator: Char, b: Double, a: Double): Double {
        return when (operator) {
            '+' -> a + b
            '-' -> a - b
            '*' -> a * b
            '/' -> {
                if (b == 0.0) throw ArithmeticException("Tidak bisa dibagi 0")
                a / b
            }
            else -> 0.0
        }
    }

    private fun formatNumber(number: Double): String {
        return if (number % 1.0 == 0.0) {
            number.toInt().toString()
        } else {
            String.format("%.8f", number).trimEnd('0').trimEnd('.')
        }
    }
}