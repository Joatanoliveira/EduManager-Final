package com.example.edumanager.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.edumanager.domain.Disciplina
import com.google.firebase.firestore.FirebaseFirestore

class HomeViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    var disciplinas by mutableStateOf<List<Disciplina>>(emptyList())
        private set

    var estaCarregando by mutableStateOf(true)
        private set

    init {
        escutarDisciplinas()
    }

    private fun escutarDisciplinas() {
        estaCarregando = true
        db.collection("disciplinas")
            .addSnapshotListener { snapshot, error ->
                estaCarregando = false
                if (error != null) {
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val lista = snapshot.documents.mapNotNull { doc ->
                        doc.toObject(Disciplina::class.java)?.copy(id = doc.id)
                    }
                    disciplinas = lista
                }
            }
    }

    fun adicionarDisciplina(nome: String, curso: String, turma: String, horario: String) {
        val novaDisciplina = hashMapOf(
            "nome" to nome,
            "curso" to curso,
            "turma" to turma,
            "horario" to horario,
            "status" to "ativa"
        )

        db.collection("disciplinas").add(novaDisciplina)
    }

    // ✨ NOVA FUNÇÃO: Deleta a disciplina usando o ID único do Firebase
    fun deletarDisciplina(id: String) {
        if (id.isNotBlank()) {
            db.collection("disciplinas")
                .document(id)
                .delete()
                .addOnSuccessListener {
                    // Sucesso ao deletar! O SnapshotListener vai atualizar a tela sozinho.
                }
                .addOnFailureListener {
                    // Tratar erro aqui se necessário
                }
        }
    }
}