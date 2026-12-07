package com.novimotion.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

private val Bg = Color(0xFF09090D)
private val Panel = Color(0xFF17171F)
private val Purple = Color(0xFF9B7BFF)
private val Muted = Color(0xFF9B98A8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NoviMotionApp() }
    }
}

@Composable
fun NoviMotionApp() {
    var signedIn by remember { mutableStateOf(false) }
    var accountEmail by remember { mutableStateOf("") }
    var credits by remember { mutableIntStateOf(25) }
    var page by remember { mutableStateOf("Home") }
    var selectedTool by remember { mutableStateOf("Edit") }
    var projectName by remember { mutableStateOf("Untitled project") }
    var videoUri by remember { mutableStateOf<android.net.Uri?>(null) }
    var showNew by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) {
        videoUri = it
        if (it != null) page = "Editor"
    }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            if (!signedIn) {
                LoginScreen(onSignIn = { email -> accountEmail = email; signedIn = true })
            } else when (page) {
                "Editor" -> EditorScreen(projectName, videoUri, onBack = { page = "Home" },
                    onImport = { picker.launch(arrayOf("video/*", "image/*", "audio/*")) },
                    selectedTool = selectedTool, onTool = { selectedTool = it })
                "Presets" -> PresetsScreen(onBack = { page = "Home" })
                "Subscription" -> SubscriptionScreen(onBack = { page = "Home" })
                else -> HomeScreen(
                    email = accountEmail,
                    credits = credits,
                    onSignOut = { signedIn = false; accountEmail = "" },
                    onSubscription = { page = "Subscription" },
                    onNew = { showNew = true },
                    onImport = { picker.launch(arrayOf("video/*", "image/*", "audio/*")) },
                    onPresets = { page = "Presets" },
                    onOpen = { projectName = it; page = "Editor" }
                )
            }
            if (showNew) {
                var name by remember { mutableStateOf("My first edit") }
                AlertDialog(
                    onDismissRequest = { showNew = false },
                    title = { Text("New project") },
                    text = { OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Project name") }) },
                    confirmButton = { TextButton(onClick = { projectName = name.ifBlank { "Untitled project" }; showNew = false; page = "Editor" }) { Text("Create") } },
                    dismissButton = { TextButton(onClick = { showNew = false }) { Text("Cancel") } },
                    containerColor = Panel
                )
            }
        }
    }
}


