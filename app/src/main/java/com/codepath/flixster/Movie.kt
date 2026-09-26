package com.codepath.flixster

import com.google.gson.annotations.SerializedName

/**
 * The Model for storing a single movie from the movie database now_playing endpoint
 *
 * SerializedName tags MUST match the JSON response for the
 * object to correctly parse with the gson library.
 */
class Movie {

    // movie id field
    @JvmField
    @SerializedName("id")
    var id: Int = 0

    // title field
    @JvmField
    @SerializedName("title")
    var title: String? = null

    // description/overview field
    @JvmField
    @SerializedName("overview")
    var description: String? = null

    // data field
    @JvmField
    @SerializedName("release_date")
    var releaseDate: String? = null

    // rating fireld
    @JvmField
    @SerializedName("vote_average")
    var voteAverage: Double = 0.0

    // poster fieldf
    @SerializedName("poster_path")
    private var posterPath: String? = null

    // Convenience property to access poster image urls
    val posterUrl: String?
        get() = posterPath?.let { IMAGE_BASE_URL + it }

    companion object {
        // add base url in order to get full poster url
        private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500/"
    }
}
