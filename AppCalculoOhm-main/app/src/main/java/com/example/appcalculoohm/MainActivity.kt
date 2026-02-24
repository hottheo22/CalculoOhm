package com.example.appcalculoohm

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        val resistencia = findViewById<EditText>(R.id.txt_resistencia)
        val corrente = findViewById<EditText>(R.id.txt_corrente)
        val resultado = findViewById<TextView>(R.id.view_resultado)
        val calcular = findViewById<Button>(R.id.btn_calcular)

        calcular.setOnClickListener {
            val resistenciaValue = resistencia.text.toString().toDoubleOrNull()
            val correnteValue = corrente.text.toString().toDoubleOrNull()
            if (resistenciaValue != null && correnteValue != null) {
                val resultadoValue = resistenciaValue * correnteValue
                resultado.text = resultadoValue.toString()
            } else {
                resultado.text = "Valores inválidos"
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}