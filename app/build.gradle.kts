plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.frzn.cube"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.frzn.cube"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    // 固定签名（不随环境变化）
    signingConfigs {
        create("cube") {
            storeFile = file("keystore/cubelauncher.jks")
            storePassword = "cubelauncher"
            keyAlias = "cubelauncher"
            keyPassword = "cubelauncher"
        }
    }

    buildTypes {
        debug {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("cube")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        release {
            signingConfig = signingConfigs.getByName("cube")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // outOfApks 结构：base + 架构 + dpi
    splits {
        abi {
            isEnable = true
            setInclude("arm64-v8a", "armeabi-v7a", "x86_64")
            isResolvable = true
        }
        density {
            isEnable = true
            setInclude("mdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi")
            isResolvable = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    packaging {
        resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
}

// 版本命名规则：
//   versionCode = 构建号 × 100 + 年份后两位（如构建 #24, 2026 → 2426）
//   versionName 根据 CUBE_BUILD_TYPE 环境变量:
//     - "canary"(默认): "X.Y-Can.N"
//     - "beta": "X.Y-Beta.N"（需 CUBE_BETA_INDEX）
//     - "release": "X.Y"（无后缀）
val buildNumber = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
val yearSuffix = (System.getenv("CUBE_YEAR_SUFFIX") ?: "26").toInt()
val buildType = System.getenv("CUBE_BUILD_TYPE") ?: "canary"
val betaIndex = System.getenv("CUBE_BETA_INDEX") ?: "1"

val baseVersionName = "1.0"
val fullVersionName = when (buildType) {
    "canary" -> "$baseVersionName-Can.$buildNumber"
    "beta" -> "$baseVersionName-Beta.$betaIndex"
    "release" -> baseVersionName
    else -> "$baseVersionName-Can.$buildNumber"
}

android {
    defaultConfig {
        versionCode = buildNumber * 100 + yearSuffix
        versionName = fullVersionName
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.05.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.activity:activity-compose:1.9.3")

    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("androidx.compose.material:material-icons-core:1.7.8")
    implementation("androidx.compose.material:material-icons-extended:1.7.2")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("androidx.core:core-splashscreen:1.0.1")

    // 动态取色引擎（CMF 调色板 + Spec 2026）
    implementation("com.materialkolor:material-kolor-material3:6.1.0")

    debugImplementation("androidx.compose.ui:ui-tooling")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
