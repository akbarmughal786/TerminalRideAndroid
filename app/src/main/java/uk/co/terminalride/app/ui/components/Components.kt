package uk.co.terminalride.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.RouteMetrics
import uk.co.terminalride.app.ui.theme.*

private val SkySteel = Color(0xFF3E8ED0)

@Composable
fun DeparturesTopBar(
    subtitle: String = "24/7 EXECUTIVE DISPATCH · UK",
    onBack: (() -> Unit)? = null,
    trailingScheduleLabel: String? = null,
    onScheduleClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Ink)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onBack != null) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(InkSoft)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextOnInk,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                } else {
                    TerminalRideFlatLogo(modifier = Modifier.size(40.dp))
                    Spacer(Modifier.width(10.dp))
                }

                Column {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = TextOnInk, fontWeight = FontWeight.ExtraBold)) {
                                append("TERMINAL")
                            }
                            withStyle(SpanStyle(color = SkySteel, fontWeight = FontWeight.ExtraBold)) {
                                append("RIDE")
                            }
                        },
                        fontSize = 17.sp,
                        letterSpacing = 0.8.sp
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(WhatsAppGreen)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = subtitle,
                            color = TextOnInkMuted,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.6.sp
                        )
                    }
                }
            }

            if (trailingScheduleLabel != null && onScheduleClick != null) {
                Surface(
                    color = InkSoft,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, LineInk),
                    modifier = Modifier.clickable { onScheduleClick() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            tint = Amber,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = trailingScheduleLabel,
                            color = TextOnInk,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                Surface(
                    color = InkSoft,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, LineInk)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = Amber,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "5.0 ★ UK",
                            color = TextOnInk,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

/**
 * Executive dark navigation street map hero inspired by Uber / Careem / Blacklane.
 */
@Composable
fun ExecutiveStreetMapHero(
    pickup: String,
    dropoff: String,
    hasExtraStop: Boolean,
    metrics: RouteMetrics,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(195.dp)
            .background(Color(0xFF0B1523))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // River Tyne waterway curve
            val river = Path().apply {
                moveTo(0f, h * 0.78f)
                cubicTo(w * 0.30f, h * 0.62f, w * 0.65f, h * 0.88f, w, h * 0.68f)
            }
            drawPath(river, color = Color(0xFF07101C), style = Stroke(width = 34f, cap = StrokeCap.Round))

            // Subtle urban road network
            val roadColor = Color(0xFF192A42)
            val majorRoadColor = Color(0xFF223856)
            for (i in 1..6) {
                val y = h * (i / 7f)
                drawLine(roadColor, Offset(0f, y), Offset(w, y + 18f), strokeWidth = 2f)
            }
            for (i in 1..7) {
                val x = w * (i / 8f)
                drawLine(roadColor, Offset(x, 0f), Offset(x - 24f, h), strokeWidth = 2f)
            }
            // A1 / Ring arterial roads
            val artery = Path().apply {
                moveTo(w * 0.08f, h)
                quadraticTo(w * 0.35f, h * 0.45f, w * 0.92f, h * 0.12f)
            }
            drawPath(artery, color = majorRoadColor, style = Stroke(width = 6f))

            // Route coordinates
            val pStart = Offset(w * 0.16f, h * 0.68f)
            val pMid = Offset(w * 0.52f, h * 0.32f)
            val pEnd = Offset(w * 0.84f, h * 0.36f)

            val routePath = Path().apply {
                moveTo(pStart.x, pStart.y)
                cubicTo(
                    w * 0.34f, h * 0.64f,
                    w * 0.44f, h * 0.22f,
                    pEnd.x, pEnd.y
                )
            }

            // Route outer glow
            drawPath(
                path = routePath,
                color = Amber.copy(alpha = 0.22f),
                style = Stroke(width = 16f, cap = StrokeCap.Round)
            )
            // Main route stroke
            drawPath(
                path = routePath,
                brush = Brush.horizontalGradient(listOf(Teal, Amber)),
                style = Stroke(width = 6.5f, cap = StrokeCap.Round)
            )

            // Nearby live fleet car beacons
            val nearbyCars = listOf(
                Offset(w * 0.26f, h * 0.50f),
                Offset(w * 0.64f, h * 0.58f),
                Offset(w * 0.42f, h * 0.72f)
            )
            nearbyCars.forEach { pos ->
                drawCircle(color = Color.White.copy(alpha = 0.18f), radius = 11f, center = pos)
                drawCircle(color = Amber, radius = 4.5f, center = pos)
            }

            // Pickup ring pin
            drawCircle(color = Teal.copy(alpha = 0.28f), radius = 18f, center = pStart)
            drawCircle(color = Teal, radius = 9f, center = pStart)
            drawCircle(color = Color.White, radius = 4f, center = pStart)

            // Optional waypoint
            if (hasExtraStop) {
                drawCircle(color = Color.White, radius = 7f, center = pMid)
                drawCircle(color = Ink, radius = 3.5f, center = pMid)
            }

            // Destination square/beacon pin
            drawCircle(color = Amber.copy(alpha = 0.30f), radius = 20f, center = pEnd)
            drawCircle(color = Amber, radius = 10f, center = pEnd)
            drawCircle(color = Ink, radius = 4f, center = pEnd)
        }

        // Top-left floating route summary pill
        Surface(
            color = Ink.copy(alpha = 0.90f),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, LineInk),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${metrics.miles} mi",
                    color = Amber,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "  ·  ~${metrics.durationMinutes} min  ·  Fixed Fare",
                    color = TextOnInk,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Floating Pickup / Dropoff Pin Labels on Map
        Surface(
            color = Ink.copy(alpha = 0.88f),
            shape = RoundedCornerShape(6.dp),
            border = BorderStroke(1.dp, Teal.copy(alpha = 0.6f)),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 32.dp)
        ) {
            Text(
                text = pickup.ifBlank { "Set Pickup" }.take(20),
                color = TextOnInk,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }

        Surface(
            color = Ink.copy(alpha = 0.88f),
            shape = RoundedCornerShape(6.dp),
            border = BorderStroke(1.dp, Amber.copy(alpha = 0.7f)),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 16.dp, top = 46.dp)
        ) {
            Text(
                text = dropoff.ifBlank { "Set Destination" }.take(20),
                color = Amber,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

/**
 * Agency-grade flat vector TerminalRide crest logo matching the website's circular swoosh
 * + terminal dome + control tower + luxury executive saloon (with NO airplane).
 */
@Composable
fun TerminalRideFlatLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Crisp white rounded crest
        drawRoundRect(
            color = Color.White,
            cornerRadius = CornerRadius(w * 0.24f, h * 0.24f),
            size = size
        )

        // Outer Navy & Steel-Blue Swoosh Ring
        drawArc(
            color = Ink,
            startAngle = 35f,
            sweepAngle = 265f,
            useCenter = false,
            topLeft = Offset(w * 0.14f, h * 0.12f),
            size = Size(w * 0.72f, h * 0.72f),
            style = Stroke(width = w * 0.075f, cap = StrokeCap.Round)
        )
        drawArc(
            color = SkySteel,
            startAngle = 250f,
            sweepAngle = 95f,
            useCenter = false,
            topLeft = Offset(w * 0.21f, h * 0.19f),
            size = Size(w * 0.58f, h * 0.58f),
            style = Stroke(width = w * 0.055f, cap = StrokeCap.Round)
        )

        // Control tower & curved terminal roof arch (no airplane)
        drawRect(
            color = Color(0xFF94A3B8),
            topLeft = Offset(w * 0.41f, h * 0.28f),
            size = Size(w * 0.08f, h * 0.20f)
        )
        drawRect(
            color = SkySteel,
            topLeft = Offset(w * 0.38f, h * 0.25f),
            size = Size(w * 0.14f, h * 0.05f)
        )
        val dome = Path().apply {
            moveTo(w * 0.46f, h * 0.45f)
            quadraticTo(w * 0.64f, h * 0.33f, w * 0.80f, h * 0.45f)
            lineTo(w * 0.80f, h * 0.49f)
            quadraticTo(w * 0.64f, h * 0.39f, w * 0.46f, h * 0.49f)
            close()
        }
        drawPath(dome, color = Teal)

        // Sleek executive saloon silhouette
        val carBody = Path().apply {
            moveTo(w * 0.18f, h * 0.60f)
            lineTo(w * 0.25f, h * 0.56f)
            lineTo(w * 0.37f, h * 0.47f)
            lineTo(w * 0.62f, h * 0.47f)
            lineTo(w * 0.74f, h * 0.55f)
            lineTo(w * 0.84f, h * 0.58f)
            lineTo(w * 0.85f, h * 0.66f)
            lineTo(w * 0.17f, h * 0.66f)
            close()
        }
        drawPath(carBody, color = Ink)

        // Cabin window glass
        val cabin = Path().apply {
            moveTo(w * 0.38f, h * 0.495f)
            lineTo(w * 0.60f, h * 0.495f)
            lineTo(w * 0.69f, h * 0.55f)
            lineTo(w * 0.31f, h * 0.55f)
            close()
        }
        drawPath(cabin, color = Color(0xFFE2E8F0))

        // Amber headlamp & wheels
        drawRect(
            color = Amber,
            topLeft = Offset(w * 0.79f, h * 0.59f),
            size = Size(w * 0.05f, h * 0.03f)
        )
        drawCircle(color = Ink, radius = w * 0.085f, center = Offset(w * 0.32f, h * 0.66f))
        drawCircle(color = Amber, radius = w * 0.038f, center = Offset(w * 0.32f, h * 0.66f))
        drawCircle(color = Ink, radius = w * 0.085f, center = Offset(w * 0.70f, h * 0.66f))
        drawCircle(color = Amber, radius = w * 0.038f, center = Offset(w * 0.70f, h * 0.66f))
    }
}

/**
 * Distinct custom side-profile vector illustrations for each of the 4 TerminalRide vehicle classes:
 * - "sedan": Aerodynamic 4-door saloon
 * - "estate": Extended-roof Estate / SUV with roof rail
 * - "van": 8-Seat Executive MPV (Mercedes V-Class profile)
 * - "executive": Luxury VIP Chauffeur Saloon with gold/amber trim
 */
@Composable
fun VehicleSilhouetteIllustration(
    vehicleId: String,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft ground shadow
        drawOval(
            color = Color(0x220F1B2D),
            topLeft = Offset(w * 0.08f, h * 0.78f),
            size = Size(w * 0.84f, h * 0.14f)
        )

        val bodyColor = when (vehicleId) {
            "estate" -> Color(0xFF15384B)
            "van" -> Color(0xFF1D2B3E)
            "executive" -> Color(0xFF0B1320)
            else -> Color(0xFF1E324A)
        }
        val trimColor = if (vehicleId == "executive") Amber else SkySteel

        val bodyPath = Path().apply {
            when (vehicleId) {
                "estate" -> {
                    // Long-roof Estate / SUV silhouette
                    moveTo(w * 0.08f, h * 0.62f)
                    lineTo(w * 0.11f, h * 0.44f)
                    lineTo(w * 0.24f, h * 0.30f)
                    lineTo(w * 0.66f, h * 0.30f)
                    lineTo(w * 0.80f, h * 0.46f)
                    lineTo(w * 0.92f, h * 0.52f)
                    lineTo(w * 0.93f, h * 0.68f)
                    lineTo(w * 0.07f, h * 0.68f)
                    close()
                }
                "van" -> {
                    // 8-Seater MPV / V-Class tall cabin silhouette
                    moveTo(w * 0.07f, h * 0.66f)
                    lineTo(w * 0.09f, h * 0.28f)
                    lineTo(w * 0.68f, h * 0.28f)
                    lineTo(w * 0.83f, h * 0.45f)
                    lineTo(w * 0.93f, h * 0.52f)
                    lineTo(w * 0.93f, h * 0.68f)
                    lineTo(w * 0.07f, h * 0.68f)
                    close()
                }
                "executive" -> {
                    // Sleek low-slung S-Class luxury fastback saloon
                    moveTo(w * 0.06f, h * 0.62f)
                    lineTo(w * 0.14f, h * 0.53f)
                    lineTo(w * 0.31f, h * 0.34f)
                    lineTo(w * 0.62f, h * 0.34f)
                    lineTo(w * 0.77f, h * 0.49f)
                    lineTo(w * 0.93f, h * 0.54f)
                    lineTo(w * 0.94f, h * 0.68f)
                    lineTo(w * 0.06f, h * 0.68f)
                    close()
                }
                else -> {
                    // Standard 3-box Sedan
                    moveTo(w * 0.08f, h * 0.62f)
                    lineTo(w * 0.15f, h * 0.52f)
                    lineTo(w * 0.30f, h * 0.35f)
                    lineTo(w * 0.60f, h * 0.35f)
                    lineTo(w * 0.74f, h * 0.50f)
                    lineTo(w * 0.91f, h * 0.54f)
                    lineTo(w * 0.92f, h * 0.68f)
                    lineTo(w * 0.08f, h * 0.68f)
                    close()
                }
            }
        }
        drawPath(bodyPath, color = bodyColor)

        // Roof rail for Estate/SUV
        if (vehicleId == "estate") {
            drawLine(
                color = Color(0xFF94A3B8),
                start = Offset(w * 0.25f, h * 0.27f),
                end = Offset(w * 0.64f, h * 0.27f),
                strokeWidth = 2.5f
            )
        }

        // Window glass cutout
        val glassPath = Path().apply {
            when (vehicleId) {
                "estate" -> {
                    moveTo(w * 0.16f, h * 0.46f)
                    lineTo(w * 0.26f, h * 0.34f)
                    lineTo(w * 0.64f, h * 0.34f)
                    lineTo(w * 0.76f, h * 0.46f)
                    close()
                }
                "van" -> {
                    moveTo(w * 0.13f, h * 0.46f)
                    lineTo(w * 0.14f, h * 0.32f)
                    lineTo(w * 0.66f, h * 0.32f)
                    lineTo(w * 0.79f, h * 0.46f)
                    close()
                }
                else -> {
                    moveTo(w * 0.32f, h * 0.38f)
                    lineTo(w * 0.59f, h * 0.38f)
                    lineTo(w * 0.71f, h * 0.49f)
                    lineTo(w * 0.23f, h * 0.49f)
                    close()
                }
            }
        }
        drawPath(
            glassPath,
            color = if (vehicleId == "executive") Color(0xFF334155) else Color(0xFFD9E6F2)
        )

        // Accent waist-line trim & headlight
        drawLine(
            color = trimColor,
            start = Offset(w * 0.16f, h * 0.56f),
            end = Offset(w * 0.84f, h * 0.57f),
            strokeWidth = 2f
        )
        drawRoundRect(
            color = Amber,
            topLeft = Offset(w * 0.87f, h * 0.55f),
            size = Size(w * 0.06f, h * 0.06f),
            cornerRadius = CornerRadius(3f, 3f)
        )

        // Front & Rear Alloy Wheels
        val wheelY = h * 0.69f
        val wheelR = h * 0.145f
        listOf(w * 0.24f, w * 0.76f).forEach { wx ->
            drawCircle(color = Color(0xFF0F172A), radius = wheelR, center = Offset(wx, wheelY))
            drawCircle(color = Color(0xFFCBD5E1), radius = wheelR * 0.56f, center = Offset(wx, wheelY))
            drawCircle(color = trimColor, radius = wheelR * 0.24f, center = Offset(wx, wheelY))
        }
    }
}
