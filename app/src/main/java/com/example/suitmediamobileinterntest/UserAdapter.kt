package com.example.suitmediamobileinterntest

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.suitmediamobileinterntest.databinding.ItemUserBinding

class UserAdapter(
    private val onClick: (UserDto) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    private val items = mutableListOf<UserDto>()

    fun submitList(newItems: List<UserDto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    fun appendItems(moreItems: List<UserDto>) {
        val start = items.size
        items.addAll(moreItems)
        notifyItemRangeInserted(start, moreItems.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: UserDto) {
            binding.tvUserName.text = user.fullName
            binding.tvUserEmail.text = user.email

            Glide.with(binding.ivAvatar)
                .load(user.avatar)
                .circleCrop()
                .placeholder(R.drawable.btn_add_photo)
                .error(R.drawable.btn_add_photo)
                .into(binding.ivAvatar)

            binding.root.setOnClickListener { onClick(user) }
        }
    }
}