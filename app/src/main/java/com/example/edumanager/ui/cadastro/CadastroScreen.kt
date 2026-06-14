package com.example.edumanager.ui.cadastro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CadastroScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onVoltarParaLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmarSenha by remember { mutableStateOf("") }

    var erroEmail by remember { mutableStateOf<String?>(null) }
    var erroSenha by remember { mutableStateOf<String?>(null) }
    var erroConfirmarSenha by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Criar Conta", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; erroEmail = null; viewModel.limparErros() },
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = erroEmail != null,
            supportingText = { if (erroEmail != null) Text(erroEmail!!, color = MaterialTheme.colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it; erroSenha = null },
            label = { Text("Senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            isError = erroSenha != null,
            supportingText = { if (erroSenha != null) Text(erroSenha!!, color = MaterialTheme.colorScheme.error) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = confirmarSenha,
            onValueChange = { confirmarSenha = it; erroConfirmarSenha = null },
            label = { Text("Confirmar Senha") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            isError = erroConfirmarSenha != null,
            supportingText = { if (erroConfirmarSenha != null) Text(erroConfirmarSenha!!, color = MaterialTheme.colorScheme.error) }
        )

        // Se o Firebase devolver um erro da nuvem, mostra aqui embaixo
        if (viewModel.mensagemErro != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = viewModel.mensagemErro!!, color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.estaCarregando) {
            CircularProgressIndicator() // Mostra o círculo a rodar enquanto salva na nuvem
        } else {
            Button(
                onClick = {
                    erroEmail = null
                    erroSenha = null
                    erroConfirmarSenha = null

                    if (!email.contains("@")) { erroEmail = "E-mail inválido" }
                    if (senha.length < 6) { erroSenha = "A senha deve ter no mínimo 6 caracteres" }
                    if (senha != confirmarSenha) { erroConfirmarSenha = "As senhas não coincidem!" }

                    if (erroEmail == null && erroSenha == null && erroConfirmarSenha == null) {
                        // CHAMA O FIREBASE DE VERDADE AQUI:
                        viewModel.cadastrarComEmailESenha(email, senha) {
                            onVoltarParaLogin() // Volta para a tela de login se der sucesso
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Cadastrar", fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        TextButton(onClick = onVoltarParaLogin) { Text(text = "Já tem uma conta? Faça Login") }
    }
}