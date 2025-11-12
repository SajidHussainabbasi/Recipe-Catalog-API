package com.example.recipe.service;

import com.example.recipe.dto.RecipeRequestDTO;
import com.example.recipe.dto.RecipeResponseDTO;
import com.example.recipe.model.Recipe;
import com.example.recipe.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<RecipeResponseDTO> getAllRecipes(String category) {
        List<Recipe> recipes = (category != null && !category.isEmpty())
                ? recipeRepository.findByCategoryIgnoreCase(category)
                : recipeRepository.findAll();

        return recipes.stream().map(this::toDTO).toList();
    }

    public RecipeResponseDTO createRecipe(RecipeRequestDTO requestDTO) {
        Recipe recipe = new Recipe(
                requestDTO.getTitle(),
                requestDTO.getIngredients(),
                requestDTO.getCategory()
        );

        Recipe saved = recipeRepository.save(recipe);
        return toDTO(saved);
    }

    public List<RecipeResponseDTO> searchRecipes(String keyword) {
        return recipeRepository
                .findByTitleContainingIgnoreCaseOrIngredientsContainingIgnoreCase(keyword, keyword)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private RecipeResponseDTO toDTO(Recipe recipe) {
        RecipeResponseDTO dto = new RecipeResponseDTO();
        dto.setId(recipe.getId());
        dto.setTitle(recipe.getTitle());
        dto.setIngredients(recipe.getIngredients());
        dto.setCategory(recipe.getCategory());
        return dto;
    }
}

