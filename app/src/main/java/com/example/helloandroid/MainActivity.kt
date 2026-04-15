package com.example.helloandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.helloandroid.ui.theme.HelloAndroidTheme

// Entry point Activity using Jetpack Compose with Material Design 3
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HelloAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HelloAndroidScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Root screen Composable — manages navigation state between Hello and Error views
@Composable
fun HelloAndroidScreen(modifier: Modifier = Modifier) {

    // State toggle: false = main screen, true = error screen
    var showError by remember { mutableStateOf(false) }

    if (showError) {
        Error404Screen(onDismiss = { showError = false })
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Material Design 3 Card with elevation for the greeting content
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Hello, Android!",
                        style = MaterialTheme.typography.displayLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Built with Jetpack Compose\n& Material Design 3",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Button triggers state change to display the Error 404 screen
            Button(onClick = { showError = true }) {
                Text("Learn More")
            }
        }
    }
}

// Joke Error 404 screen — tapping anywhere returns to the main screen
@Composable
fun Error404Screen(onDismiss: () -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "404",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.error
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Knowledge Not Found",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "The page you're looking for\ndoesn't exist... yet. \uD83D\uDE05",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "(tap anywhere to go back)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}

// Previews for light mode, dark mode, and tablet layout
@Preview(showBackground = true, name = "Light Mode - Phone")
@Composable
fun HelloAndroidPreviewLight() {
    HelloAndroidTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            HelloAndroidScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode - Phone"
)
@Composable
fun HelloAndroidPreviewDark() {
    HelloAndroidTheme(darkTheme = true) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            HelloAndroidScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(
    showBackground = true,
    device = "spec:width=1280dp,height=800dp,dpi=240",
    name = "Tablet"
)
@Composable
fun HelloAndroidPreviewTablet() {
    HelloAndroidTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            HelloAndroidScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(showBackground = true, name = "Error 404 Screen")
@Composable
fun Error404Preview() {
    HelloAndroidTheme {
        Error404Screen(onDismiss = {})
    }
}