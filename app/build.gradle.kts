plugins {
}

    android {
    namespace = "com.activity.chafael.examenu2"
    compileSdk = 36

    defaultConfig {
      applicationId = "com.activity.chafael.examenu2"
    minSdk = 29
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"

      testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
       release {
           isMinifyEnabled = false
           proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
       }
    }
    }

  dependencies {

  }