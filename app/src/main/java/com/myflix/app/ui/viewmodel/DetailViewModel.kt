package com.myflix.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.myflix.app.data.model.TitleDetailsResponse
import com.myflix.app.data.repository.MovieRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class DetailViewModel(private val repository: MovieRepository) : ViewModel() {

    private val disposables = CompositeDisposable()

    private val _detailState = MutableStateFlow<TitleDetailsResponse?>(null)
    val detailState: StateFlow<TitleDetailsResponse?> = _detailState

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadDetails(id: Int) {
        _isLoading.value = true
        _error.value = null

        val disposable = repository.getTitleDetails(id)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { result ->
                    _detailState.value = result
                    _isLoading.value = false
                },
                { throwable ->
                    _error.value = throwable.message ?: "Unknown error occurred"
                    _isLoading.value = false
                }
            )

        disposables.add(disposable)
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}