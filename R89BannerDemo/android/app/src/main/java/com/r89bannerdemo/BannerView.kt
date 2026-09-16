package com.r89bannerdemo

import android.content.Context
import android.util.Log
import android.widget.FrameLayout
import com.refinery89.sharedcore.R89AdFactory
import com.refinery89.sharedcore.domain_layer.adFormats.formats_impl.banner.BannerEventListener
import com.refinery89.sharedcore.domain_layer.adFormats.formats_utils.R89LoadError

class BannerView(context: Context) : FrameLayout(context) {
    private var adContainer = FrameLayout(context)

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        Log.d("R89SDK-Banner-RBT", "onAttached: Adding Ad View")
        this.post {
            Log.d("R89SDK-Banner-RBT", "onAttached: Loading Ad")
            this.loadAd()
        }
    }

    fun loadAd() {
        Log.d("R89SDK-Banner-RBT", "Load Ad Called.")

        Log.d("R89SDK-Banner-RBT", "width x height: ${this.width}, ${this.height}")

        val config = "320-50-generic-demo-display-banner"

        R89AdFactory.createBanner(
            configurationID = config,
            wrapper = adContainer,
            object : BannerEventListener() {
                override fun onLoaded() {
                    Log.d("R89SDK-Banner-RBT", "Ad Loaded - Refreshing UI")
                    adContainer.measure(
                        MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
                        MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY)
                    )
                    adContainer.layout(0,0,width, height)
                    invalidate()
                }

                override fun onFailedToLoad(error: R89LoadError) {
                    Log.d("R89SDK-Banner-RBT", "Ad Load Failed - $error")
                }
            }
        )

        this.apply {
            removeAllViews()
            addView(
                adContainer,
                LayoutParams(
                    LayoutParams.MATCH_PARENT,
                    LayoutParams.MATCH_PARENT
                )
            )
            adContainer.measure(
                MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY)
            )
            adContainer.layout(0,0,width, height)
            invalidate()
        }
    }
}