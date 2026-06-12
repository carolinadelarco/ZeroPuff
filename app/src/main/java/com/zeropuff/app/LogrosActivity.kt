package com.zeropuff.app

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.zeropuff.app.database.DBHelper

class LogrosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logros)

        val progressLogro1 = findViewById<ProgressBar>(R.id.progressLogro1)
        val tvEstadoLogro1 = findViewById<TextView>(R.id.tvEstadoLogro1)
        val progressLogro2 = findViewById<ProgressBar>(R.id.progressLogro2)
        val tvEstadoLogro2 = findViewById<TextView>(R.id.tvEstadoLogro2)
        val progressLogro3 = findViewById<ProgressBar>(R.id.progressLogro3)
        val tvEstadoLogro3 = findViewById<TextView>(R.id.tvEstadoLogro3)

        val dbHelper = DBHelper(this)
        val db = dbHelper.readableDatabase

        // Días sin vapear
        val cursorUsuario = db.rawQuery(
            "SELECT fecha_inicio FROM Usuario ORDER BY id_usuario DESC LIMIT 1",
            null
        )

        var dias = 0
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
            dias = (diferencia / (1000 * 60 * 60 * 24)).toInt()
        }
        cursorUsuario.close()

        // Logro 1 - Primer día
        progressLogro1.progress = if (dias >= 1) 1 else 0
        tvEstadoLogro1.text = if (dias >= 1) "¡Desbloqueado!" else "Bloqueado"

        // Logro 2 - Semana
        progressLogro2.progress = minOf(dias, 7)
        tvEstadoLogro2.text = if (dias >= 7) "¡Desbloqueado!" else "$dias / 7 días"

        // Logro 3 - Antojos
        val cursorAntojos = db.rawQuery(
            "SELECT COUNT(*) FROM Antojo WHERE superado = 1",
            null
        )
        if (cursorAntojos.moveToFirst()) {
            val antojos = cursorAntojos.getInt(0)
            progressLogro3.progress = minOf(antojos, 5)
            tvEstadoLogro3.text = if (antojos >= 5) "¡Desbloqueado!" else "$antojos / 5 antojos"
        }
        cursorAntojos.close()
    }
}