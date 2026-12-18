package com.letr.dimosiadiav.data.remote

import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import com.letr.dimosiadiav.post1
import com.letr.dimosiadiav.post2
import com.letr.dimosiadiav.post3
import com.letr.dimosiadiav.postDetails

/**Ένα dummy αντικείμενο για βοηθητικούς σκοπούς*/
object OpenGovServicePreview : OpenGovService {

    //για το preview της main
    override suspend fun getDiavouleuseis(): Result<List<DiavoulefsiPost>, NetworkError> {
        return Result.Success(listOf(post1, post2, post3))
    }

    //για το preview της DiavoulefsiDetails.kt
    override suspend fun getDiavoulefsiDetails(postId: Int , siteId: Int): DiavoulefsiPost {
        return postDetails
    }

    //για το preview της Post.kt
    fun getPreviewDiavouleuseis(): List<DiavoulefsiPost> {
        return listOf(post1)
    }
}