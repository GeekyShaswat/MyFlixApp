package com.myflix.app.ui.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import com.myflix.app.data.model.ReleasesResponse
import com.myflix.app.data.repository.MovieRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HomeScreenViewModel( private val repository: MovieRepository) : ViewModel() {

    private val disposables = CompositeDisposable()

    private val _releaseState = MutableStateFlow<ReleasesResponse?>(null)
    val releaseState : StateFlow<ReleasesResponse?> = _releaseState

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    @RequiresApi(Build.VERSION_CODES.O)
    fun getLatestRelease(){
        val currentDate = LocalDate.now()
        val startDate = currentDate.minusDays(10)
        val endDate = currentDate.plusDays(10)
        val formatter = DateTimeFormatter.ofPattern("yyyyMMdd")
        val formattedStartDate = startDate.format(formatter).toInt()
        val formattedEndDate = endDate.format(formatter).toInt()

        val disposable = repository.getLatestRelease(formattedStartDate, formattedEndDate, 15)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { response ->
                    _releaseState.value = response
                },
                { error ->
                    error.printStackTrace()
                }
            )
        disposables.add(disposable)
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}