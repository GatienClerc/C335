// package
package com.example.welcomecardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.welcomecardapp.ui.theme.WelcomeCardAppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Card

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WelcomeCardAppTheme {
                WelcomeCardApp()
            }
        }
    }
}

@Composable
fun WelcomeCardApp() {
    var currentScreen by remember { mutableStateOf("form") }
    var userName by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf("Heureux") }
    var showCard by remember { mutableStateOf(false) }
    val context = LocalContext.current

    when (currentScreen) {
        "form" -> {

            Column(
                modifier = Modifier.padding(45.dp)
            ) {
                Text(
                   text = "Welcome Card App",
                   style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "Entrez votre prénom, choisissez votre humeur, puis générez une carte personnalisée.")
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = userName,
                    onValueChange = { userName = it },
                    label = { Text("Votre prénom") },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = { selectedMood = "Heureux" }) {
                        Text("Heureux")
                    }
                    Button(onClick = { selectedMood = "Concentré" }) {
                        Text("Concentré")
                    }
                    Button(onClick = { selectedMood = "Fatigué" }) {
                        Text("Fatigué")
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedMood == "Heureux",
                        onClick = { selectedMood = "Heureux" },
                        label = { Text("Heureux") }
                    )
                    FilterChip(
                        selected = selectedMood == "Concentré",
                        onClick = { selectedMood = "Concentré" },
                        label = { Text("Concentré") }
                    )
                    FilterChip(
                        selected = selectedMood == "Fatigué",
                        onClick = { selectedMood = "Fatigué" },
                        label = { Text("Fatigué") }
                    )
                }

                Text(text = "Humeur sélectionnée : $selectedMood")

                Button(
                    enabled = userName.isNotBlank(),
                    onClick = {
                        if (userName.isBlank()) {
                            Toast.makeText(
                                context,
                                "Veuillez saisir votre prénom",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            showCard = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Créer la carte")
                }

                if (showCard) {
                    WelcomeCard(
                        userName = userName,
                        selectedMood = selectedMood,
                        onOpenDetails = {
                            currentScreen = "details"
                        }
                    )
                }
                Button(
                    onClick = {
                        userName = ""
                        selectedMood = "Heureux"
                        showCard = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Réinitialiser")
                }
                Text("Nombre de caractères : ${userName.length}")
            }
        }
        "details" -> {
            DetailsScreen(
                userName = userName,
                selectedMood = selectedMood,
                onBack = {
                    currentScreen = "form"
                }
            )
        }
    }
}

@Composable
fun WelcomeCard(
    userName: String,
    selectedMood: String,
    onOpenDetails: () -> Unit,
) {
    val moodMessage = when (selectedMood) {
        "Heureux" -> "Continue à partager cette énergie positive."
        "Concentré" -> "Reste concentré et continue à progresser."
        "Fatigué" -> "Prends une courte pause puis reprends calmement."
        else -> "Bienvenue."
    }
    var currentScreen by remember { mutableStateOf("form") }

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(32.dp)
        ) {
            Text(text = "Bonjour, $userName !")
            Text(text = "Humeur : $selectedMood")
            Text(text = moodMessage)
        }

        Button(
            onClick = onOpenDetails
        ) {
            Text("Ouvrir les détails")
        }
    }
}

@Composable
fun DetailsScreen(
    userName: String,
    selectedMood: String,
    onBack: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(45.dp)
        ) {
            Text(text = "Détails du profil")
            Text(text = "Prénom : $userName")
            Text(text = "Humeur : $selectedMood")

            Button(onClick = onBack) {
                Text("Retour")
            }
        }
    }
}