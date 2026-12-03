package com.servicelynext.di

import android.content.Context
import com.servicelynext.data.datasource.ShellDataSource
import com.servicelynext.data.local.preferences.AppPreferences
import com.servicelynext.data.repository.PreferencesRepository
import com.servicelynext.data.repository.PreferencesRepositoryImpl
import com.servicelynext.data.repository.ServiceRepository
import com.servicelynext.data.repository.ServiceRepositoryImpl
import com.servicelynext.data.repository.WakelockRepository
import com.servicelynext.data.repository.WakelockRepositoryImpl
import com.servicelynext.domain.usecase.*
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
    fun provideShellDataSource(): ShellDataSource = ShellDataSource()

    @Provides
    @Singleton
    fun provideAppPreferences(@ApplicationContext context: Context): AppPreferences =
        AppPreferences(context)

    @Provides
    @Singleton
    fun provideServiceRepository(
        shell: ShellDataSource,
        prefs: AppPreferences
    ): ServiceRepository = ServiceRepositoryImpl(shell, prefs)

    @Provides
    @Singleton
    fun provideWakelockRepository(
        shell: ShellDataSource
    ): WakelockRepository = WakelockRepositoryImpl(shell)

    @Provides
    @Singleton
    fun providePreferencesRepository(prefs: AppPreferences): PreferencesRepository =
        PreferencesRepositoryImpl(prefs)

    // Use cases
    @Provides @Singleton fun provideCheckRootUseCase(shell: ShellDataSource): CheckRootUseCase = CheckRootUseCase(shell)
    @Provides @Singleton fun provideGetServicesUseCase(repo: ServiceRepository): GetServicesUseCase = GetServicesUseCase(repo)
    @Provides @Singleton fun provideToggleServiceUseCase(repo: ServiceRepository): ToggleServiceUseCase = ToggleServiceUseCase(repo)
    @Provides @Singleton fun provideBulkToggleUseCase(repo: ServiceRepository): BulkToggleUseCase = BulkToggleUseCase(repo)
    @Provides @Singleton fun provideGetWakelocksUseCase(repo: WakelockRepository): GetWakelocksUseCase = GetWakelocksUseCase(repo)
    @Provides @Singleton fun provideReleaseWakelockUseCase(repo: WakelockRepository): ReleaseWakelockUseCase = ReleaseWakelockUseCase(repo)
    @Provides @Singleton fun provideApplyWakelockRuleUseCase(repo: WakelockRepository): ApplyWakelockRuleUseCase = ApplyWakelockRuleUseCase(repo)
}
