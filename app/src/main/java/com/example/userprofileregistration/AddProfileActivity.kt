package com.example.userprofileregistration

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.userprofileregistration.databinding.ActivityAddProfileBinding
import com.example.userprofileregistration.model.UserProfile
import com.example.userprofileregistration.viewModel.UserProfileViewModel

class AddProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProfileBinding
    private val viewModel: UserProfileViewModel by viewModels()
    private var editingProfile: UserProfile? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        editingProfile = intent.getSerializableExtra("PROFILE_TO_EDIT") as? UserProfile

        editingProfile?.let { profile ->
            binding.etName.setText(profile.name)
            binding.etEmail.setText(profile.email)
            binding.etDob.setText(profile.dob)
            binding.etDistrict.setText(profile.district)
            binding.etMobile.setText(profile.mobile)
            binding.btnSave.text = "Update Profile"
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val dob = binding.etDob.text.toString().trim()
            val district = binding.etDistrict.text.toString().trim()
            val mobile = binding.etMobile.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || mobile.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (editingProfile == null) {
                val profile = UserProfile(name = name, email = email, dob = dob, district = district, mobile = mobile)
                viewModel.insert(profile)
            } else {
                val updatedProfile = editingProfile!!.copy(name = name, email = email, dob = dob, district = district, mobile = mobile)
                viewModel.update(updatedProfile)
            }

            finish()
        }
    }
}