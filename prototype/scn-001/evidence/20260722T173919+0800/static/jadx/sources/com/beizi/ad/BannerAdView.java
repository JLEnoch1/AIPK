package com.beizi.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.annotation.RequiresPermission;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.lance.a.p;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BannerAdView extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6246c;
    private String d;
    private int e;
    private String f;
    private List<Pair<String, Integer>> g;
    private View h;

    public BannerAdView(Context context) {
        super(context, com.beizi.ad.internal.k.BANNER);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ a getAdListener() {
        return super.getAdListener();
    }

    public int getAdOptimizePercent() {
        return this.f6245b;
    }

    public int getAdOptimizeSize() {
        return this.f6246c;
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ c getAdSize() {
        return super.getAdSize();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ String getAdUnitId() {
        return super.getAdUnitId();
    }

    public String getDirection() {
        return this.f;
    }

    public List<Pair<String, Integer>> getOrderOptimizeList() {
        return this.g;
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ String getPrice() {
        return super.getPrice();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ boolean getResizeAdToFitContainer() {
        return super.getResizeAdToFitContainer();
    }

    public String getScrollDistance() {
        return this.d;
    }

    public int getScrollDistancePercent() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getValidOptimizePercent() {
        /*
            r6 = this;
            com.beizi.ad.internal.view.BannerAdViewImpl r0 = r6.f6305a
            r1 = -1
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.getLandingPageUrl()
            if (r0 == 0) goto L39
            com.beizi.ad.internal.view.BannerAdViewImpl r0 = r6.f6305a
            java.lang.String r0 = r0.getLandingPageUrl()
            java.util.List<android.util.Pair<java.lang.String, java.lang.Integer>> r2 = r6.g
            if (r2 == 0) goto L39
            java.util.Iterator r2 = r2.iterator()
            r3 = -1
        L1a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r2.next()
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r5 = r4.first
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = r0.contains(r5)
            if (r5 == 0) goto L1a
            java.lang.Object r3 = r4.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L1a
        L39:
            r3 = -1
        L3a:
            if (r3 != r1) goto L3e
            int r3 = r6.f6245b
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beizi.ad.BannerAdView.getValidOptimizePercent():int");
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void isAutoRefresh() {
        super.isAutoRefresh();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ boolean isDownloadApp() {
        return super.isDownloadApp();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ boolean isLoading() {
        return super.isLoading();
    }

    @Override // com.beizi.ad.e
    @RequiresPermission("android.permission.INTERNET")
    public /* bridge */ /* synthetic */ void loadAd(b bVar) {
        super.loadAd(bVar);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onCreateLifeCycle() {
        super.onCreateLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onDestoryLifeCycle() {
        super.onDestoryLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onPauseLifeCycle() {
        super.onPauseLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onRestartLifeCycle() {
        super.onRestartLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onResumeLifeCycle() {
        super.onResumeLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onStartLifeCycle() {
        super.onStartLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void onStopLifeCycle() {
        super.onStopLifeCycle();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void openAdInNativeBrowser(boolean z) {
        super.openAdInNativeBrowser(z);
    }

    public void optimizeClickArea(int i, View view, View view2, String str) {
        int validOptimizePercent = getValidOptimizePercent();
        boolean zA = p.a(validOptimizePercent);
        com.beizi.ad.lance.a.m.c("BeiZisAd", "percent = " + validOptimizePercent + ",isPass = " + zA);
        if (zA) {
            this.h = com.beizi.ad.lance.a.g.a(i, view, view2, str);
        }
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void resume() {
        super.resume();
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setAdListener(a aVar) {
        super.setAdListener(aVar);
    }

    public void setAdOptimizePercent(int i) {
        this.f6245b = i;
    }

    public void setAdOptimizeSize(int i) {
        this.f6246c = i;
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setAdUnitId(String str) {
        super.setAdUnitId(str);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setAutoRefresh(boolean z) {
        super.setAutoRefresh(z);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setCloseMarketDialog(boolean z) {
        super.setCloseMarketDialog(z);
    }

    public void setDirection(String str) {
        this.f = str;
    }

    public void setOrderOptimizeList(List<Pair<String, Integer>> list) {
        this.g = list;
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setResizeAdToFitContainer(boolean z) {
        super.setResizeAdToFitContainer(z);
    }

    public void setScrollDistance(String str) {
        this.d = str;
    }

    public void setScrollDistancePercent(int i) {
        this.e = i;
    }

    public void setTouchAreaNormal() {
        View view = this.h;
        if (view != null) {
            u.a(view);
        }
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setTransitionDerection(com.beizi.ad.internal.animation.g gVar) {
        super.setTransitionDerection(gVar);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setTransitionDuration(int i) {
        super.setTransitionDuration(i);
    }

    @Override // com.beizi.ad.e
    public /* bridge */ /* synthetic */ void setTransitionType(com.beizi.ad.internal.animation.h hVar) {
        super.setTransitionType(hVar);
    }

    public BannerAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.beizi.ad.internal.k.BANNER);
    }

    public BannerAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, com.beizi.ad.internal.k.BANNER);
    }
}
