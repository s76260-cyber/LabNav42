package com.example.labnav42

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), PageNavigator {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            navigateTo(R.id.nav_home)
        }
    }
    override fun navigateTo(itemId: Int) {
        val title = when (itemId) {
            R.id.nav_profile -> "Profile"
            R.id.nav_settings -> "Settings"
            else -> "Home"
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.pageContainer, PageFragment.newInstance(title, itemId))
            .commit()
    }
}