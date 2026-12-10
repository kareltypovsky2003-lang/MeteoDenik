package cz.skola.meteodenik.prace

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import java.util.concurrent.TimeUnit

object Planovac {
    const val JMENO_HISTORIE = "historie-aktualizace"

    fun naplanujHistorii(context: Context, nazevMesta: String = "Zlín") {
        val podminky = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()
        val pozadavek = PeriodicWorkRequestBuilder<HistorieWorker>(15, TimeUnit.MINUTES)
            .setInputData(workDataOf(HistorieWorker.KLIC_MESTO to nazevMesta))
            .setConstraints(podminky)
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.SECONDS)
            .addTag("meteo")
            .build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            JMENO_HISTORIE,
            ExistingPeriodicWorkPolicy.UPDATE,
            pozadavek
        )
    }
}