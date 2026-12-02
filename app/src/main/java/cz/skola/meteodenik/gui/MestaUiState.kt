package cz.skola.meteodenik.gui

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam

data class MestoSPocasim(
    val mesto: Mesto,
    val pocasi: MeteoZaznam? = null
)

data class MestaUiState(
    val mesta: List<MestoSPocasim> = emptyList(),
    val vybraneMestoId: Int? = null,
    val nacitaSe: Boolean = false,
    val chyba: DuvodSelhani? = null
)