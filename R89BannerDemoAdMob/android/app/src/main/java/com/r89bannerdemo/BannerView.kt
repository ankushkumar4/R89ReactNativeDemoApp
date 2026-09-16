package com.r89bannerdemo

import android.content.Context
import android.util.Log
import android.graphics.Color
import android.widget.FrameLayout
import com.google.android.gms.ads.admanager.AdManagerAdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.admanager.AdManagerAdView
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.LoadAdError

class BannerView(context: Context) : FrameLayout(context) {
    private var adView: AdManagerAdView = AdManagerAdView(context).apply {
        adUnitId = "/6499/example/banner"
        setAdSize(AdSize.BANNER)
    }

    // Placeholder FrameLayout you control
    private val placeholder = FrameLayout(context).apply {
        layoutParams = LayoutParams(
            LayoutParams.MATCH_PARENT,
            LayoutParams.MATCH_PARENT
        )
        setBackgroundColor(0xFFEFEFEF.toInt()) // just to see it visually
    }

    init {
        // Add the placeholder as the root content
        addView(placeholder)

        // For Debugging
        setBackgroundColor(Color.parseColor("#EEEEEE"))
    }

    fun addNativeChildDelayed() {
        // ensures it runs after RN layout is done
        placeholder.post {
            loadAdIfReady()
        }
    }

    fun addNativeChild(view: AdManagerAdView) {
        placeholder.apply {
            removeAllViews()
            addView(
                view,
                LayoutParams(
                    LayoutParams.MATCH_PARENT,
                    LayoutParams.MATCH_PARENT
                )
            )

            view.measure(
                MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY)
            )

            view.layout(0,0,width, height)
            view.resume()
            invalidate()
        }
    }

    fun loadAdIfReady() {
        Log.d("RBT", "loadAdIfReady: $width, $height")
        adView.loadAd(AdManagerAdRequest.Builder().build())
        Log.d("RBT", "Ad Loading Started")
        adView.setBackgroundColor(Color.BLACK)

        adView.adListener = object : AdListener() {
            override fun onAdClicked() {
                Log.d("RBT", "Ad Clicked")
            }

            override fun onAdClosed() {
                Log.d("RBT", "Ad Closed")
            }

            override fun onAdFailedToLoad(adError: LoadAdError) {
                Log.d("RBT", "Ad Failed To load: ${adError.message}")
            }

            override fun onAdImpression() {
                Log.d("RBT", "Ad Impression")
            }

            override fun onAdLoaded() {
                Log.d("RBT", "Ad Loaded")
                addNativeChild(adView)
                Log.d("RBT", "Ad Added to Screen")
            }

            override fun onAdOpened() {
                Log.d("RBT", "Ad Opened")
            }
        }
    }

    /**
     * This is the crucial missing piece.
     * This method is called when the view should assign a size and position to its children.
     */
//    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
//        super.onLayout(changed, left, top, right, bottom)
//        Log.d("RBT", "Layout Change: $changed, $left, $top, $right, $bottom")
//        placeholder?.let {
//            // Get the actual ad size in pixels
//            val adWidth: Int = adView?.adSize?.getWidthInPixels(context) ?: 320
//            val adHeight: Int = adView?.adSize?.getHeightInPixels(context) ?: 50
//
//            Log.d("RBT", "Ad Size: $adWidth x $adHeight")
//
//            // Calculate the position to center the ad within the FrameLayout
//            val adLeft = (width - adWidth) / 2
//            val adTop = (height - adHeight) / 2
//
//            // Set the final position and size of the adView
//            it.layout(adLeft, adTop, adLeft + adWidth, adTop + adHeight)
//
//            it.setBackgroundColor(Color.GRAY)
//        }
//    }
}