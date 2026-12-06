package com.example.ui.ads

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.example.R
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AdMobManager {
    @Volatile
    private var initialized = false
    private var interstitialAd: InterstitialAd? = null
    private var isLoadingInterstitial = false
    private var detailOpenCounter = 0
    private var lastShownTimestamp = 0L

    fun initialize(context: Context) {
        if (initialized) return
        initialized = true
        CoroutineScope(Dispatchers.IO).launch {
            runCatching {
                MobileAds.initialize(context.applicationContext) {}
            }
        }
    }

    fun preloadInterstitial(context: Context) {
        if (interstitialAd != null || isLoadingInterstitial) return
        isLoadingInterstitial = true
        val adUnitId = context.getString(R.string.admob_interstitial_id)
        val request = AdRequest.Builder().build()
        InterstitialAd.load(
            context.applicationContext,
            adUnitId,
            request,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                    isLoadingInterstitial = false
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                    isLoadingInterstitial = false
                }
            }
        )
    }

    /**
     * Gentle frequency-capped interstitial: triggers only after every 5th remedy detail open
     * and at least 3 minutes apart, never interrupting First Aid emergency screens.
     */
    fun maybeShowInterstitialOnRemedyOpen(context: Context) {
        detailOpenCounter++
        val now = System.currentTimeMillis()
        val threeMinutesMs = 180_000L
        if (detailOpenCounter % 5 != 0 || (now - lastShownTimestamp) < threeMinutesMs) {
            if (interstitialAd == null) preloadInterstitial(context)
            return
        }
        val activity = context.findActivity() ?: return
        val ad = interstitialAd
        if (ad != null) {
            lastShownTimestamp = now
            interstitialAd = null
            ad.show(activity)
            preloadInterstitial(context)
        } else {
            preloadInterstitial(context)
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
fun AdMobBannerBar(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var adLoadedOrPending by remember { mutableStateOf(true) }

    val adView = remember(context) {
        val bannerId = context.getString(R.string.admob_banner_id)
        val density = context.resources.displayMetrics.density
        val widthDp = (context.resources.displayMetrics.widthPixels / density).toInt().coerceAtLeast(320)
        AdView(context).apply {
            adUnitId = bannerId
            setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, widthDp))
            adListener = object : AdListener() {
                override fun onAdLoaded() {
                    adLoadedOrPending = true
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    adLoadedOrPending = false
                }
            }
            loadAd(AdRequest.Builder().build())
        }
    }

    DisposableEffect(adView) {
        onDispose {
            adView.destroy()
        }
    }

    if (adLoadedOrPending) {
        AndroidView(
            factory = { adView },
            modifier = modifier
                .fillMaxWidth()
                .wrapContentHeight()
        )
    }
}
