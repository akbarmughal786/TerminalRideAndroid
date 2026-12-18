package uk.co.terminalride.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.TerminalRideAppState
import uk.co.terminalride.app.data.TerminalRideRepository
import uk.co.terminalride.app.ui.components.DeparturesTopBar
import uk.co.terminalride.app.ui.components.ExecutiveStreetMapHero
import uk.co.terminalride.app.ui.components.VehicleSilhouetteIllustration
import uk.co.terminalride.app.ui.theme.*

@Composable
fun HomeScreen(
    state: TerminalRideAppState,
    onContinueToBook: () -> Unit,
    onOpenFleet: () -> Unit
) {
    val metrics = state.currentMetrics()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Ink)
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DeparturesTopBar(
            trailingScheduleLabel = if (state.isScheduled) "${state.date} · ${state.time}" else "Ride Now",
            onScheduleClick = { state.isScheduled = !state.isScheduled }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 640.dp)
                .fillMaxWidth()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 96.dp)
            ) {
                // Edge-to-edge Street Map Hero + Overlapping Bottom Sheet Header
                item {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        ExecutiveStreetMapHero(
                            pickup = state.pickup,
                            dropoff = state.dropoff,
                            hasExtraStop = state.showExtraStop && state.extraStop.isNotBlank(),
                            metrics = metrics
                        )

                        // Rounded Bottom Sheet Cap overlapping the map
                        Surface(
                            color = Paper,
                            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 172.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp, bottom = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(38.dp)
                                        .height(4.dp)
                                        .clip(CircleShape)
                                        .background(Line)
                                )
                            }
                        }
                    }
                }

                // Main Sheet Content
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Paper)
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Compact 5-Gate Mode Strip
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TerminalRideRepository.gates.forEach { gate ->
                                val selected = state.selectedGate.gateCode == gate.gateCode
                                Surface(
                                    color = if (selected) Ink else PaperRaised,
                                    shape = RoundedCornerShape(20.dp),
                                    border = BorderStroke(1.dp, if (selected) Amber else Line),
                                    modifier = Modifier.clickable { state.selectedGate = gate }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = gate.gateCode,
                                            color = if (selected) Amber else Teal,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            text = gate.title,
                                            color = if (selected) TextOnInk else TextPrimary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }

                        // Uber / Careem Timeline Pickup -> Dropoff Connector Card
                        Surface(
                            color = PaperRaised,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Line),
                            shadowElevation = 2.dp
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Vertical Connector Dots & Line
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(end = 12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(CircleShape)
                                                .background(Teal)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .width(2.dp)
                                                .height(if (state.showExtraStop) 64.dp else 32.dp)
                                                .background(Line)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .background(Amber, RoundedCornerShape(2.dp))
                                        )
                                    }

                                    // Clean Stacked Route Fields
                                    Column(modifier = Modifier.weight(1f)) {
                                        TimelineLocationField(
                                            label = "PICKUP",
                                            value = state.pickup,
                                            placeholder = "Enter pickup postcode or address",
                                            onValueChange = { state.pickup = it }
                                        )

                                        HorizontalDivider(
                                            color = Line.copy(alpha = 0.7f),
                                            modifier = Modifier.padding(vertical = 8.dp)
                                        )

                                        AnimatedVisibility(visible = state.showExtraStop) {
                                            Column {
                                                TimelineLocationField(
                                                    label = "VIA STOP",
                                                    value = state.extraStop,
                                                    placeholder = "Optional stop (e.g. Central Station)",
                                                    onValueChange = { state.extraStop = it }
                                                )
                                                HorizontalDivider(
                                                    color = Line.copy(alpha = 0.7f),
                                                    modifier = Modifier.padding(vertical = 8.dp)
                                                )
                                            }
                                        }

                                        TimelineLocationField(
                                            label = "DROP-OFF",
                                            value = state.dropoff,
                                            placeholder = "Where to? (Airport, Hotel, Postcode)",
                                            onValueChange = { state.dropoff = it }
                                        )
                                    }

                                    Spacer(Modifier.width(8.dp))

                                    // Swap & +Stop Actions
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Surface(
                                            color = Paper,
                                            shape = CircleShape,
                                            border = BorderStroke(1.dp, Line),
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clickable {
                                                    val tmp = state.pickup
                                                    state.pickup = state.dropoff
                                                    state.dropoff = tmp
                                                }
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Default.SwapVert,
                                                    contentDescription = "Swap route",
                                                    tint = Ink,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }

                                        Surface(
                                            color = if (state.showExtraStop) TealSoft else Paper,
                                            shape = CircleShape,
                                            border = BorderStroke(1.dp, if (state.showExtraStop) Teal else Line),
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clickable {
                                                    state.showExtraStop = !state.showExtraStop
                                                    if (!state.showExtraStop) state.extraStop = ""
                                                }
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = if (state.showExtraStop) Icons.Default.Close else Icons.Default.Add,
                                                    contentDescription = "Extra stop",
                                                    tint = if (state.showExtraStop) Teal else Ink,
                                                    modifier = Modifier.size(17.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(Modifier.height(10.dp))

                                // Quick UK Airports & Hubs Pills
                                Row(
                                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    TerminalRideRepository.popularQuickLocations.forEach { loc ->
                                        Surface(
                                            color = Paper,
                                            shape = RoundedCornerShape(16.dp),
                                            border = BorderStroke(1.dp, Line),
                                            modifier = Modifier.clickable { state.dropoff = loc }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Place,
                                                    contentDescription = null,
                                                    tint = Teal,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                                Spacer(Modifier.width(4.dp))
                                                Text(
                                                    text = loc,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = TextPrimary
                                                )
                                            }
                                        }
                                    }
                                }

                                // Optional Schedule Pickers
                                AnimatedVisibility(visible = state.isScheduled) {
                                    Column(modifier = Modifier.padding(top = 12.dp)) {
                                        HorizontalDivider(color = Line.copy(alpha = 0.7f))
                                        Spacer(Modifier.height(10.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                            OutlinedTextField(
                                                value = state.date,
                                                onValueChange = { state.date = it },
                                                label = { Text("Pickup Date") },
                                                singleLine = true,
                                                modifier = Modifier.weight(1f)
                                            )
                                            OutlinedTextField(
                                                value = state.time,
                                                onValueChange = { state.time = it },
                                                label = { Text("Pickup Time") },
                                                singleLine = true,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // 4-Vehicle Class Selector Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "SELECT VEHICLE CLASS",
                                color = TextMuted,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.8.sp
                            )
                            Text(
                                text = "Compare Specs →",
                                color = Teal,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { onOpenFleet() }
                            )
                        }

                        // 4 Distinct Vehicle Cards with Custom Vector Silhouettes
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            TerminalRideRepository.fleet.forEach { vehicle ->
                                val isSelected = state.selectedVehicle.id == vehicle.id
                                val vMetrics = TerminalRideRepository.calculateRouteMetrics(
                                    pickup = state.pickup,
                                    dropoff = state.dropoff,
                                    extraStop = if (state.showExtraStop) state.extraStop else "",
                                    vehicle = vehicle
                                )

                                Surface(
                                    color = if (isSelected) Color(0xFFFFFCF4) else PaperRaised,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) Ink else Line
                                    ),
                                    shadowElevation = if (isSelected) 3.dp else 0.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { state.selectVehicle(vehicle) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Custom Vector Silhouette for each of the 4 cars
                                        Box(
                                            modifier = Modifier
                                                .width(74.dp)
                                                .height(44.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(if (isSelected) Color(0xFFF3EFE2) else Paper),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            VehicleSilhouetteIllustration(
                                                vehicleId = vehicle.id,
                                                modifier = Modifier
                                                    .width(66.dp)
                                                    .height(38.dp)
                                            )
                                        }

                                        Spacer(Modifier.width(12.dp))

                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = vehicle.name,
                                                    color = TextPrimary,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    fontSize = 15.sp
                                                )
                                                Spacer(Modifier.width(6.dp))
                                                Surface(
                                                    color = if (vehicle.id == "executive") Ink else TealSoft,
                                                    shape = RoundedCornerShape(4.dp)
                                                ) {
                                                    Text(
                                                        text = "${vehicle.etaMinutes} min",
                                                        color = if (vehicle.id == "executive") Amber else Teal,
                                                        fontSize = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                            Spacer(Modifier.height(2.dp))
                                            Text(
                                                text = "${vehicle.maxPassengers} seats · ${vehicle.maxLargeBags} bags · ${vehicle.badge}",
                                                color = TextMuted,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = vehicle.shortDescription,
                                                color = TextMuted,
                                                fontSize = 11.sp,
                                                maxLines = 1
                                            )
                                        }

                                        Spacer(Modifier.width(8.dp))

                                        Column(horizontalAlignment = Alignment.End) {
                                            Text(
                                                text = "£${vMetrics.fareGbp}",
                                                color = Ink,
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 18.sp
                                            )
                                            Text(
                                                text = "Fixed",
                                                color = Teal,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                    }
                }
            }

            // Docked Uber/Careem Sticky Booking Bar
            Surface(
                color = PaperRaised,
                shadowElevation = 12.dp,
                border = BorderStroke(1.dp, Line),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.weight(0.42f)) {
                        Text(
                            text = "Pay Driver",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextMuted
                        )
                        Text(
                            text = "Cash or Card · £${metrics.fareGbp}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimary
                        )
                    }

                    Button(
                        onClick = onContinueToBook,
                        colors = ButtonDefaults.buttonColors(containerColor = Ink, contentColor = Amber),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(0.58f)
                            .height(48.dp)
                    ) {
                        Text(
                            text = "Select ${state.selectedVehicle.name} →",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TimelineLocationField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(
            text = label,
            color = TextMuted,
            fontSize = 9.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.8.sp
        )
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            ),
            cursorBrush = SolidColor(Teal),
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth().padding(top = 2.dp)) {
                    if (value.isEmpty()) {
                        Text(placeholder, color = TextMuted.copy(alpha = 0.6f), fontSize = 13.sp)
                    }
                    innerTextField()
                }
            }
        )
    }
}
