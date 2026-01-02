package com.example.galleryapp.activities

import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.galleryapp.GalleryImage
import com.example.galleryapp.R
import com.example.galleryapp.databinding.ActivityImageViewerBinding
import com.example.galleryapp.loadImagesFromGallery

@Suppress("DEPRECATION")
class ImageViewerActivity : AppCompatActivity() {
    lateinit var binding: ActivityImageViewerBinding
    var currentPosition = 0
    lateinit var imageList: List<GalleryImage>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityImageViewerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val clickedUri = intent.getParcelableExtra<Uri>("image")!!
        imageList = loadImagesFromGallery(contentResolver)
        currentPosition = imageList.indexOfFirst { it.uri == clickedUri }

        setUpViewPager()
    }

    fun setUpViewPager() {
        binding.viewPager.adapter = ImagePagerAdapter(imageList)
        binding.viewPager.setCurrentItem(currentPosition, false)

    }
}