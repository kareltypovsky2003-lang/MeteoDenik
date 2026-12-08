package cz.skola.meteodenik.data

import cz.skola.meteodenik.data.local.MestoDao
import cz.skola.meteodenik.data.local.MestoEntity
import cz.skola.meteodenik.data.local.ZaznamEntity
import cz.skola.meteodenik.data.local.doDomeny
import cz.skola.meteodenik.data.remote.GeoApi
import cz.skola.meteodenik.data.remote.MeteoApi
import cz.skola.meteodenik.data.remote.toDomain
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MestoSPocasim
import cz.skola.meteodenik.model.NalezeneMesto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeteoRepositoryImpl @Inject constructor(
    private val dao: MestoDao,
    private val meteoApi: MeteoApi,
    private val geoApi: GeoApi
) : MeteoRepository {

    override fun sledujMesta(): Flow<List<MestoSPocasim>> =
        dao.sledujMestaSMerenimi().map { radky -> radky.map { it.doDomeny() } }

    override suspend fun obnovPocasi(vynutit: Boolean): DuvodSelhani? {
        var prvniChyba: DuvodSelhani? = null
        for (mesto in dao.nactiMesta()) {
            when (val vysledek = bezpecneVolani {
                meteoApi.aktualniPocasi(sirka = mesto.sirka, delka = mesto.delka)
            }) {
                is VysledekSite.Uspech -> {
                    val zaznam = vysledek.data.toDomain()
                    dao.ulozZaznam(
                        ZaznamEntity(
                            mestoId = mesto.id,
                            zmerenoV = zaznam.cas,
                            teplotaC = zaznam.teplotaC,
                            vlhkostProcent = zaznam.vlhkostProcent,
                            rychlostVetruKmH = zaznam.rychlostVetruKmH,
                            kodStavu = zaznam.stav.name
                        )
                    )
                }
                is VysledekSite.Selhani -> {
                    if (prvniChyba == null) prvniChyba = vysledek.duvod
                }
            }
        }
        return prvniChyba
    }

    override suspend fun pridejMesto(nalezene: NalezeneMesto) {
        dao.vlozMesto(
            MestoEntity(
                nazev = nalezene.nazev,
                sirka = nalezene.sirka,
                delka = nalezene.delka
            )
        )
    }

    override suspend fun smazMesto(mesto: Mesto) {
        dao.smazMesto(MestoEntity(mesto.id, mesto.nazev, mesto.sirka, mesto.delka))
    }

    override suspend fun najdiMesta(dotaz: String): VysledekSite<List<NalezeneMesto>> =
        bezpecneVolani {
            geoApi.najdiMesta(nazev = dotaz).results.map { it.toDomain() }
        }
}
