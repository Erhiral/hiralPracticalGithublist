package com.hiralpractical.data.api

import com.hiralpractical.data.model.RepoDto
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Query

interface GitHubApi {
    @GET("orgs/square/repos")

    fun getRepos(
        @Query("page") page: Int,
        @Query("per_page") size: Int
    ): Single<List<RepoDto>>
}