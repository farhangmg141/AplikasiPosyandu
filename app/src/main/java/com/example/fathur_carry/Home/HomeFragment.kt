package com.example.fathur_carry.Home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fathur_carry.Home.pertemuan_7.CatatanActivity
import com.example.fathur_carry.Home.pertemuan_7.JadwalActivity
import com.example.fathur_carry.Home.pertemuan_7.VaksinActivity
import com.example.fathur_carry.Home.pertemuan_7.PosyanduInfoFragment
import com.example.fathur_carry.Home.pertemuan_7.SessionManager
import com.example.fathur_carry.NewsAdapter
import com.example.fathur_carry.R
import com.example.fathur_carry.api.PicsumImage
import com.example.fathur_carry.api.RetrofitClient
import com.example.fathur_carry.databinding.FragmentHomeP6Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeP6Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeP6Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val sessionManager = SessionManager(requireContext())
        val username = sessionManager.getUsername()
        binding.tvWelcome.text = "Halo, $username!"
        
        // Setup News RecyclerView (Retrofit API)
        setupNewsRecyclerView()
        fetchNews()
        
        // Klik tombol + di header
        binding.btnAddRecord.setOnClickListener {
            startActivity(Intent(requireContext(), CatatanActivity::class.java))
        }

        binding.menuRecord.setOnClickListener {
            startActivity(Intent(requireContext(), CatatanActivity::class.java))
        }

        binding.menuSchedule.setOnClickListener {
            startActivity(Intent(requireContext(), JadwalActivity::class.java))
        }

        binding.menuVaccine.setOnClickListener {
            startActivity(Intent(requireContext(), VaksinActivity::class.java))
        }

        binding.btnCheckGrowth.setOnClickListener {
            navigateToInfo()
        }

        binding.menuInfo.setOnClickListener {
            navigateToInfo()
        }
    }

    private fun navigateToInfo() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, PosyanduInfoFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun setupNewsRecyclerView() {
        binding.rvNews.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
    }

    private fun fetchNews() {
        RetrofitClient.picsumApi.getImages(1, 10).enqueue(object : Callback<List<PicsumImage>> {
            override fun onResponse(call: Call<List<PicsumImage>>, response: Response<List<PicsumImage>>) {
                if (response.isSuccessful && isAdded) {
                    val newsList = response.body() ?: emptyList()
                    binding.rvNews.adapter = NewsAdapter(newsList)
                }
            }

            override fun onFailure(call: Call<List<PicsumImage>>, t: Throwable) {
                if (isAdded) {
                    Toast.makeText(requireContext(), "Gagal memuat berita", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
