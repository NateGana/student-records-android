# Gradle Changes Required (Room 2.8.5 + KSP 2.3.13)

These come from the instructor's PDF ("Starter code", step 1). Apply them by hand
in Android Studio. Nothing here has been written into your Gradle files.
If your generated files look different from the "existing" sections, add the lines
in the equivalent place rather than replacing whole files.

## 1. `gradle/libs.versions.toml`

Add to the existing sections:

```toml
[versions]
room = "2.8.5"
ksp = "2.3.13"

[libraries]
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "room" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }

[plugins]
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
```

## 2. Project-level `build.gradle.kts`

Inside the existing `plugins { }` block, add:

```kotlin
alias(libs.plugins.ksp) apply false
```

## 3. `app/build.gradle.kts`

```kotlin
plugins {
    // ...existing plugins
    alias(libs.plugins.ksp)
}

dependencies {
    // ...existing dependencies
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
}
```

## 4. Sync

Click **Sync Now** in the yellow bar. The PDF says that if Android Studio suggests
newer versions, accepting them is fine.

Per the PDF's team rules, only the Team Leader changes Gradle files.
