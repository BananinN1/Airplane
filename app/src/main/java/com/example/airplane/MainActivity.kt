package com.example.airplane

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.airplane.databinding.ActivityMainBinding
import com.example.airplane.databinding.DialogAddFlightBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity(), OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var mAdapter: FlightTicketAdapter
    private lateinit var mLayoutManager: LinearLayoutManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadSampleFlights()

        binding.fab.setOnClickListener {
            showAddFlightDialog()
        }

        binding.fabUpdateUser.setOnClickListener {
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            val userId = prefs.getLong("logged_user_id", -1)

            if (userId != -1L) {
                val intent = Intent(this, UserUpdateActivity::class.java)
                intent.putExtra("user_id", userId)
                startActivity(intent)
            } else {
                Toast.makeText(this, "No se encontró usuario logueado", Toast.LENGTH_SHORT).show()
            }
        }

        binding.fabHospedaje.setOnClickListener {
            val intent = Intent(this, HospedajeListActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {
        mAdapter = FlightTicketAdapter(mutableListOf(), this)
        mLayoutManager = LinearLayoutManager(this)

        binding.recyclerView.apply {
            setHasFixedSize(true)
            layoutManager = mLayoutManager
            adapter = mAdapter
        }
    }

    private fun loadSampleFlights() {
        val sampleFlights = mutableListOf(
            FlightTicket(
                id = 1,
                flightNumber = "LA2055",
                airline = "LATAM Airlines",
                origin = "Lima (LIM)",
                destination = "Buenos Aires (EZE)",
                departureDate = "2025-11-15",
                departureTime = "08:30",
                arrivalTime = "14:45",
                price = 450.00,
                seatClass = "Económica",
                availableSeats = 45,
                isBooked = false
            ),
            FlightTicket(
                id = 2,
                flightNumber = "AV125",
                airline = "Avianca",
                origin = "Lima (LIM)",
                destination = "Bogotá (BOG)",
                departureDate = "2025-11-20",
                departureTime = "10:15",
                arrivalTime = "13:30",
                price = 380.00,
                seatClass = "Business",
                availableSeats = 12,
                isBooked = false
            ),
            FlightTicket(
                id = 3,
                flightNumber = "IB6425",
                airline = "Iberia",
                origin = "Lima (LIM)",
                destination = "Madrid (MAD)",
                departureDate = "2025-12-05",
                departureTime = "23:45",
                arrivalTime = "16:30+1",
                price = 1250.00,
                seatClass = "Premium Economy",
                availableSeats = 8,
                isBooked = false
            ),
            FlightTicket(
                id = 4,
                flightNumber = "LA600",
                airline = "LATAM Airlines",
                origin = "Lima (LIM)",
                destination = "Miami (MIA)",
                departureDate = "2025-11-25",
                departureTime = "01:15",
                arrivalTime = "07:45",
                price = 580.00,
                seatClass = "Económica",
                availableSeats = 67,
                isBooked = false
            ),
            FlightTicket(
                id = 5,
                flightNumber = "CM410",
                airline = "Copa Airlines",
                origin = "Lima (LIM)",
                destination = "Panamá (PTY)",
                departureDate = "2025-11-18",
                departureTime = "06:00",
                arrivalTime = "10:15",
                price = 320.00,
                seatClass = "Económica",
                availableSeats = 34,
                isBooked = false
            )
        )

        sampleFlights.forEach { mAdapter.add(it) }
    }

    private fun showAddFlightDialog() {
        val dialogBinding = DialogAddFlightBinding.inflate(layoutInflater)

        AlertDialog.Builder(this)
            .setTitle("Agregar Nuevo Vuelo")
            .setView(dialogBinding.root)
            .setPositiveButton("Agregar") { _, _ ->
                val flightNumber = dialogBinding.etFlightNumber.text.toString().trim()
                val airline = dialogBinding.etAirline.text.toString().trim()
                val origin = dialogBinding.etOrigin.text.toString().trim()
                val destination = dialogBinding.etDestination.text.toString().trim()
                val date = dialogBinding.etDate.text.toString().trim()
                val departureTime = dialogBinding.etDepartureTime.text.toString().trim()
                val arrivalTime = dialogBinding.etArrivalTime.text.toString().trim()
                val price = dialogBinding.etPrice.text.toString().toDoubleOrNull() ?: 0.0
                val seatClass = dialogBinding.etSeatClass.text.toString().trim()
                val seats = dialogBinding.etSeats.text.toString().toIntOrNull() ?: 0

                if (flightNumber.isNotEmpty() && airline.isNotEmpty() && origin.isNotEmpty() &&
                    destination.isNotEmpty()) {
                    val newFlight = FlightTicket(
                        id = System.currentTimeMillis(),
                        flightNumber = flightNumber,
                        airline = airline,
                        origin = origin,
                        destination = destination,
                        departureDate = date,
                        departureTime = departureTime,
                        arrivalTime = arrivalTime,
                        price = price,
                        seatClass = seatClass,
                        availableSeats = seats,
                        isBooked = false
                    )
                    mAdapter.add(newFlight)
                    Toast.makeText(this, "Vuelo agregado exitosamente", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onClick(flightTicket: FlightTicket) {
        showFlightDetailsDialog(flightTicket)
    }

    private fun showFlightDetailsDialog(flight: FlightTicket) {
        val message = """
            Vuelo: ${flight.flightNumber}
            Aerolínea: ${flight.airline}
            
            Ruta:
            ${flight.origin} → ${flight.destination}
            
            Fecha: ${flight.departureDate}
            Salida: ${flight.departureTime}
            Llegada: ${flight.arrivalTime}
            
            Clase: ${flight.seatClass}
            Precio: $${String.format("%.2f", flight.price)}
            Asientos disponibles: ${flight.availableSeats}
            
            Estado: ${if (flight.isBooked) "RESERVADO" else "DISPONIBLE"}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Detalles del Vuelo")
            .setMessage(message)
            .setPositiveButton(if (flight.isBooked) "Cancelar Reserva" else "Reservar") { _, _ ->
                toggleBooking(flight)
            }
            .setNegativeButton("Cerrar", null)
            .setNeutralButton("Eliminar") { _, _ ->
                confirmDelete(flight)
            }
            .show()
    }

    private fun toggleBooking(flight: FlightTicket) {
        if (flight.isBooked) {
            flight.isBooked = false
            flight.availableSeats++
            Toast.makeText(this, "Reserva cancelada", Toast.LENGTH_SHORT).show()
        } else {
            if (flight.availableSeats > 0) {
                flight.isBooked = true
                flight.availableSeats--
                Toast.makeText(this, "¡Vuelo reservado exitosamente!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No hay asientos disponibles", Toast.LENGTH_SHORT).show()
            }
        }
        mAdapter.notifyDataSetChanged()
    }

    private fun confirmDelete(flight: FlightTicket) {
        AlertDialog.Builder(this)
            .setTitle("Confirmar Eliminación")
            .setMessage("¿Está seguro de eliminar el vuelo ${flight.flightNumber}?")
            .setPositiveButton("Eliminar") { _, _ ->
                mAdapter.delete(flight)
                Toast.makeText(this, "Vuelo eliminado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }


}