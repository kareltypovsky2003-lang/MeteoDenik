package cz.skola.meteodenik.gui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.MestaZdroj
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.Repozitare
import cz.skola.meteodenik.data.VysledekSite
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.navigace.Detail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailUiState(
    val mesto: Mesto? = null,
    val pocasi: MeteoZaznam? = null,
    val nacitaSe: Boolean = false,
    val chyba: DuvodSelhani? = null
)

class DetailViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    private val arg = savedStateHandle.toRoute<Detail>()
    private val repository: MeteoRepository = Repozitare.meteo
    private val _uiState = MutableStateFlow(DetailUiState())

    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        val mesto = MestaZdroj.podleId(arg.mestoId)
        _uiState.value = DetailUiState(mesto = mesto)
        if (mesto != null) {
            nactiPocasi(mesto)
        }
    }

    private fun nactiPocasi(mesto: Mesto) {
        viewModelScope.launch {
            _uiState.update { it.copy(nacitaSe = true, chyba = null) }
            try {
                when (val vysledek = repository.aktualniPocasi(mesto)) {
                    is VysledekSite.Uspech -> _uiState.update { it.copy(pocasi = vysledek.data) }
                    is VysledekSite.Selhani -> _uiState.update { it.copy(chyba = vysledek.duvod) }
                }
            } finally {
                _uiState.update { it.copy(nacitaSe = false) }
            }
        }
    }
}
