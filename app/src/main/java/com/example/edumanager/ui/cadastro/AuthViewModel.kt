package com.example.edumanager.ui.cadastro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Estados para controlar se a operação deu certo ou errado
    var estaCarregando by mutableStateOf(false)
        private set

    var mensagemErro by mutableStateOf<String?>(null)
        private set

    // Função para Cadastrar um usuário de verdade no Firebase
    fun cadastrarComEmailESenha(email: String, senha: String, onSucesso: () -> Unit) {
        estaCarregando = true
        mensagemErro = null

        auth.createUserWithEmailAndPassword(email, senha)
            .addOnCompleteListener { task ->
                estaCarregando = false
                if (task.isSuccessful) {
                    onSucesso()
                } else {
                    mensagemErro = task.exception?.localizedMessage ?: "Erro ao cadastrar usuário."
                }
            }
    }

    // Função para Fazer Login de verdade no Firebase
    fun loginComEmailESenha(email: String, senha: String, onSucesso: () -> Unit) {
        estaCarregando = true
        mensagemErro = null

        auth.signInWithEmailAndPassword(email, senha)
            .addOnCompleteListener { task ->
                estaCarregando = false
                if (task.isSuccessful) {
                    onSucesso()
                } else {
                    mensagemErro = "E-mail ou senha incorretos."
                }
            }
    }

    fun limparErros() {
        mensagemErro = null
    }
}