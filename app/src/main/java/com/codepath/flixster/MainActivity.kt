package com.codepath.flixster

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

/**
 * The MainActivity for the flixster app.
 * Launches a [MoviesFragment].
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.content, MoviesFragment(), null).commit()
    }
}
