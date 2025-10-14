# Calorie Tracker

## Project Overview
Calorie Tracker is an Android app that helps users plan daily nutrition and track meals against personalised goals. The app guides first-time users through an onboarding flow (gender, age, height, weight, activity level, goal type, and macro ratios) and then presents a daily overview where meals can be logged, edited, and reviewed. Food search pulls product data from a public open database, and tracking uses a local Room database for offline reliability.

---

## Features

### Core
- **Onboarding flow** for user profile & goals: gender, age, height, weight, activity level, goal type, macro ratios.
- **Daily tracker overview** (breakfast, lunch, dinner, snacks) with per-meal and daily totals.
- **Food search** with pagination and product details (name, thumbnail, macros).
- **Quick add & remove tracked foods**, with edit capability.
- **Persistent storage** of tracked entries via Room; user preferences via SharedPreferences.

### Additional
- **Jetpack Compose UI** with modular presentation layers.
- **Hilt DI** for clean dependency management across modules.
- **Navigation Compose** for typed arguments and route management.
- **Moshi + Retrofit** for API models and networking.
- **Coil** for efficient image loading (food thumbnails).
- **Unit, UI, and integration tests** (JUnit4, MockWebServer, Compose UI tests, Hilt test runner & fakes).

---

## External API
- **Open Food Facts** (US)  
  Base URL: `https://us.openfoodfacts.org/`  
  Endpoint used (search): `cgi/search.pl?search_simple=1&json=1&action=process&fields=product_name,nutriments,image_front_thumb_url`  
  Parameters: `search_terms`, `page`, `page_size`  
  Code reference: `tracker/tracker_data/remote/OpenFoodApi.kt`
---

## Tech Stack (Brief)
- **Language:** Kotlin (JVM target 17)
- **UI:** Jetpack Compose, Material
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

**Data flow (high level):**  
UI (Compose) ⇄ ViewModel ⇄ Use Cases (Domain) ⇄ Repository ⇄ (Room / Retrofit)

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

## Key Screens & User Flow
1. **Welcome → Onboarding** (collect profile & goals; stored via `Preferences`).
2. **Tracker Overview** (daily macro goal vs. actual; add meals by category).
3. **Search Food** (query OpenFoodFacts; pick portion; add to day).
4. **Review & Edit** (adjust or remove entries; totals update instantly).

---

## Testing
- **UI tests:** Compose UI testing for screens and flows.
- **Integration tests:** MockWebServer for API search; Hilt test runner with fakes (`PreferenceFake`, `TrackerRepositoryFake`).
- **Unit tests:** Domain use cases and mapping logic.

> Instrumentation runner: `com.gideon.calorie_tracker.HiltTestRunner`  
> E2E reference: `app/src/androidTest/.../TrackerOverviewE2E.kt`

---

## Screenshots
| Screen            | File                             | Description                                       |
|-------------------|----------------------------------|---------------------------------------------------|
| Onboarding        | `screenshots/onboarding.png`     | Onboarding Profile Steps                          |
| MainScreen Empty  | `screenshots/main_default.png`   | MainScreen Default                                |
| Search Food       | `screenshots/search.png`         | Search Food                                       |
| MainScreen Filled | `screenshots/main_populated.png` | Populated Data on MainScreen                      |
---

## Future Improvements
- Optimize support on End to End Test.

---
