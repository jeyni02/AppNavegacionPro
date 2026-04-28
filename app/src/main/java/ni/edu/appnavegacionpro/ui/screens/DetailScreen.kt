package ni.edu.appnavegacionpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    nombre: String,
    onBack: () -> Unit,
    onGoToProfile: () -> Unit
) {

    val nombreValido = if (nombre.isBlank()) "Usuario" else nombre

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    Text(
                        "Hola, $nombreValido",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("Esta es tu pantalla de detalle")

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onGoToProfile,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Ver perfil")
                    }
                }
            }
        }
    }
}