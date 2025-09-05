package com.example.myapplication

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment


class Splash : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.splashscreen, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // задержка на 3 секунды перед переходом к основному фрагменту
        Handler(Looper.getMainLooper()).postDelayed({

            // переход к CarFragment через MainActivity
            (activity as? MainActivity)?.openFragment(CarFragment())
        }, 3000)
    }
}