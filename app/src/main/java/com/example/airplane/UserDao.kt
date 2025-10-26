package com.example.airplane

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {

    @Insert
    fun insertUser(user: UserEntity)

    @Query("SELECT * FROM UserEntity WHERE username = :username AND password = :password LIMIT 1")
    fun login(username: String, password: String): UserEntity?

    @Query("SELECT * FROM UserEntity WHERE username = :username LIMIT 1")
    fun findByUsername(username: String): UserEntity?

    @Query("SELECT * FROM UserEntity WHERE id = :id LIMIT 1")
    fun findById(id: Long): UserEntity?

    @Delete
    fun deleteUser(user: UserEntity)

    @Update
    fun updateUser(user: UserEntity)
}