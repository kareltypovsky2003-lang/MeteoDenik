package cz.skola.meteodenik.data

import android.net.Uri

object MestaKontrakt {
    const val AUTHORITY = "cz.skola.meteodenik.provider"
    const val CESTA_MESTA = "mesta"

    val URI_MESTA: Uri = Uri.parse("content://$AUTHORITY/$CESTA_MESTA")

    const val SLOUPEC_ID = "_id"
    const val SLOUPEC_NAZEV = "nazev"
    const val SLOUPEC_SIRKA = "sirka"
    const val SLOUPEC_DELKA = "delka"
    const val SLOUPEC_TEPLOTA = "teplota"

    const val TYP_SEZNAM = "vnd.android.cursor.dir/vnd.cz.skola.meteodenik.mesto"
    const val TYP_JEDEN = "vnd.android.cursor.item/vnd.cz.skola.meteodenik.mesto"
}