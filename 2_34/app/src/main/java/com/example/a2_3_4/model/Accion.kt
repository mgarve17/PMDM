package com.example.a2_3_4.model

import java.time.LocalDate

data class Accion(

   val id: Int,
   val ticker: String,
    val nombre: String,
   val precio: String,
   val ciudad: String,
    val nacionalidad: String,
     val sector: String,
    val anioInicio: Int,
    val biografia : String,
    val imagenUrl: String,
    val fecha: LocalDate
)