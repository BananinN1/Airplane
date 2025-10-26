package com.example.airplane

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface HospedajeDao {

    @Insert
    fun insertHospedaje(hospedaje: HospedajeEntity)

    @Query("SELECT * FROM HospedajeEntity")
    fun getAllHospedajes(): List<HospedajeEntity>

    @Query("SELECT * FROM HospedajeEntity WHERE id = :id LIMIT 1")
    fun findById(id: Long): HospedajeEntity?

    @Update
    fun updateHospedaje(hospedaje: HospedajeEntity)

    @Delete
    fun deleteHospedaje(hospedaje: HospedajeEntity)
}