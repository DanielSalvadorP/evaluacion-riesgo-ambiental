package com.example.moldriskapp.ui.navigation

object Routes {
    const val WELCOME = "welcome"
    const val AMBIENTE = "ambiente"
    const val EXPOSICION = "exposicion"
    const val SINTOMAS = "sintomas"
    const val RESULTADO = "resultado"
    const val HISTORIAL = "historial"  // ← NUEVO
    const val DETALLE = "detalle/{evaluationId}"  // ← NUEVO

    fun detalle(id: Long) = "detalle/$id"
}