package com.myflix.app.data.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class TitleListResponse(
    @SerializedName("titles") val titles: List<Title>? = null,
    @SerializedName("total_results") val totalResults: Int? = null,
    @SerializedName("page") val page: Int? = null
)


data class Title(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("imdb_id") val imdbId: String? = null,
    @SerializedName("tmdb_id") val tmdbId: Int? = null,
    @SerializedName("tmdb_type") val tmdbType: String? = null,
    @SerializedName("type") val type: String? = null
)

data class TitleDetailsResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("plot_overview") val plotOverview: String? = null,
    @SerializedName("type") val type: String? = null,
    @SerializedName("runtime_minutes") val runtime: Int? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("user_rating") val rating: Float? = null,
    @SerializedName("poster") val poster: String? = null,
    @SerializedName("backdrop") val backdrop: String? = null,
    @SerializedName("cast") val cast: List<CastMember>? = null,
    @SerializedName("sources") val sources: List<Source>? = null,
    @SerializedName("genre_names") val genreNames: List<String>? = null
)

data class CastMember(
    @SerializedName("name") val name: String,
    @SerializedName("role") val role: String? = null
)

data class Source(
    @SerializedName("source_id") val sourceId: Int,
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("region") val region: String? = null,
    @SerializedName("web_url") val webUrl: String? = null,
    @SerializedName("format") val format: String? = null
)

data class ReleasesResponse(
    val releases: List<Release>
)

data class Release(
    val id: Int,
    val title: String,
    val type: String,
    val tmdb_id: Int,
    val tmdb_type: String,
    val imdb_id: String?,
    val season_number: Int?, // nullable because it can be null
    val poster_url: String,
    val source_release_date: String,
    val source_id: Int,
    val source_name: String,
    val is_original: Int
)

data class RecentlyWatched(
    val id: Int,
    val title: String,
    val posterUrl: String,
    val progress: Float
)
