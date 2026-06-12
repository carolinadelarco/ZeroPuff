package com.zeropuff.app.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "zeropuff.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        val createUsuario = """
            CREATE TABLE Usuario (
                id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                email TEXT,
                password TEXT,
                tipo_vapeo TEXT,
                fecha_inicio  TEXT
            )
        """.trimIndent()

        val createIntento = """
            CREATE TABLE Intento (
                id_intento INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha_inicio TEXT,
                fecha_fin TEXT,
                activo INTEGER,
                usuario_id INTEGER
            )
        """.trimIndent()

        val createConsumo = """
            CREATE TABLE RegistroConsumo (
                id_registro INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha TEXT,
                cantidad INTEGER,
                intento_id INTEGER
            )
        """.trimIndent()

        val createAntojo = """
            CREATE TABLE Antojo (
                id_antojo INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha TEXT,
                intensidad INTEGER,
                superado INTEGER,
                intento_id INTEGER
            )
        """.trimIndent()

        val createLogro = """
            CREATE TABLE Logro (
                id_logro INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                descripcion TEXT,
                desbloqueado INTEGER,
                intento_id INTEGER
            )
        """.trimIndent()

        db.execSQL(createUsuario)
        db.execSQL(createIntento)
        db.execSQL(createConsumo)
        db.execSQL(createAntojo)
        db.execSQL(createLogro)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS Usuario")
        db.execSQL("DROP TABLE IF EXISTS Intento")
        db.execSQL("DROP TABLE IF EXISTS RegistroConsumo")
        db.execSQL("DROP TABLE IF EXISTS Antojo")
        db.execSQL("DROP TABLE IF EXISTS Logro")
        onCreate(db)
    }
}