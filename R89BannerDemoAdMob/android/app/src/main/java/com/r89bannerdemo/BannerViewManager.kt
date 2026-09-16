package com.r89bannerdemo

import android.util.Log
import android.view.View
import android.widget.TextView
import com.facebook.react.uimanager.ViewGroupManager
import com.facebook.react.uimanager.ThemedReactContext
import com.facebook.react.uimanager.annotations.ReactProp

class BannerViewManager : ViewGroupManager<BannerView>() {
    override fun getName() = "BannerView"
    override fun createViewInstance(ctx: ThemedReactContext) = BannerView(ctx)
    override fun needsCustomLayoutForChildren() = true

//    override fun onAfterUpdateTransaction(view: BannerView) {
//        super.onAfterUpdateTransaction(view)
//        Log.d("RBT", "onAfterUpdateTransaction")
//        view.loadAdIfReady()
//    }

    @ReactProp(name = "loadAdView", defaultBoolean = false)
    fun loadAdView(view: BannerView, load: Boolean) {
        if (load) {
            // Example: add a simple TextView from Kotlin
//            val nativeTextView = TextView(view.context).apply {
//                text = "✅ Added purely in code!"
//                textSize = 20f
//                setPadding(20, 20, 20, 20)
//            }
            Log.d("RBT", "AdView Added")
            // Add it after layout pass to ensure it shows
            view.addNativeChildDelayed()
        }
    }
}
