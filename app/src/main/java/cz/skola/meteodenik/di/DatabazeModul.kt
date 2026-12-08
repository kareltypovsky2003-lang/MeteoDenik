package cz.skola.meteodenik.di

import android.content.Context
import android.util.Log
import androidx.room.Room
import cz.skola.meteodenik.data.local.MestoDao
import cz.skola.meteodenik.data.local.MeteoDatabaze
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabazeModul {

    @Provides
    @Singleton
    fun poskytniDatabazi(@ApplicationContext context: Context): MeteoDatabaze {
        Log.d("DatabazeModul", "Vytvářím instanci MeteoDatabaze")
        return Room.databaseBuilder(context, MeteoDatabaze::class.java, "meteo.db")
            // POUZE VE VÝVOJI: chybí-li migrace na novou verzi, databázi smaže a založí prázdnou.
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    @Provides
    fun poskytniMestoDao(databaze: MeteoDatabaze): MestoDao = databaze.mestoDao()
}
