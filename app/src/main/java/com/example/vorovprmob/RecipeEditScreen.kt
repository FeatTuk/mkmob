package com.example.vorovprmob

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vorovprmob.viewmodel.RecipeViewModelPR18

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeEditScreen(
    viewModel: RecipeViewModelPR18,
    token: String,
    onBack: () -> Unit
) {
    val recipe = viewModel.selectedRecipe.value
    val isLoading = viewModel.isLoading.value

    var name by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("") }

    LaunchedEffect(recipe) {
        recipe?.let {
            name = it.name
            difficulty = it.difficulty
        }
    }

    if (isLoading && recipe == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
    else if (recipe != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Редактирование рецепта",
                style = MaterialTheme.typography.headlineMedium
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Название") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = difficulty,
                onValueChange = { difficulty = it },
                label = { Text("Сложность") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val updated = recipe.copy(name = name, difficulty = difficulty)
                    viewModel.saveRecipe(token, updated) {
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Save")
                }
            }
        }
    }
}