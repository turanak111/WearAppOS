plugins {

    alias(libs.plugins.android.application)

    alias(libs.plugins.kotlin.android)

    alias(libs.plugins.kotlin.compose)

}



android {

    namespace = "com.example.wearapp"

    compileSdk = 36



    defaultConfig {

        applicationId = "com.example.wearapp"

        minSdk = 30

        targetSdk = 36

        versionCode = 1

        versionName = "1.0"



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

    useLibrary("wear-sdk")

    buildFeatures {

        compose = true

    }

}



dependencies {



    implementation(libs.play.services.wearable)

    implementation(platform(libs.compose.bom))

    implementation(libs.ui)

    implementation(libs.ui.graphics)

    implementation(libs.ui.tooling.preview)

    implementation(libs.compose.material)

    implementation(libs.compose.foundation)

    implementation(libs.wear.tooling.preview)

    implementation(libs.activity.compose)

    implementation(libs.core.splashscreen)

    implementation(libs.androidx.material3)

    androidTestImplementation(platform(libs.compose.bom))

    androidTestImplementation(libs.ui.test.junit4)

    debugImplementation(libs.ui.tooling)

    debugImplementation(libs.ui.test.manifest)

// Wear OS Material 3

    implementation(libs.androidx.compose.material3)

    implementation("androidx.wear.compose:compose-material3:1.6.0")

// TransformingLazyColumn için MUTLAKA 1.4.0-alpha08 veya üstü olmalı

    implementation(libs.compose.foundation.v140alpha08)



// Core compose (Text, Row vb. için)

    implementation(libs.androidx.ui)

    implementation(libs.androidx.activity.compose.v182)

}