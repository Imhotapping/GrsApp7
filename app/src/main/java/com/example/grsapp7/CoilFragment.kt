package com.example.grsapp7

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import coil.load

class CoilFragment : Fragment(R.layout.fragment_coil) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imageView = view.findViewById<ImageView>(R.id.imageView)

        imageView.load("https://picsum.photos/seed/coil/800/1200") {
            placeholder(android.R.drawable.ic_menu_slideshow)
            error(android.R.drawable.ic_menu_report_image)
            crossfade(true)
            allowHardware(false)
        }
    }
}