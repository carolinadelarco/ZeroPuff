package com.zeropuff.app

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.zeropuff.app.database.DBHelper

class EstadisticasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_estadisticas)

        val tvDias = findViewById<TextView>(R.id.tvDiasSinVapearEst)
        val tvConsumos = findViewById<TextView>(R.id.tvTotalConsumos)
        val tvAntojos = findViewById<TextView>(R.id.tvTotalAntojos)
        val progressPuffs = findViewById<ProgressBar>(R.id.progressPuffs)
        val tvProgressPuffs = findViewById<TextView>(R.id.tvProgressPuffs)
        val progressAntojos = findViewById<ProgressBar>(R.id.progressAntojos)
        val tvProgressAntojos = findViewById<TextView>(R.id.tvProgressAntojos)

        val dbHelper = DBHelper(this)
        val db = dbHelper.readableDatabase

        // Días sin vapear
        val cursorUsuario = db.rawQuery(
            "SELECT fecha_inicio FROM Usuario ORDER BY id_usuario DESC LIMIT 1",
            null
        )

        if (cursorUsuario.moveToFirst()) {
            val fechaStr = cursorUsuario.getString(0)
            val partes = fechaStr.split("/")
            val dia = partes[0].toInt()
            val mes = partes[1].toInt() - 1
            val anio = partes[2].toInt()

            val fechaInicio = java.util.Calendar.getInstance()
            fechaInicio.set(anio, mes, dia)

            val hoy = java.util.Calendar.getInstance()
            val diferencia = hoy.timeInMillis - fechaInicio.timeInMillis
            val dias = (diferencia / (1000 * 60 * 60 * 24)).toInt()

            tvDias.text = "Días sin vapear: $dias"
        }
        cursorUsuario.close()

        // Total consumos
        val cursorConsumos = db.rawQuery(
            "SELECT COUNT(*) FROM RegistroConsumo",
            null
        )
        if (cursorConsumos.moveToFirst()) {
            val total = cursorConsumos.getInt(0)
            tvConsumos.text = "$total"
            progressPuffs.progress = total
            tvProgressPuffs.text = "$total / 3000 puffs"
        }
        cursorConsumos.close()

        // Total antojos
        val cursorAntojos = db.rawQuery(
            "SELECT COUNT(*) FROM Antojo WHERE superado = 1",
            null
        )
        if (cursorAntojos.moveToFirst()) {
            val total = cursorAntojos.getInt(0)
            tvAntojos.text = "$total"
            progressAntojos.progress = total
            tvProgressAntojos.text = "$total / 50 antojos"
        }
        cursorAntojos.close()
    }
}