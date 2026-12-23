com.evo.launcher.pro
package com.evo.launcher

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val EvoPurple = Color(0xFFBB86FC)
private val EvoDark = Color(0xFF130B1E)

data class EvoMod(
    val name: String,
    val category: String,
    val description: String
)

@Composable
fun ModStore() {
    val mods = listOf(
        EvoMod("Sodium", "Optimization", "Улучшение FPS"),
        EvoMod("Lithium", "Optimization", "Оптимизация игры"),
        EvoMod("FerriteCore", "Optimization", "Снижение потребления RAM"),
        EvoMod("Iris Shaders", "Visuals", "Поддержка шейдеров"),
        EvoMod("Mod Menu", "Utility", "Управление модами"),
        EvoMod("AppleSkin", "Utility", "Информация о еде")
    )

    var search by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EvoDark)
            .padding(16.dp)
    ) {
        Text(
            "EVO MOD STORE",
            color = EvoPurple,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            "Все моды бесплатно",
            color = Color.LightGray
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Поиск модов") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(mods.filter {
                it.name.contains(search, ignoreCase = true) ||
                it.category.contains(search, ignoreCase = true)
            }) { mod ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF29183D)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            mod.name,
                            color = EvoPurple,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            mod.category,
                            color = Color.White
                        )
                        Text(
                            mod.description,
                            color = Color.LightGray
                        )
                    }
                }
            }
        }
    }
}
