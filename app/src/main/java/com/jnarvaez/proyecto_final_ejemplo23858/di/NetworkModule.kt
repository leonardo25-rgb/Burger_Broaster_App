package com.jnarvaez.proyecto_final_ejemplo23858.di

import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.CategoriaApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.PedidoApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.ProductoApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.remote.api.UsuarioApiService
import com.jnarvaez.proyecto_final_ejemplo23858.data.repository.AuthRepositoryImpl
import com.jnarvaez.proyecto_final_ejemplo23858.data.repository.CategoriaRepositoryImpl
import com.jnarvaez.proyecto_final_ejemplo23858.data.repository.PedidoRepositoryImpl
import com.jnarvaez.proyecto_final_ejemplo23858.data.repository.ProductoRepositoryImpl
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.AuthRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.CategoriaRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.PedidoRepository
import com.jnarvaez.proyecto_final_ejemplo23858.domain.repository.ProductoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val PRODUCTOS_BASE_URL = "https://i04n2lojq6.execute-api.us-east-1.amazonaws.com/"
    private const val PEDIDOS_BASE_URL = "https://bmznhk95tl.execute-api.us-east-1.amazonaws.com/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }).build()
    }

    @Provides
    @Singleton
    @ProductosRetrofit
    fun provideProductosRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(PRODUCTOS_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideProductoApiService(@ProductosRetrofit retrofit: Retrofit): ProductoApiService {
        return retrofit.create(ProductoApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideCategoriaApiService(@ProductosRetrofit retrofit: Retrofit): CategoriaApiService {
        return retrofit.create(CategoriaApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideUsuarioApiService(@ProductosRetrofit retrofit: Retrofit): UsuarioApiService {
        return retrofit.create(UsuarioApiService::class.java)
    }

    @Provides
    @Singleton
    @PedidosRetrofit
    fun providePedidosRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(PEDIDOS_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providePedidoApiService(@PedidosRetrofit retrofit: Retrofit): PedidoApiService {
        return retrofit.create(PedidoApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideProductoRepository(
        productoApi: ProductoApiService
    ): ProductoRepository {
        return ProductoRepositoryImpl(productoApi)
    }

    @Provides
    @Singleton
    fun provideCategoriaRepository(
        categoriaApi: CategoriaApiService
    ): CategoriaRepository {
        return CategoriaRepositoryImpl(categoriaApi)
    }

    @Provides
    @Singleton
    fun providePedidoRepository(
        pedidoApi: PedidoApiService
    ): PedidoRepository {
        return PedidoRepositoryImpl(pedidoApi)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        usuarioApi: UsuarioApiService
    ): AuthRepository {
        return AuthRepositoryImpl(usuarioApi)
    }
}