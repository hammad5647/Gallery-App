package com.example.galleryapp.activities

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.animation.LinearInterpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.galleryapp.MainActivity
import com.example.galleryapp.R
import com.example.galleryapp.animateCharacterByCharacter
import com.example.galleryapp.databinding.ActivitySplashBinding


@Suppress("DEPRECATION")
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.imageView.animate().rotationBy(360f).setDuration(1500L)
            .setInterpolator(LinearInterpolator()).start()

        binding.txtName.animateCharacterByCharacter(getString(R.string.app_name))

        android.os.Handler().postDelayed({
            startActivity(android.content.Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }
}