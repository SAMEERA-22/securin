package com.securin.recipeapi.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.securin.recipeapi.model.Recipe;
import com.securin.recipeapi.repository.RecipeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Map;

@Component
public class JsonLoader {

    private final RecipeRepository repository;

    public JsonLoader(RecipeRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void loadJsonData() {

        try {

            if (repository.count() > 0) {
                System.out.println("Data already exists. Skipping JSON load.");
                return;
            }

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getResourceAsStream("/US_recipes_null.json");

            if (inputStream == null) {
                System.out.println("JSON file not found!");
                return;
            }

            Map<String, Map<String, Object>> jsonData =
                    mapper.readValue(inputStream,
                            new TypeReference<Map<String, Map<String, Object>>>() {});

            for (Map<String, Object> data : jsonData.values()) {

                Recipe recipe = new Recipe();

                recipe.setTitle((String) data.get("title"));
                recipe.setCuisine((String) data.get("cuisine"));

                if (data.get("rating") != null)
                    recipe.setRating(
                            Float.parseFloat(data.get("rating").toString()));

                if (data.get("prep_time") != null)
                    recipe.setPrepTime(
                            Integer.parseInt(data.get("prep_time").toString()));

                if (data.get("cook_time") != null)
                    recipe.setCookTime(
                            Integer.parseInt(data.get("cook_time").toString()));

                if (recipe.getPrepTime() != null &&
                        recipe.getCookTime() != null)
                    recipe.setTotalTime(
                            recipe.getPrepTime() + recipe.getCookTime());

                recipe.setDescription((String) data.get("description"));

                if (data.get("nutrients") != null)
                    recipe.setNutrients(
                            mapper.writeValueAsString(data.get("nutrients")));

                recipe.setServes((String) data.get("serves"));

                repository.save(recipe);
            }

            System.out.println("JSON loaded successfully into database.");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}