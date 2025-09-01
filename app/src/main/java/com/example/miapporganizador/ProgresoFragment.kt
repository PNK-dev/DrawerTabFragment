package com.example.miapporganizador

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class ProgresoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val textView = TextView(requireContext())
        textView.text = "Tareas En Progreso\n\n• Proyecto de programación (60%)\n• Diseño de interfaz (80%)\n• Documentación técnica (40%)\n• Pruebas de funcionalidad (30%)"
        textView.textSize = 18f
        textView.setPadding(50, 100, 50, 50)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }
}