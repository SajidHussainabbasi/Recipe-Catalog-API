# 🍽️ Recipe Catalog API

## 🧩 Description
A simple **Spring Boot REST API** for managing recipes using **DTOs (Data Transfer Objects)**.  
This project demonstrates **CRUD operations** and **text search** using **Spring Data JPA** with a **PostgreSQL database**.  
Recipes include: `id`, `title`, `ingredients`, and `category`.  
DTOs are used to separate **entity models** from the **API response/request payloads** for better abstraction and maintainability.

---

## ⚙️ Features
- **GET /recipes** → Retrieve all recipes (returns `RecipeResponseDTO`)
- **GET /recipes?category=dessert** → Retrieve recipes filtered by category
- **POST /recipes** → Add a new recipe (accepts `RecipeRequestDTO`)
- **GET /recipes/search?keyword=chicken** → Search recipes by title or ingredients (case-insensitive)

---

## 💡 Concepts Used
- **Spring Boot** for building RESTful APIs
- **Spring Data JPA** for ORM and database operations
- **PostgreSQL** as the database
- **DTOs (Data Transfer Objects)** to decouple API requests/responses from database entities
- **Validation** using `@Valid` and Bean Validation annotations
- **Layered Architecture** → Controller, Service, Repository, Model, DTO
- **Mapping JSON to Entities** with `@RequestBody`
- **CRUD Operations** (Create, Read, Update)
- **Text Search Functionality** using `Containing` and `Like` queries

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** Recipe Catalog API  
**Language:** ☕ Java  
**Date:** 12 November 2025
