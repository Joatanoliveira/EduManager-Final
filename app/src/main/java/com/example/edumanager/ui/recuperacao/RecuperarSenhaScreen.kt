package com.example.edumanager.ui.recuperacao

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RecuperarSenhaScreen(
    modifier: Modifier = Modifier,
    onVoltarParaLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Recuperar Senha",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Insira seu e-mail para receber as instruções de redefinição",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* Lógica do Firebase no futuro */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Enviar Link", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // AQUI: Executa a ação de voltar para a tela de login
        TextButton(onClick = onVoltarParaLogin) {
            Text(text = "Voltar para o Login")
        }
    }
}