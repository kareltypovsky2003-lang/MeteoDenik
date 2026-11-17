package cz.skola.meteodenik.gui

import android.util.Log
import androidx.lifecycle.ViewModel
import cz.skola.meteodenik.model.MestaUiState
import cz.skola.meteodenik.model.Mesto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MestaViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(MestaUiState(mesta = ukazkovaMesta))
    val uiState: StateFlow<MestaUiState> = _uiState.asStateFlow()

    fun pridejMesto(nazev: String){
        val cisty = nazev.trim()
        if (cisty.isBlank()){
            return
        }
        _uiState.update { stary -> stary.copy(mesta = stary.mesta + Mesto(
            nazev = cisty,
            teplotaC = null,
            id = (stary.mesta.maxOfOrNull { it.id } ?: 0) + 1)) }
    }
    fun smazMesto(id: Int) {
        _uiState.update { stary -> stary.copy(mesta = stary.mesta.filterNot { it.id == id }) }
    }
    override fun onCleared() {
        super.onCleared()
        Log.d("Stav", "onCleared")
    }
}