package com.example.edumanager.domain

// Esta classe funciona como a "ficha" da matéria no nosso sistema
data class Disciplina(
    val id: String = "",
    val nome: String = "",
    val curso: String = "",
    val turma: String = "",
    val horario: String = "",
    val status: String = "pública" // "protegida" ou "pública"
)