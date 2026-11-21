package com.example.burgerbroasterapp.di

import com.example.burgerbroasterapp.data.repository.PersonalizarRepositoryImpl
import com.example.burgerbroasterapp.domain.repository.PersonalizarRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PersonalizarModule {

    @Binds
    @Singleton
    abstract fun bindPersonalizarRepository(
        impl: PersonalizarRepositoryImpl
    ): PersonalizarRepository
}