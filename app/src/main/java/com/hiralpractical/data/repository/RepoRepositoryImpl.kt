package com.hiralpractical.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.rxjava3.flowable
import com.hiralpractical.data.api.GitHubApi
import com.hiralpractical.data.model.Repo
import com.hiralpractical.data.paging.RepoPagingSource
import io.reactivex.rxjava3.core.Flowable
import javax.inject.Inject

class RepoRepositoryImpl @Inject constructor(
    private val api: GitHubApi
) : RepoRepository {

    override fun getRepos(): Flowable<PagingData<Repo>> =
        Pager(PagingConfig(pageSize = 20)) {
            RepoPagingSource(api)
        }.flowable
}
