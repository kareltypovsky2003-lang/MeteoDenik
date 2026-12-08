package cz.skola.meteodenik.gui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.VysledekSite
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.data.nastaveni.Nastaveni
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.NalezeneMesto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MestaViewModel @Inject constructor(
    private val repository: MeteoRepository,
    private val nastaveni: Nastaveni
) : ViewModel() {

    private data class StavAkce(
        val nacitaSe: Boolean = false,
        val chyba: DuvodSelhani? = null
    )

    private data class StavHledani(
        val dotaz: String = "",
        val hledaSe: Boolean = false,
        val vysledky: List<NalezeneMesto> = emptyList(),
        val probehlo: Boolean = false,
        val chyba: DuvodSelhani? = null
    )

    private val stavAkce = MutableStateFlow(StavAkce())
    private val stavHledani = MutableStateFlow(StavHledani())

    val uiState: StateFlow<MestaUiState> = combine(
        repository.sledujMesta(),
        nastaveni.jednotka,
        stavAkce,
        stavHledani
    ) { mesta, jednotka, akce, hledani ->
        MestaUiState(
            mesta = mesta,
            jednotka = jednotka,
            nacitaSe = akce.nacitaSe,
            chyba = akce.chyba,
            dotazHledani = hledani.dotaz,
            hledaSe = hledani.hledaSe,
            vysledkyHledani = hledani.vysledky,
            hledaniProbehlo = hledani.probehlo,
            chybaHledani = hledani.chyba
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MestaUiState(nacitaSe = true)
    )

    init {
        obnov()
    }

    fun obnov(vynutit: Boolean = false) {
        viewModelScope.launch {
            stavAkce.update { it.copy(nacitaSe = true, chyba = null) }
            try {
                val chyba = repository.obnovPocasi(vynutit)
                stavAkce.update { it.copy(chyba = chyba) }
            } finally {
                stavAkce.update { it.copy(nacitaSe = false) }
            }
        }
    }

    fun prepniJednotku() {
        viewModelScope.launch {
            val nova = if (uiState.value.jednotka == JednotkaTeploty.CELSIUS) {
                JednotkaTeploty.FAHRENHEIT
            } else {
                JednotkaTeploty.CELSIUS
            }
            nastaveni.nastavJednotku(nova)
        }
    }

    fun zmenDotazHledani(dotaz: String) {
        stavHledani.update {
            it.copy(
                dotaz = dotaz,
                chyba = null,
                probehlo = false,
                vysledky = if (dotaz.isBlank()) emptyList() else it.vysledky
            )
        }
    }

    fun vyhledejMesta() {
        val dotaz = stavHledani.value.dotaz.trim()
        if (dotaz.length < 2) return
        viewModelScope.launch {
            stavHledani.update { it.copy(hledaSe = true, chyba = null) }
            try {
                when (val vysledek = repository.najdiMesta(dotaz)) {
                    is VysledekSite.Uspech -> stavHledani.update {
                        it.copy(vysledky = vysledek.data, probehlo = true)
                    }
                    is VysledekSite.Selhani -> stavHledani.update {
                        it.copy(chyba = vysledek.duvod, probehlo = false)
                    }
                }
            } finally {
                stavHledani.update { it.copy(hledaSe = false) }
            }
        }
    }

    fun pridejMesto(nalezene: NalezeneMesto) {
        viewModelScope.launch {
            repository.pridejMesto(nalezene)
            stavHledani.value = StavHledani()
        }
    }

    fun smazMesto(mesto: Mesto) {
        viewModelScope.launch {
            repository.smazMesto(mesto)
        }
    }
}
