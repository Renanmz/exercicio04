package com.atividade1.exercicio04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atividade1.exercicio04.ui.theme.Exercicio04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Exercicio04Theme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        var email = remember { mutableStateOf("") }
        var password = remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Chat",
                tint = Color(0xFF1EB980),
                modifier = Modifier.size(70.dp)
            )

            Text(
                text = "Chat",
                fontSize = 28.sp,
                color = Color(0xFF1EB980)
            )

            Text(
                text = "Simple mobile chat and notes.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(30.dp))

            Row {

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B5998)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Sign in with f")
                }

                Spacer(modifier = Modifier.width(10.dp))

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1DA1F2)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Sign in with t")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("or", color = Color.Gray)

            Spacer(modifier = Modifier.height(10.dp))

            TextField(modifier = Modifier.fillMaxWidth(), value = "Email", onValueChange = {})

            Spacer(modifier = Modifier.height(10.dp))

            TextField(modifier = Modifier.fillMaxWidth(), value = "Password", onValueChange = {})

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1EB980)
                ),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text("Register")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Log in",
                color = Color(0xFF1EB980)
            )

            Text(
                text = "I've forgotten my password",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }


    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Exercicio04Theme {
        MyApp()
    }
}