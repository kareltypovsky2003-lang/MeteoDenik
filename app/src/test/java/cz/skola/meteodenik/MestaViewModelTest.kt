package cz.skola.meteodenik

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.gui.MestaViewModel
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MestoSPocasim
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.model.StavPocasi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

@OptIn(ExperimentalCoroutinesApi::class)
class MestaViewModelTest {

    private val testovaciDispatcher = StandardTestDispatcher()

    @Before
    fun pred() {
        Dispatchers.setMain(testovaciDispatcher)
    }

    @After
    fun po() {
        Dispatchers.resetMain()
    }

    @Test
    fun `pri chybe site se do stavu dostane duvod selhani`() = runTest {
        val fake = FakeMeteoRepository()
        fake.chybaObnovy = DuvodSelhani.BEZ_PRIPOJENI
        val viewModel = MestaViewModel(fake, FakeNastaveni())

        val odber = launch { viewModel.uiState.collect { } }
        runCurrent()

        assertEquals(DuvodSelhani.BEZ_PRIPOJENI, viewModel.uiState.value.chyba)
        assertFalse(viewModel.uiState.value.nacitaSe)
        assertEquals(1, fake.pocetObnov)
        odber.cancel()
    }

    @Test
    fun `offline data z databaze zustanou viditelna i pri chybe obnovy`() = runTest {
        val fake = FakeMeteoRepository()
        val mesto = Mesto(id = 1, nazev = "Zlín", sirka = 49.2265, delka = 17.6683)
        val zaznam = MeteoZaznam(
            cas = LocalDateTime.of(2026, 12, 8, 12, 0),
            teplotaC = 18.5,
            vlhkostProcent = 60,
            rychlostVetruKmH = 12.0,
            stav = StavPocasi.POLOJASNO
        )
        fake.mesta.value = listOf(MestoSPocasim(mesto = mesto, pocasi = zaznam))
        fake.chybaObnovy = DuvodSelhani.BEZ_PRIPOJENI
        val viewModel = MestaViewModel(fake, FakeNastaveni())

        val odber = launch { viewModel.uiState.collect { } }
        runCurrent()

        val stav = viewModel.uiState.value
        assertEquals(1, stav.mesta.size)
        assertEquals("Zlín", stav.mesta.first().mesto.nazev)
        assertEquals(18.5, stav.mesta.first().pocasi!!.teplotaC, 0.01)
        assertEquals(DuvodSelhani.BEZ_PRIPOJENI, stav.chyba)
        assertFalse(stav.nacitaSe)
        odber.cancel()
    }

    @Test
    fun `prepniJednotku zmeni jednotku v nastaveni i ve stavu`() = runTest {
        val fake = FakeMeteoRepository()
        val nastaveni = FakeNastaveni()
        val viewModel = MestaViewModel(fake, nastaveni)

        val odber = launch { viewModel.uiState.collect { } }
        runCurrent()
        assertEquals(JednotkaTeploty.CELSIUS, viewModel.uiState.value.jednotka)

        viewModel.prepniJednotku()
        runCurrent()

        assertEquals(JednotkaTeploty.FAHRENHEIT, nastaveni.jednotka.value)
        assertEquals(JednotkaTeploty.FAHRENHEIT, viewModel.uiState.value.jednotka)
        odber.cancel()
    }
}
