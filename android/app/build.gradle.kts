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

val propVersionCode = project.findProperty("versionCode")?.toString()?.toIntOrNull()
val propVersionName = project.findProperty("versionName")?.toString()?.takeIf { it.isNotBlank() }

val propsFileCode = versionProps.getProperty("VERSION_CODE")?.toIntOrNull() ?: 1
val fallbackCode = if (propsFileCode > 1) propsFileCode else 1001
val fallbackName = versionProps.getProperty("VERSION_NAME")?.takeIf { it.isNotBlank() } ?: "1.0.0"

val keystoreFile = rootProject.file("app/heman-calc-ci.jks")
val storePasswordProp = project.findProperty("androidStorePassword")?.toString()
val keyAliasProp = project.findProperty("androidKeyAlias")?.toString()
val keyPasswordProp = project.findProperty("androidKeyPassword")?.toString()

android {
    namespace = "com.heman.calc"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.heman.calc"
        minSdk = 23
        targetSdk = 35
        versionCode = propVersionCode ?: fallbackCode
        versionName = propVersionName ?: fallbackName
    }

    signingConfigs {
        create("ci") {
            if (
                keystoreFile.exists() &&
                !storePasswordProp.isNullOrBlank() &&
                !keyAliasProp.isNullOrBlank() &&
                !keyPasswordProp.isNullOrBlank()
            ) {
                storeFile = keystoreFile
                storePassword = storePasswordProp
                keyAlias = keyAliasProp
                keyPassword = keyPasswordProp
            }
        }
    }

    buildTypes {
        getByName("debug") {
            val ciConfig = signingConfigs.findByName("ci")
            if (ciConfig?.storeFile != null) {
                signingConfig = ciConfig
            }
        }
        release {
            val ciConfig = signingConfigs.findByName("ci")
            if (ciConfig?.storeFile != null) {
                signingConfig = ciConfig
            }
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
