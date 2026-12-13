package com.example.applicationgestioninventario.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.applicationgestioninventario.R
import com.example.applicationgestioninventario.presentation.navigation.Screen
import com.example.applicationgestioninventario.presentation.viewmodel.LoginViewModel

@Composable
    fun LoginScreen(
    navController: NavController,
    loginViewModel: LoginViewModel = viewModel()
    ){
        val username by loginViewModel.username.collectAsState()
        val password by loginViewModel.password.collectAsState()
    Scaffold{innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.gextionator),
                contentDescription = "Logo Gextioner",
                modifier = Modifier.size(140.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = username,
                onValueChange = {loginViewModel.setUsername(it)},
                label = { Text("Correo electronico") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {loginViewModel.setPassword(it)},
                label = {Text("Contraseña")},
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                OutlinedButton(
                    onClick = {loginViewModel.clear()}
                ) {
                    Text("Limpiar")
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = {},
                    enabled = username.isNotBlank() && password.isNotBlank()
                ) {
                    Text("Aceptar")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(
                onClick = {navController.navigate(Screen.Register.route)}
            ) { Text("¿No tienes cuenta?")}
        } }
    }
