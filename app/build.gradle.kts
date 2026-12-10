import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Auth Tab の https の戻り先で assetlinks.json と照合されるよう、共有の debug 鍵で署名できるようにする。
// 鍵はリポジトリに置かず、local.properties の sharedDebugKeystore にパスを書く。
// 書いていなければマシンごとの debug 鍵で署名する（https の戻り先の確認は失敗する）
val localProperties = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
}
val sharedDebugKeystore: File? = localProperties.getProperty("sharedDebugKeystore")?.let { file(it) }

android {
    namespace = "com.example.customtabs"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.customtabs"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        val authBaseUrl = providers.gradleProperty("authBaseUrl").get().trimEnd('/')
        buildConfigField("String", "AUTH_BASE_URL", "\"$authBaseUrl\"")
    }

    if (sharedDebugKeystore != null) {
        require(sharedDebugKeystore.exists()) { "sharedDebugKeystore が見つかりません: $sharedDebugKeystore" }
        signingConfigs {
            getByName("debug") {
                storeFile = sharedDebugKeystore
                storePassword = localProperties.getProperty("sharedDebugKeystorePassword", "android")
                keyAlias = localProperties.getProperty("sharedDebugKeyAlias", "androiddebugkey")
                keyPassword = localProperties.getProperty("sharedDebugKeyPassword", "android")
            }
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.browser)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
}
