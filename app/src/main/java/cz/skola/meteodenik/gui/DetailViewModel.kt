package cz.skola.meteodenik.gui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import cz.skola.meteodenik.navigace.Detail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import cz.skola.meteodenik.data.MestaZdroj
import cz.skola.meteodenik.model.Mesto


data class DetailUiState(val mesto: Mesto? = null)

class DetailViewModel (savedStateHandle: SavedStateHandle) : ViewModel() {
    private val arg = savedStateHandle.toRoute<Detail>()
    private val _uiState = MutableStateFlow(DetailUiState())

    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = DetailUiState(mesto = MestaZdroj.podleId(arg.mestoId))
    }


}