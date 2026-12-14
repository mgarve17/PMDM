package com.example.liga

import android.app.Application
import android.content.*
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import kotlinx.coroutines.*
import com.bumptech.glide.integration.compose.*

class MainActivity : ComponentActivity() {
    private val vm by viewModels<LigaVM>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { App(vm) } }
    }
}

@Composable
fun App(vm: LigaVM) {
    val nav = rememberNavController()
    Scaffold(bottomBar = { Barra(nav, listOf("Jugadores", "Equipos")) }) { p ->
        NavHost(nav, "Jugadores", Modifier.padding(p)) {
            composable("Jugadores") { Jugadores(vm) { id -> nav.navigate("form/$id") } }
            composable("Equipos") { Equipos(vm) }
            composable("form/{id}") { b ->
                Formulario(vm, b.arguments?.getString("id")?.toLong() ?: 0) { nav.popBackStack() }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun Jugadores(vm: LigaVM, abrir: (Long) -> Unit) {
    val lista by vm.jugadores.collectAsState()
    val equipos by vm.equipos.collectAsState()
    val prefs by vm.prefs.collectAsState(null)
    var buscar by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(if (prefs?.get(OSCURO) == true) Color.LightGray else Color.White).padding(16.dp)) {
        Text("Visitas: ${prefs?.get(VISITAS) ?: 0}")
        OutlinedTextField(buscar, { buscar = it }, label = { Text("Buscar") }, modifier = Modifier.fillMaxWidth())
        LazyColumn(Modifier.weight(1f)) {
            items(lista.filter { it.nombre.contains(buscar, true) }, key = { it.id }) { j ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row {
                        GlideImage(j.foto, j.nombre, Modifier.size(80.dp))
                        Column(Modifier.padding(8.dp)) {
                            Text("${j.nombre} - ${equipos.find { it.id == j.equipoId }?.nombre ?: ""}")
                            Row {
                                TextButton({ abrir(j.id) }) { Text("Editar") }
                                TextButton({ vm.borrar(j) }) { Text("Borrar") }
                            }
                        }
                    }
                }
            }
        }
        Button({ vm.cambiarFondo() }) { Text("Cambiar fondo") }
        Button({ abrir(0) }, enabled = equipos.isNotEmpty()) { Text("Nuevo jugador") }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun Formulario(vm: LigaVM, id: Long, volver: () -> Unit) {
    val equipos by vm.equipos.collectAsState()
    val actual = vm.jugadores.collectAsState().value.find { it.id == id }
    var nombre by remember(actual) { mutableStateOf(actual?.nombre ?: "") }
    var foto by remember(actual) { mutableStateOf(actual?.foto ?: "https://placehold.co/200/png") }
    var equipo by remember(actual) { mutableStateOf(actual?.equipoId) }
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        GlideImage(foto, "Vista previa", Modifier.size(150.dp))
        OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") })
        OutlinedTextField(foto, { foto = it }, label = { Text("URL foto") })
        equipos.forEach { e ->
            Row {
                RadioButton(equipo == e.id, { equipo = e.id })
                Text(e.nombre, Modifier.padding(top = 12.dp))
            }
        }
        Button({ vm.guardar(Jugador(id, nombre.trim(), foto.trim(), equipo!!)); volver() },
            enabled = nombre.isNotBlank() && equipos.any { it.id == equipo }) { Text("Guardar") }
    }
}

@Composable
fun Equipos(vm: LigaVM) {
    val equipos by vm.equipos.collectAsState()
    val jugadores by vm.jugadores.collectAsState()
    var nombre by rememberSaveable { mutableStateOf("") }
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(nombre, { nombre = it }, label = { Text("Nuevo equipo") })
        Button({ vm.crear(nombre.trim()); nombre = "" }, enabled = nombre.isNotBlank()) { Text("Añadir") }
        LazyColumn {
            items(equipos, key = { it.id }) { e ->
                Row {
                    Text("${e.nombre} (${jugadores.count { it.equipoId == e.id }} jugadores)", Modifier.weight(1f))
                    TextButton({ vm.borrar(e) }) { Text("Borrar") }
                }
            }
        }
    }
}

@Composable
fun Barra(nav: androidx.navigation.NavHostController, tabs: List<String>) {
    val actual = nav.currentBackStackEntryAsState().value?.destination?.route
    NavigationBar {
        tabs.forEach { r ->
            NavigationBarItem(selected = actual == r, label = { Text(r) },
                icon = { Icon(Icons.Default.Star, r) },
                onClick = { nav.navigate(r) { popUpTo(tabs[0]); launchSingleTop = true } })
        }
    }
}
