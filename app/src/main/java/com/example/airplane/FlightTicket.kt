package com.example.airplane

data class FlightTicket(
    var id: Long = 0,
    var flightNumber: String,
    var airline: String,
    var origin: String,
    var destination: String,
    var departureDate: String,
    var departureTime: String,
    var arrivalTime: String,
    var price: Double = 0.0,
    var seatClass: String = "Económica",
    var availableSeats: Int = 0,
    var isBooked: Boolean = false
)