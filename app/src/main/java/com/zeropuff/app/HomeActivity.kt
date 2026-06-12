package com.zeropuff.app

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.zeropuff.app.database.DBHelper

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvDias = findViewById<TextView>(R.id.tvDiasSinVapear)
        val tvPuffs = findViewById<TextView>(R.id.tvPuffsEvitados)
        val tvDinero = findViewById<TextView>(R.id.tvDineroAhorrado)
        val tvSalud = findViewById<TextView>(R.id.tvMejoraSalud)
        val btnConsumo = findViewById<MaterialButton>(R.id.btnRegistrarConsumo)

        val dbHelper = DBHelper(this)
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT fecha_inicio FROM Usuario ORDER BY id_usuario DESC LIMIT 1",
            null
        )

        if (cursor.moveToFirst()) {
            val fechaStr = cursor.getString(0)
            val partes = fechaStr.split("/")
            val dia = partes[0].toInt()
            val mes = partes[1].toInt() - 1
            val anio = partes[2].toInt()

            val fechaInicio = java.util.Calendar.getInstance()
            fechaInicio.set(anio, mes, dia)

            val hoy = java.util.Calendar.getInstance()
            val diferencia = hoy.timeInMillis - fechaInicio.timeInMillis
            val dias = (diferencia / (1000 * 60 * 60 * 24)).toInt()

            tvDias.text = "Día $dias sin vapear"
            tvPuffs.text = "${dias * 150}"
            tvDinero.text = "${dias * 5}€"
            tvSalud.text = "+${dias * 2}h"
        }

        cursor.close()

        btnConsumo.setOnClickListener {
            val intent = Intent(this, RegistrarConsumoActivity::class.java)
            startActivity(intent)
        }

        val btnRegistrarAntojo = findViewById<MaterialButton>(R.id.btnRegistrarAntojo)
        btnRegistrarAntojo.setOnClickListener {
            val intent = Intent(this, RegistrarAntojoActivity::class.java)
            startActivity(intent)
        }

        val btnVerEstadisticas = findViewById<MaterialButton>(R.id.btnVerEstadisticas)
        btnVerEstadisticas.setOnClickListener {
            val intent = Intent(this, EstadisticasActivity::class.java)
            startActivity(intent)
        }

        val btnVerLogros = findViewById<MaterialButton>(R.id.btnVerLogros)
        btnVerLogros.setOnClickListener {
            val intent = Intent(this, LogrosActivity::class.java)
            startActivity(intent)
        }

    }
}