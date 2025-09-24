# Android Room DB Testing

This project demonstrates **Unit Testing Room Database** in Android using **Kotlin Coroutines**.  
It covers how to test all **CRUD (Create, Read, Update, Delete)** operations with proper setup and teardown for an in-memory Room database.

---

## 🛠 Tech Stack
- **Kotlin**
- **Room** (for local database)
- **JUnit 4 / 5** (for unit testing)
- **Kotlin Coroutines Test** (for coroutine-based testing)
- **AndroidX Test Core**

---

## ⚙️ Setup

### Dependencies
Add the following to your `libs.versions.toml` (or `build.gradle.kts` if not using version catalogs):

```toml
# Room
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "room" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }
androidx-room-testing = { group = "androidx.room", name = "room-testing", version.ref = "room" }

# Coroutines Testing
kotlinx-coroutines-test = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-test", version.ref = "coroutines" }
[versions]
room = "2.6.1"
coroutines = "1.8.1"
