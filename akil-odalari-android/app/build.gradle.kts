plugins {
    id("com.android.application")
}

// İmza bilgileri yalnızca GitHub derlemesinde ortam değişkeninden gelir; depoda şifre yoktur.
val keystorePath: String? = System.getenv("AKIL_KEYSTORE_PATH")
val keystorePass: String? = System.getenv("AKIL_KEYSTORE_PASSWORD")
val buildNo: Int = System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull() ?: 1

android {
    namespace = "com.firatgultekin.akilodalari"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.firatgultekin.akilodalari"
        minSdk = 26
        targetSdk = 36
        versionCode = buildNo
        versionName = "1.0.$buildNo"
    }

    signingConfigs {
        if (!keystorePath.isNullOrBlank() && !keystorePass.isNullOrBlank()) {
            create("upload") {
                storeFile = file(keystorePath)
                storePassword = keystorePass
                keyAlias = "upload"
                keyPassword = keystorePass
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfigs.findByName("upload")?.let { signingConfig = it }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
