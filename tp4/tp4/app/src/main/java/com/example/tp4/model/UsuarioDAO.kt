package com.example.tp4.model

interface UsuarioDAO {
    fun cadastrar(usuario: Usuario): Boolean
    fun login(email: String, senha: String): Boolean
    fun listarUsuarios(): List<Usuario>
}