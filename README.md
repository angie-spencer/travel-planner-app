# Travel Planner (Android MVP)

**Standalone project** — keep this folder outside any other app repo (for example `~/Documents/Sites/TravelPlanner`). In Android Studio use **File → Open** and select this directory as the project root.

A local-only travel idea organizer: trips → cities → saved place cards with links, images, notes, and tags. Built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Room**, **Navigation Compose**, **Coil**, and **Coroutines/Flow**.

## Architecture

- **UI (`ui/`)** — Compose screens, reusable components, theme, and `TravelNavHost` navigation graph.
- **ViewModel (`viewmodel/`)** — One ViewModel per screen; exposes UI state via `StateFlow` and `collectAsState()` in composables.
- **Data (`data/`)** — `TravelDatabase` (Room), DAOs, and `TravelRepository` implementing the repository pattern over Flow/suspend APIs.
- **Domain (`domain/`)** — Room entities (`Trip`, `City`, `PlaceCard`), query projection types (`TripWithCityCount`, `CityWithPlaceCount`), and **`LinkPreviewProvider`** (see below).
- **Util (`util/`)** — Date formatting and URL/domain helpers.

Dependencies are wired manually from `TravelPlannerApplication` (no DI framework in v1) to keep the MVP small.

## How to run

1. Open the **`TravelPlanner`** folder in Android Studio (Giraffe+ or recent stable).
2. Let Gradle sync; use JDK 17.
3. Run the **`app`** configuration on an emulator or device (API 26+).

Command line:

```bash
cd TravelPlanner
./gradlew assembleDebug
```

## Link preview (future)

- **Interface:** `domain/linkpreview/LinkPreviewProvider.kt` — `suspend fun fetchPreview(url: String): LinkPreviewResult`.
- **Stub:** `StubLinkPreviewProvider` — returns `Failure` without network calls.
- **Where to integrate:** Inject a real implementation (e.g. OkHttp + HTML parsing, or a small backend) into `PlaceCardEditViewModel` or a dedicated use case, and call it when the user pastes or confirms a website URL to pre-fill title/image. The UI already supports manual `websiteUrl` / `imageUrl` and shows the domain via `util/UrlUtils.kt` (`extractDomain`).

## Seed data

On first launch, if the database has no trips, `TravelRepository.seedIfEmpty()` inserts a demo **Chicago June Trip** with **Chicago** and **Madison** cities and sample place cards (Lou Malnati’s, Riverwalk, Skydeck, etc.) with Unsplash image URLs.
# trip-planner-app
# travel-planner-app
