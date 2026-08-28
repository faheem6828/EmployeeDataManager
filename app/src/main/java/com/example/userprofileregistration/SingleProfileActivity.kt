package com.example.userprofileregistration

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.userprofileregistration.databinding.ActivitySingleProfileBinding
import com.example.userprofileregistration.model.UserProfile

class SingleProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySingleProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySingleProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val profile = intent.getSerializableExtra("PROFILE") as? UserProfile

        profile?.let {
            binding.tvSingleName.text = "Name: ${it.name}"
            binding.tvSingleEmail.text = "Email: ${it.email}"
            binding.tvSingleDob.text = "DOB: ${it.dob}"
            binding.tvSingleDistrict.text = "District: ${it.district}"
            binding.tvSingleMobile.text = "Mobile: ${it.mobile}"
        }
    }
}