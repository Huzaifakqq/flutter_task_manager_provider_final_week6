plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
    
    // --- ADD THIS LINE FOR FIREBASE ---
    id("com.google.gms.google-services") 
}

android {
    namespace = "com.example.flutter_internship_week4"
    compileSdk = flutter.compileSdkVersion
    
    // --- OPTIONAL: SPECIFY NDK VERSION MANUALLY IF BUILD FAILS ---
    // ndkVersion = "27.0.12077973" 

    compileOptions {
        // Firebase and Provider work best with Java 17 or 11
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        applicationId = "com.example.flutter_internship_week4"
        minSdk = flutter.minSdkVersion // Firebase requires at least 21
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
        
        // --- ADD THIS IF YOU HAVE MANY DEPENDENCIES ---
        multiDexEnabled = true 
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}
