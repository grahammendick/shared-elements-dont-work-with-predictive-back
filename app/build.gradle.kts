plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "sample.shared_elements_dont_work_with_predictive_back"
    compileSdk = 36

    defaultConfig {
        applicationId = "sample.shared_elements_dont_work_with_predictive_back"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.transition)
}
