package com.example.tp4.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tp4.R
import com.example.tp4.adapter.UsuarioAdapter
import com.example.tp4.model.UsuarioDAOImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class UsuariosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usuarios)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerUsuarios)
        val fabVoltar: FloatingActionButton = findViewById(R.id.fab_voltar)

        val usuarios = UsuarioDAOImpl.listarUsuarios()

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = UsuarioAdapter(usuarios)

        fabVoltar.setOnClickListener {
            finish()
        }
    }
}