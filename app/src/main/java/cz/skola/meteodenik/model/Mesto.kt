package cz.skola.meteodenik.model

data class Mesto(
    val nazev: String,
    val teplotaC: Double?,
    val id: Int
)

data class MestaUiState(
    val mesta: List<Mesto> = emptyList(),
    val vybraneMestoId: Int? = null,
    val nacitaSe: Boolean = false,
    val chyba: String? = null
)

