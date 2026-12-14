package com.example.a2_3_4.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.a2_3_4.model.Accion
import java.time.LocalDate

object RepositorioAcciones {
    @RequiresApi(Build.VERSION_CODES.O)
    val listaAcciones = listOf(
        Accion(
            id = 0,
            ticker = "KO",
            nombre = "Coca-Cola",
            precio = "62.45 $",
            ciudad = "Atlanta (EE.UU.)",
            nacionalidad = "Estadounidense",
            sector = "Consumo / Bebidas",
            anioInicio = 1892,
            biografia = "The Coca-Cola Company (fundada en 1892) es una corporación multinacional estadounidense de bebidas con sede en Atlanta. Es líder mundial en refrescos y una de las acciones clásicas de dividendos del S&P 500.",
            imagenUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Coca-Cola_logo.svg?width=600",
            fecha = LocalDate.of(2026, 11, 4)
        ),
        Accion(
            id = 1,
            ticker = "TSLA",
            nombre = "Tesla",
            precio = "248.90 $",
            ciudad = "Austin (EE.UU.)",
            nacionalidad = "Estadounidense",
            sector = "Automoción / Energía",
            anioInicio = 2003,
            biografia = "Tesla, Inc. (fundada en 2003) es una empresa estadounidense liderada por Elon Musk que diseña, fabrica y vende automóviles eléctricos, baterías de almacenamiento de energía y paneles solares.",
            imagenUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Tesla_Motors.svg?width=600",
            fecha = LocalDate.of(2026, 11, 5)
        ),
        Accion(
            id = 2,
            ticker = "V",
            nombre = "Visa",
            precio = "291.30 $",
            ciudad = "San Francisco (EE.UU.)",
            nacionalidad = "Estadounidense",
            sector = "Finanzas / Pagos",
            anioInicio = 1958,
            biografia = "Visa Inc. (iniciada en 1958) es una multinacional de servicios financieros con sede en California que procesa transferencias electrónicas de fondos en todo el mundo mediante tarjetas de crédito y débito.",
            imagenUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Visa_Inc._logo.svg?width=600",
            fecha = LocalDate.of(2026, 11, 8)
        ),
        Accion(
            id = 3,
            ticker = "NVDA",
            nombre = "Nvidia",
            precio = "138.60 $",
            ciudad = "Santa Clara (EE.UU.)",
            nacionalidad = "Estadounidense",
            sector = "Semiconductores / IA",
            anioInicio = 1993,
            biografia = "Nvidia Corporation (fundada en 1993) es una empresa tecnológica multinacional líder mundial en el diseño de unidades de procesamiento gráfico (GPU) y chips para inteligencia artificial.",
            imagenUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Nvidia_logo.svg?width=600",
            fecha = LocalDate.of(2026, 11, 12) // Fecha más reciente para maxBy
        ),
        Accion(
            id = 4,
            ticker = "NFLX",
            nombre = "Netflix",
            precio = "755.10 $",
            ciudad = "Los Gatos (EE.UU.)",
            nacionalidad = "Estadounidense",
            sector = "Entretenimiento / Streaming",
            anioInicio = 1997,
            biografia = "Netflix, Inc. (fundada en 1997) es una empresa de entretenimiento y una plataforma de streaming estadounidense que ofrece películas y series por suscripción en más de 190 países.",
            imagenUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Netflix_2015_logo.svg?width=600",
            fecha = LocalDate.of(2026, 11, 10)
        )
    )
}