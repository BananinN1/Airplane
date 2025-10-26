package com.example.airplane

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.airplane.databinding.ActivityHospedajeListBinding

class HospedajeListActivity : AppCompatActivity(), HospedajeAdapter.OnHospedajeClickListener {

    private lateinit var binding: ActivityHospedajeListBinding
    private lateinit var adapter: HospedajeAdapter
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHospedajeListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        setupRecyclerView()
        loadHospedajes()

        // para regresar a main activity ( osea home )
        setSupportActionBar(binding.toolbarHospedaje)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarHospedaje.setNavigationOnClickListener {
            finish()
        }

        // Configurar FAB para volver a MainActivity
        binding.fabVolverInicio.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Evita que se acumulen varias instancias de MainActivity
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {
        adapter = HospedajeAdapter(mutableListOf(), this)
        binding.recyclerViewHospedajes.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewHospedajes.adapter = adapter
    }

    private fun loadHospedajes() {
        Thread {
            val hospedajes = db.hospedajeDao().getAllHospedajes()
            runOnUiThread {
                adapter.updateList(hospedajes)
            }
        }.start()
    }

    override fun onHospedajeClick(hospedaje: HospedajeEntity) {
        val intent = Intent(this, HospedajeDetailActivity::class.java)
        intent.putExtra("HOSPEDAJE_ID", hospedaje.id)
        startActivity(intent)
    }

}