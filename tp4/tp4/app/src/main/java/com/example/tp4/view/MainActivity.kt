package com.example.tp4.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.tp4.R
import com.example.tp4.model.Usuario
import com.example.tp4.model.UsuarioDAOImpl

class MainActivity : AppCompatActivity() {

    private val usuarioDAO = UsuarioDAOImpl

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtEmail = findViewById<EditText>(R.id.edt_email)
        val edtSenha = findViewById<EditText>(R.id.edt_senha)
        val btnLogar = findViewById<Button>(R.id.btn_logar)
        val btnCadastro = findViewById<Button>(R.id.btn_cadastro)
        val txvEsqueceu = findViewById<TextView>(R.id.txv_esqueceu)
        val swtModo = findViewById<Switch>(R.id.swt_modo)

        // Verifique o tema atual e defina o estado do Switch
        val currentNightMode = AppCompatDelegate.getDefaultNightMode()
        swtModo.isChecked = currentNightMode == AppCompatDelegate.MODE_NIGHT_YES

        btnCadastro.setOnClickListener {
            val email = edtEmail.text.toString()
            val senha = edtSenha.text.toString()

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            } else {
                val sucesso = usuarioDAO.cadastrar(Usuario(email, senha))
                if (sucesso) {
                    Toast.makeText(this, "Usuário cadastrado!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, UsuariosActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Usuário já existe!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnLogar.setOnClickListener {
            val email = edtEmail.text.toString()
            val senha = edtSenha.text.toString()

            if (usuarioDAO.login(email, senha)) {
                Toast.makeText(this, "Login realizado!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, UsuariosActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show()
            }
        }

        txvEsqueceu.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Esqueceu a senha")
                .setMessage("Fale com o Administrador")
                .setPositiveButton("OK", null)
                .show()
        }

        // Lógica de mudança de tema sem "piscar"
        swtModo.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}