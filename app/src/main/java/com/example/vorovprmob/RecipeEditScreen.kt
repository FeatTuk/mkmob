package com.example.vorovprmob

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vorovprmob.ui.elems.RecipeEditField
import com.example.vorovprmob.ui.elems.RecipeSaveButton
import com.example.vorovprmob.viewmodel.RecipeViewModelPR18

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

            RecipeEditField(
                label = "Difficult",
                value = difficulty,
                placeholder = "Type difficult",
                onValueChange = { difficulty = it }
            )

            RecipeEditField(
                label = "Name",
                value = name,
                placeholder = "Type name",
                onValueChange = { name = it }
            )

            Spacer(modifier = Modifier.weight(1f))

            RecipeSaveButton(
                isLoading = isLoading,
                onClick = {
                    val updated = recipe.copy(name = name, difficulty = difficulty)
                    viewModel.saveRecipe(token, updated) {
                        onBack()
                    }
                }
            )
        }
    }
}