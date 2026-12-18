package uk.co.terminalride.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.TerminalRideAppState
import uk.co.terminalride.app.data.TerminalRideRepository
import uk.co.terminalride.app.ui.components.DeparturesTopBar
import uk.co.terminalride.app.ui.components.VehicleSilhouetteIllustration
import uk.co.terminalride.app.ui.theme.*

@Composable
fun BookingScreen(
    state: TerminalRideAppState,
    onBack: () -> Unit,
    onBookingConfirmed: () -> Unit
) {
    val context = LocalContext.current
    var errorMsg by remember { mutableStateOf<String?>(null) }
    val metrics = state.currentMetrics()
    val vehicle = state.selectedVehicle

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DeparturesTopBar(
            subtitle = "CONFIRM CHAUFFEUR · GATE ${state.selectedGate.gateCode}",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Executive Boarding-Pass Fare & Route Ticket
            item {
                Surface(
                    color = Ink,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, LineInk)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = Color.White,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.size(width = 68.dp, height = 42.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        VehicleSilhouetteIllustration(
                                            vehicleId = vehicle.id,
                                            modifier = Modifier.size(width = 60.dp, height = 34.dp)
                                        )
                                    }
                                }
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "${vehicle.name} · ${state.selectedGate.shortTitle}",
                                        color = TextOnInk,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = "${metrics.miles} mi · ~${metrics.durationMinutes} min · Fixed Quote",
                                        color = TextOnInkMuted,
                                        fontSize = 12.sp
                                    )
                                }
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "£${metrics.fareGbp}",
                                    color = Amber,
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "Pay Driver",
                                    color = WhatsAppGreen,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        HorizontalDivider(
                            color = LineInk,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )

                        Text(
                            text = "FROM: ${state.pickup}",
                            color = TextOnInk,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (state.showExtraStop && state.extraStop.isNotBlank()) {
                            Text(
                                text = "VIA: ${state.extraStop}",
                                color = Amber,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text(
                            text = "TO: ${state.dropoff}",
                            color = TextOnInk,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (state.isScheduled) "Scheduled: ${state.date} at ${state.time}" else "Pickup: Instant Dispatch (~${vehicle.etaMinutes} min)",
                            color = TextOnInkMuted,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // Passenger Contact Card
            item {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Line)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Passenger Details",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        OutlinedTextField(
                            value = state.customerName,
                            onValueChange = { state.customerName = it; errorMsg = null },
                            label = { Text("Full name *") },
                            placeholder = { Text("e.g. Jane Smith") },
                            leadingIcon = { Icon(Icons.Default.Person, null, tint = Teal) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = state.customerPhone,
                            onValueChange = { state.customerPhone = it; errorMsg = null },
                            label = { Text("UK Mobile number *") },
                            placeholder = { Text("e.g. 07360 408682") },
                            leadingIcon = { Icon(Icons.Default.Phone, null, tint = Teal) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = state.customerEmail,
                            onValueChange = { state.customerEmail = it; errorMsg = null },
                            label = { Text("Email for confirmation *") },
                            placeholder = { Text("e.g. jane@example.com") },
                            leadingIcon = { Icon(Icons.Default.Email, null, tint = Teal) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Capacity, Luggage & Chauffeur Extras
            item {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Line)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Passengers, Luggage & Extras",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )

                        ModernCounterRow(
                            title = "Passengers",
                            subtitle = "Max ${vehicle.maxPassengers} seats in ${vehicle.name}",
                            value = state.passengers,
                            onDecrease = { if (state.passengers > 1) state.passengers-- },
                            onIncrease = { if (state.passengers < vehicle.maxPassengers) state.passengers++ }
                        )

                        HorizontalDivider(color = Line.copy(alpha = 0.6f))

                        ModernCounterRow(
                            title = "Large Suitcases (23kg)",
                            subtitle = "Up to ${vehicle.maxLargeBags} large bags",
                            value = state.largeLuggage,
                            onDecrease = { if (state.largeLuggage > 0) state.largeLuggage-- },
                            onIncrease = { if (state.largeLuggage < vehicle.maxLargeBags) state.largeLuggage++ }
                        )

                        ModernCounterRow(
                            title = "Cabin Bags (7kg)",
                            subtitle = "Hand luggage (up to ${vehicle.maxCabinBags})",
                            value = state.cabinLuggage,
                            onDecrease = { if (state.cabinLuggage > 0) state.cabinLuggage-- },
                            onIncrease = { if (state.cabinLuggage < vehicle.maxCabinBags) state.cabinLuggage++ }
                        )

                        HorizontalDivider(color = Line.copy(alpha = 0.6f))

                        OutlinedTextField(
                            value = state.flightNumber,
                            onValueChange = { state.flightNumber = it },
                            label = { Text("Flight Number (Free Delay Monitoring)") },
                            placeholder = { Text("e.g. BA1326 / EK035") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Terminal Meet & Greet", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text("Driver waits inside arrivals with name board", fontSize = 11.sp, color = TextMuted)
                            }
                            Switch(
                                checked = state.meetAndGreet,
                                onCheckedChange = { state.meetAndGreet = it }
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Child Seat Request", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text("Subject to availability — specify age in notes", fontSize = 11.sp, color = TextMuted)
                            }
                            Switch(
                                checked = state.childSeatRequested,
                                onCheckedChange = { state.childSeatRequested = it }
                            )
                        }

                        OutlinedTextField(
                            value = state.driverNotes,
                            onValueChange = { state.driverNotes = it },
                            label = { Text("Special instructions for chauffeur") },
                            placeholder = { Text("e.g. Gate/door instructions, child age") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            if (errorMsg != null) {
                item {
                    Surface(
                        color = DangerRed.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, DangerRed)
                    ) {
                        Text(
                            text = errorMsg!!,
                            color = DangerRed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        when {
                            state.customerName.isBlank() -> errorMsg = "Please enter the lead passenger's full name."
                            state.customerPhone.isBlank() -> errorMsg = "Please enter a contact mobile number."
                            !state.customerEmail.contains("@") -> errorMsg = "Please enter a valid email address."
                            state.pickup.isBlank() || state.dropoff.isBlank() -> errorMsg = "Pickup and drop-off locations are required."
                            else -> {
                                state.submitBooking()
                                onBookingConfirmed()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Amber, contentColor = Ink),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, null)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Confirm Chauffeur · £${metrics.fareGbp}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp
                    )
                }

                Spacer(Modifier.height(10.dp))

                OutlinedButton(
                    onClick = {
                        val msg = Uri.encode(
                            "Hi TerminalRide! Please book a ${vehicle.name} (£${metrics.fareGbp} est.) from ${state.pickup} to ${state.dropoff} (${state.passengers} pax, ${state.largeLuggage} large bags)."
                        )
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse("${TerminalRideRepository.WHATSAPP_BASE}?text=$msg"))
                        )
                    },
                    border = BorderStroke(1.5.dp, WhatsAppGreen),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Book Instantly via WhatsApp 24/7",
                        color = Teal,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ModernCounterRow(
    title: String,
    subtitle: String,
    value: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = TextPrimary)
            Text(subtitle, fontSize = 11.sp, color = TextMuted)
        }
        Surface(
            color = Paper,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, Line)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
            ) {
                Surface(
                    color = PaperRaised,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .clickable { onDecrease() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease", modifier = Modifier.size(16.dp))
                    }
                }
                Text(
                    text = "$value",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(horizontal = 14.dp)
                )
                Surface(
                    color = Ink,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .clickable { onIncrease() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Add, contentDescription = "Increase", tint = Amber, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
