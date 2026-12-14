package com.example.grsapp7

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.squareup.picasso.Picasso

class PicassoFragment : Fragment(R.layout.fragment_picasso) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imageView = view.findViewById<ImageView>(R.id.imageView)

        Picasso.get()
            .load("https://picsum.photos/seed/picasso/800/1200")
            .placeholder(android.R.drawable.ic_menu_camera)
            .error(android.R.drawable.ic_menu_report_image)
            .fit()
            .centerCrop()
            .into(imageView)
    }
}