package com.r89bannerdemo

import android.view.View
import android.view.ViewGroup
import android.util.Log
import com.facebook.react.uimanager.ViewGroupManager
import com.facebook.react.uimanager.ThemedReactContext

class BannerViewManager : ViewGroupManager<BannerView>() {

    override fun getName(): String = "BannerView"
    override fun needsCustomLayoutForChildren() = true

    override fun createViewInstance(reactContext: ThemedReactContext): BannerView {
        Log.d("R89SDK-Banner-RBT", "103: Creating Banner Instance")
        return BannerView(reactContext)
    }
}
