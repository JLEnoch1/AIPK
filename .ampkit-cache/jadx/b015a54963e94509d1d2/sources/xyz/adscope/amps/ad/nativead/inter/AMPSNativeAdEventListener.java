package xyz.adscope.amps.ad.nativead.inter;

import java.util.List;
import xyz.adscope.amps.ad.nativead.view.AMPSNativeAdView;
import xyz.adscope.amps.base.AMPSBaseListener;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AMPSNativeAdEventListener implements AMPSBaseListener {
    public abstract void onAdClicked(AMPSNativeAdView aMPSNativeAdView);

    public abstract void onAdImpressed(List<AMPSNativeAdView> list);

    public abstract void onAdVideoEnd(AMPSNativeAdView aMPSNativeAdView);

    public abstract void onAdVideoProgress(AMPSNativeAdView aMPSNativeAdView, int i);

    public abstract void onAdVideoStart(AMPSNativeAdView aMPSNativeAdView);
}
