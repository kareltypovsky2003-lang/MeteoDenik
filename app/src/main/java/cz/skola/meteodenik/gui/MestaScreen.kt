package cz.skola.meteodenik.gui

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.skola.meteodenik.R
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme

@Composable
fun MestoKarta (mesto: Mesto, onSmazat: () -> Unit, modifier: Modifier = Modifier, onVybrat: () -> Unit) {
    Card(onClick = onVybrat, modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(48.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .semantics { contentDescription = mesto.nazev }, contentAlignment = Alignment.Center) {
                Text(text = mesto.nazev.take(1).uppercase(), style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = mesto.nazev, style = MaterialTheme.typography.titleMedium, maxLines = 1,
                    overflow = TextOverflow.Ellipsis)
                Text(text = if (mesto.teplotaC != null) {
                    stringResource(R.string.mesto_teplota, mesto.teplotaC)
                } else {
                    stringResource(R.string.mesto_teplota_neznama)
                }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            TextButton(onClick = onSmazat) { Text(stringResource(R.string.mesto_smazat)) }
        }
    }
}

@Composable
fun PridatMestoRadek(nazev: String, onNazevChange: (String) -> Unit, onPridat: () -> Unit, jeChyba: Boolean,
                     modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(value = nazev, onValueChange = onNazevChange, label = {Text(
            stringResource(R.string.mesto_pole_label)
        )}, isError = jeChyba, singleLine = true, modifier = Modifier.weight(1f),
            supportingText = if (jeChyba) { { Text(stringResource(R.string.mesto_duplikat))}} else null)
        Spacer(modifier = Modifier.width(12.dp))
        Button(onClick = onPridat, enabled = nazev.isNotBlank()) {Text(text = stringResource(R.string.mesto_pridat))}
    }
}

@Composable
fun MestaSeznam(mesta: List<Mesto>, onSmazatMesto: (Int) -> Unit, modifier: Modifier = Modifier, onVybratMesto: (Int) -> Unit) {
    if (mesta.isEmpty()) {Text(stringResource(R.string.mesta_prazdno), style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = modifier.padding(vertical = 32.dp))}
    else {
        LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp))
            { items(items = mesta, key = { mesto -> mesto.id }) { mesto -> MestoKarta(mesto = mesto, onSmazat = { onSmazatMesto(mesto.id) }, onVybrat = {onVybratMesto(mesto.id)})}}
    }}

internal val ukazkovaMesta = listOf(
    Mesto(id = 1, nazev = "Zlin", teplotaC = 18.5),
    Mesto(id = 2, nazev = "Brno", teplotaC = 21.0),
    Mesto(id = 3, nazev = "Uherské Hradiště", teplotaC = null)
)

@Preview(name = "Karta - světlá", showBackground = true)
@Preview(name = "Karta - tmavá", showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private  fun MestoKartaPreview() {
    MeteoDenikTheme() { MestoKarta(mesto = ukazkovaMesta.first(),
    onSmazat = {}, modifier = Modifier.padding(16.dp), onVybrat = {})
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MestaObsah(mesta: List<Mesto>, novyNazev: String, onNovyNazevChange: (String) -> Unit, onPridatMesto: () -> Unit, jeChyba: Boolean,
               onSmazatMesto: (Int) -> Unit, onVybratMesto: (Int) -> Unit, modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text(text = stringResource(R.string.mesta_titulek))},
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer)
            )
        }
    ) { innerPadding -> Column(modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp)) {
        Spacer(modifier = Modifier.height(8.dp))
        PridatMestoRadek(nazev = novyNazev, onNazevChange = onNovyNazevChange, onPridat = onPridatMesto, jeChyba = jeChyba)
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Text(text = pluralStringResource(R.plurals.mesta_pocet, mesta.size, mesta.size),
            style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        MestaSeznam(mesta = mesta, onSmazatMesto = onSmazatMesto, onVybratMesto = onVybratMesto)
    }}
}

@Composable
fun MestaObrazovka(onVybratMesto: (Int) -> Unit, modifier: Modifier = Modifier, vm: MestaViewModel = viewModel()) {
    var novyNazev by rememberSaveable { mutableStateOf("") } // Rozepsaný text je čistě prezentační stav textového pole (Viewmodel zajímá až potvrzený název po kliknutí na Přidat) a rememberSaveable ho udrží i při otočení obrazovky bez zbytečného posílání každého znaku přes StateFlow.
    val stav by vm.uiState.collectAsStateWithLifecycle()
    var jeDuplikat by rememberSaveable { mutableStateOf(false) }

    MestaObsah(
        mesta = stav.mesta,
        novyNazev = novyNazev,
        onNovyNazevChange = {
            novyNazev = it
            jeDuplikat = false
        },
        onPridatMesto = {
            val nazev = novyNazev.trim()
            if (stav.mesta.any { it.nazev.equals(nazev, ignoreCase = true) }) {
                jeDuplikat = true
            } else {
                vm.pridejMesto(novyNazev)
                novyNazev = ""
            }
        },
        jeChyba = jeDuplikat,
        onSmazatMesto = {
            id -> vm.smazMesto(id)
        },
        modifier = modifier,
        onVybratMesto = onVybratMesto
    )
}

@Preview(name = "světlý", showBackground = true)
@Preview(name = "tmavá", showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MestaObsahPreview() {
    MeteoDenikTheme {
        MestaObsah(mesta = ukazkovaMesta, novyNazev = "Otrokovice", onNovyNazevChange = {}, onPridatMesto = {}, onSmazatMesto = {}, jeChyba = false, onVybratMesto = {})
    }
}
@Preview(name = "Prázdný seznam", showBackground = true)
@Composable
private fun MestaObsahPrazdnaPreview() {
    MeteoDenikTheme() {
        MestaObsah(mesta = emptyList(), novyNazev = "", onNovyNazevChange = {}, onPridatMesto = {}, jeChyba = false, onSmazatMesto = {}, onVybratMesto = {})
    }
}
@Preview(name = "Chyba", showBackground = true)
@Composable
private fun MestaObsahChybaPreview() {
    MeteoDenikTheme() {
        MestaObsah(mesta = emptyList(), novyNazev = "", onNovyNazevChange = {}, onPridatMesto = {}, onSmazatMesto = {}, jeChyba = true, onVybratMesto = {})
    }
}