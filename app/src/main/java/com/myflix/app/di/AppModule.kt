package com.myflix.app.di

import com.myflix.app.data.api.WatchmodeApiService
import com.myflix.app.data.repository.MovieRepository
import com.myflix.app.ui.viewmodel.DetailViewModel
import com.myflix.app.ui.viewmodel.HomeScreenViewModel
import com.myflix.app.ui.viewmodel.MovieViewModel
import com.myflix.app.ui.viewmodel.TvShowViewModel
import okhttp3.OkHttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {

    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Accept", "application/json")
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://api.watchmode.com/v1/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build()
    }

    single<WatchmodeApiService> {
        get<Retrofit>().create(WatchmodeApiService::class.java)
    }

    single { MovieRepository(get()) }

    viewModel { MovieViewModel(get()) }
    viewModel { TvShowViewModel(get()) }
    viewModel { DetailViewModel(get()) }
    viewModel { HomeScreenViewModel(get ()) }
}
