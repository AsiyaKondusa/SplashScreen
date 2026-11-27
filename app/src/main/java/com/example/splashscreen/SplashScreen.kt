package com.example.splashscreen

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.graphics.ImageDecoder
import android.graphics.drawable.AnimatedImageDrawable
import android.os.Build

@Suppress("DEPRECATION")
class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)

        // Hides the status bar so the splash screen is full screen
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        val logo = findViewById<ImageView>(R.id.SplashScreenImage)
        val title = findViewById<TextView>(R.id.tvTitle)
        val tagline = findViewById<TextView>(R.id.tvTagline)

        // Start everything invisible
        logo.alpha = 0f
        title.alpha = 0f
        tagline.alpha = 0f

        // Logo fades in and grows slightly
        logo.scaleX = 0.8f
        logo.scaleY = 0.8f
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(1200).start()

        // Title fades in after the logo, then the tagline after the title
        title.animate().alpha(1f).setStartDelay(800).setDuration(1000).start()
        tagline.animate().alpha(1f).setStartDelay(1500).setDuration(1000).start()

        // Plays an animated GIF (needs Android 9 or newer)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val gifView = findViewById<ImageView>(R.id.ivGif)
            val source = ImageDecoder.createSource(resources, R.raw.splash_anim)
            val drawable = ImageDecoder.decodeDrawable(source)
            gifView.setImageDrawable(drawable)
            if (drawable is AnimatedImageDrawable) drawable.start()
        }

        // Waits 3.5 seconds, then opens MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, 3500)
    }
}