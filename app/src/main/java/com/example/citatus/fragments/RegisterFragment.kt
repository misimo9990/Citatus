package com.example.citatus.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.citatus.R
import com.example.citatus.viewmodel.RegisterViewModel
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<TextInputEditText>(R.id.editTextText)
        val etEmail = view.findViewById<TextInputEditText>(R.id.editTextTextEmailAddress2)
        val etPassword = view.findViewById<TextInputEditText>(R.id.editTextTextPassword2)

        val btnRegister = view.findViewById<Button>(R.id.btn2)
        val btnVolver = view.findViewById<Button>(R.id.btn1)

        btnRegister.isEnabled = false

        etName?.doOnTextChanged { text, _, _, _ ->
            viewModel.onNameChanged(text.toString())
        }

        etEmail.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }

        etPassword.doOnTextChanged { text, _, _, _ ->
            viewModel.onPasswordChanged(text.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isFormValid.collect { isValid ->
                btnRegister.isEnabled = isValid
            }
        }

        btnRegister.setOnClickListener {
            findNavController().popBackStack()
        }

        btnVolver.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}