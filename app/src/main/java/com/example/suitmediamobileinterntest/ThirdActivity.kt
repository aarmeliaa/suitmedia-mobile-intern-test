package com.example.suitmediamobileinterntest

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.suitmediamobileinterntest.databinding.ActivityThirdBinding
import kotlinx.coroutines.launch

class ThirdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThirdBinding
    private val api by lazy { ReqresApi.create() }
    private lateinit var adapter: UserAdapter

    private var currentPage = 1
    private var totalPages = 1
    private var isLoading = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        adapter = UserAdapter { selectedUser ->
            val resultIntent = Intent().apply {
                putExtra(SecondActivity.EXTRA_SELECTED_USER_NAME, selectedUser.fullName)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        val layoutManager = LinearLayoutManager(this)
        binding.rvUsers.layoutManager = layoutManager
        binding.rvUsers.adapter = adapter
        binding.rvUsers.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )

        binding.swipeRefresh.setOnRefreshListener {
            loadUsers(page = 1, isRefresh = true)
        }

        binding.rvUsers.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy <= 0 || isLoading) return

                val totalItemCount = layoutManager.itemCount
                val lastVisible = layoutManager.findLastVisibleItemPosition()
                if (lastVisible >= totalItemCount - 2 && currentPage < totalPages) {
                    loadUsers(page = currentPage + 1, isRefresh = false)
                }
            }
        })

        loadUsers(page = 1, isRefresh = true)
    }

    private fun loadUsers(page: Int, isRefresh: Boolean) {
        if (isLoading) return
        isLoading = true

        if (isRefresh) {
            binding.swipeRefresh.isRefreshing = true
        } else {
            binding.progressLoadingMore.visibility = View.VISIBLE
        }

        lifecycleScope.launch {
            try {
                val response = api.getUsers(page = page, perPage = 6)
                currentPage = response.page
                totalPages = response.totalPages

                if (isRefresh) {
                    adapter.submitList(response.data)
                } else {
                    adapter.appendItems(response.data)
                }

                binding.tvEmptyState.visibility =
                    if (adapter.itemCount == 0) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Toast.makeText(
                    this@ThirdActivity,
                    "Gagal memuat data: ${e.localizedMessage ?: "error"}",
                    Toast.LENGTH_SHORT
                ).show()
                binding.tvEmptyState.visibility =
                    if (adapter.itemCount == 0) View.VISIBLE else View.GONE
            } finally {
                isLoading = false
                binding.swipeRefresh.isRefreshing = false
                binding.progressLoadingMore.visibility = View.GONE
            }
        }
    }
}