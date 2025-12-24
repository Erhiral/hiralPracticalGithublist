package com.hiralpractical.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.hiralpractical.R
import com.hiralpractical.data.model.Repo

class RepoPagingAdapter :
    PagingDataAdapter<Repo, RepoPagingAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_repo, p, false))

    override fun onBindViewHolder(h: VH, p: Int) = h.bind(getItem(p))

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        fun bind(repo: Repo?) {
            itemView.findViewById<TextView>(R.id.repoName).text = repo?.name
            itemView.findViewById<TextView>(R.id.repoDescription).text =
                repo?.description ?: ""
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Repo>() {
            override fun areItemsTheSame(o: Repo, n: Repo) = o.name == n.name
            override fun areContentsTheSame(o: Repo, n: Repo) = o == n
        }
    }
}
