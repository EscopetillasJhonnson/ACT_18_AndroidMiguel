package com.example.act18_miguelcervera

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SummaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        val btnSalir = findViewById<Button>(R.id.btnback)
        btnSalir.setOnClickListener {
            finish()
        }

        val names = intent.getStringArrayListExtra("names") ?: arrayListOf()
        val quantities = intent.getIntArrayExtra("quantities") ?: intArrayOf()

        // Mostrar todos los productos
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerSummary)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = SummaryAdapterSimple(names, quantities.toList())

        val btnConfirm = findViewById<Button>(R.id.btnConfirm)
        btnConfirm.setOnClickListener {
            val builder = StringBuilder()
            for (i in names.indices) {
                if (quantities[i] > 0) {
                    builder.append("${quantities[i]} de ${names[i]}\n")
                }
            }
            if (builder.isNotEmpty()) {
                Toast.makeText(this, "Compras:\n$builder", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "No hay productos seleccionados", Toast.LENGTH_SHORT).show()
            }
        }
    }
}