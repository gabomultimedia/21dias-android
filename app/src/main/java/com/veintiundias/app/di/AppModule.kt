package com.veintiundias.app.di

import android.content.Context
import com.veintiundias.app.data.api.ApiClient
import com.veintiundias.app.data.local.PreferencesManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager {
        return PreferencesManager(context)
    }

    @Provides
    @Singleton
    fun provideApiClient(preferencesManager: PreferencesManager): ApiClient {
        return ApiClient(preferencesManager)
    }
}