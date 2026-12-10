package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.work.WorkManager
import cz.skola.meteodenik.prace.Planovac

@Composable
fun HistorieSekce(viewModel: HistorieViewModel = hiltViewModel()) {
    val stav by viewModel.stav.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val workInfos by remember(context) {
        WorkManager.getInstance(context).getWorkInfosForUniqueWorkFlow(Planovac.JMENO_HISTORIE)
    }.collectAsStateWithLifecycle(initialValue = emptyList())
    val stavUlohy = workInfos.firstOrNull()?.state?.name ?: "NENAPLÁNOVÁNO"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { viewModel.nactiHistorii() },
                enabled = !stav.nacitaSe
            ) {
                Text("Načti historii")
            }
            Button(onClick = { Planovac.naplanujHistorii(context) }) {
                Text("Naplánovat historii")
            }
        }
        Text("Stav úlohy: $stavUlohy")
        when {
            stav.nacitaSe -> LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            stav.chyba != null -> Text("Chyba: ${stav.chyba}")
            stav.hodnoty.isNotEmpty() -> Text(stav.hodnoty.joinToString(", ") { "%.1f °C".format(it) })
        }
    }
}