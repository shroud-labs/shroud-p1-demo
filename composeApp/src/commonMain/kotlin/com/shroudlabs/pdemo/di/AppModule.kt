package com.shroudlabs.pdemo.di

import com.shroudlabs.pdemo.data.GreetingRepository
import com.shroudlabs.pdemo.home.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    singleOf(::GreetingRepository)
    viewModelOf(::HomeViewModel)
}
