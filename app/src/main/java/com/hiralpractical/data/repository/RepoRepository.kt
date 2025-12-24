package com.hiralpractical.data.repository

import androidx.lifecycle.LiveData
import androidx.paging.PagingData
import com.hiralpractical.data.model.Repo
import io.reactivex.rxjava3.core.Flowable

interface RepoRepository {
    fun getRepos(): Flowable<PagingData<Repo>>
}
