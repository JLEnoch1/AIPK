package com.beizi.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RequiresPermission;
import com.beizi.ad.internal.view.BannerAdViewImpl;

/* JADX INFO: loaded from: classes2.dex */
class e extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BannerAdViewImpl f6305a;

    public e(Context context, com.beizi.ad.internal.k kVar) {
        super(context);
        this.f6305a = new BannerAdViewImpl(context);
        a();
    }

    private void a() {
        setBackgroundColor(0);
        setPadding(0, 0, 0, 0);
        addView(this.f6305a);
    }

    public void cancel() {
        BannerAdViewImpl bannerAdViewImpl = this.f6305a;
        if (bannerAdViewImpl != null) {
            bannerAdViewImpl.cancel();
        }
    }

    public a getAdListener() {
        return this.f6305a.getAdListener();
    }

    public c getAdSize() {
        return this.f6305a.getAdSize();
    }

    public String getAdUnitId() {
        return this.f6305a.getAdUnitId();
    }

    public String getPrice() {
        return this.f6305a.getPrice();
    }

    public boolean getResizeAdToFitContainer() {
        return this.f6305a.getResizeAdToFitContainer();
    }

    public void isAutoRefresh() {
        this.f6305a.isAutoRefresh();
    }

    public boolean isDownloadApp() {
        BannerAdViewImpl bannerAdViewImpl = this.f6305a;
        if (bannerAdViewImpl == null) {
            return false;
        }
        return bannerAdViewImpl.isDownloadApp();
    }

    public boolean isLoading() {
        return this.f6305a.isLoading();
    }

    @RequiresPermission("android.permission.INTERNET")
    public void loadAd(b bVar) {
        this.f6305a.loadAd(bVar.a());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onCreateLifeCycle() {
    }

    public void onDestoryLifeCycle() {
        BannerAdViewImpl bannerAdViewImpl = this.f6305a;
        if (bannerAdViewImpl != null) {
            bannerAdViewImpl.onDestoryLifeCycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BannerAdViewImpl bannerAdViewImpl = this.f6305a;
        if (bannerAdViewImpl != null) {
            bannerAdViewImpl.activityOnDestroy();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        c adSize;
        int iA;
        if (getResizeAdToFitContainer()) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
            super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(iMakeMeasureSpec) / 6, 1073741824));
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i2);
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException unused) {
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int iB = adSize.b(context);
                iA = adSize.a(context);
                measuredWidth = iB;
            } else {
                iA = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            measuredWidth = childAt.getMeasuredWidth();
            iA = childAt.getMeasuredHeight();
        }
        int iMax = Math.max(measuredWidth, getSuggestedMinimumWidth());
        int iMax2 = Math.max(iA, getSuggestedMinimumHeight());
        if (mode == 1073741824) {
            iMax = View.MeasureSpec.getSize(i);
        }
        if (mode2 == 1073741824) {
            iMax2 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(View.resolveSize(iMax, i), View.resolveSize(iMax2, i2));
    }

    public void onPauseLifeCycle() {
    }

    public void onRestartLifeCycle() {
    }

    public void onResumeLifeCycle() {
    }

    public void onStartLifeCycle() {
    }

    public void onStopLifeCycle() {
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        if (i == 8) {
            this.f6305a.activityOnPause();
        } else {
            this.f6305a.activityOnResume();
        }
    }

    public void openAdInNativeBrowser(boolean z) {
        this.f6305a.openAdInNativeBrowser(z);
    }

    public void resume() {
        this.f6305a.activityOnResume();
    }

    public void setAdListener(a aVar) {
        this.f6305a.setAdListener(aVar);
    }

    void setAdSize(c cVar) {
        this.f6305a.setAdSize(cVar.b(), cVar.a());
    }

    public void setAdUnitId(String str) {
        this.f6305a.setAdUnitId(str);
    }

    public void setAutoRefresh(boolean z) {
        this.f6305a.setAutoRefresh(z);
    }

    public void setCloseMarketDialog(boolean z) {
        BannerAdViewImpl bannerAdViewImpl = this.f6305a;
        if (bannerAdViewImpl != null) {
            bannerAdViewImpl.setCloseMarketDialog(z);
        }
    }

    public void setResizeAdToFitContainer(boolean z) {
        this.f6305a.setResizeAdToFitContainer(z);
        if (getResizeAdToFitContainer()) {
            this.f6305a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setTransitionDerection(com.beizi.ad.internal.animation.g gVar) {
        this.f6305a.setTransitionDirection(gVar);
    }

    public void setTransitionDuration(int i) {
        this.f6305a.setTransitionDuration(i);
    }

    public void setTransitionType(com.beizi.ad.internal.animation.h hVar) {
        this.f6305a.setTransitionType(hVar);
    }

    public e(Context context, AttributeSet attributeSet, com.beizi.ad.internal.k kVar) {
        super(context, attributeSet);
        this.f6305a = new BannerAdViewImpl(context, attributeSet);
        a();
    }

    public e(Context context, AttributeSet attributeSet, int i, com.beizi.ad.internal.k kVar) {
        super(context, attributeSet, i);
        this.f6305a = new BannerAdViewImpl(context, attributeSet, i);
        a();
    }
}
