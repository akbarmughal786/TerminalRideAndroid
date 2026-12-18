package uk.co.terminalride.app.data

data class GateService(
    val gateCode: String,
    val shortTitle: String,
    val title: String,
    val subtitle: String
)

data class VehicleClass(
    val id: String,
    val name: String,
    val badge: String,
    val etaMinutes: Int,
    val maxPassengers: Int,
    val passengerCapacity: String,
    val luggageCapacity: String,
    val maxLargeBags: Int,
    val maxCabinBags: Int,
    val shortDescription: String,
    val fullDescription: String,
    val features: List<String>,
    val multiplier: Double,
    val baseEstimateGbp: Int
)

data class FeatureHighlight(
    val number: String,
    val title: String,
    val description: String
)

data class FaqItem(
    val question: String,
    val answer: String
)

data class RouteMetrics(
    val miles: Double,
    val durationMinutes: Int,
    val fareGbp: Int
)

data class RideBooking(
    val id: String,
    val customerName: String,
    val phone: String,
    val email: String,
    val pickup: String,
    val dropoff: String,
    val extraStop: String,
    val isScheduled: Boolean,
    val date: String,
    val time: String,
    val passengers: Int,
    val vehicle: VehicleClass,
    val largeLuggage: Int,
    val cabinLuggage: Int,
    val flightNumber: String,
    val childSeatRequested: Boolean,
    val meetAndGreet: Boolean,
    val notes: String,
    val distanceMiles: Double,
    val durationMinutes: Int,
    val estimatedFareGbp: Int,
    val status: RideStatus,
    val gateTitle: String,
    val driverName: String,
    val vehiclePlate: String
)

enum class RideStatus(val stepIndex: Int, val label: String, val detail: String) {
    DISPATCHING(0, "Dispatching", "24/7 Dispatch Desk assigning your nearest licensed chauffeur"),
    DRIVER_ASSIGNED(1, "Chauffeur Assigned", "Vetted private-hire chauffeur confirmed for your journey"),
    EN_ROUTE(2, "Chauffeur En Route", "Your chauffeur is on the way to the pickup point"),
    COMPLETED(3, "Journey Completed", "Thank you for travelling with TerminalRide UK"),
    CANCELLED(-1, "Cancelled", "Booking cancelled under TerminalRide cancellation policy")
}

object TerminalRideRepository {
    const val BRAND_NAME = "TerminalRide"
    const val TAGLINE = "Your Journey, Our Priority"
    const val EYEBROW = "Now Boarding · Every Journey"
    const val TICKER_TEXT = "ON TIME · 24/7 DISPATCH · LICENSED & INSURED · 5.0 ★"
    const val OVERVIEW_TEXT_1 =
        "Travel in comfort and confidence with Terminal Ride’s reliable airport transfer and chauffeur-driven car services. Whether you are travelling for business or leisure, our experienced and professional chauffeurs are committed to providing a punctual, smooth, and comfortable journey from pickup to destination."
    const val OVERVIEW_TEXT_2 =
        "Our modern, well-maintained vehicles offer a clean and relaxing travel experience, while our flexible service is designed around your individual schedule. With clear and competitive pricing, dependable drivers, and a strong focus on customer satisfaction, Terminal Ride ensures every journey is safe, convenient, and tailored to your individual requirements."

    const val PHONE_DISPLAY = "+44 7360 408682"
    const val PHONE_TEL = "tel:+447360408682"
    const val WHATSAPP_BASE = "https://wa.me/447360408682"
    const val EMAIL_SUPPORT = "support@terminalride.co.uk"
    const val EMAIL_INFO = "info@terminalride.uk"
    const val HEAD_OFFICE = "Terminal House, 12 Quayside Road, Newcastle upon Tyne, NE1 3DX"
    const val DISPATCH_HOURS = "24 hours, 7 days a week"
    const val OFFICE_HOURS = "Mon–Fri, 9am–6pm"

    val gates = listOf(
        GateService("A1", "Airport", "Airport Transfers", "Flight-monitored pickups & drop-offs"),
        GateService("A2", "Local", "Local Journeys", "Door-to-door rides across the city"),
        GateService("A3", "Intercity", "Long Distance", "Fixed-fare UK intercity travel"),
        GateService("A4", "Events", "Weddings & Events", "Dedicated group & occasion transport"),
        GateService("A5", "Corporate", "Corporate Travel", "Executive accounts & client pickups")
    )

