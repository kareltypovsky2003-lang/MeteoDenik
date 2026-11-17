package cz.skola.meteodenik.gui

import android.util.Log
import androidx.lifecycle.ViewModel
import cz.skola.meteodenik.data.MestaZdroj
import cz.skola.meteodenik.model.MestaUiState
import cz.skola.meteodenik.model.Mesto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MestaViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(MestaUiState(mesta = MestaZdroj.mesta.value))
    val uiState: StateFlow<MestaUiState> = _uiState.asStateFlow()

    fun pridejMesto(nazev: String){
        val cisty = nazev.trim()
        if (cisty.isBlank()){
            return
        }
        MestaZdroj.pridej(cisty)
        _uiState.update { stary -> stary.copy(mesta = MestaZdroj.mesta.value)}
    }
    fun smazMesto(id: Int) {
        MestaZdroj.smaz(id)
        _uiState.update { stary -> stary.copy(mesta = MestaZdroj.mesta.value) }
    }
    override fun onCleared() {
        super.onCleared()
        Log.d("Stav", "onCleared")
    }
}