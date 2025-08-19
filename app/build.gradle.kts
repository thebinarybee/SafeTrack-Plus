plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.kabita.serenicare"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kabita.serenicare"
        minSdk = 24
        targetSdk = 35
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
        viewBinding = true
    }
}

dependencies {

    // Android Core Libraries
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.constraintlayout.v223)
    implementation(libs.firebase.auth)
    implementation(libs.firebase.firestore.ktx)
    implementation(libs.firebase.analytics.v2200)
    // Optional: If you are planning Google Sign-in (future-proof)
    implementation(libs.androidx.credentials)
    // Testing (optional for unit tests)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit.v115)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation (libs.androidx.constraintlayout.v221)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.googleid)
    implementation(libs.androidx.constraintlayout)
    implementation (libs.circularprogressbar)
    implementation (libs.circleprogress)
    implementation(libs.androidx.constraintlayout.v221)

}
