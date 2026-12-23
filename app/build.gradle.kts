plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.oneui.statusbar"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.oneui.statusbar"
        minSdk = 31
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    compileOnly("de.robv.android.xposed:api:82")
}
