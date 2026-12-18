package com.letr.dimosiadiav.data.remote

import com.letr.dimosiadiav.MainViewModel
import kotlinx.io.files.Path
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import java.io.File

val appModule = module {
    single {
        val cacheDir = File(androidContext().cacheDir, "open_delib_cache")
        OpenGovService.create(Path(cacheDir.absolutePath))}
    //single { HttpClient(Android) }
    viewModel { MainViewModel(get()) }
}