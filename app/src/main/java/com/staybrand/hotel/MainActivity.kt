package com.staybrand.hotel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF18251F)
private val Gold = Color(0xFFC5A46D)
private val Cream = Color(0xFFF7F4EE)
private val Muted = Color(0xFF77766F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StayBrandApp() }
    }
}

@Composable
fun StayBrandApp() {
    var page by remember { mutableStateOf("Home") }
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Ink, secondary = Gold, background = Cream,
            surface = Color.White, onPrimary = Color.White
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "Rooms", "Enquiry").forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = {
                                Icon(
                                    when (item) {
                                        "Rooms" -> Icons.Default.Bed
                                        "Enquiry" -> Icons.Default.Phone
                                        else -> Icons.Default.Hotel
                                    }, contentDescription = item
                                )
                            },
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            when (page) {
                "Rooms" -> RoomsScreen(Modifier.padding(padding))
                "Enquiry" -> EnquiryScreen(Modifier.padding(padding))
                else -> HomeScreen(
                    Modifier.padding(padding),
                    onRooms = { page = "Rooms" },
                    onEnquiry = { page = "Enquiry" }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onRooms: () -> Unit, onEnquiry: () -> Unit) {
    LazyColumn(modifier.fillMaxSize()) {
        item {
            Column(Modifier.fillMaxWidth().background(Ink).padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Menu, null, tint = Gold)
                    Spacer(Modifier.width(10.dp))
                    Text("STAYBRAND", color = Gold, fontSize = 14.sp, letterSpacing = 3.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(38.dp))
                Text("A stay beyond
the ordinary.", color = Color.White, fontSize = 34.sp, lineHeight = 40.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(12.dp))
                Text("Thoughtful hospitality. Timeless comfort.", color = Color(0xFFD9D5CB), fontSize = 15.sp)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onEnquiry, colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink), shape = RoundedCornerShape(8.dp)) {
                    Text("ENQUIRE NOW", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, null)
                }
                Spacer(Modifier.height(12.dp))
                Text("LUXURY • COMFORT • EXPERIENCE", color = Gold, fontSize = 10.sp, letterSpacing = 2.sp)
            }
        }
        item {
            Column(Modifier.padding(20.dp)) {
                Text("WELCOME TO STAYBRAND", color = Gold, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Your perfect getaway begins here.", color = Ink, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Discover elegant spaces, warm service and memorable moments. Explore our rooms and send a booking enquiry in just a few steps.", color = Muted, lineHeight = 22.sp)
                Spacer(Modifier.height(18.dp))
                FeatureCard(Icons.Default.Bed, "Beautiful rooms", "Comfortable spaces designed for a relaxing stay.")
                FeatureCard(Icons.Default.Spa, "Thoughtful experiences", "Enjoy hospitality with attention to every detail.")
                FeatureCard(Icons.Default.LocationOn, "A convenient stay", "A welcoming base for your next visit.")
                Spacer(Modifier.height(12.dp))
                OutlinedButton(onClick = onRooms, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp)) {
                    Text("EXPLORE ROOMS")
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Default.ArrowForward, null)
                }
            }
        }
    }
}

@Composable
fun FeatureCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, body: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(46.dp).background(Color(0xFFEAE3D6), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = Ink)
        }
        Spacer(Modifier.width(14.dp))
        Column {
            Text(title, color = Ink, fontWeight = FontWeight.SemiBold)
            Text(body, color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
fun RoomsScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("OUR ACCOMMODATION", color = Gold, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Rooms & Suites", color = Ink, fontSize = 30.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("Find the space that feels just right for your stay.", color = Muted)
        Spacer(Modifier.height(20.dp))
        RoomCard("Deluxe Room", "A refined room with all the essentials for a restful stay.")
        RoomCard("Premium Room", "Extra space and thoughtful details for added comfort.")
        RoomCard("Luxury Suite", "An elevated stay with generous space and elegant touches.")
    }
}

@Composable
fun RoomCard(title: String, description: String) {
    Card(Modifier.fillMaxWidth().padding(bottom = 14.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(18.dp)) {
            Box(Modifier.fillMaxWidth().height(105.dp).background(Color(0xFFE7E0D4), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Bed, null, tint = Gold, modifier = Modifier.size(42.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(title, color = Ink, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
fun EnquiryScreen(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var checkIn by remember { mutableStateOf("") }
    var checkOut by remember { mutableStateOf("") }
    var guests by remember { mutableStateOf("2") }
    var message by remember { mutableStateOf("") }

    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("PLAN YOUR STAY", color = Gold, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Booking enquiry", color = Ink, fontSize = 30.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("Share your details and the hotel team can get back to you.", color = Muted)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Phone number") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(checkIn, { checkIn = it }, label = { Text("Check-in date") }, placeholder = { Text("DD/MM/YYYY") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(checkOut, { checkOut = it }, label = { Text("Check-out date") }, placeholder = { Text("DD/MM/YYYY") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(guests, { guests = it }, label = { Text("Number of guests") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(message, { message = it }, label = { Text("Additional message (optional)") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
        Spacer(Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEAE3D6))) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, null, tint = Ink)
                Spacer(Modifier.width(10.dp))
                Text("This is an enquiry demo. Connect the hotel's phone or booking system before accepting real bookings.", color = Ink, fontSize = 12.sp)
            }
        }
    }
}
