package com.example.examen

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    // registrados
    private val listaUsuarios = mutableListOf<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnIniciarSesion = findViewById<Button>(R.id.btnIniciarSesion)
        val btnRegistro = findViewById<Button>(R.id.btnRegistro)

        if (savedInstanceState == null) {
            reemplazarFragmento(LoginFragment())
        }

        btnIniciarSesion.setOnClickListener {
            reemplazarFragmento(LoginFragment())
        }

        btnRegistro.setOnClickListener {
            reemplazarFragmento(RegistroFragment())
        }
    }

    private fun reemplazarFragmento(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    // agregar un usuario
    fun registrarUsuario(usuario: User) {
        listaUsuarios.add(usuario)
        Toast.makeText(this, "Usuario ${usuario.nombre} registrado. Total: ${listaUsuarios.size}", Toast.LENGTH_SHORT).show()
        
        if (listaUsuarios.size >= 3) {
            Toast.makeText(this, "¡Se han registrado los 3 usuarios requeridos!", Toast.LENGTH_LONG).show()
        }
    }

    // Método opcional para obtener la lista (útil para el login)
    fun obtenerUsuarios(): List<User> = listaUsuarios
}