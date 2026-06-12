package com.zeropuff.app

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.zeropuff.app.database.DBHelper
import java.util.Calendar

class RegistrarAntojoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_antojo)

        val etFecha = findViewById<TextInputEditText>(R.id.etFechaAntojo)
        val slider = findViewById<SeekBar>(R.id.sliderIntensidad)
        val etGestion = findViewById<TextInputEditText>(R.id.etGestion)
        val btnGuardar = findViewById<MaterialButton>(R.id.btnGuardarAntojo)

        etFecha.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                etFecha.setText("$day/${month + 1}/$year")
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnGuardar.setOnClickListener {
            val fecha = etFecha.text.toString()
            val intensidad = slider.progress

            if (fecha.isEmpty()) {
                Toast.makeText(this, "Selecciona una fecha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dbHelper = DBHelper(this)
            val db = dbHelper.writableDatabase

            val cursor = db.rawQuery(
                "SELECT id_intento FROM Intento WHERE activo = 1 ORDER BY id_intento DESC LIMIT 1",
                null
            )

            if (cursor.moveToFirst()) {
                val intentoId = cursor.getInt(0)
                db.execSQL(
                    "INSERT INTO Antojo (fecha, intensidad, superado, intento_id) VALUES (?, ?, ?, ?)",
                    arrayOf(fecha, intensidad, 1, intentoId)
                )
                Toast.makeText(this, "Antojo registrado", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "No tienes un intento activo", Toast.LENGTH_SHORT).show()
            }

            cursor.close()
        }
    }
}