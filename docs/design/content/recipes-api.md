# Recipes API

Owner: Grocery content team · Status: Draft — shown on grocery product pages in a later release.

## Recipe record
`id`, `name`, `ingredients`, `instructions`, `prepTimeMinutes`, `cookTimeMinutes`, `servings`,
`difficulty`, `cuisine`, `caloriesPerServing`, `tags`, `mealType`, `rating`, `reviewCount`, `userId`.
Recipe 1 is **Classic Margherita Pizza**: Italian, Easy, 20 min prep, 15 min cook, 4 servings,
300 calories per serving, rating 4.6, meal type `Dinner`, tags `Pizza`, `Italian`.

## Endpoints

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| List | `GET /recipes` | 200, `total: 50` | — |
| Get one | `GET /recipes/{id}` | 200 | Unknown id → 404 `Recipe with id '9999' not found` |
| Search | `GET /recipes/search?q=pizza` | 200, 2 recipes | — |
| Tags | `GET /recipes/tags` | 200, 87 tags | — |
| By tag | `GET /recipes/tag/Pakistani` | 200, 7 recipes | — |
| By meal type | `GET /recipes/meal-type/snack` | 200, 3 recipes | — |
