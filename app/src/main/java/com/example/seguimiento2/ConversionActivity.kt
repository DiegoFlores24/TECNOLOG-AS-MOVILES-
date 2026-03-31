package com.example.seguimiento2

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConversionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_conversion)
        val etMonto = findViewById<EditText>(R.id.etMonto)
        val btnConvertir = findViewById<Button>(R.id.btnConvertir)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnConvertir.setOnClickListener {
            val monto = etMonto.text.toString().toDoubleOrNull()

            if (monto != null) {
                val resultado = monto * 0.27
                tvResultado.text = "USD: $resultado"
            } else {
                tvResultado.text = "Ingrese un valor válido"
            }
        }
    }
}