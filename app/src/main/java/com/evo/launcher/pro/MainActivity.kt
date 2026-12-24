
package com.evo.launcher.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Purple = Color(0xFFBB86FC)
private val Dark = Color(0xFF100817)
private val Panel = Color(0xFF251532)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Purple,
                    background = Dark,
                    surface = Panel
                )
            ) {
                EvoApp()
            }
        }
    }
}

@Composable
fun EvoApp() {
    var page by remember { mutableStateOf("HOME") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF301344), Dark, Color(0xFF09050E))
                )
            )
            .padding(16.dp)
    ) {
        Text(
            "EVO LAUNCHER PRO",
            color = Purple,
            style = MaterialTheme.typography.headlineSmall
        )

        Text("FREE PURPLE EDITION", color = Color.LightGray)

        Spacer(Modifier.height(20.dp))

        when (page) {
            "HOME" -> HomePage()
            "VISUALS" -> VisualPage()
            "STORE" -> ModStore()
            "SETTINGS" -> SettingsPage()
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("HOME", "VISUALS", "STORE", "SETTINGS").forEach {
                item ->
                TextButton(onClick = { page = item }) {
                    Text(
                        item,
                        color = if (page == item) Purple else Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun HomePage() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "WELCOME TO EVO",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )
        Text("Minecraft Java Launcher", color = Purple)

        Card(
            colors = CardDefaults.cardColors(containerColor = Panel)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("EVO PULSE", color = Purple)
                Text(
                    "Your purple gaming experience",
                    color = Color.White
                )
                Text("GAME ENGINE COMING SOON", color = Purple)
            }
        }
    }
}

@Composable
fun VisualPage() {
    val effects = listOf(
        "Hit Particles",
        "Target HUD",
        "Damage Numbers",
        "Motion Trails",
        "Custom Crosshair",
        "Galaxy Particles"
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("EVO PULSE VISUALS", color = Purple)

        effects.forEach { effect ->
            var enabled by remember { mutableStateOf(true) }
            Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                Row(
                    Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(effect, color = Color.White)
                    Switch(enabled, { enabled = it })
                }
            }
        }
    }
}

@Composable
fun ModStore() {
    val mods = listOf(
        "Sodium" to "Улучшение FPS",
        "Lithium" to "Оптимизация Minecraft",
        "FerriteCore" to "Экономия оперативной памяти",
        "Iris Shaders" to "Поддержка шейдеров",
        "Mod Menu" to "Управление модами",
        "AppleSkin" to "Информация о еде"
    )

    var search by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            "EVO MOD STORE",
            color = Purple,
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Все моды бесплатно", color = Color.LightGray)

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Поиск модов") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(mods.filter {
                it.first.contains(search, ignoreCase = true)
            }) { mod ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Panel
                    )
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            mod.first,
                            color = Purple,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(mod.second, color = Color.White)
                        Text("Каталог · Бесплатно", color = Color.LightGray)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsPage() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("EVO SETTINGS", color = Purple)
        Text("Version: 3.0", color = Color.White)
        Text("Edition: FREE", color = Color.White)
        Text("Theme: Purple Neon", color = Color.White)
        Text("Device profile: 4 GB RAM", color = Color.White)
    }
}

