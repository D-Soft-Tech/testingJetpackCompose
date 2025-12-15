plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    id("kotlin-parcelize")
}

android {
    namespace = "com.adebayo.yoyotakehomeassessment"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.adebayo.yoyotakehomeassessment"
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
        jvmTarget = "11"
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
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.hilt.navigation)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // DaggerHilt
    implementation(libs.hilt.android.dependency)
    kapt(libs.hilt.compiler.dependency)
    kaptAndroidTest(libs.hilt.compiler.dependency)
    kaptTest(libs.hilt.compiler.dependency)
    androidTestImplementation(libs.hilt.android.testing.dependency)
    testImplementation(libs.hilt.android.testing.dependency)

    // Room
    implementation(libs.room.ktx.dependency)
    implementation(libs.room.runtime.dependency)
    kapt(libs.room.kapt.dependency)

    // truth library for testing
    testImplementation(libs.truth.lib.dependency)
    androidTestImplementation(libs.truth.lib.dependency)

    // Work Manager
    implementation(libs.workManager.dependency)
    implementation(libs.hilt.worker.dependency)

    // Coroutines
    implementation(libs.coroutines.dependency)
    implementation(libs.coroutines.android.dependency)

    implementation(libs.coil.dependency)

    // Retrofit
    implementation(libs.retrofit.dependency)
    implementation(libs.gson.dependency)
    implementation(libs.gson.converter.dependency)
    implementation(libs.logging.interceptor.dependency)
    implementation(libs.okhttp.dependency)

    // DPrefs for Encrypted Shared Preferences
    implementation(libs.dprefs.dependency)
}