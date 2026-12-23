
package com.evo.launcher.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Purple = Color(0xFFAB64FF)
private val Dark = Color(0xFF100817)
private val Panel = Color(0xFF251532)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EvoApp()
        }
    }
}

@Composable
fun EvoApp() {
    var page by remember { mutableStateOf("HOME") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Dark,
            surface = Panel
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF301344),
                            Dark,
                            Color(0xFF09050E)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Text(
                "EVO LAUNCHER PRO",
                color = Purple,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                "FREE PURPLE EDITION",
                color = Color.LightGray
            )

            Spacer(Modifier.height(35.dp))

                        when (page) {
                "HOME" -> HomePage()
                "VISUALS" -> VisualPage()
                "SETTINGS" -> SettingsPage()
            }

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                listOf("HOME", "VISUALS", "STORE", "SETTINGS")
                    .forEach { item ->
                        TextButton(
                            onClick = { page = item }
                        ) {
                            Text(
                                item,
                                color = if (page == item)
                                    Purple else Color.White
                            )
                        }
                    }
            }
        }
    }
}

@Composable
fun HomePage() {
    Column(
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(25.dp))

        Text(
            "WELCOME TO EVO",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            "Minecraft Java Launcher",
            color = Purple
        )

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Panel
            ),
            shape = RoundedCornerShape(22.dp)
        ) {
            Column(
                Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "EVO PULSE",
                    color = Purple,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    "Your purple gaming experience",
                    color = Color.LightGray
                )

                Spacer(Modifier.height(15.dp))

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text("GAME ENGINE COMING SOON")
                }
            }
        }
    }
}

@Composable
fun VisualPage() {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "EVO PULSE VISUALS",
            color = Purple,
            style = MaterialTheme.typography.titleLarge
        )

        listOf(
            "Hit Particles",
            "Target HUD",
            "Damage Numbers",
            "Motion Trails",
            "Custom Crosshair",
            "Galaxy Particles"
        ).forEach { name ->
            var enabled by remember {
                mutableStateOf(true)
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                )
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement =
                        Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(name, color = Color.White)
                    Switch(
                        checked = enabled,
                        onCheckedChange = { enabled = it }
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsPage() {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "EVO SETTINGS",
            color = Purple,
            style = MaterialTheme.typography.titleLarge
        )

        Text("Version: 1.0", color = Color.White)
        Text("Edition: FREE", color = Color.White)
        Text("Theme: Purple Neon", color = Color.White)
        Text("Device profile: 4 GB RAM", color = Color.White)
    }
}