    val fleet = listOf(
        VehicleClass(
            id = "sedan",
            name = "Sedan",
            badge = "Everyday Comfort",
            etaMinutes = 4,
            maxPassengers = 4,
            passengerCapacity = "Up to 4 passengers",
            luggageCapacity = "2 large bags",
            maxLargeBags = 2,
            maxCabinBags = 2,
            shortDescription = "Efficient, comfortable saloon for local trips & airport runs.",
            fullDescription = "Our everyday ride — efficient and comfortable, ideal for local trips, station runs, and quick airport transfers.",
            features = listOf("Air conditioning", "Phone charging points", "Bottled water on request"),
            multiplier = 1.0,
            baseEstimateGbp = 28
        ),
        VehicleClass(
            id = "estate",
            name = "Estate / SUV",
            badge = "Extra Boot Space",
            etaMinutes = 6,
            maxPassengers = 4,
            passengerCapacity = "Up to 4 passengers",
            luggageCapacity = "4 large bags",
            maxLargeBags = 4,
            maxCabinBags = 4,
            shortDescription = "Extended luggage room for airport transfers & family trips.",
            fullDescription = "Extra boot space for airport transfers, family trips, and journeys where luggage needs room to breathe.",
            features = listOf("Extended luggage capacity", "Child seat available on request", "Air conditioning"),
            multiplier = 1.25,
            baseEstimateGbp = 36
        ),
        VehicleClass(
            id = "van",
            name = "MPV",
            badge = "Group 8-Seater",
            etaMinutes = 8,
            maxPassengers = 8,
            passengerCapacity = "Up to 8 passengers",
            luggageCapacity = "Group luggage",
            maxLargeBags = 8,
            maxCabinBags = 8,
            shortDescription = "Spacious 8-seat MPV so groups & luggage travel together.",
            fullDescription = "Ideal for groups, airport transfers, and events where everyone needs to travel together, in one vehicle.",
            features = listOf("Seats up to 8", "Ample luggage space", "Ideal for events & group travel"),
            multiplier = 1.55,
            baseEstimateGbp = 48
        ),
        VehicleClass(
            id = "executive",
            name = "Executive",
            badge = "VIP Chauffeur",
            etaMinutes = 5,
            maxPassengers = 4,
            passengerCapacity = "Up to 4 passengers",
            luggageCapacity = "Premium interior",
            maxLargeBags = 3,
            maxCabinBags = 3,
            shortDescription = "First-class executive saloon with Wi-Fi & Meet & Greet.",
            fullDescription = "A premium ride for corporate travel, client pickups, and occasions where first impressions matter.",
            features = listOf("Premium interior & upholstery", "Complimentary water & wifi", "Meet & greet service"),
            multiplier = 1.75,
            baseEstimateGbp = 58
        )
    )

    val usps = listOf(
        FeatureHighlight("01", "Fixed, Transparent Pricing", "Know your fare before travel; no hidden charges or surprises at drop-off."),
        FeatureHighlight("02", "Licensed & Fully Insured", "Background-checked, vetted licensed drivers with regularly inspected vehicles."),
        FeatureHighlight("03", "24/7 Availability", "Dispatch never closes — day or night, 7 days a week."),
        FeatureHighlight("04", "Flight Monitoring", "Automatic pickup time adjustments for flight delays on airport pickups."),
        FeatureHighlight("05", "Modern, Comfortable Fleet", "Four vehicle classes from everyday Sedan to 8-seat MPV and Executive."),
        FeatureHighlight("06", "Privacy & Security", "Journey and personal details handled with care; no card details stored.")
    )

    val faqs = listOf(
        FaqItem(
            question = "How far in advance should I book?",
            answer = "We recommend booking at least 2 hours in advance for local trips and 24 hours in advance for airport transfers. Urgent on-demand pickups can also be dispatched 24/7."
        ),
        FaqItem(
            question = "Can I cancel or change my booking?",
            answer = "Yes. Cancellations are free up to 1 hour before scheduled pickup. Cancellations within 1 hour may incur a 50% charge, and no-shows after a 15-minute grace period are charged full fare."
        ),
        FaqItem(
            question = "Do you monitor flight delays?",
            answer = "Yes! Enter your flight number when booking an Airport Transfer and we automatically adjust your pickup time if your flight lands early or is delayed."
        ),
        FaqItem(
            question = "How do I pay for my ride?",
            answer = "Payment is due upon completion of your journey directly to your chauffeur (cash or major credit/debit cards). No card details are stored in the app."
        )
    )

    val popularQuickLocations = listOf(
        "Newcastle Airport (NCL)",
        "Newcastle City Centre",
        "Newcastle Central Station",
        "Quayside, Newcastle",
        "Manchester Airport (MAN)",
        "Manchester Piccadilly",
        "Edinburgh Airport (EDI)"
    )

    fun calculateRouteMetrics(
        pickup: String,
        dropoff: String,
        extraStop: String,
        vehicle: VehicleClass
    ): RouteMetrics {
        val routeText = "${pickup.trim()} ${dropoff.trim()}".lowercase()
        val baseMiles = when {
            routeText.contains("london") -> 276.0
            routeText.contains("manchester") -> 136.0
            routeText.contains("edinburgh") -> 118.0
            routeText.contains("leeds") -> 98.0
            routeText.contains("durham") -> 18.5
            routeText.contains("sunderland") -> 14.2
            routeText.contains("airport") -> 7.8
            pickup.isBlank() || dropoff.isBlank() -> 6.5
            else -> 8.4 + ((pickup.length + dropoff.length) % 9) * 0.7
        }
        val stopMiles = if (extraStop.isNotBlank()) 5.5 else 0.0
        val totalMiles = ((baseMiles + stopMiles) * 10).toInt() / 10.0
        val avgMph = if (totalMiles > 40) 52.0 else 24.0
        val durationMins = ((totalMiles / avgMph) * 60).toInt().coerceAtLeast(12)
        val rawFare = (13.5 + totalMiles * 1.85) * vehicle.multiplier
        val fare = rawFare.toInt().coerceAtLeast(vehicle.baseEstimateGbp)
        return RouteMetrics(
            miles = totalMiles,
            durationMinutes = durationMins,
            fareGbp = fare
        )
    }
}
