package com.example.vorovprmob.service.afterpr18

import com.example.vorovprmob.data.AuthRequest
import com.example.vorovprmob.data.AuthResponse
import com.example.vorovprmob.data.afterpr18.Recipe
import com.example.vorovprmob.data.afterpr18.RecipesResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface RecipesInterface {
    @POST("api/collections/users/auth-with-password")
    suspend fun auth(@Body body: AuthRequest): AuthResponse

    @GET("api/collections/recipes/records")
    suspend fun getRecipes(@Header("Authorization") auth: String): RecipesResponse

    @GET("api/collections/recipes/records/{id}")
    suspend fun getRecipeById(
        @Header("Authorization") auth: String,
        @Path("id") id: String
    ): Recipe

    @PATCH("api/collections/recipes/records/{id}")
    suspend fun updateRecipe(
        @Header("Authorization") auth: String,
        @Path("id") id: String,
        @Body body: Recipe
    ): Recipe
}
