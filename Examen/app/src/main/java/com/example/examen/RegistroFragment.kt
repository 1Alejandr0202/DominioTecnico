package com.example.examen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class RegistroFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_registro, container, false)

        val etNombre = view.findViewById<EditText>(R.id.etNombre)
        val etCorreo = view.findViewById<EditText>(R.id.etCorreo)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnRegisterAction = view.findViewById<Button>(R.id.btnRegisterAction)

        btnRegisterAction.setOnClickListener {
            val nombre = etNombre.text.toString()
            val correo = etCorreo.text.toString()
            val password = etPassword.text.toString()

            if (nombre.isNotEmpty() && correo.isNotEmpty() && password.isNotEmpty()) {
                val nuevoUsuario = User(nombre, correo, password)
                
                // Acceder a la Activity para guardar el usuario
                (activity as? MainActivity)?.registrarUsuario(nuevoUsuario)

                // Limpiar campos después del registro
                etNombre.text.clear()
                etCorreo.text.clear()
                etPassword.text.clear()
            } else {
                Toast.makeText(context, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}