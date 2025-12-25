plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.kotlin.compose)
}

android {
  namespace = "com.example.play"
  compileSdk {
    version = release(36)
  }

  defaultConfig {
    applicationId = "com.example.play"
    minSdk = 24
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(
        getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro"
      )
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  kotlinOptions {
//        jvmTarget = "11"
  }
  buildFeatures {
    compose = true
  }
}

dependencies {
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.activity.compose)
  implementation(platform(libs.androidx.compose.bom))
  implementation(libs.androidx.compose.ui)
  implementation(libs.ktor.client.logging)
    // ... other dependencies
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0") // Use the latest version

  // ktor
  implementation("io.ktor:ktor-client-core:3.3.3") // Check for the latest Ktor version
  implementation("io.ktor:ktor-client-android:3.3.3") // The engine for Android
  implementation("io.ktor:ktor-client-content-negotiation:3.3.3") // For JSON serialization
  implementation("io.ktor:ktor-serialization-kotlinx-json:3.3.3") // Specific serializer for kotlinx.serialization
  implementation("io.ktor:ktor-client-logging:3.3.3") //

  implementation(libs.ktor.client.core)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.ktor.client.okhttp)
  implementation(libs.slf4j.android)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.compose.material3)
  testImplementation(libs.junit)
  implementation(platform(libs.ktor.bom))
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  debugImplementation(libs.androidx.compose.ui.tooling)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
}