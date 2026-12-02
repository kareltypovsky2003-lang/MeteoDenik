package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.skola.meteodenik.R
import java.time.format.DateTimeFormatter

private val FORMAT_CASU: DateTimeFormatter = DateTimeFormatter.ofPattern("d. M. yyyy HH:mm")

@Composable
fun DetailObrazovka(onZpet: () -> Unit, vm: DetailViewModel = viewModel()) {
    val stav by vm.uiState.collectAsStateWithLifecycle()
    val mesto = stav.mesto
    Scaffold { insety ->
        Column(
            modifier = Modifier
                .padding(insety)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (mesto == null) {
                Text(stringResource(R.string.mesto_nezname))
            } else {
                Text(text = mesto.nazev, style = MaterialTheme.typography.headlineMedium)
                if (stav.nacitaSe) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                val pocasi = stav.pocasi
                val chyba = stav.chyba
                if (pocasi != null) {
                    Text(
                        text = "${stringResource(R.string.teplota_format, pocasi.teplotaC)} · ${stringResource(pocasi.stav.textProUzivatele())}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.detail_vlhkost, pocasi.vlhkostProcent),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = stringResource(R.string.detail_vitr, pocasi.rychlostVetruKmH),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = stringResource(R.string.detail_cas_mereni, pocasi.cas.format(FORMAT_CASU)),
                        style = MaterialTheme.typography.bodyMedium
                    )
                } else if (chyba != null) {
                    Text(
                        text = stringResource(chyba.textProUzivatele()),
                        color = MaterialTheme.colorScheme.error
                    )
                } else if (!stav.nacitaSe) {
                    Text(text = stringResource(R.string.teplota_chybi))
                }
            }
            Button(onClick = onZpet) { Text(stringResource(R.string.akce_zpet)) }
        }
    }
}
