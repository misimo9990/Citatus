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
import com.example.citatus.viewmodel.RestPasswordViewModel
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class RestPasswordFragment : Fragment(R.layout.fragment_restpassword) {

    private val viewModel: RestPasswordViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etEmail = view.findViewById<TextInputEditText>(R.id.etEmailRest)
        val btnReset = view.findViewById<Button>(R.id.btnRecover)
        val btnVolver = view.findViewById<Button>(R.id.btnVolver)

        btnReset.isEnabled = false

        etEmail?.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isFormValid.collect { isValid ->
                btnReset.isEnabled = isValid
            }
        }

        btnReset.setOnClickListener {
            findNavController().popBackStack()
        }

        btnVolver.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}