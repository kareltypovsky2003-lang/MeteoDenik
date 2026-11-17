package cz.skola.meteodenik.data

import cz.skola.meteodenik.model.Mesto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.collections.listOf

object MestaZdroj{
    private val _mesta = MutableStateFlow(listOf(
        Mesto(id = 1, nazev = "Zlin", teplotaC = 18.5),
        Mesto(id = 2, nazev = "Brno", teplotaC = 21.0),
        Mesto(id = 3, nazev = "Uherské Hradiště", teplotaC = null)
        )
    )
    val mesta: StateFlow<List<Mesto>> = _mesta.asStateFlow()

    fun pridej(nazev: String){
        _mesta.update { seznam ->
            val noveId = (seznam.maxOfOrNull { mesto -> mesto.id } ?: 0) + 1
            seznam + Mesto(id = noveId, nazev = nazev, teplotaC = null)
        }
    }

    fun smaz(id: Int) {
        _mesta.update { stary -> stary.filterNot { mesto -> mesto.id == id } }
    }

    fun podleId(id: Int): Mesto? = _mesta.value.firstOrNull() {mesto -> mesto.id == id}
}