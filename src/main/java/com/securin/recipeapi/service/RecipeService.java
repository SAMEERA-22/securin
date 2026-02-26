package com.securin.recipeapi.service;

import com.securin.recipeapi.model.Recipe;
import com.securin.recipeapi.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository repository;

    public RecipeService(RecipeRepository repository) {
        this.repository = repository;
    }

    public Recipe saveRecipe(Recipe recipe) {

        if (recipe.getPrepTime() != null && recipe.getCookTime() != null) {
            recipe.setTotalTime(recipe.getPrepTime() + recipe.getCookTime());
        }

        return repository.save(recipe);
    }

    public List<Recipe> getTopRecipes(int limit) {

        return repository.findAllByOrderByRatingDesc()
                .stream()
                .limit(limit)
                .toList();
    }

    public List<Recipe> searchByTitle(String title) {

        return repository.findByTitleContainingIgnoreCase(title);
    }
}