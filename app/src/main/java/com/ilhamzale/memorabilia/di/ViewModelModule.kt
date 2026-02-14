package com.ilhamzale.memorabilia.di

import com.ilhamzale.memorabilia.ui.addEditItem.AddEditItemViewModel
import com.ilhamzale.memorabilia.ui.editProfile.EditProfileViewModel
import com.ilhamzale.memorabilia.ui.home.HomeViewModel
import com.ilhamzale.memorabilia.ui.itemDetail.ItemDetailViewModel
import com.ilhamzale.memorabilia.ui.items.ItemsViewModel
import com.ilhamzale.memorabilia.ui.login.LoginViewModel
import com.ilhamzale.memorabilia.ui.profile.ProfileViewModel
import com.ilhamzale.memorabilia.ui.register.RegisterViewModel
import com.ilhamzale.memorabilia.ui.splash.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {    
    viewModel { SplashViewModel(get()) }
    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { HomeViewModel(get(), get()) }
    viewModel { ItemsViewModel(get(), get()) }
    viewModel { ProfileViewModel(get(), get(), get()) }
    viewModel { AddEditItemViewModel(get(), get(), get()) }
    viewModel { ItemDetailViewModel(get()) }
    viewModel { EditProfileViewModel(get(), get(), get()) }
}
