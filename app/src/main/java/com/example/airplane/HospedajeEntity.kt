package com.example.airplane

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "HospedajeEntity")
data class HospedajeEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,
    var nombre: String,
    var descripcion: String,
    var direccion: String,
    var precio: Double,
    var imagenUrl: String,
    val numeroContacto: String
)