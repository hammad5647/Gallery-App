package com.example.galleryapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.galleryapp.activities.ImageAdapter
import com.example.galleryapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var adapter: ImageAdapter
    lateinit var imageList: MutableList<GalleryImage>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        checkAndRequestPermission()
    }

    fun setUpRecyclerView(images: List<GalleryImage>) {
        if (!::adapter.isInitialized) {
            imageList = images.toMutableList()
            adapter = ImageAdapter(imageList)
            binding.recyclerView.layoutManager = GridLayoutManager(this, 4)
            binding.recyclerView.adapter = adapter
        } else {
            adapter.updateImages(images)
        }
    }

    val requestMediaPermission =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
            if (result.values.all { it }) {
                val images = loadImagesFromGallery(contentResolver)
                setUpRecyclerView(images)
            }
        }

    fun checkAndRequestPermission() {
        val permission = mutableListOf<String>()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permission.add(Manifest.permission.READ_MEDIA_IMAGES)
        } else {
            permission.add(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
        val notGranted = permission.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        if (notGranted.isEmpty()) {
            val images = loadImagesFromGallery(contentResolver)
            setUpRecyclerView(images)
        } else {
            requestMediaPermission.launch(notGranted.toTypedArray())
        }
    }
}