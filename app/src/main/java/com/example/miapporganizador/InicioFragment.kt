package com.example.miapporganizador

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class InicioFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val textView = TextView(requireContext())
        textView.text = "¡Bienvenido a tu Organizador de Tareas!"
        textView.textSize = 24f
        textView.setPadding(50, 100, 50, 50)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }

    companion object {
        fun newInstance(): InicioFragment {
            return InicioFragment()
        }
    }
}
