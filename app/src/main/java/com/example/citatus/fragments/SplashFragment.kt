package com.example.citatus.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.citatus.R

class SplashFragment : Fragment(R.layout.fragment_splash) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnIniciarSesion = view.findViewById<Button>(R.id.btn1)
        val btnRegistrarse = view.findViewById<Button>(R.id.btn2)

        btnIniciarSesion.setOnClickListener {
            findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
        }

        btnRegistrarse.setOnClickListener {
            findNavController().navigate(R.id.action_splashFragment_to_registerFragment)
        }
    }
}