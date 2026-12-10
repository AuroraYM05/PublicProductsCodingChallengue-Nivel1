package com.aurora03.publicproductcodingchallengecompose.core.di

import com.aurora03.publicproductcodingchallengecompose.data.service.ApiService
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton
import com.aurora03.publicproductcodingchallengecompose.BuildConfig
import okhttp3.Interceptor
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = BuildConfig.BASE_URL
    private const val TOKEN = BuildConfig.ACCESS_TOKEN

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor{
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
            redactHeader("Authorization")
        }
    }

    // Interceptor encargado de agregar el token a la consulta personal.
    @Provides
    @Singleton
    fun provideAuthInterceptor(): Interceptor {
        return Interceptor { chain ->

            // Obtiene la petición original.
            val originalRequest = chain.request()

            // Identifica el endpoint personal.
            val isPersonalProducts =
                originalRequest.url.encodedPath == "/api/v1/products"

            // Agrega el token únicamente a la petición personal.
            val newRequest = if (isPersonalProducts && TOKEN.isNotBlank()) {
                originalRequest.newBuilder()
                    .header("Authorization", "Bearer $TOKEN")
                    .build()
            } else {
                originalRequest
            }

            // Continúa con la petición.
            chain.proceed(newRequest)
        }
    }
    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            //Tiempo para establecer conexion con el servidor
            .connectTimeout(15, TimeUnit.SECONDS)
            //Tiempo maximo de espera para recibir los datos
            .readTimeout(15, TimeUnit.SECONDS)
            //Tiempo maximo para enviar datos al servidor
            .writeTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .build()
    }

    @Provides
    @Singleton
    fun providesRetrofit(okHttpClient: OkHttpClient, moshi: Moshi): Retrofit{
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}