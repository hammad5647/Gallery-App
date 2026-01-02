package com.example.galleryapp.activities

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.galleryapp.GalleryImage
import com.example.galleryapp.R
import com.example.galleryapp.databinding.ViewerSampleBinding

class ImagePagerAdapter(private val imageUri: List<GalleryImage>) :
    RecyclerView.Adapter<ImagePagerAdapter.PagerViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): PagerViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.viewer_sample, parent, false)
        return PagerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PagerViewHolder, position: Int
    ) {
        val currentImage = imageUri[position]
        Glide.with(holder.itemView.context).load(currentImage.uri).into(holder.binding.imageView)

    }

    override fun getItemCount(): Int {
        return imageUri.size
    }

    class PagerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var binding = ViewerSampleBinding.bind(itemView)
    }
}