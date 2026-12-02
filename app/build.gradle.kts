plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "uz.mediaradar"
    compileSdk = 34
    defaultConfig {
        applicationId = "uz.mediaradar.radar"
        minSdk = 24
        targetSdk = 34
        versionCode = 135
        versionName = "1.3.5"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
