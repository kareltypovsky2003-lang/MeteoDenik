package cz.skola.meteodenik.data.local

import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MestoSPocasim
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.model.StavPocasi

fun MestoEntity.doDomeny() = Mesto(
    id = id,
    nazev = nazev,
    sirka = sirka,
    delka = delka
)

fun ZaznamEntity.doDomeny() = MeteoZaznam(
    cas = zmerenoV,
    teplotaC = teplotaC,
    vlhkostProcent = vlhkostProcent,
    rychlostVetruKmH = rychlostVetruKmH,
    stav = StavPocasi.entries.firstOrNull { it.name == kodStavu } ?: StavPocasi.NEZNAMY
)

fun MestoSMerenimi.doDomeny() = MestoSPocasim(
    mesto = mesto.doDomeny(),
    pocasi = mereni.maxByOrNull { it.zmerenoV }?.doDomeny()
)
