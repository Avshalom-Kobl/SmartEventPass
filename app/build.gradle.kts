plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.smarteventpass"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.smarteventpass"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity.ktx)
    implementation(libs.constraintlayout)
}
