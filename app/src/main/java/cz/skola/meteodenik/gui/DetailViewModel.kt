package cz.skola.meteodenik.gui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.data.nastaveni.Nastaveni
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.navigace.Detail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class DetailUiState(
    val mesto: Mesto? = null,
    val pocasi: MeteoZaznam? = null,
    val jednotka: JednotkaTeploty = JednotkaTeploty.CELSIUS
)

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repository: MeteoRepository,
    nastaveni: Nastaveni
) : ViewModel() {

    private val argumenty: Detail = savedStateHandle.toRoute()

    val uiState: StateFlow<DetailUiState> = combine(
        repository.sledujMesta(),
        nastaveni.jednotka
    ) { seznam, jednotka ->
        val radek = seznam.firstOrNull { it.mesto.id == argumenty.mestoId }
        DetailUiState(
            mesto = radek?.mesto,
            pocasi = radek?.pocasi,
            jednotka = jednotka
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DetailUiState()
    )
}
