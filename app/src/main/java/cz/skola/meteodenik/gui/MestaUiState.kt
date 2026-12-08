package cz.skola.meteodenik.gui

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.model.MestoSPocasim
import cz.skola.meteodenik.model.NalezeneMesto

data class MestaUiState(
    val mesta: List<MestoSPocasim> = emptyList(),
    val jednotka: JednotkaTeploty = JednotkaTeploty.CELSIUS,
    val nacitaSe: Boolean = false,
    val chyba: DuvodSelhani? = null,
    val dotazHledani: String = "",
    val hledaSe: Boolean = false,
    val vysledkyHledani: List<NalezeneMesto> = emptyList(),
    val hledaniProbehlo: Boolean = false,
    val chybaHledani: DuvodSelhani? = null
)
