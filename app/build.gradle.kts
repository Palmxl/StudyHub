plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.sinwifi.studyhub"
    compileSdk = 35

    buildFeatures {
        viewBinding = true
    }

    defaultConfig {
        applicationId = "com.sinwifi.studyhub"
        minSdk = 30
        targetSdk = 34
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
        jvmTarget = "11"
    }
}

dependencies {
    // ⬇️ FIX: forzamos una versión compatible con compileSdk 35 y AGP 8.7.x
    implementation("androidx.core:core-ktx:1.12.0")
    // Si aún te advierte por 'androidx.core:core', añade también:
    // implementation("androidx.core:core:1.12.0")

    // Resto igual
    implementation(libs.androidx.appcompat)
    implementation(libs.material)              // puedes quitarlo si no lo usas
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //firebase-bom
    implementation(platform("com.google.firebase:firebase-bom:34.4.0"))

    //firebase-aunthentication
    implementation("com.google.firebase:firebase-auth")

    //OSMDroid
    implementation("org.osmdroid:osmdroid-android:6.1.18")
    implementation("com.github.MKergall:osmbonuspack:6.9.0")
}
