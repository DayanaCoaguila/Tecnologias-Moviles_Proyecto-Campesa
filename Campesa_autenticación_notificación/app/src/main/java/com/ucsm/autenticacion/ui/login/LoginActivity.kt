package com.ucsm.autenticacion.ui.login
import com.ucsm.autenticacion.MainActivity

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ucsm.autenticacion.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var mAuth: FirebaseAuth

    private var semail: String = ""
    private var spassword: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // View Binding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Instancia de FirebaseAuth
        mAuth = FirebaseAuth.getInstance()

        // Verificar si ya hay sesión activa
        if (mAuth.currentUser != null) {
            goToMain()
        }

        // Click del botón de login/registro
        binding.login.setOnClickListener {
            binding.loading.visibility = View.VISIBLE
            performLoginOrRegistration()
        }
    }

    // Valida los campos y decide la acción
    private fun performLoginOrRegistration() {
        semail = binding.username.text.toString().trim()
        spassword = binding.password.text.toString().trim()

        if (!Patterns.EMAIL_ADDRESS.matcher(semail).matches()) {
            binding.username.error = "Formato inválido de email"
            binding.loading.visibility = View.GONE
        } else if (TextUtils.isEmpty(spassword) || spassword.length < 6) {
            binding.password.error = "El password debe tener al menos 6 caracteres"
            binding.loading.visibility = View.GONE
        } else {
            loginUser()   // Intenta login; si no existe, registra
        }
    }

    // Intenta iniciar sesión con email y contraseña
    private fun loginUser() {
        mAuth.signInWithEmailAndPassword(semail, spassword)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    binding.loading.visibility = View.GONE
                    Toast.makeText(this, "Login exitoso", Toast.LENGTH_SHORT).show()
                    goToMain()
                } else {
                    // Si no existe el usuario, lo registra
                    registerUser()
                }
            }
    }

    // Registra un nuevo usuario en Firebase
    private fun registerUser() {
        mAuth.createUserWithEmailAndPassword(semail, spassword)
            .addOnCompleteListener(this) { task ->
                binding.loading.visibility = View.GONE
                if (task.isSuccessful) {
                    Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
                    goToMain()
                } else {
                    Toast.makeText(
                        this,
                        "Error: ${task.exception?.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Navega a la pantalla principal
    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}