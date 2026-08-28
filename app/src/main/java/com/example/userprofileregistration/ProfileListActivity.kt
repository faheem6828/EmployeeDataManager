package com.example.userprofileregistration

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userprofileregistration.adapter.UserProfileAdapter
import com.example.userprofileregistration.databinding.ActivityProfileListBinding
import com.example.userprofileregistration.viewModel.UserProfileViewModel

class ProfileListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileListBinding
    private val viewModel: UserProfileViewModel by viewModels()
    private lateinit var adapter: UserProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = UserProfileAdapter(
            onItemClick = { profile ->
                val intent = Intent(this, SingleProfileActivity::class.java)
                intent.putExtra("PROFILE", profile)
                startActivity(intent)
            },
            onEditClick = { profile ->
                val intent = Intent(this, AddProfileActivity::class.java)
                intent.putExtra("PROFILE_TO_EDIT", profile)
                startActivity(intent)
            },
            onDeleteClick = { profile ->
                viewModel.delete(profile)
            }
        )

        binding.rvProfiles.layoutManager = LinearLayoutManager(this)
        binding.rvProfiles.adapter = adapter

        viewModel.allProfiles.observe(this) { profiles ->
            adapter.setList(profiles)
            binding.tvTotalProfiles.text = "Total Profiles: ${profiles.size}"
        }

        binding.btnAddProfile.setOnClickListener {
            startActivity(Intent(this, AddProfileActivity::class.java))
        }
    }
}