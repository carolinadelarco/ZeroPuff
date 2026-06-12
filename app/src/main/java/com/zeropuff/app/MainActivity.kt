package com.zeropuff.app

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import android.widget.Toast
import android.content.ContentValues
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.zeropuff.app.database.DBHelper
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val dbHelper = DBHelper(this)
        val db = dbHelper.writableDatabase

        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val spinnerTipo = findViewById<AutoCompleteTextView>(R.id.spTipoVapeo)
        val etFechaInicio = findViewById<TextInputEditText>(R.id.etFechaInicio)
        val btnRegistro = findViewById<MaterialButton>(R.id.btnRegistro)
        val tvIrALogin = findViewById<TextView>(R.id.tvIrALogin)

        val opciones = arrayOf("Recargable", "Desechable")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, opciones)
        spinnerTipo.setAdapter(adapter)
        spinnerTipo.setText(opciones[0], false)

        etFechaInicio.setOnClickListener {
            val calendario = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    etFechaInicio.setText("$day/${month + 1}/$year")
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        btnRegistro.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val tipo = spinnerTipo.text.toString()
            val fecha = etFechaInicio.text.toString()

            if (email.isEmpty() || password.isEmpty() || tipo.isEmpty() || fecha.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val values = ContentValues().apply {
                put("email", email)
                put("password", password)
                put("tipo_vapeo", tipo)
                put("fecha_inicio", fecha)
            }

            val resultado = db.insert("Usuario", null, values)

            if (resultado != -1L) {
                Toast.makeText(this, "Usuario registrado", Toast.LENGTH_SHORT).show()
                db.execSQL(
                    "INSERT INTO Intento (fecha_inicio, activo, usuario_id) VALUES (?, ?, ?)",
                    arrayOf(fecha, 1, resultado)
                )
            } else {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show()
            }
        }

        tvIrALogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}