@Composable
fun LoginScreen(onSignIn: (String) -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(Bg).padding(24.dp),
        verticalArrangement = Arrangement.Center) {
        Text("NOVIMOTION", color = Purple, fontSize = 12.sp, letterSpacing = 4.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("Sign in to your studio", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("A professional motion workspace.", color = Muted)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(value = email, onValueChange = { email = it },
            label = { Text("Email") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = password, onValueChange = { password = it },
            label = { Text("Password") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Button(onClick = { if (email.contains("@") && password.isNotBlank()) onSignIn(email.trim()) },
            modifier = Modifier.fillMaxWidth()) { Text("Sign in") }
        Text("Prototype sign-in only. Connect a secure authentication provider before publishing.",
            color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 12.dp))
    }
}

@Composable
fun SubscriptionScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Bg).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            Text("Membership", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(18.dp))
        Text("Free membership", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("25 starter credits", color = Purple)
        Spacer(Modifier.height(18.dp))
        Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(18.dp)) {
            Text("NoviMotion Plus", fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text("50 credits each month", color = Purple, fontSize = 17.sp)
            Text("Subscription purchase will be enabled through official Google Play Billing after product setup.",
                color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(12.dp))
            Button(onClick = { }, enabled = false, modifier = Modifier.fillMaxWidth()) {
                Text("Subscriptions coming soon")
            }
        }
        Spacer(Modifier.height(14.dp))
        Text("Credits and subscription balances are currently display-only demo values. No payment is taken and monthly credits are not automatically issued yet.",
            color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun HomeScreen(email: String, credits: Int, onSignOut: () -> Unit, onSubscription: () -> Unit,
               onNew: () -> Unit, onImport: () -> Unit, onPresets: () -> Unit, onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).background(Purple, RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                Text("N", fontSize = 25.sp, fontWeight = FontWeight.Black, color = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Column { Text("NoviMotion", fontSize = 21.sp, fontWeight = FontWeight.Bold); Text("STUDIO", color = Purple, letterSpacing = 3.sp, fontSize = 10.sp) }
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.Settings, null, tint = Muted)
        }
        Spacer(Modifier.height(18.dp))
        Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(email, fontSize = 12.sp, color = Muted)
                Text("$credits credits", fontWeight = FontWeight.Bold, color = Purple)
            }
            TextButton(onClick = onSubscription) { Text("Get 50/month", color = Purple) }
            TextButton(onClick = onSignOut) { Text("Sign out", color = Muted) }
        }
        Spacer(Modifier.height(18.dp))
        Text("Create something\\nthat moves.", fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Your mobile motion studio.", color = Muted)
        Spacer(Modifier.height(22.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ActionCard("New project", Icons.Default.Add, Modifier.weight(1f), onNew)
            ActionCard("Import media", Icons.Default.FileOpen, Modifier.weight(1f), onImport)
        }
        Spacer(Modifier.height(28.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Explore presets", fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onPresets) { Text("See all", color = Purple) }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(listOf("AM Motion", "AE Style", "Velocity", "Dream Glow", "Retro Film")) { name ->
                Column(Modifier.width(132.dp).background(Panel, RoundedCornerShape(16.dp)).clickable { onPresets() }.padding(14.dp)) {
                    Box(Modifier.fillMaxWidth().height(78.dp).background(Color(0xFF29213D), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.AutoAwesome, null, tint = Purple, modifier = Modifier.size(30.dp))
                    }
                    Spacer(Modifier.height(9.dp)); Text(name, fontWeight = FontWeight.Medium)
                    Text("Motion preset", color = Muted, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(28.dp))
        Text("Recent projects", fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        listOf("City montage", "Summer recap", "Untitled project").forEach {
            Row(Modifier.fillMaxWidth().padding(vertical = 7.dp).background(Panel, RoundedCornerShape(14.dp)).clickable { onOpen(it) }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Movie, null, tint = Purple)
                Spacer(Modifier.width(12.dp))
                Column { Text(it); Text("Open project", color = Muted, fontSize = 12.sp) }
                Spacer(Modifier.weight(1f)); Icon(Icons.Default.ChevronRight, null, tint = Muted)
            }
        }
        Spacer(Modifier.height(30.dp))
        Text("NoviMotion Studio • Early preview", color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun ActionCard(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Column(modifier.background(Panel, RoundedCornerShape(16.dp)).clickable { onClick() }.padding(16.dp)) {
        Icon(icon, null, tint = Purple, modifier = Modifier.size(25.dp))
        Spacer(Modifier.height(18.dp)); Text(label, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun EditorScreen(name: String, uri: android.net.Uri?, onBack: () -> Unit, onImport: () -> Unit, selectedTool: String, onTool: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            Text(name, Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
            Text("1080p", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.width(8.dp))
            Button(onClick = { }) { Text("Export") }
        }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.fillMaxWidth().weight(1f).background(Color(0xFF20202B), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
            if (uri == null) Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AddToPhotos, null, tint = Purple, modifier = Modifier.size(42.dp))
                Spacer(Modifier.height(8.dp)); Text("Import media to start", color = Muted)
                TextButton(onClick = onImport) { Text("Choose media", color = Purple) }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Movie, null, tint = Purple, modifier = Modifier.size(48.dp))
                    Text("Media added", color = Color.White)
                    Text(uri.lastPathSegment ?: "Selected file", color = Muted, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("00:00", color = Muted, fontSize = 12.sp); Spacer(Modifier.weight(1f)); Icon(Icons.Default.PlayArrow, null, tint = Color.White); Spacer(Modifier.weight(1f)); Text("00:15", color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.height(12.dp))
        Text("TIMELINE", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
        repeat(3) { i ->
            Row(Modifier.fillMaxWidth().padding(top = 8.dp).height(42.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(listOf("V1", "V2", "A1")[i], color = Muted, modifier = Modifier.width(30.dp), fontSize = 11.sp)
                Box(Modifier.fillMaxSize().background(if (i == 0 && uri != null) Color(0xFF514080) else Panel, RoundedCornerShape(8.dp)).clickable { if (i == 0) onImport() }, contentAlignment = Alignment.CenterStart) {
                    Text(if (i == 0 && uri != null) "  Selected media clip" else listOf("  + Add video", "  + Add overlay", "  + Add audio")[i], color = if (i == 0 && uri != null) Color.White else Muted, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        val tools = listOf("Edit", "Audio", "Text", "Overlay", "Effects", "Keyframes", "Color", "Mask")
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            tools.forEach { tool ->
                FilterChip(selected = selectedTool == tool, onClick = { onTool(tool) }, label = { Text(tool) })
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("$selectedTool tools", fontWeight = FontWeight.SemiBold)
        Text(when(selectedTool) {
            "Keyframes" -> "Animate position, scale, rotation and opacity over time."
            "Effects" -> "Browse glow, blur, shake, chromatic, film and stylized effects."
            "Text" -> "Add titles, captions, typography and sticker layers."
            "Audio" -> "Add music, voiceover and sound effects."
            "Mask" -> "Shape layers with masks and blend modes."
            else -> "Select a clip or add media to see editing controls."
        }, color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun PresetsScreen(onBack: () -> Unit) {
    val categories = listOf("All", "AM", "AE", "Node Video", "Velocity", "Glitch", "Cinematic", "Retro")
    var selected by remember { mutableStateOf("All") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            Text("Preset library", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        Text("Original preset concepts and editable looks", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { FilterChip(selected == it, { selected = it }, label = { Text(it) }) }
        }
        Spacer(Modifier.height(14.dp))
        val presets = listOf("Soft Glow", "Velocity Pulse", "Dream Blur", "Chromatic Shift", "Film Dust", "Neon Trails", "Clean Zoom", "Prism Split", "Moody Cinema", "Flash Frame", "Analog Fade", "Motion Echo")
        Column(Modifier.verticalScroll(rememberScrollState())) {
            presets.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(bottom = 10.dp)) {
                    row.forEach { p ->
                        Column(Modifier.weight(1f).background(Panel, RoundedCornerShape(14.dp)).padding(12.dp)) {
                            Box(Modifier.fillMaxWidth().height(100.dp).background(Color(0xFF302448), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.AutoAwesome, null, tint = Purple, modifier = Modifier.size(32.dp))
                            }
                            Spacer(Modifier.height(8.dp)); Text(p, fontWeight = FontWeight.Medium)
                            Text("Customizable • Preview concept", color = Muted, fontSize = 10.sp)
                        }
                    }
                }
            }
        }
    }
}
