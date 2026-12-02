package cz.skola.meteodenik.data

import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.NalezeneMesto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.collections.listOf

object MestaZdroj{
    private val _mesta = MutableStateFlow(listOf(
        Mesto(id = 1, nazev = "Zlín", sirka = 49.2265, delka = 17.6683),
        Mesto(id = 2, nazev = "Brno", sirka = 49.1961, delka = 16.6068),
        Mesto(id = 3, nazev = "Ostrava", sirka = 49.8209, delka = 18.2625)
        )
    )
    val mesta: StateFlow<List<Mesto>> = _mesta.asStateFlow()

    fun pridej(nalezene: NalezeneMesto){
        _mesta.update { seznam ->
            val noveId = (seznam.maxOfOrNull { mesto -> mesto.id } ?: 0) + 1
            seznam + Mesto(id = noveId, nazev = nalezene.nazev, sirka = nalezene.sirka, delka = nalezene.delka)
        }
    }

    fun smaz(id: Int) {
        _mesta.update { stary -> stary.filterNot { mesto -> mesto.id == id } }
    }

    fun podleId(id: Int): Mesto? = _mesta.value.firstOrNull() {mesto -> mesto.id == id}
}