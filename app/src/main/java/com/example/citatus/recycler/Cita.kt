package com.example.citatus.recycler

data class Cita(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val imagen: Int,
    var fav: Boolean = false
)
