package com.example.miapporganizador

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPageAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {
    // Orden: Pendientes, En Progreso, Completadas
    private val fragments = listOf(PendienteFragment(), ProgresoFragment(), CompletoFragment())

    override fun getItemCount(): Int = fragments.size

    override fun createFragment(position: Int): Fragment = fragments[position]
}