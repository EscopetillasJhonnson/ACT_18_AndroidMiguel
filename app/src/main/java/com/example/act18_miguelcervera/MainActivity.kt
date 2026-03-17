package com.example.act18_miguelcervera

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var txtTotal: TextView

    // Datos separados
    private val names = mutableListOf("Poma", "Pa", "Llet")
    private val prices = mutableListOf(1.5, 0.8, 1.2)

    // 🔹 Opción A: iconos por defecto de Android
    private val images = mutableListOf(
        android.R.drawable.ic_menu_gallery,
        android.R.drawable.ic_menu_gallery,
        android.R.drawable.ic_menu_gallery
    )

    private val quantities = MutableList(names.size) { 0 }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        txtTotal = findViewById(R.id.txtTotal)
        val btnSummary = findViewById<Button>(R.id.btnSummary)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = ProductAdapterSimple(
            names, prices, images, quantities
        ) {
            updateTotal()
        }

        recyclerView.adapter = adapter

        // ✅ Intent para abrir SummaryActivity con los datos
        btnSummary.setOnClickListener {
            val intent = Intent(this, SummaryActivity::class.java)
            intent.putStringArrayListExtra("names", ArrayList(names))
            intent.putExtra("prices", prices.toDoubleArray())
            intent.putExtra("quantities", quantities.toIntArray())
            startActivity(intent)
        }

        updateTotal()
    }

    private fun updateTotal() {
        var total = 0.0
        for (i in names.indices) {
            total += prices[i] * quantities[i]
        }
        txtTotal.text = "Total: €%.2f".format(total)
    }
}