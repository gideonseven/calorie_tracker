# Calorie Tracker

## Project Overview
Calorie Tracker is an Android app that helps users plan daily nutrition and track meals against personalised goals. This Project is based on: [Philip Lackner](https://www.youtube.com/PhilippLackner). The app guides first-time users through an onboarding flow (gender, age, height, weight, activity level, goal type, and macro ratios) and then presents a daily overview where meals can be logged, edited, and reviewed. Food search pulls product data from a public open database, and tracking uses a local Room database for offline reliability.

---

## Features

### Core
- **Onboarding flow** for user profile & goals: gender, age, height, weight, activity level, goal type, macro ratios.
- **Daily tracker overview** (breakfast, lunch, dinner, snacks) with per-meal and daily totals.
- **Food search** with pagination and product details (name, thumbnail, macros).
- **Quick add & remove tracked foods**, with edit capability.
- **Persistent storage** of tracked entries via Room; user preferences via SharedPreferences.
---

## External API
- **Open Food Facts** (US)  
  Base URL: `https://us.openfoodfacts.org/`  
  Endpoint used (search): `cgi/search.pl?search_simple=1&json=1&action=process&fields=product_name,nutriments,image_front_thumb_url`  
  Parameters: `search_terms`, `page`, `page_size`  
  Code reference: `tracker/tracker_data/remote/OpenFoodApi.kt`
---

## Tech Stack
- **UI:** Jetpack Compose
- **Navigation:** Navigation Compose
- **DI:** Hilt
- **Networking:** Retrofit, OkHttp, Moshi
- **Images:** Coil
- **Persistence:** Room (tracked foods), SharedPreferences (user profile/goals)
- **Coroutines/Flow:** Kotlin Coroutines
- **Testing:** JUnit4, MockWebServer, Truth, Turbine, Compose UI Test, Hilt testing

---

## Architecture & Modules
A multi-module, layered architecture that separates concerns:

- **app** — Compose navigation host, theme, app wiring, Hilt entry point.
- **core** — Domain models, shared types, **Preferences** (SharedPreferences) and keys.
- **core-ui** — Shared Compose UI components/styles.
- **onboarding**
    - `onboarding_domain` — Use cases for saving user data and validation.
    - `onboarding_presentation` — Compose screens & view models (Gender, Age, Height, Weight, Activity, Goal, NutrientGoal, Welcome).
- **tracker**
    - `tracker_domain` — Use cases (e.g., search/add/remove tracked food, compute totals).
    - `tracker_data` — Retrofit API (`OpenFoodApi`), Room DB (`TrackerDatabase`, `TrackedFoodEntity`), repository implementation.
    - `tracker_presentation` — Compose screens (TrackerOverview, Search) and UI components (NutrientInfo, DaySelector, AddButton, etc.).

---

## Project Structure (Excerpt)
```
CalorieTracker/
├─ app/
│  └─ src/main/java/com/gideon/calorie_tracker/ (MainActivity, theme, navigation)
├─ core/
│  └─ src/main/java/com/gideon/core/ (models, Preferences, DefaultPreferences)
├─ core-ui/
│  └─ src/main/java/com/gideon/core_ui/ (common UI)
├─ onboarding/
│  ├─ onboarding_domain/
│  └─ onboarding_presentation/ (Gender, Age, Height, Weight, Activity, Goal, NutrientGoal, Welcome)
├─ tracker/
│  ├─ tracker_domain/ (use cases, repository contracts)
│  ├─ tracker_data/ (Room DB, Retrofit API, repository impl)
│  └─ tracker_presentation/ (TrackerOverview, Search + components)
├─ screenshots/ (placeholders for README table)
└─ buildSrc/ (versions, dependency catalogs, convention gradle scripts)
```

---

## Screenshots

| Screen              | File                                                                                         | Description                 |
|---------------------|-----------------------------------------------------------------------------------------------|-----------------------------|
| Onboarding          | <img src="./screenshots/onboarding.png" width="250" height="500" alt="Onboarding">           | Onboarding Profile Steps    |
| MainScreen Empty    | <img src="./screenshots/main_default.png" width="250" height="500" alt="MainScreen Empty">   | MainScreen Default          |
| Search Food         | <img src="./screenshots/search.png" width="250" height="500" alt="Search Food">              | Search Food                 |
| MainScreen Filled   | <img src="./screenshots/main_populated.png" width="250" height="500" alt="MainScreen Filled">| Populated Data on MainScreen|

## Future Improvements
- Optimize support on End to End Test.

---
