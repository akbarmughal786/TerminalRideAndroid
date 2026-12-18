package uk.co.terminalride.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.RideStatus
import uk.co.terminalride.app.data.TerminalRideAppState
import uk.co.terminalride.app.data.TerminalRideRepository
import uk.co.terminalride.app.ui.components.DeparturesTopBar
import uk.co.terminalride.app.ui.components.VehicleSilhouetteIllustration
import uk.co.terminalride.app.ui.theme.*

@Composable
fun TripsScreen(
    state: TerminalRideAppState,
    onBookNewRide: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DeparturesTopBar(subtitle = "LIVE CHAUFFEUR TRACKING")

        if (state.bookings.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, Line),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        VehicleSilhouetteIllustration(
                            vehicleId = "executive",
                            modifier = Modifier
                                .width(136.dp)
                                .height(68.dp)
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = "No Active Journeys",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Book any of our 4 vehicle classes to track your chauffeur, UK registration plate, and dispatch status in real time.",
                            color = TextMuted,
                            fontSize = 13.sp
                        )
                        Spacer(Modifier.height(20.dp))
                        Button(
                            onClick = onBookNewRide,
                            colors = ButtonDefaults.buttonColors(containerColor = Ink, contentColor = Amber),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("Book a Chauffeur", fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(state.bookings, key = { it.id }) { booking ->
                    val steps = listOf("Dispatch", "Assigned", "En Route", "Arrived")

                    Surface(
                        color = PaperRaised,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Line),
                        shadowElevation = 3.dp
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Top Status & Reference Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "${booking.id} · ${booking.gateTitle}",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 13.sp,
                                        color = TextMuted
                                    )
                                    Text(
                                        text = booking.status.label,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 18.sp,
                                        color = if (booking.status == RideStatus.CANCELLED) DangerRed else TextPrimary
                                    )
                                }
                                Text(
                                    text = "£${booking.estimatedFareGbp}",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 22.sp,
                                    color = Ink
                                )
                            }

                            Text(
                                text = booking.status.detail,
                                fontSize = 12.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
                            )

                            // 4-Stage Visual Progress Stepper
                            if (booking.status != RideStatus.CANCELLED) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    steps.forEachIndexed { idx, label ->
                                        val reached = booking.status.stepIndex >= idx
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(0.85f)
                                                    .height(5.dp)
                                                    .clip(CircleShape)
                                                    .background(if (reached) Teal else Line)
                                            )
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                text = label,
                                                fontSize = 10.sp,
                                                fontWeight = if (reached) FontWeight.ExtraBold else FontWeight.Normal,
                                                color = if (reached) Teal else TextMuted
                                            )
                                        }
                                    }
                                }
                            }

                            // Assigned Chauffeur & UK Registration Plate Box
                            Surface(
                                color = Ink,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, LineInk)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            color = Color.White,
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.size(width = 62.dp, height = 38.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                VehicleSilhouetteIllustration(
                                                    vehicleId = booking.vehicle.id,
                                                    modifier = Modifier.size(width = 56.dp, height = 32.dp)
                                                )
                                            }
                                        }
                                        Spacer(Modifier.width(10.dp))
                                        Column {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = booking.driverName,
                                                    color = TextOnInk,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 14.sp
                                                )
                                                Spacer(Modifier.width(4.dp))
                                                Icon(
                                                    imageVector = Icons.Default.Verified,
                                                    contentDescription = null,
                                                    tint = Amber,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                            }
                                            Text(
                                                text = "${booking.vehicle.name} · 5.0 ★ Licensed UK",
                                                color = TextOnInkMuted,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }

                                    // Authentic UK Rear Yellow Number Plate
                                    Surface(
                                        color = Amber,
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Text(
                                            text = booking.vehiclePlate,
                                            color = Ink,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.sp,
                                            letterSpacing = 0.8.sp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(12.dp))

                            // Route & Manifest Details
                            Text("PICKUP: ${booking.pickup}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                            if (booking.extraStop.isNotBlank()) {
                                Text("VIA STOP: ${booking.extraStop}", fontSize = 12.sp, color = Teal, fontWeight = FontWeight.SemiBold)
                            }
                            Text("DROP-OFF: ${booking.dropoff}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "${booking.date} · ${booking.time} · ${booking.passengers} pax · ${booking.largeLuggage} large + ${booking.cabinLuggage} cabin bags",
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                            if (booking.flightNumber.isNotBlank()) {
                                Text(
                                    text = "Flight Monitored: ${booking.flightNumber}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Teal
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            // Quick Dispatch Call / Status Simulation Controls
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(TerminalRideRepository.PHONE_TEL)))
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Default.Call, null, modifier = Modifier.size(15.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text("Dispatch", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }

                                if (booking.status != RideStatus.COMPLETED && booking.status != RideStatus.CANCELLED) {
                                    Button(
                                        onClick = { state.advanceActiveStatus(booking.id) },
                                        colors = ButtonDefaults.buttonColors(containerColor = Ink, contentColor = Amber),
                                        modifier = Modifier.weight(1.3f)
                                    ) {
                                        Text("Next Live Step →", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                    TextButton(onClick = { state.cancelBooking(booking.id) }) {
                                        Text("Cancel", color = DangerRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
