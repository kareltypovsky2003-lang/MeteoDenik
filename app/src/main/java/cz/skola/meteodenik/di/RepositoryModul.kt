package cz.skola.meteodenik.di

import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.MeteoRepositoryImpl
import cz.skola.meteodenik.data.nastaveni.Nastaveni
import cz.skola.meteodenik.data.nastaveni.NastaveniUloziste
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModul {

    @Binds
    @Singleton
    abstract fun vazMeteoRepository(impl: MeteoRepositoryImpl): MeteoRepository

    @Binds
    @Singleton
    abstract fun vazNastaveni(impl: NastaveniUloziste): Nastaveni
}
