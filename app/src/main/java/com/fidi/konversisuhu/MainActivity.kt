package com.fidi.konversisuhu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ambil semua view
        val editTextInput = findViewById<EditText>(R.id.editTextNumberInputTemperatur)
        val textViewResult = findViewById<TextView>(R.id.textViewResult)

        val btnCtoF = findViewById<Button>(R.id.buttonCelcius2Fahrenheit)
        val btnFtoC = findViewById<Button>(R.id.buttonFahrenheit2Celcius)
        val btnCtoR = findViewById<Button>(R.id.buttonCelcius2Reamur)
        val btnRtoC = findViewById<Button>(R.id.buttonReamur2Celcius)
        val btnRtoF = findViewById<Button>(R.id.buttonReamur2Fahrenheit)
        val btnFtoR = findViewById<Button>(R.id.buttonFahrenheit2Reamur)

        // Fungsi untuk ambil input suhu
        fun getInputValue(): Double? {
            val input = editTextInput.text.toString()
            return if (input.isNotEmpty()) {
                input.toDouble()
            } else {
                Toast.makeText(this, "Masukkan suhu dulu!", Toast.LENGTH_SHORT).show()
                null
            }
        }

        // Celcius → Fahrenheit
        btnCtoF.setOnClickListener {
            getInputValue()?.let {
                val result = (it * 9/5) + 32
                textViewResult.text = "%.2f °F".format(result)
            }
        }

        // Fahrenheit → Celcius
        btnFtoC.setOnClickListener {
            getInputValue()?.let {
                val result = (it - 32) * 5/9
                textViewResult.text = "%.2f °C".format(result)
            }
        }

        // Celcius → Reamur
        btnCtoR.setOnClickListener {
            getInputValue()?.let {
                val result = it * 4/5
                textViewResult.text = "%.2f °R".format(result)
            }
        }

        // Reamur → Celcius
        btnRtoC.setOnClickListener {
            getInputValue()?.let {
                val result = it * 5/4
                textViewResult.text = "%.2f °C".format(result)
            }
        }

        // Reamur → Fahrenheit
        btnRtoF.setOnClickListener {
            getInputValue()?.let {
                val result = (it * 9/4) + 32
                textViewResult.text = "%.2f °F".format(result)
            }
        }

        // Fahrenheit → Reamur
        btnFtoR.setOnClickListener {
            getInputValue()?.let {
                val result = (it - 32) * 4/9
                textViewResult.text = "%.2f °R".format(result)
            }
        }

        // Inset handling (biar UI nggak ketabrak status bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
