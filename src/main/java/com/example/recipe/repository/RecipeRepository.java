package com.example.recipe.repository;

import com.example.recipe.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // Search recipes by title (case-insensitive)
    List<Recipe> findByTitleContainingIgnoreCase(String title);

    // Search recipes by category (case-insensitive)
    List<Recipe> findByCategoryIgnoreCase(String category);

    // Search recipes by title OR ingredients (case-insensitive)
    List<Recipe> findByTitleContainingIgnoreCaseOrIngredientsContainingIgnoreCase(String title, String ingredients);
}

