# AutoKartz

AutoKartz is a legacy Android app (Java) for automotive services, built as a portfolio project. The codebase includes garage and find-parts modules, car service and car-wash booking screens, an e-store with cart, orders and wishlist, and mechanic, news, and profile screens.

## Features (from the code)

- Login, OTP, and splash screens
- Garage module (add car, garage) and find-parts screens
- Car service and car-wash booking screens
- E-store screens: product detail, cart, orders, wishlist
- Mechanic, news, search, and profile screens

## Tech stack

- Java, Android SDK (compile/target SDK 29, min SDK 16)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout)
- Glide and Picasso for image loading
- Android Networking library, CircleIndicator
- Package: `com.appzilla.autokartz`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era (design work committed in 2019). Backend services referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
