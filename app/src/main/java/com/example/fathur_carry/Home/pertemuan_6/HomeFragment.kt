package com.example.fathur_carry.Home.pertemuan_6

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fathur_carry.NewsAdapter
import com.example.fathur_carry.R
import com.example.fathur_carry.api.PicsumImage
import com.example.fathur_carry.api.RetrofitClient
import com.example.fathur_carry.databinding.FragmentHomeP6Binding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment(), OnMapReadyCallback {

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

        // Setup News RecyclerView
        setupNewsRecyclerView()
        fetchNews()

        binding.menuRecord.setOnClickListener {
            val intent = android.content.Intent(requireContext(), CatatanActivity::class.java)
            startActivity(intent)
        }

        binding.menuSchedule.setOnClickListener {
            val intent = android.content.Intent(requireContext(), JadwalActivity::class.java)
            startActivity(intent)
        }

        binding.menuVaccine.setOnClickListener {
            val intent = android.content.Intent(requireContext(), VaksinActivity::class.java)
            startActivity(intent)
        }

        val mapFragment = childFragmentManager.findFragmentById(R.id.home_map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    private fun setupNewsRecyclerView() {
        binding.rvNews.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
    }

    private fun fetchNews() {
        RetrofitClient.picsumApi.getImages(1, 10).enqueue(object : Callback<List<PicsumImage>> {
            override fun onResponse(call: Call<List<PicsumImage>>, response: Response<List<PicsumImage>>) {
                if (response.isSuccessful) {
                    val newsList = response.body() ?: emptyList()
                    binding.rvNews.adapter = NewsAdapter(newsList)
                }
            }

            override fun onFailure(call: Call<List<PicsumImage>>, t: Throwable) {
                Toast.makeText(requireContext(), "Gagal memuat berita: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onMapReady(googleMap: com.google.android.gms.maps.GoogleMap) {
        val posyanduLocation = LatLng(-6.200000, 106.816666)
        googleMap.addMarker(MarkerOptions().position(posyanduLocation).title("Posyandu Melati Indah"))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(posyanduLocation, 15f))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}