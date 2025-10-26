package com.example.airplane

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.airplane.databinding.ActivityHospedajeDetailBinding

class HospedajeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHospedajeDetailBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHospedajeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        val btnVolver = findViewById<Button>(R.id.btnVolver)
        btnVolver.setOnClickListener {
            finish() // Cierra esta actividad y regresa a la anterior (MainActivity)
        }

        // Obtener ID enviado desde la lista
        val hospedajeId = intent.getLongExtra("HOSPEDAJE_ID", -1L)
        if (hospedajeId == -1L) {
            Toast.makeText(this, "Error: no se recibió el ID del hospedaje", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Consultar datos del hospedaje
        Thread {
            val hospedaje = db.hospedajeDao().findById(hospedajeId)
            runOnUiThread {
                if (hospedaje != null) {
                    // Cargar datos en la UI
                    binding.textNombre.text = hospedaje.nombre
                    binding.textDescripcion.text = hospedaje.descripcion
                    binding.textDireccion.text = hospedaje.direccion
                    binding.textPrecio.text = "S/. ${hospedaje.precio}"
                    binding.textNumero.text = "Contacto: ${hospedaje.numeroContacto}"

                    // Cargar imagen con Glide
                    Glide.with(this)
                        .load(hospedaje.imagenUrl)
                        .placeholder(R.drawable.ic_placeholder) // Imagen mientras carga
                        .error(R.drawable.ic_error) // Imagen si falla
                        .into(binding.imageHospedaje)
                } else {
                    Toast.makeText(this, "Hospedaje no encontrado", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }.start()
    }
}
