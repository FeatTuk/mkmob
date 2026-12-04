package com.example.vorovprmob

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vorovprmob.RecipeEditScreen
import com.example.vorovprmob.RecipeScreen
import com.example.vorovprmob.AuthScreen
import com.example.vorovprmob.viewmodel.RecipeViewModelPR18
import com.example.vorovprmob.viewmodel.TokenViewModelPR19

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val tokenVm: TokenViewModelPR19 = viewModel()
    val recipeVm: RecipeViewModelPR18 = viewModel()

    NavHost(navController = navController, startDestination = "auth") {

        composable("auth") {
            AuthScreen(
                onLoginClick = { email, password ->
                    tokenVm.getOrCreateToken(
                        identity = email,
                        password = password,
                        onTokenReady = {
                            recipeVm.fetchRecipes()
                            navController.navigate("recipes") {
                                popUpTo("auth") { inclusive = true }
                            }
                        },
                        onError = { errorMsg ->
                            println("Ошибка: $errorMsg")
                        }
                    )
                }
            )
        }

        composable("recipes") {
            RecipeScreen(
                viewModel = recipeVm,
                onRecipeClick = { recipe ->
                    navController.navigate("recipe_edit/${recipe.id}")
                }
            )
        }

        composable(
            route = "recipe_edit/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: return@composable

            LaunchedEffect(recipeId) {
                recipeVm.fetchRecipeById(recipeId)
            }

            RecipeEditScreen(
                viewModel = recipeVm,
                onBack = {
                    recipeVm.clearSelection()
                    navController.popBackStack()
                }
            )
        }
    }
}