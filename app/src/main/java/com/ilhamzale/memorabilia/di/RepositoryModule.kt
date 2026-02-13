package com.ilhamzale.memorabilia.di

import com.ilhamzale.memorabilia.data.datastore.ThemePreferences
import com.ilhamzale.memorabilia.data.repository.AuthRepository
import com.ilhamzale.memorabilia.data.repository.AuthRepositoryImpl
import com.ilhamzale.memorabilia.data.repository.CloudinaryRepository
import com.ilhamzale.memorabilia.data.repository.CloudinaryRepositoryImpl
import com.ilhamzale.memorabilia.data.repository.InventoryRepository
import com.ilhamzale.memorabilia.data.repository.InventoryRepositoryImpl
import com.ilhamzale.memorabilia.data.repository.UserRepository
import com.ilhamzale.memorabilia.data.repository.UserRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    single { ThemePreferences(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<InventoryRepository> { InventoryRepositoryImpl(get()) }
    single<UserRepository> { UserRepositoryImpl(get(), get()) }
    single<CloudinaryRepository> { CloudinaryRepositoryImpl(get()) }
}
