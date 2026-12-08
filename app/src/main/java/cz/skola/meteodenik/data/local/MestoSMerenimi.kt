package cz.skola.meteodenik.data.local

import androidx.room.Embedded
import androidx.room.Relation

/** Tvar výsledku dotazu spojujícího město a jeho měření (není tabulka). */
data class MestoSMerenimi(
    @Embedded val mesto: MestoEntity,
    @Relation(parentColumn = "id", entityColumn = "mesto_id")
    val mereni: List<ZaznamEntity>
)
