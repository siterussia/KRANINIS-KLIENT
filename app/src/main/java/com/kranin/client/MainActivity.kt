
package com.kranin.client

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090A0E)
private val Panel = Color(0xFF171922)
private val Red = Color(0xFFE53945)
private val White = Color(0xFFF5F5F7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KraninApp()
        }
    }
}

@Composable
fun KraninApp() {
    var serverAddress by remember {
        mutableStateOf("")
    }

    var status by remember {
        mutableStateOf("Ожидание запуска")
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(55.dp))

            Text(
                text = "KRANIN",
                color = White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                text = "ROLEPLAY CLIENT",
                color = Red,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(48.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "ИГРОВОЙ СЕРВЕР",
                        color = White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(15.dp))

                    OutlinedTextField(
                        value = serverAddress,
                        onValueChange = {
                            serverAddress = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text("IP:PORT")
                        },
                        singleLine = true
                    )

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = {
                            status = if (serverAddress.isBlank()) {
                                "Укажи адрес сервера"
                            } else {
                                "Адрес сохранён. Игровой движок ещё не подключён."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "ПРОДОЛЖИТЬ",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = status,
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.weight(1f))

            Text(
                text = "KRANIN CLIENT • VERSION 0.1.0",
                color = Color.Gray,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(15.dp))
        }
    }
}
