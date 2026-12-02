package com.adrc95.iberia.di

import com.adrc95.iberia.di.qualifier.BaseUrl
import com.adrc95.iberia.framework.network.NetworkConstants.JSON_TYPE
import com.adrc95.iberia.framework.network.service.AeroDataBoxService
import com.adrc95.iberia.mockwebserver.MockWebServerUrlHolder
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [NetworkModule::class],
)
object NetworkTestModule {
    @Provides
    @BaseUrl
    fun provideBaseUrl(): String = MockWebServerUrlHolder.baseUrl

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        isLenient = true
        ignoreUnknownKeys = true
        coerceInputValues = true
        explicitNulls = false
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideRetrofit(
        @BaseUrl baseUrl: String,
        okHttpClient: OkHttpClient,
        json: Json,
    ): Retrofit = Retrofit
        .Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory(JSON_TYPE.toMediaType()))
        .build()

    @Provides
    @Singleton
    fun provideAeroDataBoxService(retrofit: Retrofit): AeroDataBoxService = retrofit.create(AeroDataBoxService::class.java)
}
