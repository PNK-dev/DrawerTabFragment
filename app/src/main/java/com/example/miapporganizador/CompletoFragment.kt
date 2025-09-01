package com.example.miapporganizador

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class CompletoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val textView = TextView(requireContext())
        textView.text = "Tareas Completadas\n\n✓ Reunión con el equipo\n✓ Envío de reporte mensual\n✓ Actualización de software\n✓ Respuesta a emails urgentes\n✓ Preparación de agenda semanal"
        textView.textSize = 18f
        textView.setPadding(50, 100, 50, 50)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }
}