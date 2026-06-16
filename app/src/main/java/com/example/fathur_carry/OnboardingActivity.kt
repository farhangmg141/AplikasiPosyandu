package com.example.fathur_carry

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.fathur_carry.Home.pertemuan_6.LoginActivity
import com.example.fathur_carry.Home.pertemuan_6.SessionManager
import com.example.fathur_carry.databinding.ActivityOnboardingBinding
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var onboardingAdapter: OnboardingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupOnboardingItems()

        binding.btnNext.setOnClickListener {
            if (binding.viewPager.currentItem + 1 < onboardingAdapter.itemCount) {
                binding.viewPager.currentItem += 1
            } else {
                navigateToLogin()
            }
        }

        binding.btnSkip.setOnClickListener {
            navigateToLogin()
        }

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == onboardingAdapter.itemCount - 1) {
                    binding.btnNext.text = "Mulai Sekarang"
                } else {
                    binding.btnNext.text = "Selanjutnya"
                }
            }
        })
    }

    private fun setupOnboardingItems() {
        val onboardingItems = listOf(
            OnboardingItem(
                "Pantau Tumbuh Kembang",
                "Catat berat badan dan tinggi si kecil secara rutin untuk memantau pertumbuhannya dengan lebih akurat.",
                R.drawable.ic_posyandu_logo
            ),
            OnboardingItem(
                "Jadwal Imunisasi",
                "Jangan lewatkan jadwal penting. Dapatkan pengingat otomatis untuk imunisasi si buah hati.",
                R.drawable.ic_posyandu_logo
            ),
            OnboardingItem(
                "Konsultasi Kesehatan",
                "Akses informasi kesehatan dan tanya jawab seputar tumbuh kembang anak kapan saja.",
                R.drawable.ic_posyandu_logo
            )
        )

        onboardingAdapter = OnboardingAdapter(onboardingItems)
        binding.viewPager.adapter = onboardingAdapter
        
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { _, _ -> }.attach()
    }

    private fun navigateToLogin() {
        SessionManager(this).setFirstTimeRun(false)
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
