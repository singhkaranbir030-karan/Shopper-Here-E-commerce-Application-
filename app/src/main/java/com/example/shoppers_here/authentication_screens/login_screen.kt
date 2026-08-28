package com.example.shoppers_here.authentication_screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.shoppers_here.ui.viewmodel.LoginViewModel
//import com.example.shoppers_here.ui.viewmodel.UIState
import com.example.shoppers_here.util.UIState

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val loginState by viewModel.loginState.collectAsState()

    LaunchedEffect(loginState) {
        when (loginState) {
            is UIState.Success -> {
                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                onLoginSuccess()
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Scaffold { padding ->
        // Root container with imePadding to handle keyboard resize
        // verticalScroll allows reaching fields when content is pushed up
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding() 
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Welcome Back",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFDB3022)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Login with your credentials",
                    fontSize = 16.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Username Field
                val isUsernameError = loginState is UIState.Error && 
                        (loginState as UIState.Error).message.contains("Username", ignoreCase = true)
                
                OutlinedTextField(
                    value = username,
                    onValueChange = { 
                        username = it 
                        if (loginState is UIState.Error) viewModel.resetState()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Username") },
                    isError = isUsernameError,
                    supportingText = {
                        if (isUsernameError) {
                            Text(text = (loginState as UIState.Error).message, color = MaterialTheme.colorScheme.error)
                        }
                    },
                    enabled = loginState !is UIState.Loading
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                val isPasswordError = loginState is UIState.Error && 
                        ((loginState as UIState.Error).message.contains("Password", ignoreCase = true) || 
                         (loginState as UIState.Error).message.contains("Invalid", ignoreCase = true))

                OutlinedTextField(
                    value = password,
                    onValueChange = { 
                        password = it 
                        if (loginState is UIState.Error) viewModel.resetState()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Password") },
                    isError = isPasswordError,
                    supportingText = {
                        if (isPasswordError) {
                            Text(text = (loginState as UIState.Error).message, color = MaterialTheme.colorScheme.error)
                        }
                    },
                    enabled = loginState !is UIState.Loading,
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        viewModel.login(username = username, password = password)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDB3022)),
                    shape = RoundedCornerShape(25.dp),
                    enabled = loginState !is UIState.Loading
                ) {
                    if (loginState is UIState.Loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Login", fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row {
                    Text(text = "Don't have an account? ")
                    Text(
                        text = "Register",
                        color = Color(0xFFDB3022),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onNavigateToRegister() }
                    )
                }
            }
        }
    }
}
