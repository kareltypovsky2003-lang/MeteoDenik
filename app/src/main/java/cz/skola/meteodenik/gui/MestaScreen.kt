package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.skola.meteodenik.R

@Composable
fun MestaObrazovka(
    onVybratMesto: (Int) -> Unit,
    viewModel: MestaViewModel = hiltViewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { insety ->
        Column(modifier = Modifier.padding(insety)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.seznam_titulek),
                    style = MaterialTheme.typography.headlineSmall
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = viewModel::prepniJednotku) {
                        Text(stringResource(R.string.prepnout_jednotky))
                    }
                    TextButton(onClick = { viewModel.obnov(vynutit = true) }) {
                        Text(stringResource(R.string.akce_obnovit))
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = stav.dotazHledani,
                    onValueChange = viewModel::zmenDotazHledani,
                    label = { Text(stringResource(R.string.mesto_pole_label)) },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = viewModel::vyhledejMesta,
                    enabled = stav.dotazHledani.trim().length >= 2 && !stav.hledaSe
                ) {
                    Text(stringResource(R.string.akce_hledat))
                }
            }

            if (stav.hledaSe) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            val chybaHledani = stav.chybaHledani
            if (chybaHledani != null) {
                Text(
                    text = stringResource(chybaHledani.textProUzivatele()),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            if (stav.vysledkyHledani.isNotEmpty()) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    stav.vysledkyHledani.forEach { nalezene ->
                        val podtitul = listOfNotNull(nalezene.kraj, nalezene.stat).joinToString(", ")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = nalezene.nazev,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                if (podtitul.isNotEmpty()) {
                                    Text(
                                        text = podtitul,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                            TextButton(onClick = { viewModel.pridejMesto(nalezene) }) {
                                Text(stringResource(R.string.mesto_pridat))
                            }
                        }
                    }
                }
            } else if (stav.hledaniProbehlo && !stav.hledaSe && chybaHledani == null) {
                Text(
                    text = stringResource(R.string.hledani_prazdno),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
            HistorieSekce()
            SeznamMestObsah(
                stav = stav,
                onZkusitZnovu = { viewModel.obnov(vynutit = true) },
                onMestoKliknuto = onVybratMesto,
                onSmazatMesto = viewModel::smazMesto
            )
        }
    }
}
