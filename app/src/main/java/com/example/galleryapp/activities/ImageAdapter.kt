package com.example.galleryapp.activities

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.galleryapp.GalleryImage
import com.example.galleryapp.R
import com.example.galleryapp.databinding.PhotosSampleBinding

@Suppress("DEPRECATION")
class ImageAdapter(private val items: MutableList<GalleryImage>) :
    RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    fun updateImages(newImages: List<GalleryImage>) {
        items.clear()
        items.addAll(newImages)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): ImageViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.photos_sample, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ImageViewHolder, position: Int
    ) {
        val item = items[position]

        Glide.with(holder.itemView.context).load(item.uri).centerCrop()
            .into(holder.binding.imageView)


        holder.binding.imageView.setOnClickListener {
            Log.e("Adapter", "onBindViewHolder: ${item.uri}")
            val intent = Intent(holder.itemView.context, ImageViewerActivity::class.java)
            intent.putExtra("image", item.uri)
            holder.itemView.context.startActivity(intent)

        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var binding = PhotosSampleBinding.bind(itemView)
    }

}