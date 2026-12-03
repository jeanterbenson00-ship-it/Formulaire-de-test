
package com.example.instest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =====================================
// COULEURS DE L'APPLICATION
// =====================================

private val Flamme = Color(0xFFF4511E)
private val BleuRoi = Color(0xFF2447D8)
private val BleuNuit = Color(0xFF172554)
private val Fond = Color(0xFFF5F7FC)
private val Gris = Color(0xFF64748B)
private val Bordure = Color(0xFFE2E8F0)

// =====================================
// MAIN ACTIVITY
// =====================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme {
                RegistrationScreen()
            }
        }
    }
}

// =====================================
// THEME
// =====================================

@Composable
fun AppTheme(content: @Composable () -> Unit) {

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = BleuRoi,
            secondary = Flamme,
            background = Fond,
            surface = Color.White
        ),
        content = content
    )
}

// =====================================
// ECRAN PRINCIPAL
// =====================================

@Composable
fun RegistrationScreen() {

    var nom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telephone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var showPassword by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") }
    var success by remember { mutableStateOf(false) }

    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fond)
            .verticalScroll(scroll)
    ) {

        // =================================
        // HEADER
        // =================================

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            BleuNuit,
                            BleuRoi
                        )
                    )
                )
                .padding(
                    horizontal = 25.dp,
                    vertical = 38.dp
                )
        ) {

            Column(
                verticalArrangement = Arrangement.spacedBy(17.dp)
            ) {

                // NOM DE L'APPLICATION

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = "INSTEST",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 24.sp,
                        letterSpacing = 2.sp
                    )

                    Text(
                        text = "PLATEFORME DIGITALE",
                        color = Color(0xFFCAD5FF),
                        fontSize = 10.sp,
                        letterSpacing = 1.5.sp
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                // TITRE

                Text(
                    text = "Bienvenue parmi nous.",
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Créez votre compte et profitez de votre espace personnel.",
                    color = Color(0xFFDCE5FF),
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )

                // INDICATEUR DECORATIF

                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .background(
                                Flamme,
                                CircleShape
                            )
                    )

                    Box(
                        modifier = Modifier
                            .width(18.dp)
                            .height(4.dp)
                            .background(
                                Color.White.copy(alpha = 0.4f),
                                CircleShape
                            )
                    )
                }
            }
        }

        // =================================
        // FORMULAIRE
        // =================================

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .offset(y = (-24).dp),

            shape = RoundedCornerShape(25.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 5.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(22.dp),

                verticalArrangement = Arrangement.spacedBy(17.dp)
            ) {

                // TITRE DU FORMULAIRE

                Column(
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Text(
                        text = "Créer un compte",
                        color = BleuNuit,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Complétez vos informations personnelles.",
                        color = Gris,
                        fontSize = 12.sp
                    )
                }

                HorizontalDivider(
                    color = Bordure
                )

                // SECTION 1

                Text(
                    text = "01  INFORMATIONS PERSONNELLES",
                    color = BleuRoi,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    letterSpacing = 0.7.sp
                )

                // NOM COMPLET

                CustomField(
                    label = "Nom complet",
                    value = nom,
                    placeholder = "Entrez votre nom complet",
                    onChange = {
                        nom = it
                        error = ""
                        success = false
                    }
                )

                // EMAIL

                CustomField(
                    label = "Adresse e-mail",
                    value = email,
                    placeholder = "exemple@email.com",
                    keyboard = KeyboardType.Email,
                    onChange = {
                        email = it
                        error = ""
                        success = false
                    }
                )

                // TELEPHONE

                CustomField(
                    label = "Téléphone",
                    value = telephone,
                    placeholder = "+509 0000 0000",
                    keyboard = KeyboardType.Phone,
                    onChange = {
                        telephone = it
                        error = ""
                        success = false
                    }
                )

                HorizontalDivider(
                    color = Bordure
                )

                // SECTION 2

                Text(
                    text = "02  SÉCURITÉ DU COMPTE",
                    color = BleuRoi,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    letterSpacing = 0.7.sp
                )

                // MOT DE PASSE

                CustomField(
                    label = "Mot de passe",
                    value = password,
                    placeholder = "Minimum 6 caractères",
                    keyboard = KeyboardType.Password,
                    visual = true,
                    showPassword = showPassword,
                    onTogglePassword = {
                        showPassword = !showPassword
                    },
                    onChange = {
                        password = it
                        error = ""
                        success = false
                    }
                )

                // MESSAGE D'ERREUR

                if (error.isNotEmpty()) {

                    Text(
                        text = error,
                        color = Color(0xFFDC2626),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // MESSAGE DE SUCCES

                if (success) {

                    Text(
                        text = "Votre formulaire a été validé avec succès !",
                        color = Color(0xFF15803D),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }

                // BOUTON D'INSCRIPTION

                Button(
                    onClick = {

                        when {

                            nom.isBlank() -> {
                                error = "Veuillez entrer votre nom."
                                success = false
                            }

                            !android.util.Patterns.EMAIL_ADDRESS
                                .matcher(email.trim())
                                .matches() -> {

                                error = "Veuillez entrer une adresse e-mail valide."
                                success = false
                            }

                            telephone.isBlank() -> {
                                error = "Veuillez entrer votre numéro de téléphone."
                                success = false
                            }

                            password.length < 6 -> {
                                error = "Le mot de passe doit contenir au moins 6 caractères."
                                success = false
                            }

                            else -> {
                                error = ""
                                success = true
                            }
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(57.dp),

                    shape = RoundedCornerShape(15.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Flamme,
                        contentColor = Color.White
                    )
                ) {

                    Text(
                        text = "CRÉER MON COMPTE",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        letterSpacing = 0.8.sp
                    )
                }

                // CONDITIONS

                Text(
                    text = "En continuant, vous acceptez nos conditions d'utilisation.",
                    color = Gris,
                    fontSize = 10.sp,
                    modifier = Modifier.align(
                        Alignment.CenterHorizontally
                    )
                )
            }
        }

        // =================================
        // FOOTER
        // =================================

        Text(
            text = "INSTEST © 2026",
            color = Gris,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 1.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 25.dp)
        )
    }
}

// =====================================
// CHAMP DE FORMULAIRE REUTILISABLE
// =====================================

@Composable
fun CustomField(
    label: String,
    value: String,
    placeholder: String,

    keyboard: KeyboardType = KeyboardType.Text,

    visual: Boolean = false,

    showPassword: Boolean = false,

    onTogglePassword: () -> Unit = {},

    onChange: (String) -> Unit
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {

        // LABEL

        Text(
            text = label,
            color = BleuNuit,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp
        )

        // INPUT

        OutlinedTextField(
            value = value,

            onValueChange = onChange,

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text(
                    text = placeholder,
                    color = Color(0xFF94A3B8),
                    fontSize = 12.sp
                )
            },

            visualTransformation = if (visual && !showPassword) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = keyboard
            ),

            singleLine = true,

            shape = RoundedCornerShape(14.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = BleuRoi,

                unfocusedBorderColor = Bordure,

                focusedTextColor = BleuNuit,

                unfocusedTextColor = BleuNuit,

                cursorColor = Flamme,

                focusedContainerColor = Color.White,

                unfocusedContainerColor = Color.White
            )
        )
    }
}
