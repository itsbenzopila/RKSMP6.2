package com.example.nobel.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.nobel.domain.model.NobelPrize
import com.example.nobel.presentation.model.ScreenState
import com.example.nobel.presentation.model.NobelStateHolder
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaureatesListScreen(
    stateHolder: NobelStateHolder,
    onPrizeClick: (NobelPrize) -> Unit
) {
    val categories = listOf("All", "physics", "chemistry", "literature", "peace", "medicine", "economics")
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Нобелевские премии") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = stateHolder.yearFilter.value,
                    onValueChange = { stateHolder.yearFilter.value = it },
                    label = { Text("Год") },
                    modifier = Modifier.weight(1f)
                )

                Box(modifier = Modifier.weight(1.5f)) {
                    OutlinedButton(
                        onClick = { expanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stateHolder.categoryFilter.value.uppercase())
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        categories.forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(cat.uppercase()) },
                                onClick = {
                                    stateHolder.categoryFilter.value = cat
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Button(onClick = { stateHolder.loadPrizes() }) {
                    Text("Фильтр")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Отрисовка состояний
            when (val currentState = stateHolder.state.value) {
                is ScreenState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is ScreenState.Success -> {
                    if (currentState.data.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Ничего не найдено")
                        }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(currentState.data) { prize ->
                                PrizeCard(prize = prize, onClick = { onPrizeClick(prize) })
                            }
                        }
                    }
                }
                is ScreenState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(currentState.message, color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { stateHolder.loadPrizes() }) {
                            Text("Повторить")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrizeCard(prize: NobelPrize, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "${prize.year} — ${prize.category.uppercase()}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))

            val names = prize.laureates.joinToString(", ") { it.fullName }
            Text(text = names.ifEmpty { "No laureates detailed" }, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(4.dp))

            val motivation = prize.laureates.firstOrNull()?.motivation ?: ""
            Text(
                text = motivation,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}