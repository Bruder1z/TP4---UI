package com.example.tp4.model

object UsuarioDAOImpl : UsuarioDAO {

    private val usuarios = mutableListOf<Usuario>()

    override fun cadastrar(usuario: Usuario): Boolean {
        val usuarioExistente = usuarios.find { it.email == usuario.email }
        return if (usuarioExistente == null) {
            usuarios.add(usuario)
            true
        } else {
            false
        }
    }

    override fun login(email: String, senha: String): Boolean {
        return usuarios.any { it.email == email && it.senha == senha }
    }

    override fun listarUsuarios(): List<Usuario> {
        return usuarios.toList()
    }
}