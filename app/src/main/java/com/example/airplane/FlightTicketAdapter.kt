package com.example.airplane

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.airplane.databinding.ItemFlightTicketBinding

class FlightTicketAdapter(
    private var flights: MutableList<FlightTicket>,
    private var listener: OnClickListener
) : RecyclerView.Adapter<FlightTicketAdapter.ViewHolder>() {

    private lateinit var mContext: Context

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        mContext = parent.context
        val binding = ItemFlightTicketBinding.inflate(
            LayoutInflater.from(mContext),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val flight = flights[position]

        with(holder.binding) {
            // Configurar listener
            root.setOnClickListener { listener.onClick(flight) }
            cbBooked.setOnClickListener { listener.onClick(flight) }

            // Mostrar datos del vuelo
            tvFlightNumber.text = flight.flightNumber
            tvAirline.text = flight.airline
            tvRoute.text = "${flight.origin} → ${flight.destination}"
            tvDate.text = flight.departureDate
            tvTime.text = "${flight.departureTime} - ${flight.arrivalTime}"
            tvPrice.text = "$${String.format("%.2f", flight.price)}"
            tvSeatClass.text = flight.seatClass
            tvSeats.text = "${flight.availableSeats} asientos"
            cbBooked.isChecked = flight.isBooked

            // Cambiar estilo visual si está reservado
            if (flight.isBooked) {
                tvFlightNumber.paintFlags = tvFlightNumber.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                cardFlight.setCardBackgroundColor(ContextCompat.getColor(mContext, R.color.booked_flight))
                tvStatus.text = "RESERVADO"
                tvStatus.setTextColor(ContextCompat.getColor(mContext, R.color.status_booked))
            } else {
                tvFlightNumber.paintFlags = tvFlightNumber.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                cardFlight.setCardBackgroundColor(ContextCompat.getColor(mContext, R.color.white))
                tvStatus.text = "DISPONIBLE"
                tvStatus.setTextColor(ContextCompat.getColor(mContext, R.color.status_available))
            }

            // Cambiar color según disponibilidad de asientos
            when {
                flight.availableSeats == 0 -> {
                    tvSeats.setTextColor(ContextCompat.getColor(mContext, R.color.seats_full))
                }
                flight.availableSeats < 10 -> {
                    tvSeats.setTextColor(ContextCompat.getColor(mContext, R.color.seats_low))
                }
                else -> {
                    tvSeats.setTextColor(ContextCompat.getColor(mContext, R.color.seats_available))
                }
            }
        }
    }

    override fun getItemCount(): Int = flights.size

    fun add(flight: FlightTicket) {
        flights.add(flight)
        notifyItemInserted(flights.size - 1)
    }

    fun delete(flight: FlightTicket) {
        val position = flights.indexOf(flight)
        if (position != -1) {
            flights.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    inner class ViewHolder(val binding: ItemFlightTicketBinding) :
        RecyclerView.ViewHolder(binding.root)
}