package com.example.userprofileregistration.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userprofileregistration.databinding.ItemUserProfileBinding
import com.example.userprofileregistration.model.UserProfile

class UserProfileAdapter(
    private val onItemClick: (UserProfile) -> Unit,
    private val onEditClick: (UserProfile) -> Unit,
    private val onDeleteClick: (UserProfile) -> Unit
) : RecyclerView.Adapter<UserProfileAdapter.ProfileViewHolder>() {

    private var list = listOf<UserProfile>()

    fun setList(newList: List<UserProfile>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ProfileViewHolder(val binding: ItemUserProfileBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val binding = ItemUserProfileBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProfileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val profile = list[position]
        holder.binding.apply {
            tvName.text = profile.name
            tvEmail.text = profile.email
            tvMobile.text = profile.mobile
            tvDob.text = profile.dob
            tvDistrict.text = profile.district

            root.setOnClickListener { onItemClick(profile) }
            btnEdit.setOnClickListener { onEditClick(profile) }
            btnDelete.setOnClickListener { onDeleteClick(profile) }
        }
    }

    override fun getItemCount(): Int = list.size
}