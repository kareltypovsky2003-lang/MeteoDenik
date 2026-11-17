package cz.skola.meteodenik.gui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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

@Composable
fun DetailObrazovka(onZpet: () -> Unit, vm: DetailViewModel = viewModel()) {
    val stav by vm.uiState.collectAsStateWithLifecycle()
    val mesto = stav.mesto
    Scaffold { insety ->
        Column(modifier = Modifier.padding(insety).padding(16.dp)) {
            if (mesto == null) {
                Text(stringResource(R.string.mesto_nezname))
            }
            else {
                Text(text = mesto.nazev, style = MaterialTheme.typography.headlineMedium)
                Text(text = if (mesto.teplotaC != null) {
                    stringResource(R.string.teplota_format, mesto.teplotaC)
                } else {
                    stringResource(R.string.teplota_chybi)
                })
            }
            Button(onClick = onZpet) {Text("Zpět")}
        }
    }
}