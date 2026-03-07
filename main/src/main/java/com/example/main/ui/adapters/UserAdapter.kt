package com.example.main.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.main.databinding.ItemUserBinding
import com.example.main.domain.User

class UserAdapter(val userList: MutableList<User>, private val listener: OnClickListener) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(userList[position])
    }

    override fun getItemCount(): Int {
        return userList.size
    }

    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: User) {
            binding.root.setOnLongClickListener {
                listener.deleteUser(bindingAdapterPosition)
                true
            }
            binding.textUserId.text = item.id.toString()
            binding.textUserName.text = item.name
        }
    }

    interface OnClickListener {
        fun deleteUser(position: Int)
    }
}