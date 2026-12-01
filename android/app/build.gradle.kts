import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val versionPropsFile = rootProject.file("version.properties")
val versionProps = Properties()
if (versionPropsFile.canRead()) {
    versionPropsFile.inputStream().use { versionProps.load(it) }
}

var currentCode = versionProps.getProperty("VERSION_CODE")?.toIntOrNull() ?: 1
val bumpCode = project.findProperty("bumpedCode")?.toString()?.toBoolean() ?: false
if (bumpCode) {
    currentCode += 1
    versionProps.setProperty("VERSION_CODE", currentCode.toString())
    versionPropsFile.outputStream().use { versionProps.store(it, null) }
}

val ciVersionCode = project.findProperty("versionCode")?.toString()?.toIntOrNull()
val ciVersionName = project.findProperty("versionName")?.toString()
val currentName = versionProps.getProperty("VERSION_NAME") ?: "1.0.0"

android {
    namespace = "com.heman.calc"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.heman.calc"
        minSdk = 23
        targetSdk = 35
        versionCode = ciVersionCode ?: currentCode
        versionName = ciVersionName ?: currentName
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
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    kotlinOptions {
        jvmTarget = "21"
    }
}

dependencies {
    implementation(project(":capacitor-android"))
}
