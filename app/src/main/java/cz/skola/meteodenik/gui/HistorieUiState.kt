package cz.skola.meteodenik.gui

data class HistorieUiState(val nacitaSe: Boolean = false, val hodnoty: List<Double> = emptyList(),
    val chyba: String? = null)