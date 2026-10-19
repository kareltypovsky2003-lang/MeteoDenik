package cz.utb.meteodenik.cv04.prehled

fun Double.jakoCelsia(): String = "$this C"

data class Mesto(val nazev: String, val teplota: Double) {
    fun popis(): String = "$nazev: ${teplota.jakoCelsia()}"
}

sealed interface Stav {
    data object Nacita : Stav
    data object Chyba : Stav
    data object Prazdno : Stav
    data class Hotovo(val mesta: List<Mesto>): Stav
}

class Prehled(private val mesta: List<Mesto>) {
    var stav: Stav = if (mesta.isEmpty()) Stav.Prazdno else Stav.Hotovo(mesta)

    fun textStavu(): String = when (val aktualniStav = stav) {
        is Stav.Nacita -> "Načítám"
        is Stav.Chyba -> "Chyba"
        is Stav.Prazdno -> "Nic tu není"
        is Stav.Hotovo -> "Měst: ${aktualniStav.mesta.size}"
    }

    fun nejteplejsi(): Mesto? = mesta.maxByOrNull { it.teplota }

    fun vypis() {
        mesta.forEach { println(it.popis()) }
        println(textStavu())
        nejteplejsi()?.let { nej ->
            println("Nejteplejši: ${nej.nazev} (${nej.teplota.jakoCelsia()})")
        }
    }
}

fun main() {
    val prehled = Prehled(
        listOf(
            Mesto("Zlín",21.4),
            Mesto("Brno", 23.0),
            Mesto("Otrokovice", 20.9)
        )
    )
    prehled.vypis()
}