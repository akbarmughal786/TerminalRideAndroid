package uk.co.terminalride.app.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class TerminalRideAppState {
    var pickup by mutableStateOf("Newcastle City Centre")
    var dropoff by mutableStateOf("Newcastle Airport (NCL)")
    var showExtraStop by mutableStateOf(false)
    var extraStop by mutableStateOf("")
    var isScheduled by mutableStateOf(false)
    var date by mutableStateOf(SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(Date()))
    var time by mutableStateOf("14:30")
    var selectedGate by mutableStateOf(TerminalRideRepository.gates.first())
    var selectedVehicle by mutableStateOf(TerminalRideRepository.fleet.first())

    // Passenger & Options
    var customerName by mutableStateOf("")
    var customerPhone by mutableStateOf("")
    var customerEmail by mutableStateOf("")
    var passengers by mutableStateOf(2)
    var largeLuggage by mutableStateOf(1)
    var cabinLuggage by mutableStateOf(1)
    var flightNumber by mutableStateOf("")
    var childSeatRequested by mutableStateOf(false)
    var meetAndGreet by mutableStateOf(true)
    var driverNotes by mutableStateOf("")

    val bookings = mutableStateListOf<RideBooking>()
    var activeBooking by mutableStateOf<RideBooking?>(null)

    fun selectVehicle(vehicle: VehicleClass) {
        selectedVehicle = vehicle
        if (passengers > vehicle.maxPassengers) passengers = vehicle.maxPassengers
        if (largeLuggage > vehicle.maxLargeBags) largeLuggage = vehicle.maxLargeBags
        if (cabinLuggage > vehicle.maxCabinBags) cabinLuggage = vehicle.maxCabinBags
    }

    fun currentMetrics(): RouteMetrics =
        TerminalRideRepository.calculateRouteMetrics(
            pickup = pickup,
            dropoff = dropoff,
            extraStop = if (showExtraStop) extraStop else "",
            vehicle = selectedVehicle
        )

    fun submitBooking(): RideBooking {
        val metrics = currentMetrics()
        val sampleDrivers = listOf(
            "David Henderson" to "NE26 TRR",
            "James Robson" to "NK25 EXE",
            "Tariq Mahmood" to "NL74 VIP",
            "Callum Stewart" to "NE73 TRD"
        )
        val (driver, plate) = sampleDrivers[bookings.size % sampleDrivers.size]

        val booking = RideBooking(
            id = "TR-${UUID.randomUUID().toString().take(5).uppercase()}",
            customerName = customerName.trim().ifBlank { "Valued Passenger" },
            phone = customerPhone.trim().ifBlank { TerminalRideRepository.PHONE_DISPLAY },
            email = customerEmail.trim(),
            pickup = pickup.trim().ifBlank { "Newcastle City Centre" },
            dropoff = dropoff.trim().ifBlank { "Newcastle Airport (NCL)" },
            extraStop = if (showExtraStop) extraStop.trim() else "",
            isScheduled = isScheduled,
            date = if (isScheduled) date else "Today (Instant Dispatch)",
            time = if (isScheduled) time else "ASAP · ~${selectedVehicle.etaMinutes} min",
            passengers = passengers,
            vehicle = selectedVehicle,
            largeLuggage = largeLuggage,
            cabinLuggage = cabinLuggage,
            flightNumber = flightNumber.trim().uppercase(),
            childSeatRequested = childSeatRequested,
            meetAndGreet = meetAndGreet,
            notes = driverNotes.trim(),
            distanceMiles = metrics.miles,
            durationMinutes = metrics.durationMinutes,
            estimatedFareGbp = metrics.fareGbp,
            status = RideStatus.DISPATCHING,
            gateTitle = selectedGate.title,
            driverName = driver,
            vehiclePlate = plate
        )
        bookings.add(0, booking)
        activeBooking = booking
        return booking
    }

    fun advanceActiveStatus(bookingId: String) {
        val index = bookings.indexOfFirst { it.id == bookingId }
        if (index == -1) return
        val current = bookings[index]
        val next = when (current.status) {
            RideStatus.DISPATCHING -> RideStatus.DRIVER_ASSIGNED
            RideStatus.DRIVER_ASSIGNED -> RideStatus.EN_ROUTE
            RideStatus.EN_ROUTE -> RideStatus.COMPLETED
            else -> current.status
        }
        val updated = current.copy(status = next)
        bookings[index] = updated
        if (activeBooking?.id == bookingId) {
            activeBooking = updated
        }
    }

    fun cancelBooking(bookingId: String) {
        val index = bookings.indexOfFirst { it.id == bookingId }
        if (index == -1) return
        val updated = bookings[index].copy(status = RideStatus.CANCELLED)
        bookings[index] = updated
        if (activeBooking?.id == bookingId) {
            activeBooking = null
        }
    }
}
