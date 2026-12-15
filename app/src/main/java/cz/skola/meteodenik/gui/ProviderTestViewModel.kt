package cz.skola.meteodenik.gui

import android.content.ContentUris
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.skola.meteodenik.data.MestaKontrakt
import cz.skola.meteodenik.data.MestaProviderKlient
import cz.skola.meteodenik.data.MestoZProvideru
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProviderUiState(
    val polozky: List<MestoZProvideru>? = null,
    val chyba: String? = null
)

@HiltViewModel
class ProviderTestViewModel @Inject constructor(
    private val klient: MestaProviderKlient
) : ViewModel() {

    private val _stav = MutableStateFlow(ProviderUiState())
    val stav: StateFlow<ProviderUiState> = _stav.asStateFlow()

    init {
        Log.d("Provider", "getType(mesta) = ${klient.typ(MestaKontrakt.URI_MESTA)}")
        Log.d(
            "Provider",
            "getType(mesta/3) = ${klient.typ(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 3L))}"
        )
    }

    fun nactiVsechna() {
        dotaz(MestaKontrakt.URI_MESTA)
    }

    fun nactiMesto2() {
        dotaz(ContentUris.withAppendedId(MestaKontrakt.URI_MESTA, 2L))
    }

    fun nactiNeznamouCestu() {
        dotaz(Uri.parse("content://${MestaKontrakt.AUTHORITY}/pocasi"))
    }

    private fun dotaz(uri: Uri) {
        viewModelScope.launch {
            Log.d("Provider", "getType($uri) = ${klient.typ(uri)}")
            try {
                val data = klient.precti(uri)
                _stav.value = ProviderUiState(polozky = data)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _stav.value = ProviderUiState(chyba = e.message ?: e.toString())
            }
        }
    }
}
