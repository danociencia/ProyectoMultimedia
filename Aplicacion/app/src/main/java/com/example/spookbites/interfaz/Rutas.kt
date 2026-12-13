package com.example.spookbites.interfaz

object Rutas {
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"

    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR = "recuperar"

    const val INICIO = "inicio"
    const val MIS_RELATOS = "mis_relatos"
    const val ACERCA_DE = "acerca_de"
    const val DETALLE = "detalle/{relatoId}"

    fun detalle(relatoId: String) = "detalle/$relatoId"
}