package com.hiralpractical.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.rxjava3.cachedIn
import com.hiralpractical.data.repository.RepoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    repository: RepoRepository
) : ViewModel() {

    val repos = repository.getRepos()
        .cachedIn(viewModelScope)

}
