package com.example.edumanager.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.edumanager.ui.cadastro.CadastroScreen
import com.example.edumanager.ui.home.HomeScreen
import com.example.edumanager.ui.login.LoginScreen
import com.example.edumanager.ui.recuperacao.RecuperarSenhaScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    // O nosso "guarda de trânsito"
    val navController = rememberNavController()

    // O mapa de rotas começa em "login"
    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        // Rota 1: Tela de Login
        composable("login") {
            LoginScreen(
                onIrParaCadastro = { navController.navigate("cadastro") },
                onLoginSucesso = {
                    // Quando o Firebase validar o login, vai para a Home!
                    navController.navigate("home") {
                        // Impede o usuário de voltar para a tela de Login pelo botão físico do celular
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        // Rota 2: Tela de Cadastro
        composable("cadastro") {
            CadastroScreen(
                onVoltarParaLogin = { navController.popBackStack() }
            )
        }

        // Rota 3: Tela de Recuperação de Senha
        composable("recuperacao") {
            RecuperarSenhaScreen(
                onVoltarParaLogin = { navController.popBackStack() }
            )
        }

        // Rota 4: Tela Principal (Home) - CORRIGIDA ✨
        composable("home") {
            HomeScreen()
        }
    }
}