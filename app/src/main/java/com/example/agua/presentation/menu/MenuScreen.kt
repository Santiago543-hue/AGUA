package com.example.agua.presentation.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@Composable


fun MenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
            .statusBarsPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick={
                navController.navigate("agua")

            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("   CONSUMO DE AGUA   ")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick={
                navController.navigate("actividad")

            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("   REGISTRO ACTIVIDAD FÍSICA   ")
        }
        Spacer(modifier = Modifier.height(16.dp))


        Button(
            onClick={
                navController.navigate("autos")

            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("   CATÁLOGO DE AUTOS   ")
        }
        Spacer(modifier = Modifier.height(16.dp))




    }
}