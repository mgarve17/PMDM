package com.example.examen2.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.a2_3_4.model.Reflexion
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
val reflexiones = listOf(
    Reflexion("El precio es lo que pagas. El valor es lo que recibes.", "Warren Buffett", LocalDate.of(2026, 11, 8)),
    Reflexion(
        "En la inversión, lo que es cómodo rara vez es rentable.",
        "Robert Arnott",
        LocalDate.of(2026, 11, 9)
    ),
    Reflexion("El mercado de valores está diseñado para transferir dinero del activo al paciente.", "Warren Buffett", LocalDate.of(2026, 11, 10)),
    Reflexion("Conoce lo que tienes y sabe por qué lo tienes.", "Peter Lynch", LocalDate.of(2026, 11, 11)),
    Reflexion("El riesgo viene de no saber lo que estás haciendo.", "Warren Buffett", LocalDate.of(2026, 11, 12)),
    Reflexion("No busques la aguja en el pajar. ¡Compra el pajar entero!", "John Bogle", LocalDate.of(2026, 11, 13)),
    Reflexion("Actúa siempre como un inversor y no como un especulador.", "Ben Graham", LocalDate.of(2026, 11, 14)),
    Reflexion("Las cuatro palabras más peligrosas en bolsa son: esta vez es diferente.", "John Templeton", LocalDate.of(2026, 11, 15)),
    Reflexion("El tiempo es tu amigo; el impulso es tu enemigo.", "John Bogle", LocalDate.of(2026, 11, 16)),
    Reflexion("Invierte a largo plazo y deja trabajar al interés compuesto.", "Charlie Munger", LocalDate.of(2026, 11, 17))
)