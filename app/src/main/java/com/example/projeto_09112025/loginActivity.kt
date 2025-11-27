package com.example.projeto_09112025

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var rememberSwitch: Switch
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Se já estiver logado, pula o login e vai para Home
        if (SessionManager.isLoggedIn(this)) {
            goToHome()
            finish()
            return
        }

        setContentView(R.layout.login_activity) // confira se esse é o nome correto do layout

        usernameEditText = findViewById(R.id.usernameEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        rememberSwitch = findViewById(R.id.rememberSwitch)
        loginButton = findViewById(R.id.loginButton)

        loginButton.setOnClickListener {
            val user = usernameEditText.text.toString().trim()
            val pass = passwordEditText.text.toString().trim()
            val remember = rememberSwitch.isChecked

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Informe usuário e senha", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validação simples de exemplo
            // Depois você troca para buscar usuário/senha de um arquivo ou banco
            if (user == "admin" && pass == "1234") {

                // Grava o estado logado conforme o switch
                SessionManager.setLoggedIn(this, remember)

                Toast.makeText(this, "Login realizado com sucesso", Toast.LENGTH_SHORT).show()
                goToHome()
                finish()
            } else {
                Toast.makeText(this, "Usuário ou senha inválidos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
    }
}
