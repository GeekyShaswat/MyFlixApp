package com.myflix.app.data.repository

import com.myflix.app.data.api.WatchmodeApiService
import com.myflix.app.data.model.Title
import com.myflix.app.data.model.TitleDetailsResponse
import io.reactivex.rxjava3.core.Single
import android.util.Log
import com.myflix.app.data.model.ReleasesResponse
import java.util.Date

class MovieRepository(private val apiService: WatchmodeApiService) {

    companion object {
        const val ACTION = 1
        const val COMEDY = 2
        const val DRAMA = 3
        const val THRILLER = 4
        const val HORROR = 5
        const val SCIFI = 6
        const val ROMANCE = 7
        const val ANIMATION = 8
        const val CRIME = 9
        const val FANTASY = 10
    }

    fun getMoviesByGenre(genreId: Int, limit: Int = 10): Single<List<Title>> {
        Log.d("MovieRepository", "Fetching movies for genre ID: $genreId")
        return apiService.getTitlesByGenre(
            types = "movie",
            genres = genreId,
            limit = limit
        ).map { response ->
            val titles = response.titles ?: emptyList()
            Log.d("MovieRepository", "Received ${titles.size} movies for genre $genreId")
            titles
        }
            .onErrorReturn { error ->
                Log.e("MovieRepository", "Error fetching movies for genre $genreId: ${error.message}")
                emptyList()
            }
    }

    fun getTvShowsByGenre(genreId: Int, limit: Int = 10): Single<List<Title>> {
        Log.d("MovieRepository", "Fetching TV shows for genre ID: $genreId")
        return apiService.getTitlesByGenre(
            types = "tv_series",
            genres = genreId,
            limit = limit
        ).map { response ->
            val titles = response.titles ?: emptyList()
            Log.d("MovieRepository", "Received ${titles.size} TV shows for genre $genreId")
            titles
        }
            .onErrorReturn { error ->
                Log.e("MovieRepository", "Error fetching TV shows for genre $genreId: ${error.message}")
                emptyList()
            }
    }

    fun getTitleDetails(id: Int): Single<TitleDetailsResponse> {
        Log.d("MovieRepository", "Fetching details for title ID: $id")
        return apiService.getTitleDetails(id)
            .doOnSuccess { details ->
                Log.d("MovieRepository", "Successfully fetched details for: ${details.title}")
            }
            .doOnError { error ->
                Log.e("MovieRepository", "Error fetching details for title $id: ${error.message}")
            }
    }

    fun getLatestRelease(startDate : Int , endDate : Int, limit : Int): Single<ReleasesResponse> {
        Log.d("MovieRepository", "Fetching latest releases")
        return apiService.getLatestRelease(
            startDate = startDate,
            endDate = endDate,
            limit = limit
        )
    }

}