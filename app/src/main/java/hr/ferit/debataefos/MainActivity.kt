package hr.ferit.debataefos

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
import hr.ferit.debataefos.ui.theme.DebataEFOSTheme
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DebataEFOSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClubHomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ClubHomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val navy = Color(0xFF12305A)
    val green = Color(0xFFB7DA72)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "EFOS debatni klub",
                style = MaterialTheme.typography.titleMedium,
                color = navy
            )
            Text(
                text = "Argument više",
                style = MaterialTheme.typography.headlineLarge,
                color = navy
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF1F5FA),
                contentColor = navy
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Sljedeći sastanak",
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = "Kako izgraditi argument?",
                    style = MaterialTheme.typography.titleLarge
                )
                Text("Utorak u 10:00 · EFOS")
                Text("Za pripremu smisli jedan argument za ili protiv zadane teze.")
            }
        }

        Button(
            onClick = {
                Toast.makeText(context, "Otvoren bi bio raspored sastanaka.", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = green,
                contentColor = navy
            )
        ) {
            Text("Raspored sastanaka")
        }

        OutlinedButton(
            onClick = {
                Toast.makeText(context, "Otvoren bi bio osobni profil.", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Moj profil", color = navy)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ClubHomeScreenPreview() {
    MaterialTheme {
        ClubHomeScreen()
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DebataEFOSTheme {
        Greeting("Android")
    }
}