package com.letr.dimosiadiav

import android.app.Application
import com.letr.dimosiadiav.data.remote.appModule
import com.letr.dimosiadiav.utilities.deleteOldDiavoulefsiCache
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import java.io.File

class DiavApplication: Application() {
    override fun onCreate() {
    super.onCreate()
        deleteOldDiavoulefsiCache(File(cacheDir,"open_delib_cache"))
        startKoin {
        androidLogger()
        androidContext(this@DiavApplication)
        modules(appModule)
    }
}
}