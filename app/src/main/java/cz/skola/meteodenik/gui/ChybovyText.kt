package cz.skola.meteodenik.gui

import androidx.annotation.StringRes
import cz.skola.meteodenik.R
import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.model.StavPocasi

@StringRes
fun DuvodSelhani.textProUzivatele(): Int = when (this) {
    DuvodSelhani.BEZ_PRIPOJENI -> R.string.chyba_bez_pripojeni
    DuvodSelhani.SERVER_NEODPOVIDA -> R.string.chyba_server_neodpovida
    DuvodSelhani.PRILIS_MNOHO_DOTAZU -> R.string.chyba_prilis_mnoho_dotazu
    DuvodSelhani.CHYBA_POZADAVKU -> R.string.chyba_pozadavku
    DuvodSelhani.CHYBA_SERVERU -> R.string.chyba_serveru
    DuvodSelhani.NEPLATNA_ODPOVED -> R.string.chyba_neplatna_odpoved
    DuvodSelhani.JINA_CHYBA_SITE -> R.string.chyba_jina_site
}

@StringRes
fun StavPocasi.textProUzivatele(): Int = when (this) {
    StavPocasi.DEST -> R.string.stav_dest
    StavPocasi.MLHA -> R.string.stav_mlha
    StavPocasi.JASNO -> R.string.stav_jasno
    StavPocasi.BOURKA -> R.string.stav_bourka
    StavPocasi.NEZNAMY -> R.string.stav_neznamy
    StavPocasi.SNEZENI -> R.string.stav_snezeni
    StavPocasi.MRHOLENI -> R.string.stav_mrholeni
    StavPocasi.PREHANKY -> R.string.stav_prehanky
    StavPocasi.ZATAZENO -> R.string.stav_zatazeno
    StavPocasi.POLOJASNO -> R.string.stav_polojasno
}