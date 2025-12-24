package com.hiralpractical.data.paging

import androidx.paging.PagingState
import androidx.paging.rxjava3.RxPagingSource
import com.hiralpractical.data.api.GitHubApi
import com.hiralpractical.data.model.Repo
import io.reactivex.rxjava3.core.Single

class RepoPagingSource(
    private val api: GitHubApi
) : RxPagingSource<Int, Repo>() {

    override fun getRefreshKey(state: PagingState<Int, Repo>): Int? {
        // Try to find the page key closest to the last accessed position
        return state.anchorPosition?.let { anchorPosition ->
            val closestPage = state.closestPageToPosition(anchorPosition)
            closestPage?.prevKey?.plus(1)
                ?: closestPage?.nextKey?.minus(1)
        }
    }

    override fun loadSingle(
        params: LoadParams<Int>
    ): Single<LoadResult<Int, Repo>> {

        val page = params.key ?: 1

        return api.getRepos(page, params.loadSize)
            .map { dtoList -> dtoList.map { it.toDomain() } }
            .map<LoadResult<Int, Repo>> { repos ->
                LoadResult.Page(
                    data = repos,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (repos.isEmpty()) null else page + 1
                )
            }
            .onErrorReturn { LoadResult.Error(it) }
    }
}
