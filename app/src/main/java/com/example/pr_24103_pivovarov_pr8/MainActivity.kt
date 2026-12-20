package com.example.pr_24103_pivovarov_pr8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pr_24103_pivovarov_pr8.ui.theme.Pr_24103_pivovarov_pr8Theme
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pr_24103_pivovarov_pr8Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DateTimeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DateTimeScreen(modifier: Modifier = Modifier) {
    // Состояние для хранения текущего времени
    var currentTime by remember { mutableStateOf(LocalDateTime.now()) }

    // Эффект для обновления времени каждую секунду (реальное время)
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            currentTime = LocalDateTime.now()
        }
    }

    // Форматирование времени: ЧЧ:ММ:СС (два знака с разделителями)
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
    val formattedTime = currentTime.format(timeFormatter)

    // Форматирование даты: день, полное название месяца, год (4 знака)
    val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))
    val formattedDate = currentTime.format(dateFormatter)

    // Размещение элементов на одном экране
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Элемент часов
        Text(
            text = formattedTime,
            fontSize = 48.sp,
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary // Используем цвет из темы
        )

        // Элемент даты
        Text(
            text = formattedDate,
            fontSize = 24.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(top = 16.dp),
            color = MaterialTheme.colorScheme.secondary // Используем цвет из темы
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DateTimeScreenPreview() {
    Pr_24103_pivovarov_pr8Theme {
        DateTimeScreen()
    }
}