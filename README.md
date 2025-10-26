# My Flix - Movie & TV Show Discovery App

##  Overview
My Flix is an Android application that helps users discover movies and TV shows using the Watchmode API. Built with modern Android development practices including Jetpack Compose, MVVM architecture, and RxKotlin.

##  Features
-  Browse movies by 10 different genres
-  Explore TV shows across multiple genres
-  Personalized home screen with watch history and stats
-  Detailed information for each title (rating, cast, streaming sources)
-  Shimmer loading effects for better UX
-  Modern Material 3 Design with light theme
-  Smooth navigation with bottom navigation bar

##  Architecture & Tech Stack

### Architecture Pattern
- **MVVM (Model-View-ViewModel)** - Clean separation of concerns
- **Repository Pattern** - Data layer abstraction

### Technologies Used
- **Jetpack Compose** - Modern declarative UI
- **Kotlin** - Primary programming language
- **RxJava3 & RxKotlin** - Reactive programming with Single.zip for parallel API calls
- **Retrofit** - RESTful API integration
- **Koin** - Dependency injection
- **Navigation Component** - Screen navigation
- **Coil** - Async image loading
- **Material 3** - UI components and theming

##  Key Implementation Details

### Parallel API Calls with RxJava
Uses `Single.zip` to fetch 10 genres simultaneously for optimal performance:
```kotlin
val singles = genres.map { (genreName, genreId) ->
    repository.getMoviesByGenre(genreId)
        .map { genreName to it }
}

Single.zip(singles) { results ->
    results.map { it as Pair<String, List<Title>> }.toMap()
}
```

### Dependency Injection with Koin
All dependencies are managed through Koin DI for testability and maintainability.

### Error Handling
Comprehensive error handling with Snackbar notifications and retry mechanisms.

##  Features Implemented

- Splash screen with animations
- Home screen with static profile and watch history
- Movies screen with 10 genres (horizontal scrolling)
- TV Shows screen with 10 genres
- Detail screen with comprehensive information
- Bottom navigation (TV Series, Home, Movies)
- Shimmer loading effects
- Error handling with retry options
- Material 3 Design System
- Light theme with custom color palette

##  API Integration

**API:** Watchmode API v1
**Endpoints Used:**
- `/list-titles/` - Fetch movies and TV shows by genre
- `/title/{id}/details/` - Get detailed information about a title
- `/releases/` - Fetch the latest movies and TV shows

**Genre IDs Used:**
1. Action
2. Comedy
3. Drama
4. Thriller
5. Horror
6. Sci-Fi
7. Romance
8. Animation
9. Crime
10. Fantasy

##  UI/UX Highlights
- Professional light theme with purple/indigo accent colors
- Smooth animations and transitions
- Responsive card designs
- Loading states with shimmer effects
- Empty states and error messages
- Intuitive navigation flow

##  Testing
The app has been tested with:
- Multiple genre browsing
- Detail screen navigation
- Error handling scenarios
- Network state changes
- Navigation flows

## 🛠️ Setup Instructions

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Add your Watchmode API key in `FlavourConstant`
5. Build and run

##  Challenges Faced & Solutions

### Challenge 1: Understanding Watchmode API Requirements
**Problem:** Initial 400 errors due to incorrect genre parameters
**Solution:** Researched API documentation and discovered it requires numeric genre IDs instead of genre names

### Challenge 2: Koin Initialization
**Problem:** KoinApplication not started error
**Solution:** Properly configured AndroidManifest.xml with custom Application class

### Challenge 3: Parallel API Calls
**Problem:** Making 10 API calls efficiently
**Solution:** Implemented RxJava's Single.zip to execute all calls simultaneously

### Challenge 4: Data Handling
**Problem:** Null safety and empty states
**Solution:** Added proper null handling, default values, and empty state UI

##  Assumptions Made
1. Using 10 genres as specified in requirements
2. Static data for home screen as per requirements
3. Light theme preference for better readability

##  Future Enhancements
- Local caching with Room Database
- Search functionality
- Favorites/Watchlist feature
- Dark theme support
- User authentication
- Sharing capabilities
- Offline mode

##  Developer
[Shaswat Kotnala]
