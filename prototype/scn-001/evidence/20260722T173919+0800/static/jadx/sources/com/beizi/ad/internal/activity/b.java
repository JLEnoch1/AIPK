package com.beizi.ad.internal.activity;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.h;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.video.AdVideoView;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.ad.internal.view.InterstitialAdViewImpl;
import com.beizi.ad.internal.view.e;
import com.beizi.fusion.R;

/* JADX INFO: loaded from: classes2.dex */
public class b implements AdActivity.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f6413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdWebView f6414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.beizi.ad.internal.view.c f6415c;
    private FrameLayout d;
    private long e;
    private InterstitialAdViewImpl f;

    public b(Activity activity) {
        this.f6413a = activity;
    }

    private void h() {
        if (this.f6413a != null) {
            InterstitialAdViewImpl interstitialAdViewImpl = this.f;
            if (interstitialAdViewImpl != null && interstitialAdViewImpl.getAdDispatcher() != null) {
                this.f.getAdDispatcher().b();
            }
            this.f6413a.finish();
        }
    }

    @Override // com.beizi.ad.AdActivity.a
    public void a() {
        InterstitialAdViewImpl interstitialAdViewImpl = InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE;
        if (interstitialAdViewImpl == null || interstitialAdViewImpl.getAdQueue().peek() == null || !(InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.getAdQueue().peek().d() instanceof AdWebView)) {
            return;
        }
        this.f6413a.setTheme(R.style.BeiZiDialogStyle);
        AdWebView adWebView = (AdWebView) InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.getAdQueue().peek().d();
        adWebView.getSettings().setLoadsImagesAutomatically(true);
        if (adWebView.isVideoFullScreen()) {
            this.f6413a.setTheme(R.style.BeiZiTheme_Transparent);
            this.f6413a.requestWindowFeature(1);
            this.f6413a.getWindow().setFlags(1024, 1024);
        }
        this.d = new FrameLayout(this.f6413a);
        this.d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.f6413a.setContentView(this.d);
        try {
            this.e = this.f6413a.getIntent().getLongExtra(InterstitialAdViewImpl.INTENT_KEY_TIME, System.currentTimeMillis());
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE);
    }

    @Override // com.beizi.ad.AdActivity.a
    public void b() {
        InterstitialAdViewImpl interstitialAdViewImpl = this.f;
        if (interstitialAdViewImpl == null || interstitialAdViewImpl.getAdDispatcher() == null || this.f.isRewardedVideo() || this.f6413a == null) {
            return;
        }
        this.f.getAdDispatcher().b();
        this.f6413a.finish();
    }

    @Override // com.beizi.ad.AdActivity.a
    public void c() {
        AdWebView adWebView = this.f6414b;
        if (adWebView != null) {
            u.a(adWebView);
            this.f6414b.destroy();
            AdVideoView adVideoView = this.f6414b.mAdVideoView;
            if (adVideoView != null) {
                adVideoView.destroy();
            }
        }
        InterstitialAdViewImpl interstitialAdViewImpl = this.f;
        if (interstitialAdViewImpl != null) {
            interstitialAdViewImpl.setAdImplementation(null);
        }
        this.f6413a.finish();
    }

    @Override // com.beizi.ad.AdActivity.a
    public void d() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public void e() {
        InterstitialAdViewImpl interstitialAdViewImpl = this.f;
        if (interstitialAdViewImpl == null || !interstitialAdViewImpl.shouldDismissOnClick()) {
            return;
        }
        h();
    }

    @Override // com.beizi.ad.AdActivity.a
    public WebView f() {
        return this.f6414b;
    }

    public void g() {
        com.beizi.ad.internal.view.c realDisplayable;
        com.beizi.ad.internal.view.c cVar;
        AdWebView adWebView = this.f6414b;
        if (adWebView == null || (realDisplayable = adWebView.getRealDisplayable()) == (cVar = this.f6415c)) {
            return;
        }
        this.d.removeView(cVar.getView());
        if (realDisplayable instanceof AdVideoView) {
            this.d.addView(realDisplayable.getView(), new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.d.addView(realDisplayable.getView(), new ViewGroup.LayoutParams(-1, -1));
        }
        this.f6415c = realDisplayable;
        realDisplayable.visible();
    }

    private void a(InterstitialAdViewImpl interstitialAdViewImpl) {
        int i;
        this.f = interstitialAdViewImpl;
        if (interstitialAdViewImpl == null) {
            return;
        }
        interstitialAdViewImpl.setAdImplementation(this);
        this.d.setBackgroundColor(this.f.getBackgroundColor());
        this.d.removeAllViews();
        if (this.f.getParent() != null) {
            ((ViewGroup) this.f.getParent()).removeAllViews();
        }
        e eVarPoll = this.f.getAdQueue().poll();
        while (eVarPoll != null && (this.e - eVarPoll.a() > InterstitialAdViewImpl.MAX_AGE || this.e - eVarPoll.a() < 0)) {
            eVarPoll = this.f.getAdQueue().poll();
        }
        if (eVarPoll == null || !(eVarPoll.d() instanceof AdWebView)) {
            return;
        }
        AdWebView adWebView = (AdWebView) eVarPoll.d();
        this.f6414b = adWebView;
        if (adWebView.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) this.f6414b.getContext()).setBaseContext(this.f6413a);
            AdVideoView adVideoView = this.f6414b.mAdVideoView;
            if (adVideoView != null) {
                ((MutableContextWrapper) adVideoView.getContext()).setBaseContext(this.f6413a);
            }
        }
        if ((this.f6414b.getCreativeWidth() != 1 || this.f6414b.getCreativeHeight() != 1) && this.f6413a.getResources().getConfiguration().orientation != 2) {
            try {
                i = this.f.getAdParameters().b().getApplicationInfo().targetSdkVersion;
            } catch (Exception e) {
                e.printStackTrace();
                i = 0;
            }
            if (i > 26 && Build.VERSION.SDK_INT == 26) {
                Log.d("lance", "Only fullscreen activities can request orientation");
            } else {
                AdActivity.a(this.f6413a, this.f6414b.getOrientation());
            }
        }
        this.f6415c = this.f6414b.getRealDisplayable();
        AdWebView adWebView2 = this.f6414b;
        if (adWebView2.mAdVideoView != null) {
            this.d.addView(adWebView2.getRealDisplayable().getView(), new FrameLayout.LayoutParams(-2, -2, 17));
        } else if (this.f6413a.getRequestedOrientation() == 0) {
            this.d.addView(this.f6414b.getRealDisplayable().getView(), new FrameLayout.LayoutParams((int) (this.f6414b.getCreativeHeight() * h.a().k), (int) (this.f6414b.getCreativeWidth() * h.a().l), 17));
        } else if (this.f6413a.getRequestedOrientation() == 1) {
            this.d.addView(this.f6414b.getRealDisplayable().getView(), new FrameLayout.LayoutParams((int) (this.f6414b.getCreativeWidth() * h.a().k), (int) (this.f6414b.getCreativeHeight() * h.a().l), 17));
        } else {
            this.d.addView(this.f6414b.getRealDisplayable().getView(), new FrameLayout.LayoutParams((int) (this.f6414b.getCreativeWidth() * h.a().k), (int) (this.f6414b.getCreativeHeight() * h.a().l), 17));
        }
        this.f6415c.visible();
    }
}
