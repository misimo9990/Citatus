package com.example.citatus.viewmodel

import androidx.lifecycle.ViewModel
import com.example.citatus.R
import com.example.citatus.recycler.Cita
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListCitasViewModel : ViewModel() {

    private val citas = listOf(
        Cita(1, "Raquel Pérez Orbaneja", "Apasionada del arte y el café de especialidad. Busco a alguien para ir a museos.", R.drawable.raquel, fav = true),
        Cita(2, "Naya De Luz Rodríguez", "Ingeniero de software y amante del senderismo y los perros.", R.drawable.naya, fav = true),
        Cita(3, "Tania Romero Barrera", "Fotógrafa y viajera empedernida. Siempre lista para la próxima aventura.", R.drawable.tania, fav = true),
        Cita(4, "Noa Olmedo Nieto", "Chef aficionado y músico de fin de semana.", R.drawable.noa),
        Cita(5, "Ana Cuevas Ochoa", "Amante de los libros de ciencia ficción y las tarde de cine en casa.", R.drawable.ana),
        Cita(6, "Lucia Saiz Vargas", "Arquitecto y corredor de maratones.", R.drawable.lucia),
        Cita(7, "Carolina Estepa", "Diseñadora gráfica y adicta al sushi.", R.drawable.carol),
        Cita(8, "Lorena Peñalver Martin", "Entusiasta de la tecnología y los videojuegos retro.", R.drawable.lorena),
        Cita(9, "Raul Miranda Garcia", "Defensor que las compresas sean gratis", R.drawable.raul)
    )

    private val _filteredCitas = MutableStateFlow<List<Cita>>(citas)
    val filteredCitas: StateFlow<List<Cita>> = _filteredCitas.asStateFlow()

    fun filterCitas(searchText: String) {
        if (searchText.isBlank()) {
            _filteredCitas.value = citas
        } else {
            _filteredCitas.value = citas.filter { it.titulo.contains(searchText, ignoreCase = true) }
        }
    }
}
