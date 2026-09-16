package com.r89bannerdemo

import android.app.Application
import android.util.Log
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeApplicationEntryPoint.loadReactNative
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.google.android.gms.ads.MobileAds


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
      CoroutineScope(Dispatchers.IO).launch {
        // Initialize the Google Mobile Ads SDK on a background thread.
        Log.d("RBT", "Initializing Google Mobile Ads SDK")
        MobileAds.initialize(this@MainApplication) {
          Log.d("RBT", "Google Mobile Ads SDK initialized")
        }
      }
   }
}
