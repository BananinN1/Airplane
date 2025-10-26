package com.example.airplane

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import java.util.concurrent.Executors

@Database(entities = [UserEntity::class, HospedajeEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun hospedajeDao(): HospedajeDao

    companion object {
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            if (instance == null) {
                synchronized(this) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "AppDatabase"
                    )
                        .fallbackToDestructiveMigration()
                        .addCallback(object : RoomDatabase.Callback() {
                            override fun onCreate(db: SupportSQLiteDatabase) {
                                super.onCreate(db)

                                Executors.newSingleThreadExecutor().execute {
                                    val database = getInstance(context)

                                    // ✅ Insertar usuario de prueba
                                    val userDao = database.userDao()
                                    userDao.insertUser(
                                        UserEntity(
                                            username = "PabloBarazorda",
                                            password = "Cibertec123"
                                        )
                                    )

                                    // ✅ Insertar hospedajes iniciales
                                    val hospedajeDao = database.hospedajeDao()

                                    val hospedajesIniciales = listOf(
                                        HospedajeEntity(
                                            nombre = "Hotel Indigo Lima Miraflores by IHG",
                                            descripcion = "Excelente la atención de Eliodoro, buena vibra en todos los ambientes. Los platos son tratados con mucho detalle, un placer inmenso.",
                                            direccion = "Calle Alcanfores 1332, Lima 15074 Perú",
                                            precio = 487.0,
                                            numeroContacto = "(0800)74888",
                                            imagenUrl = "https://media-cdn.tripadvisor.com/media/photo-s/11/f1/66/61/entrada-del-hotel.jpg"
                                        ),
                                        HospedajeEntity(
                                            nombre = "Costa Del Sol Wyndham Lima Airport",
                                            descripcion = "El hotel Costa del Sol Wyndham Lima Airport se encuentra estratégicamente ubicado dentro del Aeropuerto Internacional Jorge Chávez en Callao, Perú. Premio a Mejor Hotel de Aeropuerto en Sudámerica, entregado por World Travel Awards en 2015, 2014, 2013 y 2010.",
                                            direccion = "Av. Elmer Faucett S/N Located in Jorge Chavez International Airport, Lima 07031 Perú",
                                            precio = 377.0,
                                            numeroContacto = "17112000",
                                            imagenUrl = "https://media.iceportal.com/66585/photos/60166004_M.jpg"
                                        ),
                                        HospedajeEntity(
                                            nombre = "Casa Andina Premium Miraflores",
                                            descripcion = "Con una ubicación estratégica en el corazón de Miraflores, Casa Andina Premium Miraflores ha sido diseñado con el fin de expresar el sabor local con todas las comodidades, facilidades y servicios de un hotel first class.",
                                            direccion = "Av. La Paz 463, Lima 15074 Perú",
                                            precio = 378.0,
                                            numeroContacto = "(01)2134300",
                                            imagenUrl = "https://res.cloudinary.com/lastminute/image/upload/w_340,h_260,c_lfill,q_auto,f_auto,g_auto/zikxc33khz1dmxe46all.jpg"
                                        )
                                    )

                                    hospedajesIniciales.forEach { hospedajeDao.insertHospedaje(it) }
                                }
                            }
                        })
                        .build()
                }
            }
            return instance!!
        }
    }
}