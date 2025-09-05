package com.example.myapplication
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    // переменная для сохранения состояния регистрации
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // загрузочный экран
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, Splash())
                .commit()
        }

        // инициализация sharedPreferences
        sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

        // навигация
        setupNavigation()
    }

    // Проверка состояния авторизации
    private fun isUserLoggedIn(): Boolean {
        return sharedPreferences.getBoolean("isLoggedIn", false)
    }

    // Сохранение состояния авторизации
    private fun setUserLoggedIn(isLoggedIn: Boolean) {
        val editor = sharedPreferences.edit()
        editor.putBoolean("isLoggedIn", isLoggedIn)
        editor.apply()
    }

    private fun setupNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_cars -> {
                    openFragment(CarFragment())
                    true
                }
                R.id.menu_settings -> {
                    openFragment(Settings())
                    true
                }
                R.id.menu_chat -> {
                    openFragment(Chat())
                    true
                }
                R.id.menu_profile -> {
                    if (isUserLoggedIn()) {
                        openFragment(Profile())
                    } else {
                        openFragment(ClosedProfile())
                    }
                    true
                    }
                else -> false
            }
        }
    }

     fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}