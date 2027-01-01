plugins {
    id("com.android.application")
}

android {
    namespace = "com.andreitjutrin.smartphoneface"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.andreitjutrin.smartphoneface"
        // Weather data needs Watch Face Format 2, which needs API 34 (Wear OS 5).
        minSdk = 34
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
