package cz.skola.meteodenik.gui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import cz.skola.meteodenik.R
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty

fun formatujTeplotu(stupneC: Double, jednotka: JednotkaTeploty): Pair<Double, String> {
    val hodnota = when (jednotka) {
        JednotkaTeploty.CELSIUS -> stupneC
        JednotkaTeploty.FAHRENHEIT -> stupneC * 9.0 / 5.0 + 32.0
    }
    val symbol = if (jednotka == JednotkaTeploty.CELSIUS) "°C" else "°F"
    return hodnota to symbol
}

@Composable
fun textTeploty(stupneC: Double, jednotka: JednotkaTeploty): String {
    val (hodnota, symbol) = formatujTeplotu(stupneC, jednotka)
    return stringResource(R.string.teplota_s_jednotkou, hodnota, symbol)
}

@Composable
fun Teplota(stupneC: Double, jednotka: JednotkaTeploty, modifier: Modifier = Modifier) {
    Text(text = textTeploty(stupneC, jednotka), modifier = modifier)
}
