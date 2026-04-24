plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.jetbrainsKotlinAndroid)
    id ("com.google.gms.google-services")
}

android {
    namespace = "com.fluper.curve_user_android"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.fluper.curve_user_android"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
        viewBinding = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.protolite.well.known.types)
    implementation(libs.androidx.material3.android)
    implementation(libs.play.services.maps)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)

//    implementation(platform("com.google.firebase:firebase-bom:33.3.0"))
    implementation("com.google.firebase:firebase-analytics")


    implementation("androidx.compose.runtime:runtime-livedata:1.0.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("com.squareup.retrofit2:converter-moshi:2.9.0")
    implementation("com.squareup.retrofit2:converter-scalars:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:5.0.0-alpha.2")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:adapter-rxjava2:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.hbb20:ccp:2.5.2")
    implementation("io.coil-kt:coil-compose:2.0.0-rc01")
    implementation ("com.google.accompanist:accompanist-systemuicontroller:0.27.0")
    implementation ("com.github.skydoves:landscapist-glide:1.5.0")

    //  implementation("androidx.navigation:navigation-compose:2.7.3")
    // implementation("androidx.compose.material:material-*:1.3.0-beta02")
    //  implementation("com.google.android.material:material:1.11.0")
    //  implementation("androidx.compose.ui:ui:1.0.0")
    //countryCodePicker

    implementation ("com.github.abi9567:simpleCountryPicker:1.0.2")

    //pager
    //    implementation ("com.google.accompanist:accompanist-pager:0.12.0")
    implementation (libs.accompanist.pager)

//    implementation ("androidx.compose.foundation:foundation:1.0.0")
    implementation (libs.androidx.foundation)

    implementation ("com.google.accompanist:accompanist-permissions:0.35.0-alpha")

    implementation("com.google.android.gms:play-services-maps:18.0.2")
    implementation("com.google.maps.android:maps-compose:2.5.0")

    implementation("io.reactivex.rxjava2:rxandroid:2.1.1")

    implementation("io.reactivex.rxjava2:rxjava:2.2.21")

    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // LiveData and ViewModel
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.3.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.3.1")

    // Optional - If you need logging interceptor for debugging API calls
    implementation("com.squareup.okhttp3:logging-interceptor:4.9.1")


    implementation("androidx.compose.ui:ui:1.2.1")
    implementation("androidx.compose.material:material:1.2.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.2.1")
    implementation("androidx.navigation:navigation-compose:2.4.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.0")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.3.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.3.1")
    implementation("com.google.accompanist:accompanist-permissions:0.35.0-alpha")
    implementation("com.github.CanHub:Android-Image-Cropper:4.0.0")
    implementation("com.google.android.gms:play-services-location:21.1.0")
    implementation("com.google.accompanist:accompanist-permissions:0.35.0-alpha")
    implementation(libs.google.material)
    //implementation("com.vanniktech:android-image-cropper:4.5.0")
        //otp

    //shimmer effect library
    implementation(libs.accompanist.placeholder.material)


    implementation(libs.jetbrains.kotlinx.serialization.json)
    implementation(libs.androidx.lifecycle.livedata.ktx.v261)

    implementation(libs.android.lottie.compose)
    implementation(libs.places)

    //chat dependency
    implementation ("com.google.firebase:firebase-database-ktx")
    implementation ("com.google.firebase:firebase-database:19.5.1")
    implementation(platform("com.google.firebase:firebase-bom:26.3.0"))

    //swipe refresh
    implementation("com.google.accompanist:accompanist-swiperefresh:0.31.0-alpha")

    implementation("com.github.fengdai.compose:pulltorefresh:0.2.0")

    implementation("io.reactivex.rxjava2:rxandroid:2.1.1")
    implementation("io.reactivex.rxjava2:rxjava:2.2.21")
    implementation("com.kizitonwose.calendar:compose:2.6.0")
    implementation(libs.firebase.messaging.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation("androidx.credentials:credentials-play-services-auth:1.5.0")
    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.1")

    implementation("com.google.accompanist:accompanist-systemuicontroller:0.34.0")


}