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

class RegistrarConsumoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_consumo)

        val etFecha = findViewById<TextInputEditText>(R.id.etFechaConsumo)
        val etCantidad = findViewById<TextInputEditText>(R.id.etCantidadPuffs)
        val slider = findViewById<SeekBar>(R.id.sliderPuffs)
        val etGasto = findViewById<TextInputEditText>(R.id.etGasto)
        val btnGuardar = findViewById<MaterialButton>(R.id.btnGuardarConsumo)

        // Fecha
        etFecha.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                etFecha.setText("$day/${month + 1}/$year")
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }

        // Slider sincronizado con el campo de texto
        slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) etCantidad.setText(progress.toString())
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Guardar
        btnGuardar.setOnClickListener {
            val fecha = etFecha.text.toString()
            val cantidad = etCantidad.text.toString()

            if (fecha.isEmpty() || cantidad.isEmpty()) {
                Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show()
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
                    "INSERT INTO RegistroConsumo (fecha, cantidad, intento_id) VALUES (?, ?, ?)",
                    arrayOf(fecha, cantidad.toInt(), intentoId)
                )
                Toast.makeText(this, "Consumo guardado", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "No tienes un intento activo", Toast.LENGTH_SHORT).show()
            }

            cursor.close()
        }
    }
}