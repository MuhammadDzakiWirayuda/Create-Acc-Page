package com.example.createacc


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.createacc.ui.theme.CreateaccTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CreateaccTheme {
                RegistrationScreen()
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    val firstName = rememberSaveable { mutableStateOf("") }
    val lastName = rememberSaveable { mutableStateOf("") }
    val username = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }
    val genderOptions = listOf("Male", "Female")
    val (selectedGender, onGenderSelected) = rememberSaveable { mutableStateOf<String?>(null) }
    val agreedToTerms = rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current

    // Fungsi untuk membersihkan semua input
    val onClearClick: () -> Unit = {
        firstName.value = ""
        lastName.value = ""
        username.value = ""
        password.value = ""
        onGenderSelected(null)
        agreedToTerms.value = false
    }

    // Fungsi untuk tombol submit
    val onSubmitClick: () -> Unit = {
        // Validasi sederhana
        if (firstName.value.isBlank() || username.value.isBlank() || selectedGender == null) {
            Toast.makeText(context, "Please fill all required fields", Toast.LENGTH_SHORT).show()
        } else if (!agreedToTerms.value) {
            Toast.makeText(context, "Please agree to the Terms and Conditions", Toast.LENGTH_SHORT)
                .show()
        } else {
            val message =
                "Submit successful! Name: ${firstName.value}, Username: ${username.value}, Gender: $selectedGender"
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
        }
    }

    // Warna gradien untuk latar belakang
    val lightGradient = Brush.verticalGradient(listOf(Color(0xFFF3E5F5), Color(0xFFE1BEE7)))
    val darkGradient = Brush.verticalGradient(listOf(Color(0xFF4A148C), Color(0xFF311B92)))

    // Latar belakang utama
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isSystemInDarkTheme()) darkGradient else lightGradient)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Judul
            Text("Create Account", fontSize = 28.sp, fontWeight = FontWeight.Bold)

            // Baris untuk Nama Depan dan Nama Belakang
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = firstName.value,
                    onValueChange = { firstName.value = it },
                    label = { Text("First Name") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = lastName.value,
                    onValueChange = { lastName.value = it },
                    label = { Text("Last Name") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            // Input Username
            OutlinedTextField(
                value = username.value,
                onValueChange = { username.value = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Input Password
            OutlinedTextField(
                value = password.value,
                onValueChange = { password.value = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Pilihan Gender
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Gender", fontWeight = FontWeight.Medium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    genderOptions.forEach { text ->
                        Row(
                            Modifier
                                .selectable(
                                    selected = (selectedGender == text),
                                    onClick = { onGenderSelected(text) }
                                )
                                .padding(end = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (selectedGender == text),
                                onClick = { onGenderSelected(text) }
                            )
                            Text(text = text, modifier = Modifier.padding(start = 4.dp))
                        }
                    }
                }
            }

            // Checkbox Persetujuan
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = agreedToTerms.value,
                    onCheckedChange = { agreedToTerms.value = it }
                )
                Text("I agree to the Terms and Conditions.")
            }

            // Tombol Clear dan Submit
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = onClearClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
                ) {
                    Text("Clear")
                }
                Button(
                    onClick = onSubmitClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
                ) {
                    Text("Submit")
                }
            }
        }
    }
}

// Pratinjau untuk Light Mode
@Preview(showBackground = true, name = "Light Mode")
@Composable
fun RegistrationScreenPreviewLight() {
    CreateaccTheme(darkTheme = false) {
        RegistrationScreen()
    }
}

// Pratinjau untuk Dark Mode
@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun RegistrationScreenPreviewDark() {
    CreateaccTheme(darkTheme = true) {
        RegistrationScreen()
    }
}