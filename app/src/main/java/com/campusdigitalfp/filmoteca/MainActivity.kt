package com.campusdigitalfp.filmoteca

import android.media.Image
import android.os.Bundle
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Message
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController
import com.campusdigitalfp.filmoteca.ui.theme.FilmotecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FilmotecaTheme {
                FilmotecaNavigation()
            }
        }
    }
}

@Composable
fun AboutScreen(navController: NavController) {
    val context = LocalContext.current
    val mensaje = stringResource(R.string.sin_implementar)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = stringResource(R.string.autor))
        Image(
            painter = painterResource(id = R.drawable.imagen),
            contentDescription = stringResource(R.string.imagen_autora),
            modifier = Modifier.size(80.dp)
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    abrirPaginaWeb("https://www.google.es", context)
                }
            ) {
                Text(stringResource(R.string.sitio_web))
            }

            Button(
                onClick = {
                    mandarEmail(context, "eagullof@campusdigitalfp.es", context.getString(R.string.incidencia_con_filmoteca))
                }
            ) {
                Text(stringResource(R.string.soporte))
            }
        }

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text(stringResource(R.string.volver))
            }
    }
}

fun showToast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

fun abrirPaginaWeb(url: String, context: Context) {
    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse(url)
    }
    context.startActivity(intent)
}

fun mandarEmail(context: Context, email: String, asunto: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, asunto)
    }
    context.startActivity(intent)
}

@Composable
fun FilmListScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            navController.navigate("filmData")
        }) {
            Text("Ver película A")
        }

        Button(onClick = {
            navController.navigate("filmData")
        }) {
            Text("Ver película B")
        }

        Button(onClick = {
            navController.navigate("about")
        }) {
            Text("Acerca de")
        }
    }
}

@Composable
fun FilmDataScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Datos de la película")

        Button(onClick = {
            navController.navigate("filmData")
        }) {
            Text("Ver película relacionada")
        }

        Button(onClick = {
            navController.navigate("filmEdit")
        }) {
            Text("Editar película")
        }

        Button(onClick = {
            navController.navigate("filmList") {
                popUpTo("filmList") {
                    inclusive = false
                }
            }
        }) {
            Text("Volver a la principal")
        }
    }
}

@Composable
fun FilmEditScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Editando película")

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Guardar")
        }

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Cancelar")
        }
    }
}

@Composable
fun FilmotecaNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "filmList"
    ) {
        composable("filmList") {
            FilmListScreen(navController)
        }

        composable("filmData") {
            FilmDataScreen(navController)
        }

        composable("filmEdit") {
            FilmEditScreen(navController)
        }

        composable("about") {
            AboutScreen(navController)
        }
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
    FilmotecaTheme {
        Greeting("Android")
    }
}