package cz.skola.meteodenik.gui

import android.content.res.Configuration
import cz.skola.meteodenik.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cz.skola.meteodenik.ui.theme.MeteoDenikTheme


@Composable
fun VizitkaKarta(jmeno: String, obor: String, email: String, modifier: Modifier = Modifier) {
    val string = stringResource(R.string.vizitka_avatar_popis, jmeno)
    Card(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(56.dp).clip(CircleShape).semantics{ contentDescription = string }
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center) {
                Text(jmeno.take(1).uppercase(), color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(jmeno, style = MaterialTheme.typography.titleLarge)
                Text(obor, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(stringResource(R.string.vizitka_email_popis, email), style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Preview(name = "Světlý", showBackground = true)
@Preview(name = "Tmavý", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Velké písmo", showBackground = true, fontScale = 1.5f)

@Composable
private fun VizitkaKartaPreview() {
    MeteoDenikTheme()  { VizitkaKarta("Karel", "Kyb", "k_typovksy@utb.cz") }
}