# NutriTrack — Nutrition & Recipe Tracking App

Android application for recipe search, calorie tracking, and meal planning. Built with Kotlin, using the **Spoonacular API** for recipes and nutrition data, and the **OpenAI API** for AI-based nutrition estimation of custom meals.

---

## Features

- **Recipe Search** — By title
- **Ingredient Search** — Find recipes based on ingredients you already have at home
- **Recipe Detail View** — Ingredients, instructions, nutrition values, preparation time
- **Save Favorite Recipes** — Locally with Room database
- **Daily Meal Plan Generation** — Automatically generated meal plan based on calorie goals
- **Calorie Tracker** — Daily tracking of calories, protein, carbs, and fat
- **Manage Entries** — Delete meals from plan and tracker
- **OpenAI Integration** — AI-powered calculation of calories and macros for meals not available in Spoonacular

---

## Technologies and Libraries

### Core Android
| Library | Version | Purpose |
|---|---|---|
| **Kotlin** | 1.9.22 | Programming language |
| **Android Gradle Plugin** | 8.2.2 | Build system |
| **Gradle** | 8.5 | Dependency management |
| **AndroidX Core KTX** | 1.12.0 | Kotlin extensions for Android |
| **AppCompat** | 1.6.1 | Backward compatibility |
| **Material Components** | 1.11.0 | Material Design 3 UI |
| **ConstraintLayout** | 2.1.4 | Responsive layouts |

### Architecture Components
| Library | Version | Purpose |
|---|---|---|
| **ViewModel KTX** | 2.7.0 | MVVM architecture |
| **LiveData KTX** | 2.7.0 | Reactive data holder |
| **Lifecycle Runtime** | 2.7.0 | Lifecycle-aware components |
| **Activity KTX** | 1.8.2 | Activity extensions |

### Local Storage
| Library | Version | Purpose |
|---|---|---|
| **Room Runtime** | 2.6.1 | SQLite ORM |
| **Room KTX** | 2.6.1 | Coroutine support for Room |
| **Room Compiler** | 2.6.1 | Annotation processor (kapt) |

### Networking
| Library | Version | Purpose |
|---|---|---|
| **Retrofit** | 2.9.0 | REST API client |
| **Retrofit Gson Converter** | 2.9.0 | JSON deserialization |
| **OkHttp** | 4.12.0 | HTTP client |
| **OkHttp Logging Interceptor** | 4.12.0 | Network logging |
| **Gson** | 2.10.1 | JSON parser |

### Image Loading
| Library | Version | Purpose |
|---|---|---|
| **Glide** | 4.16.0 | Asynchronous image loading |
| **Glide Compiler** | 4.16.0 | Annotation processor (kapt) |

### Asynchronous Programming
| Library | Version | Purpose |
|---|---|---|
| **Kotlinx Coroutines Android** | 1.7.3 | Asynchronous programming |

### UI Components
| Library | Version | Purpose |
|---|---|---|
| **RecyclerView** | 1.3.2 | Efficient lists |
| **CardView** | 1.0.0 | Card UI components |
| **SwipeRefreshLayout** | 1.1.0 | Pull-to-refresh |

---

## External APIs

### Spoonacular Food API
**Docs:** [https://spoonacular.com/food-api](https://spoonacular.com/food-api)

Endpoints used:
- `GET /recipes/complexSearch` — Recipe search
- `GET /recipes/{id}/information` — Recipe details with nutrition
- `GET /recipes/findByIngredients` — Search by ingredients
- `GET /mealplanner/generate` — Generate daily meal plan

Free plan:
- 150 requests/day
- Access to all core features
- No credit card required

### OpenAI API
**Docs:** [https://platform.openai.com/docs](https://platform.openai.com/docs)

Usage:
- GPT models used to **estimate calories, protein, carbs, and fat** for custom meals not found in Spoonacular

Pricing:
- Pay-as-you-go model
- ~$0.002 per 1000 tokens (GPT-3.5)

---

## Project Setup

### 1. Clone the project
```bash
git clone https://github.com/your-username/nutritrack.git
cd nutritrack
```
### 2. Create api keys

### 3. Create .env file
SPOONACULAR-API=your_spoonacular_key_here
OPENAI-API-KEY=your_openai_key_here

