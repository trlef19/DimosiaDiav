package com.letr.dimosiadiav.data.remote

/**Αντικείμενο με όλους τους πιθανούς συνδέσμους api*/
object OpenGovHttpRoutes {
    private const val BASE_URL = "https://opengov.gr/wp-json/opengov/v1"
    const val POSTS = "$BASE_URL/all-posts"

    const val POST_DETAILS = "$BASE_URL/post/"
    //const val POST_DETAILS = "$BASE_URL/deliberation/"
}