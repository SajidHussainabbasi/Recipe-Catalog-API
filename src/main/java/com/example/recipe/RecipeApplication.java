package com.example.recipe;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;

@SpringBootApplication
public class RecipeApplication {

    private final DataSource dataSource;

    public RecipeApplication(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public static void main(String[] args) {
        SpringApplication.run(RecipeApplication.class, args);
    }

    // Bean that runs after the application context is loaded
    @org.springframework.context.annotation.Bean
    public CommandLineRunner testDatabaseConnection() {
        return args -> {
            try (var connection = dataSource.getConnection()) {
                System.out.println("✔ Connected to database successfully: " + connection.getMetaData().getURL());
            } catch (Exception e) {
                System.err.println("❌ Failed to connect to database!");
                e.printStackTrace();
            }
        };
    }
}



