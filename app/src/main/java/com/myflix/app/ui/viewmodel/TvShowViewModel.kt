package com.myflix.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.myflix.app.data.model.Title
import com.myflix.app.data.repository.MovieRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import android.util.Log
import kotlin.collections.plus

class TvShowViewModel(private val repository: MovieRepository) : ViewModel() {

    private val disposables = CompositeDisposable()

    private val _tvShowsState = MutableStateFlow<Map<String, List<Title>>>(emptyMap())
    val tvShowsState: StateFlow<Map<String, List<Title>>> = _tvShowsState

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Genre mapping with IDs
    private val genres = listOf(
        "Action" to MovieRepository.ACTION,
        "Comedy" to MovieRepository.COMEDY,
        "Drama" to MovieRepository.DRAMA,
        "Thriller" to MovieRepository.THRILLER,
        "Horror" to MovieRepository.HORROR,
        "Sci-Fi" to MovieRepository.SCIFI,
        "Romance" to MovieRepository.ROMANCE,
        "Animation" to MovieRepository.ANIMATION,
        "Crime" to MovieRepository.CRIME,
        "Fantasy" to MovieRepository.FANTASY
    )

    fun loadTvShows() {
        _isLoading.value = true
        _error.value = null

        Log.d("TvShowViewModel", "Starting to load TV shows for ${genres.size} genres")

        val singles = genres.map { (genreName, genreId) ->
            repository.getTvShowsByGenre(genreId)
                .map { genreName to it }
        }

        val disposable = Single.zip(singles) { results ->
            results.map { it as Pair<String, List<Title>> }.toMap()
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { result ->
                    Log.d("TvShowViewModel", "Successfully loaded TV shows: $result")
                    _tvShowsState.value = result
                    _isLoading.value = false
                },
                { throwable ->
                    Log.e("TvShowViewModel", "Error loading TV shows", throwable)
                    _error.value = throwable.message ?: "Unknown error occurred"
                    _isLoading.value = false
                }
            )

        disposables.add(disposable)
    }

    fun loadMoreTvShows( genreName: String){
        val genreId = genres.find { it.first == genreName }?.second ?: return
        val currentTvShowMap = _tvShowsState.value[genreName]
        val newLimit = currentTvShowMap?.size?.plus(10) ?: 10
        val disposable = repository.getTvShowsByGenre(genreId, newLimit)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { result ->
                    val updatedMap = _tvShowsState.value.toMutableMap()
                    updatedMap[genreName] =  result
                    _tvShowsState.value = updatedMap
                },
                { throwable ->
                    Log.e("TvShow View Model", "Error loading movies", throwable)
                    _error.value = throwable.message ?: "Unknown error occurred"
                }
            )
        disposables.add(disposable)
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}