package com.securin.recipeapi.repository;

import com.securin.recipeapi.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    List<Recipe> findAllByOrderByRatingDesc();

    List<Recipe> findByTitleContainingIgnoreCase(String title);

}
