package com.adrc95.iberia.di

import android.content.Context
import com.adrc95.iberia.BuildConfig
import com.adrc95.iberia.di.qualifier.BaseUrl
import com.adrc95.iberia.framework.network.NetworkConstants.AERODATABOX_HOST
import com.adrc95.iberia.framework.network.NetworkConstants.CACHE_DIR
import com.adrc95.iberia.framework.network.NetworkConstants.CACHE_SIZE
import com.adrc95.iberia.framework.network.NetworkConstants.CONNECT_TIMEOUT_SECONDS
import com.adrc95.iberia.framework.network.NetworkConstants.JSON_TYPE
import com.adrc95.iberia.framework.network.NetworkConstants.RAPIDAPI_HOST_HEADER
import com.adrc95.iberia.framework.network.NetworkConstants.RAPIDAPI_KEY_HEADER
import com.adrc95.iberia.framework.network.NetworkConstants.READ_TIMEOUT_SECONDS
import com.adrc95.iberia.framework.network.NetworkConstants.WRITE_TIMEOUT_SECONDS
import com.adrc95.iberia.framework.network.service.AeroDataBoxService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.io.File
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    @BaseUrl
    fun provideBaseUrl(): String = BuildConfig.API_URL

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
    fun provideCache(@ApplicationContext context: Context): Cache = Cache(
        directory = File(context.cacheDir, CACHE_DIR),
        maxSize = CACHE_SIZE,
    )

    @Provides
    @Singleton
    fun provideOkHttpClient(cache: Cache): OkHttpClient {
        val loggingInterceptor =
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        val rapidApiInterceptor =
            okhttp3.Interceptor { chain ->
                val request =
                    chain
                        .request()
                        .newBuilder()
                        .addHeader(RAPIDAPI_KEY_HEADER, BuildConfig.RAPIDAPI_KEY)
                        .addHeader(RAPIDAPI_HOST_HEADER, AERODATABOX_HOST)
                        .build()
                chain.proceed(request)
            }
        val builder =
            OkHttpClient
                .Builder()
                .addInterceptor(rapidApiInterceptor)
        if (BuildConfig.DEBUG) {
            builder.addInterceptor(loggingInterceptor)
        }
        return builder
            .cache(cache)
            .connectTimeout(CONNECT_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(WRITE_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        @BaseUrl baseUrl: String,
        okHttpClient: OkHttpClient,
        json: Json,
    ): Retrofit {
        val contentType = JSON_TYPE.toMediaType()
        return Retrofit
            .Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    @Provides
    @Singleton
    fun provideAeroDataBoxService(retrofit: Retrofit): AeroDataBoxService = retrofit.create(AeroDataBoxService::class.java)
}
