plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.commonlauncher.nativeplugin"
    compileSdk = 34

    signingConfigs {
        create("releaseBuild") {
            storeFile = file("common_plugin.jks")
            storePassword = "common_plugin"
            keyAlias = "common_plugin"
            keyPassword = "common_plugin"
        }
    }

    defaultConfig {
        applicationId = "com.commonlauncher.nativeplugin"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("releaseBuild")
        }
        debug {
            signingConfig = signingConfigs.getByName("releaseBuild")
        }
        configureEach {
            // Nome do aplicativo no Android
            resValue("string", "app_name", "Mesa RADV Xclipse")
            // Sufixo único para não dar conflito com outros plugins
            applicationIdSuffix = ".radvxclipse"

            // Nome que vai aparecer dentro do ZalithLauncher2
            manifestPlaceholders["des"] = "Mesa RADV Xclipse (Vulkan)"

            // Variável de ambiente para o Zalith carregar o driver Vulkan
            manifestPlaceholders["environment"] = mutableMapOf<String, String>().apply {
                put("DRIVER_PATH", "libvulkan_radeon.so")
                put("MESA_VK_WSI_PRESENT_MODE", "immediate")
            }.run {
                buildList {
                    this@run.forEach { (key, value) ->
                        add("$key=$value")
                    }
                }.joinToString(" ")
            }

            // Deixar vazio libera para todas as versões do Minecraft (incluindo 26.3+)
            manifestPlaceholders["minMCVer"] = ""
            manifestPlaceholders["maxMCVer"] = ""
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.aar"))))
}
