package com.example.miapporganizador

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class PendienteFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        val textView = TextView(requireContext())
        textView.text = "Tareas Pendientes\n\n• Estudiar para el examen\n• Hacer la compra\n• Llamar al médico\n• Revisar emails\n• Preparar presentación"
        textView.textSize = 18f
        textView.setPadding(50, 100, 50, 50)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }
}