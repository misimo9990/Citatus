package com.example.citatus.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.citatus.R
import com.example.citatus.viewmodel.LoginViewModel
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class LoginFragment : Fragment(R.layout.fragment_login) {

    private val viewModel: LoginViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etEmail = view.findViewById<TextInputEditText>(R.id.editTextTextEmailAddress)
        val etPassword = view.findViewById<TextInputEditText>(R.id.editTextTextPassword)
        val tvForgot = view.findViewById<TextView>(R.id.Contrasenia_olvidada)
        val btnLogin = view.findViewById<Button>(R.id.btn1)
        val btnVolver = view.findViewById<Button>(R.id.btn2)

        btnLogin.isEnabled = false

        etEmail?.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }

        etPassword?.doOnTextChanged { text, _, _, _ ->
            viewModel.onPasswordChanged(text.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isFormValid.collect { isValid ->
                btnLogin.isEnabled = isValid
            }
        }

        btnLogin.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
        }

        btnVolver.setOnClickListener {
            findNavController().popBackStack()
        }

        tvForgot.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_recoverPasswordFragment)
        }
    }
}