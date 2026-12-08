package cz.skola.meteodenik.model

data class MestoSPocasim(
    val mesto: Mesto,
    val pocasi: MeteoZaznam? = null
)
