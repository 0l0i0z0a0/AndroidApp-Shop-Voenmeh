package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

// класс для регистрации
class Login : Fragment() {

    // логин и пароль
    private val validUsername = "q"
    private val validPassword = "q"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.profile_reg, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // инициализация EditText
        val editTextUsername: EditText = view.findViewById(R.id.editTextUsername)
        val editTextPassword: EditText = view.findViewById(R.id.editTextPassword)

        // поиск кнопки и установка обработчика
        view.findViewById<Button>(R.id.buttonLogin).setOnClickListener {

            // инициализация переменных введенным логином и паролем
            val username = editTextUsername.text.toString()
            val password = editTextPassword.text.toString()

            // если пароль и логин валидны
            if (username == validUsername && password == validPassword) {

                // сохранение состояния авторизации
                val sharedPreferences = requireActivity().getSharedPreferences("AppPreferences", Context.MODE_PRIVATE)
                sharedPreferences.edit().putBoolean("isLoggedIn", true).apply()

                // переход на экран открытого профиля
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, Profile())
                    .commit()
            } else {
                Toast.makeText(requireContext(), "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

// класс для закрытого профиля
class ClosedProfile : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.profile_closed, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.buttonGoToLogin).setOnClickListener {
            // переход на экран авторизации
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, Login())
                .addToBackStack(null)
                .commit()
        }
    }
}

// класс для профиля
class Profile : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // нажатие кнопки выхода
        view.findViewById<Button>(R.id.buttonLogout).setOnClickListener {

            // сброс состояния авторизации
            val sharedPreferences = requireActivity().getSharedPreferences("AppPreferences", Context.MODE_PRIVATE)
            sharedPreferences.edit().putBoolean("isLoggedIn", false).apply()

            // переход на экран закрытого профиля
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ClosedProfile())
                .commit()
        }
    }
}