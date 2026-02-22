# Recipes App

A modern, clean, and intuitive Android application for discovering and cooking delicious recipes from around the world. Built with Jetpack Compose and powered by [TheMealDB API](https://www.themealdb.com/api.php).

## 📱 Features

- **Discover Categories**: Browse a wide range of meal categories with high-quality imagery and detailed descriptions.
- **Recipe Discovery**: Explore specific recipes within each category with a dedicated search functionality.
- **Detailed Instructions**: Access complete ingredient lists and step-by-step cooking instructions for every meal.
- **Interactive Content**: Watch video tutorials directly from the app and access original recipe sources.
- **Network Awareness**: Intelligent connectivity monitoring that alerts users when they are offline and provides easy retry options.
- **Modern UI/UX**: Immersive transitions, including shared element animations between screens for a seamless experience.

## 🛠 Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern declarative UI toolkit.
- **Navigation**: [Compose Navigation](https://developer.android.com/guide/navigation/navigation-getting-started) - Type-safe navigation with shared element support.
- **Dependency Injection**: [Koin](https://insert-koin.io/) - Pragmatic lightweight dependency injection.
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/) - Type-safe HTTP client with custom connectivity interceptors.
- **Image Loading**: [Coil 3](https://coil-kt.github.io/coil/) - Kotlin-first image loading library.
- **Animations**: [Lottie](https://airbnb.io/lottie/) - For engaging loading and error states.
- **Architecture**: MVVM/MVI inspired pattern with clean separation of concerns.

## 🚀 How to Build and Run

### Prerequisites
- **Android Studio Ladybug** (or newer).
- **JDK 17** or higher.
- **Android SDK 30+** (The app targets SDK 36).

### Steps to Run
1. **Clone the repository**:
   ```bash
   git clone https://github.com/yourusername/recipes-app.git
   ```
2. **Open the project**:
   Launch Android Studio and select **Open**, then navigate to the project root folder.
3. **Gradle Sync**:
   Wait for the project to sync with Gradle files. This will download all necessary dependencies.
4. **Build the Project**:
   Go to `Build > Make Project` or use the keyboard shortcut `Ctrl+F9` (Windows/Linux) or `Cmd+F9` (macOS).
5. **Run the App**:
   Select your device/emulator and click the **Run** button (green play icon) or press `Shift+F10`.

## 📈 Future Improvements

We are constantly looking to improve the app. Here are some planned enhancements:

- **Offline Support**: Implement a local database using [SQLDelight](https://cashapp.github.io/sqldelight/) to cache online data, allowing users to browse their favorite recipes without an internet connection while maintaining future Kotlin Multiplatform compatibility.
- **User Tooltips**: Add interactive tooltips and an onboarding flow to help new users discover all the features effectively.
- **Kotlin Multiplatform (KMP)**: Migrate the core logic, networking, and data layers to Kotlin Multiplatform to enable an iOS version of the app with shared code.
- **Favorites & Meal Planning**: Allow users to save recipes to a personal "Cookbook" and create weekly meal plans.
- **Unit & UI Testing**: Expand the test suite using MockK and Compose Test library to ensure high stability and prevent regressions.
- **Dark Mode Optimization**: Further refine the UI components for an even more premium experience in dark theme.
