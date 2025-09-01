package com.example.miapporganizador

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.navigation.NavigationView
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navView: NavigationView
    private lateinit var textMain: TextView
    private lateinit var agendaLayout: LinearLayout
    private lateinit var contentLayout: LinearLayout
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        drawerLayout = findViewById(R.id.drawer_layout)
        navView = findViewById(R.id.nav_view)
        textMain = findViewById(R.id.text_main)
        agendaLayout = findViewById(R.id.agenda_layout)
        contentLayout = findViewById(R.id.content_layout)

        // Configurar Toolbar
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Configurar Navigation Drawer
        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Manejo de clics en menú del Navigation Drawer
        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    showInicio()
                    toolbar.title = "Inicio"
                }
                R.id.nav_agenda -> {
                    showAgenda()
                    toolbar.title = "Agenda"
                }
                R.id.nav_settings -> {
                    showConfiguracion()
                    toolbar.title = "Configuración"
                }
            }
            drawerLayout.closeDrawers()
            true
        }

        // Mostrar Inicio por defecto
        showInicio()
    }

    private fun showInicio() {
        agendaLayout.visibility = View.GONE
        contentLayout.visibility = View.VISIBLE
        
        // Reemplazar el contenido con el fragment de inicio
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, InicioFragment.newInstance())
            .commit()
    }

    private fun showAgenda() {
        agendaLayout.visibility = View.VISIBLE
        contentLayout.visibility = View.GONE
        
        // Reemplazar el contenido con el fragment de agenda
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, AgendaFragment.newInstance())
            .commit()
    }

    private fun showConfiguracion() {
        agendaLayout.visibility = View.GONE
        contentLayout.visibility = View.VISIBLE
        
        // Reemplazar el contenido con el fragment de configuración
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ConfiguracionFragment.newInstance())
            .commit()
    }

    // Crear menú de la toolbar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    // Manejar clics en elementos del menú de la toolbar
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                Toast.makeText(this, "Función de búsqueda", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_about -> {
                Toast.makeText(this, "Acerca de la aplicación", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_settings -> {
                showConfiguracion()
                supportActionBar?.title = "Configuración"
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}