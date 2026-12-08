package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.skola.meteodenik.R
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.model.MestoSPocasim

@Composable
fun MestoKarta(
    radek: MestoSPocasim,
    jednotka: JednotkaTeploty,
    onSmazat: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = radek.mesto.nazev, style = MaterialTheme.typography.titleMedium)
                val pocasi = radek.pocasi
                Text(
                    text = if (pocasi == null) {
                        stringResource(R.string.teplota_chybi)
                    } else {
                        "${textTeploty(pocasi.teplotaC, jednotka)} · ${stringResource(pocasi.stav.textProUzivatele())}"
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            TextButton(onClick = onSmazat) {
                Text(stringResource(R.string.mesto_smazat))
            }
        }
    }
}
