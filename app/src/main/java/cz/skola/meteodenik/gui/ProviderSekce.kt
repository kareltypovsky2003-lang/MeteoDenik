package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.skola.meteodenik.R

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProviderSekce(viewModel: ProviderTestViewModel = hiltViewModel()) {
    val stav by viewModel.stav.collectAsStateWithLifecycle()
    val bezMereni = stringResource(R.string.provider_bez_mereni)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = viewModel::nactiVsechna) {
                Text(stringResource(R.string.provider_vsechna_mesta))
            }
            Button(onClick = viewModel::nactiMesto2) {
                Text(stringResource(R.string.provider_mesto_2))
            }
            Button(onClick = viewModel::nactiNeznamouCestu) {
                Text(stringResource(R.string.provider_neznama_cesta))
            }
        }
        val chyba = stav.chyba
        val polozky = stav.polozky
        when {
            chyba != null -> Text(
                text = chyba,
                color = MaterialTheme.colorScheme.error
            )
            polozky != null -> if (polozky.isEmpty()) {
                Text(stringResource(R.string.provider_zadny_zaznam))
            } else {
                Text(
                    polozky.joinToString("\n") { m ->
                        val teplotaText = m.teplota?.let { "%.1f °C".format(it) } ?: bezMereni
                        "${m.id}: ${m.nazev} ($teplotaText)"
                    }
                )
            }
        }
    }
}
