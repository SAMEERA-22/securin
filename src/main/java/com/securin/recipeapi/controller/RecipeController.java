package com.securin.recipeapi.controller;

import com.securin.recipeapi.model.Recipe;
import com.securin.recipeapi.service.RecipeService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        return service.saveRecipe(recipe);
    }

    @GetMapping("/top")
    public Map<String, Object> getTopRecipes(
            @RequestParam(defaultValue = "5") int limit) {

        Map<String, Object> response = new HashMap<>();

        List<Recipe> recipes = service.getTopRecipes(limit);

        response.put("count", recipes.size());
        response.put("data", recipes);

        return response;
    }

    @GetMapping("/search")
    public Map<String, Object> searchRecipes(
            @RequestParam String title) {

        Map<String, Object> response = new HashMap<>();

        List<Recipe> recipes = service.searchByTitle(title);

        response.put("count", recipes.size());
        response.put("data", recipes);

        return response;
    }
}