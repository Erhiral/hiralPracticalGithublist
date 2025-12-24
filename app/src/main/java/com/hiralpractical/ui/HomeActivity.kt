package com.hiralpractical.ui

import android.graphics.Insets
import android.os.Bundle
import android.view.View
import android.widget.Toast

import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

import androidx.paging.LoadState
import androidx.recyclerview.widget.LinearLayoutManager
import com.hiralpractical.R
import com.hiralpractical.databinding.ActivityHomeBinding
import com.hiralpractical.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.Disposable
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest

@AndroidEntryPoint
class HomeActivity : AppCompatActivity()
{

    private val viewModel: MainViewModel by viewModels()

    private lateinit var binding : ActivityHomeBinding
    private var disposable: Disposable? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        WindowCompat.setDecorFitsSystemWindows(window, true)
        //window.statusBarColor = ContextCompat.getColor(this, R.color.purple_200)
        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = true

        ViewCompat.setOnApplyWindowInsetsListener(binding.lvroot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, systemBars.top, 0, 0)
            insets
        }




        val adapter = RepoPagingAdapter()

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter


        disposable = viewModel.repos
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { pagingData ->
                adapter.submitData(lifecycle, pagingData)
            }



        // Swipe to refresh
        binding.swipeRefresh.setOnRefreshListener {
            adapter.refresh()
        }

        //  Loader + Error handling
        adapter.addLoadStateListener { loadState ->

            // Show swipe loader on initial load / refresh
            binding.swipeRefresh.isRefreshing =
                loadState.refresh is LoadState.Loading

            // Handle error state
            val errorState = loadState.refresh as? LoadState.Error
            errorState?.let {
                Toast.makeText(
                    this,
                    it.error.localizedMessage ?: "Something went wrong",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }



    }