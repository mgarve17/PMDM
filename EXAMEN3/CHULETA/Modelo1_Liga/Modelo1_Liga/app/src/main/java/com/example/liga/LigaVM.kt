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
import androidx.lifecycle.*
import androidx.room.Room
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.*

class LigaVM(app: Application) : AndroidViewModel(app) {
    private val dao = Room.databaseBuilder(app, Db::class.java, "liga.db").build().dao()
    private val store = app.store
    val equipos = dao.equipos().stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val jugadores = dao.jugadores().stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val prefs = store.data

    init {
        viewModelScope.launch {
            val primera = store.data.first()[VISITAS] == null
            store.edit { it[VISITAS] = (it[VISITAS] ?: 0) + 1 }
            if (primera) {
                val id = dao.insertar(Equipo(nombre = "Racing"))
                dao.guardar(Jugador(nombre = "Ana", foto = "https://placehold.co/200/png", equipoId = id))
            }
        }
    }
    fun guardar(j: Jugador) = viewModelScope.launch { dao.guardar(j) }
    fun borrar(j: Jugador) = viewModelScope.launch { dao.borrar(j) }
    fun crear(nombre: String) = viewModelScope.launch { dao.insertar(Equipo(nombre = nombre)) }
    fun borrar(e: Equipo) = viewModelScope.launch { dao.borrar(e) }
    fun cambiarFondo() = viewModelScope.launch { store.edit { it[OSCURO] = !(it[OSCURO] ?: false) } }
}
