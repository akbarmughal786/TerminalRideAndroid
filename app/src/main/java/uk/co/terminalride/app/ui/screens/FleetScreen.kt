package uk.co.terminalride.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.TerminalRideAppState
import uk.co.terminalride.app.data.TerminalRideRepository
import uk.co.terminalride.app.ui.components.DeparturesTopBar
import uk.co.terminalride.app.ui.components.VehicleSilhouetteIllustration
import uk.co.terminalride.app.ui.theme.*

@Composable
fun FleetScreen(
    state: TerminalRideAppState,
    onSelectAndBook: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DeparturesTopBar(subtitle = "4-CLASS CHAUFFEUR FLEET · UK")

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Four Vehicles. Every Occasion.",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = TerminalRideRepository.OVERVIEW_TEXT_1,
                    color = TextMuted,
                    fontSize = 13.sp
                )
            }

            items(TerminalRideRepository.fleet) { vehicle ->
                val metrics = TerminalRideRepository.calculateRouteMetrics(
                    pickup = state.pickup,
                    dropoff = state.dropoff,
                    extraStop = if (state.showExtraStop) state.extraStop else "",
                    vehicle = vehicle
                )

                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Line),
                    shadowElevation = 2.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Showroom Pedestal Stage with Custom Car Vector
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(92.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Paper)
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Surface(
                                color = if (vehicle.id == "executive") Ink else TealSoft,
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.align(Alignment.TopStart)
                            ) {
                                Text(
                                    text = vehicle.badge.uppercase(),
                                    color = if (vehicle.id == "executive") Amber else Teal,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            VehicleSilhouetteIllustration(
                                vehicleId = vehicle.id,
                                modifier = Modifier
                                    .width(148.dp)
                                    .height(74.dp)
                                    .align(Alignment.CenterEnd)
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = vehicle.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "${vehicle.passengerCapacity} · ${vehicle.luggageCapacity}",
                                    color = Teal,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "£${metrics.fareGbp}",
                                    color = Ink,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 20.sp
                                )
                                Text(
                                    text = "Current route est.",
                                    color = TextMuted,
                                    fontSize = 10.sp
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        Text(vehicle.fullDescription, color = TextMuted, fontSize = 13.sp)
                        Spacer(Modifier.height(10.dp))

                        vehicle.features.forEach { feat ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = Teal,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(feat, fontSize = 13.sp, color = TextPrimary, fontWeight = FontWeight.Medium)
                            }
                        }

                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = {
                                state.selectVehicle(vehicle)
                                onSelectAndBook()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Ink, contentColor = Amber),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Text(
                                text = "Book ${vehicle.name} · £${metrics.fareGbp}",
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            item {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "THE TERMINALRIDE STANDARD",
                    color = TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp
                )
            }

            items(TerminalRideRepository.usps) { usp ->
                Surface(
                    color = Ink,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, LineInk)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = usp.number,
                            color = Amber,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(usp.title, color = TextOnInk, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(usp.description, color = TextOnInkMuted, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
