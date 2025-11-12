package com.example.recipe.controller;

import com.example.recipe.dto.RecipeRequestDTO;
import com.example.recipe.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public ResponseEntity<?> getAllRecipes(@RequestParam(required = false) String category) {
        return ResponseEntity.ok(recipeService.getAllRecipes(category));
    }

    @PostMapping
    public ResponseEntity<?> addRecipe(@Valid @RequestBody RecipeRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(recipeService.createRecipe(requestDTO));
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchRecipes(@RequestParam String keyword) {
        return ResponseEntity.ok(recipeService.searchRecipes(keyword));
    }
}

