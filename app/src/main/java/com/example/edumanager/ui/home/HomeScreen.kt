package com.example.edumanager.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.edumanager.domain.Disciplina

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: HomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    // ✨ CONTROLE DE ACESSIBILIDADE: Estado para controlar o multiplicador do tamanho do texto
    var textoAumentado by remember { mutableStateOf(false) }

    // Definição dos tamanhos de fonte baseados na escolha do usuário
    val tamanhoTitulo = if (textoAumentado) 24.sp else 19.sp
    val tamanhoCorpo = if (textoAumentado) 18.sp else 14.sp
    val tamanhoLegenda = if (textoAumentado) 15.sp else 12.sp

    // 🎨 PALETA DE CORES EDUCACIONAL (Tons de azul acadêmico e verde institucional discretos)
    val azulEducacionalPrincipal = Color(0xFF1A5276) // Azul clássico de universidades/institutos
    val azulEducacionalSuave = Color(0xFFEBF5FB)     // Fundo pastel para os cartões
    val verdeStatusAtivo = Color(0xFFD4EFDF)         // Verde menta discreto para disciplina ativa
    val textoVerdeStatus = Color(0xFF1E8449)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "EduManager - Disciplinas",
                        fontWeight = FontWeight.SemiBold,
                        color = azulEducacionalPrincipal
                    )
                },
                actions = {
                    // ♿ Botão de acessibilidade discreto no topo para aumentar/diminuir o texto
                    TextButton(onClick = { textoAumentado = !textoAumentado }) {
                        Text(
                            text = if (textoAumentado) "Texto: A-" else "Texto: A+",
                            fontWeight = FontWeight.Bold,
                            color = azulEducacionalPrincipal
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarDialogo = true },
                containerColor = azulEducacionalPrincipal,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Disciplina")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            if (viewModel.estaCarregando) {
                CircularProgressIndicator(color = azulEducacionalPrincipal)
            } else if (viewModel.disciplinas.isEmpty()) {
                Text(
                    "Nenhuma disciplina cadastrada.",
                    fontSize = tamanhoCorpo,
                    color = Color.Gray
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.disciplinas) { disciplina ->
                        CardDisciplina(
                            disciplina = disciplina,
                            onDeletarClique = { viewModel.deletarDisciplina(disciplina.id) },
                            tamanhoTitulo = tamanhoTitulo,
                            tamanhoCorpo = tamanhoCorpo,
                            tamanhoLegenda = tamanhoLegenda,
                            corFundo = azulEducacionalSuave,
                            corStatusBg = verdeStatusAtivo,
                            corStatusTexto = textoVerdeStatus
                        )
                    }
                }
            }
        }

        if (mostrarDialogo) {
            var nome by remember { mutableStateOf("") }
            var curso by remember { mutableStateOf("") }
            var turma by remember { mutableStateOf("") }
            var horario by remember { mutableStateOf("") }

            val formularioValido = nome.isNotBlank() &&
                    curso.isNotBlank() &&
                    turma.isNotBlank() &&
                    horario.isNotBlank()

            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                title = { Text("Nova Disciplina", fontWeight = FontWeight.Bold, color = azulEducacionalPrincipal) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(value = nome, onValueChange = { nome = it }, label = { Text("Nome da Disciplina *") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = curso, onValueChange = { curso = it }, label = { Text("Curso *") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = turma, onValueChange = { turma = it }, label = { Text("Turma *") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = horario, onValueChange = { horario = it }, label = { Text("Horário *") }, modifier = Modifier.fillMaxWidth())
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (formularioValido) {
                                viewModel.adicionarDisciplina(nome, curso, turma, horario)
                                mostrarDialogo = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = azulEducacionalPrincipal),
                        enabled = formularioValido
                    ) {
                        Text("Salvar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarDialogo = false }) {
                        Text("Cancelar", color = azulEducacionalPrincipal)
                    }
                }
            )
        }
    }
}

@Composable
fun CardDisciplina(
    disciplina: Disciplina,
    onDeletarClique: () -> Unit,
    tamanhoTitulo: androidx.compose.ui.unit.TextUnit,
    tamanhoCorpo: androidx.compose.ui.unit.TextUnit,
    tamanhoLegenda: androidx.compose.ui.unit.TextUnit,
    corFundo: Color,
    corStatusBg: Color,
    corStatusTexto: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = corFundo),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Nome em destaque
                Text(
                    text = disciplina.nome,
                    fontSize = tamanhoTitulo,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2C3E50) // Cinza escuro elegante
                )

                Text(
                    text = "Curso: ${disciplina.curso}",
                    fontSize = tamanhoCorpo,
                    color = Color(0xFF566573)
                )

                Text(
                    text = "Turma: ${disciplina.turma}  |  Horário: ${disciplina.horario}",
                    fontSize = tamanhoLegenda,
                    color = Color(0xFF7F8C8D)
                )

                Spacer(modifier = Modifier.height(4.dp))

                // 🏷️ Tag de Status Acadêmica
                Box(
                    modifier = Modifier
                        .background(color = corStatusBg, shape = RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = disciplina.status.uppercase(),
                        fontSize = tamanhoLegenda,
                        fontWeight = FontWeight.Bold,
                        color = corStatusTexto
                    )
                }
            }

            // 🗑️ Botão de Lixeira
            IconButton(onClick = onDeletarClique) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Deletar Disciplina",
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f)
                )
            }
        }
    }
}