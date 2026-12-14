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
import androidx.room.*
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow

@Entity data class Equipo(@PrimaryKey(autoGenerate = true) val id: Long = 0, val nombre: String)

@Entity(foreignKeys = [ForeignKey(entity = Equipo::class, parentColumns = ["id"], childColumns = ["equipoId"],
    onDelete = ForeignKey.CASCADE)], indices = [Index("equipoId")])
data class Jugador(@PrimaryKey(autoGenerate = true) val id: Long = 0, val nombre: String, val foto: String, val equipoId: Long)

@Dao interface LigaDao {
    @Query("SELECT * FROM Equipo") fun equipos(): Flow<List<Equipo>>
    @Query("SELECT * FROM Jugador ORDER BY nombre") fun jugadores(): Flow<List<Jugador>>
    @Insert suspend fun insertar(e: Equipo): Long
    @Upsert suspend fun guardar(j: Jugador)
    @Delete suspend fun borrar(e: Equipo)
    @Delete suspend fun borrar(j: Jugador)
}

@Database(entities = [Equipo::class, Jugador::class], version = 1, exportSchema = false)
abstract class Db : RoomDatabase() { abstract fun dao(): LigaDao }

val Context.store by preferencesDataStore("prefs")
val VISITAS = intPreferencesKey("visitas")
val OSCURO = booleanPreferencesKey("fondo")
