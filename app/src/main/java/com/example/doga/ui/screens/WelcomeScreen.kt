package com.example.doga.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.doga.data.UserRepository

@Composable
fun WelcomeScreen(email: String, navController: NavController) {
    val context = LocalContext.current
    var visible by remember {mutableStateOf(false)}

    LaunchedEffect(Unit) {
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.TopStart,
    ){
        Column()
        {
            Spacer(Modifier.height(60.dp))
            Text("Habbit Tracker",
                style = typography.headlineMedium)
            Spacer(Modifier.height(20.dp))
            AnimatedVisibility(visible) {
                Text("$email",
                    style = typography.bodyLarge)
            }


            Button(onClick = {
                UserRepository.setRememberMe(context, false)
                navController.navigate("login"){
                    popUpTo("welcome/{email}") {
                        inclusive = true
                    }
                }
            }) {
                Text("Kijelentkezés")
            }
        }
    }

}
