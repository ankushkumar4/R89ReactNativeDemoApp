package com.r89bannerdemo

import android.app.Application
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeApplicationEntryPoint.loadReactNative
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost
import com.refinery89.sharedcore.R89SDK
import com.refinery89.sharedcore.domain_layer.log_tool.LogLevels

class MainApplication : Application(), ReactApplication {

  override val reactHost: ReactHost by lazy {
    getDefaultReactHost(
      context = applicationContext,
      packageList =
        PackageList(this).packages.apply {
          if (none { it.javaClass.simpleName == "NativeAdPackage" }) {
            add(NativeAdPackage())
          }
        },
    )
  }

  override fun onCreate() {
    super.onCreate()
    loadReactNative(this)
    R89SDK.disableCMP() // So we can keep using the current CMP set-up
    R89SDK.setDebug() // Remove for prod
    R89SDK.setLogLevel(LogLevels.DEBUG) // Set log level for testing (remove in production)

    R89SDK.initialize(
      appContext = this,
      pubUUID = "0689a263-318d-448b-a3d4-b02e8a709d9d",
      apiKey = "testkey",
      singleLine = false,
      initializationEvents = null
    )
  }
}
