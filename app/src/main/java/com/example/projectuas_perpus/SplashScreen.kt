package com.example.projectuas_perpus

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.content.Intent
import com.airbnb.lottie.LottieAnimationView
import android.widget.TextView

class SplashScreen : AppCompatActivity() {
    private lateinit var appname: TextView
    private lateinit var lottie: LottieAnimationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)

        appname = findViewById(R.id.appname)
        lottie = findViewById(R.id.lottie)

        appname.animate().translationY(-1400F).setDuration(2700).setStartDelay(0)
        lottie.animate().translationX(2000F).setDuration(2000).setStartDelay(2900)

        Handler().postDelayed({
            val i = Intent(this, MainActivity::class.java)
            startActivity(i)
            finish() // Tambahkan finish() untuk menutup SplashScreen
        }, 5000)
    }
}
