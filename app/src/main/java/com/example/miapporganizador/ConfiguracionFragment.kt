package com.example.miapporganizador

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class ConfiguracionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val textView = TextView(requireContext())
        textView.text = "Configuración de la aplicación\n\nAquí puedes configurar:\n• Notificaciones\n• Tema de la app\n• Idioma\n• Respaldo de datos"
        textView.textSize = 18f
        textView.setPadding(50, 100, 50, 50)
        textView.gravity = android.view.Gravity.CENTER
        return textView
    }

    companion object {
        fun newInstance(): ConfiguracionFragment {
            return ConfiguracionFragment()
        }
    }
}
