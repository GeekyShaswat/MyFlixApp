package com.myflix.app.data.api

import com.myflix.app.FlavourConstant
import com.myflix.app.data.model.ReleasesResponse
import com.myflix.app.data.model.TitleDetailsResponse
import com.myflix.app.data.model.TitleListResponse
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface WatchmodeApiService {

    @GET("list-titles/")
    fun getTitlesByGenre(
        @Query("apiKey") apiKey: String = FlavourConstant.WATCHMODE_API_KEY,
        @Query("types") types: String,
        @Query("genres") genres: Int, // Changed to Int for genre ID
        @Query("limit") limit: Int = 10
    ): Single<TitleListResponse>

    @GET("title/{id}/details/")
    fun getTitleDetails(
        @Path("id") id: Int,
        @Query("apiKey") apiKey: String = FlavourConstant.WATCHMODE_API_KEY,
        @Query("append_to_response") append: String = "sources"
    ): Single<TitleDetailsResponse>

    @GET("releases/")
    fun getLatestRelease(
        @Query("apiKey") apiKey: String = FlavourConstant.WATCHMODE_API_KEY,
        @Query("start_date") startDate : Int,
        @Query("end_date") endDate : Int,
        @Query("limit") limit: Int = 10
    ): Single<ReleasesResponse>
}