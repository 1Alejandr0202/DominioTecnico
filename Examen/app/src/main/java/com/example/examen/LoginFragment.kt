package com.example.examen

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class LoginFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)
        
        val etUsuario = view.findViewById<EditText>(R.id.etLoginUsuario)
        val etPassword = view.findViewById<EditText>(R.id.etLoginPassword)
        val btnLoginAction = view.findViewById<Button>(R.id.btnLoginAction)
        
        btnLoginAction.setOnClickListener {
            val correoIngresado = etUsuario.text.toString()
            val passwordIngresada = etPassword.text.toString()
            
            val listaUsuarios = (activity as? MainActivity)?.obtenerUsuarios() ?: emptyList()
            
            val usuarioEncontrado = listaUsuarios.find { 
                it.correo == correoIngresado && it.contrasena == passwordIngresada 
            }
            
            if (usuarioEncontrado != null) {
                Toast.makeText(context, "¡Bienvenido ${usuarioEncontrado.nombre}!", Toast.LENGTH_SHORT).show()
                val intent = Intent(activity, HomeActivity::class.java).apply {
                    putExtra("USER_NAME", usuarioEncontrado.nombre)
                }
                startActivity(intent)
            } else {
                Toast.makeText(context, "Credenciales incorrectas o usuario no registrado", Toast.LENGTH_SHORT).show()
            }
        }
        
        return view
    }
}