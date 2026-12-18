package uk.co.terminalride.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uk.co.terminalride.app.data.TerminalRideRepository
import uk.co.terminalride.app.ui.components.DeparturesTopBar
import uk.co.terminalride.app.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SupportScreen() {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Booking enquiry") }
    var message by remember { mutableStateOf("") }
    var sentNotice by remember { mutableStateOf<String?>(null) }
    var expandedFaqIndex by remember { mutableStateOf<Int?>(0) }
    var selectedPolicyTab by remember { mutableStateOf(0) }
    val subjects = listOf("Booking enquiry", "Corporate account", "Lost property", "Feedback", "Other")
    val policyTabs = listOf("Terms", "Cancellation", "Privacy")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DeparturesTopBar(subtitle = "24/7 DISPATCH & SUPPORT")

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Direct Contact Actions
            item {
                Surface(
                    color = Ink,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, LineInk)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("24/7 Dispatch Desk", color = Amber, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        Text(
                            text = "Dispatch: ${TerminalRideRepository.DISPATCH_HOURS}\nOffice: ${TerminalRideRepository.OFFICE_HOURS}",
                            color = TextOnInkMuted,
                            fontSize = 12.sp
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(TerminalRideRepository.PHONE_TEL)))
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Amber, contentColor = Ink),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Call, null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Call Now", fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = {
                                    context.startActivity(
                                        Intent(
                                            Intent.ACTION_VIEW,
                                            Uri.parse("${TerminalRideRepository.WHATSAPP_BASE}?text=${Uri.encode("Hi! I want to book a ride")}")
                                        )
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen, contentColor = Ink),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("WhatsApp", fontWeight = FontWeight.Bold)
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${TerminalRideRepository.EMAIL_SUPPORT}")))
                            },
                            border = BorderStroke(1.dp, LineInk),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Email, null, tint = TextOnInk, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(TerminalRideRepository.EMAIL_SUPPORT, color = TextOnInk)
                        }
                    }
                }
            }

            // Head Office
            item {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Line)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Icon(Icons.Default.LocationOn, null, tint = Teal)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("Head Office", fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text(TerminalRideRepository.HEAD_OFFICE, color = TextMuted, fontSize = 13.sp)
                        }
                    }
                }
            }

            // Interactive FAQ Accordion (fixing the empty FAQ rows on contact.html)
            item {
                Text(
                    text = "FREQUENTLY ASKED QUESTIONS",
                    color = TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp
                )
            }

            itemsIndexed(TerminalRideRepository.faqs) { index, faq ->
                val isExpanded = expandedFaqIndex == index
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, if (isExpanded) Teal else Line),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedFaqIndex = if (isExpanded) null else index }
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = faq.question,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = TextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null,
                                tint = Teal
                            )
                        }
                        AnimatedVisibility(visible = isExpanded) {
                            Text(
                                text = faq.answer,
                                color = TextMuted,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            }

            // Contact Form
            item {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Line)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Send an Enquiry", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it; sentNotice = null },
                            label = { Text("Full name *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = phone,
                            onValueChange = { phone = it },
                            label = { Text("Phone number") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it; sentNotice = null },
                            label = { Text("Email address *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text("Subject", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextMuted)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            subjects.forEach { s ->
                                FilterChip(
                                    selected = subject == s,
                                    onClick = { subject = s },
                                    label = { Text(s, fontSize = 11.sp) }
                                )
                            }
                        }
                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it; sentNotice = null },
                            label = { Text("Message *") },
                            minLines = 3,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (sentNotice != null) {
                            Text(
                                text = sentNotice!!,
                                color = if (sentNotice!!.startsWith("Please")) DangerRed else Teal,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Button(
                            onClick = {
                                if (name.isBlank() || !email.contains("@") || message.isBlank()) {
                                    sentNotice = "Please fill in your name, valid email, and message."
                                } else {
                                    sentNotice = "Opening your email app to send to ${TerminalRideRepository.EMAIL_SUPPORT}."
                                    val mailIntent = Intent(Intent.ACTION_SENDTO).apply {
                                        data = Uri.parse("mailto:${TerminalRideRepository.EMAIL_SUPPORT}")
                                        putExtra(Intent.EXTRA_SUBJECT, "[$subject] from $name")
                                        putExtra(Intent.EXTRA_TEXT, "Name: $name\nPhone: $phone\nEmail: $email\n\n$message")
                                    }
                                    context.startActivity(mailIntent)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Ink, contentColor = Amber),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Send Enquiry", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Interactive Legal & Policy Tabs (fixing dead # footer links)
            item {
                Surface(
                    color = PaperRaised,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Line)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Terms, Cancellation & Privacy", fontWeight = FontWeight.Bold, color = TextPrimary)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            policyTabs.forEachIndexed { idx, label ->
                                FilterChip(
                                    selected = selectedPolicyTab == idx,
                                    onClick = { selectedPolicyTab = idx },
                                    label = { Text(label, fontSize = 12.sp) }
                                )
                            }
                        }
                        val policyBody = when (selectedPolicyTab) {
                            0 -> "• Advance notice: 2 hours recommended for local trips, 24 hours for airport transfers.\n• Payment: Due upon completion of the journey (cash or major credit/debit cards).\n• Coverage: Licensed & insured private hire across the UK."
                            1 -> "• Free cancellation up to 1 hour before scheduled pickup.\n• Cancellations within 1 hour of pickup may incur a 50% charge.\n• No-shows after a 15-minute grace period are charged the full fare."
                            else -> "• Your journey and personal details are handled with strict care.\n• No payment card details are stored.\n• Contact ${TerminalRideRepository.EMAIL_SUPPORT} or ${TerminalRideRepository.EMAIL_INFO} for data requests."
                        }
                        Text(policyBody, color = TextMuted, fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
