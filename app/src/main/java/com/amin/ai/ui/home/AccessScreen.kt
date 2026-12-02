package com.amin.ai.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp

private enum class AccessMode { CHOICE, SIGN_IN, HOME }

@Composable
fun AccessScreen() {
    var mode by rememberSaveable { mutableStateOf(AccessMode.CHOICE) }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var authMessage by rememberSaveable { mutableStateOf("") }

    when (mode) {
        AccessMode.CHOICE -> AccessChoice(
            onSignIn = { authMessage = ""; mode = AccessMode.SIGN_IN },
            onAnonymous = { mode = AccessMode.HOME }
        )
        AccessMode.SIGN_IN -> SignInScreen(
            email = email,
            onEmailChange = { email = it; authMessage = "" },
            password = password,
            onPasswordChange = { password = it; authMessage = "" },
            message = authMessage,
            onBack = { mode = AccessMode.CHOICE },
            onSubmit = {
                authMessage = "La connexion sécurisée sera activée après configuration du service de comptes."
            }
        )
        AccessMode.HOME -> HomeScreen()
    }
}

@Composable
private fun AccessChoice(onSignIn: () -> Unit, onAnonymous: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Lightbulb,
            contentDescription = "Intelligence artificielle",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(68.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text("A GUERMOUCHE", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Intelligence • Apprentissage • Excellence", style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(32.dp))
        Text("Bienvenue !", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
        Text("Choisissez votre mode d'accès", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text("Mode identifié", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Connectez-vous pour retrouver votre historique, vos scores et suivre votre progression.")
                Spacer(Modifier.height(14.dp))
                Button(onClick = onSignIn, modifier = Modifier.fillMaxWidth()) {
                    Text("S'identifier")
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.PersonOutline, contentDescription = null, modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text("Mode libre et anonyme", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("Accédez directement à l'application sans créer de compte. Les résultats restent limités à la session.")
                Spacer(Modifier.height(14.dp))
                OutlinedButton(onClick = onAnonymous, modifier = Modifier.fillMaxWidth()) {
                    Text("Entrer librement")
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("L'identification n'est pas obligatoire.", style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun SignInScreen(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    message: String,
    onBack: () -> Unit,
    onSubmit: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedButton(onClick = onBack) { Text("← Retour") }
        Spacer(Modifier.height(18.dp))
        Text("A GUERMOUCHE", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Connexion à votre espace", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Adresse e-mail") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Mot de passe") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = onSubmit, enabled = email.isNotBlank() && password.isNotBlank(),
            modifier = Modifier.fillMaxWidth()) {
            Text("Se connecter")
        }
        if (message.isNotBlank()) {
            Spacer(Modifier.height(12.dp))
            Text(message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(10.dp))
        Text("La sauvegarde des comptes et de la progression nécessite encore la connexion à un service sécurisé.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
