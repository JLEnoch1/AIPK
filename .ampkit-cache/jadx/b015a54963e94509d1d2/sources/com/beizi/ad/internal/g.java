package com.beizi.ad.internal;

import android.util.Log;
import com.beizi.ad.internal.f.a;
import com.beizi.ad.internal.view.AdViewImpl;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.ad.internal.view.BannerAdViewImpl;
import java.lang.ref.SoftReference;
import java.util.LinkedList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SoftReference<AdViewImpl> f6554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.beizi.ad.internal.d.b f6555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.beizi.ad.internal.f.a f6556c;

    g(AdViewImpl adViewImpl) {
        this.f6554a = new SoftReference<>(adViewImpl);
    }

    @Override // com.beizi.ad.internal.f
    public e c() {
        AdViewImpl adViewImpl = this.f6554a.get();
        if (adViewImpl != null) {
            return adViewImpl.getAdParameters();
        }
        return null;
    }

    @Override // com.beizi.ad.internal.f
    public com.beizi.ad.b.a d() {
        a.C0131a c0131aF = f();
        if (c0131aF != null) {
            return c0131aF.a();
        }
        return null;
    }

    @Override // com.beizi.ad.internal.m
    public void e() {
        com.beizi.ad.internal.f.a aVar = this.f6556c;
        if (aVar != null) {
            aVar.cancel(true);
            this.f6556c = null;
        }
        a((LinkedList<com.beizi.ad.internal.d.a>) null);
        com.beizi.ad.internal.d.b bVar = this.f6555b;
        if (bVar != null) {
            bVar.a(true);
            this.f6555b = null;
        }
    }

    protected a.C0131a f() {
        if (this.f6554a.get() != null) {
            return this.f6554a.get().getAdRequest();
        }
        return null;
    }

    @Override // com.beizi.ad.internal.f
    public void a() {
        if (f() == null) {
            return;
        }
        this.f6556c = new com.beizi.ad.internal.f.a(f());
        g();
        try {
            this.f6556c.a(this);
            this.f6556c.executeOnExecutor(com.beizi.ad.lance.a.c.b().c(), new Void[0]);
            AdViewImpl adViewImpl = this.f6554a.get();
            if (adViewImpl != null) {
                adViewImpl.getAdDispatcher().e();
            }
        } catch (IllegalStateException e) {
            Log.d("lance", "ignored:" + e.getMessage());
        } catch (RejectedExecutionException unused) {
        }
    }

    @Override // com.beizi.ad.internal.f
    public void a(int i) {
        h();
        AdViewImpl adViewImpl = this.f6554a.get();
        if (adViewImpl != null) {
            adViewImpl.getAdDispatcher().a(i);
        }
    }

    @Override // com.beizi.ad.internal.f
    public void a(final com.beizi.ad.internal.f.c cVar) {
        final AdViewImpl adViewImpl = this.f6554a.get();
        if (adViewImpl != null) {
            adViewImpl.getMyHandler().post(new Runnable() { // from class: com.beizi.ad.internal.g.1
                @Override // java.lang.Runnable
                public void run() {
                    com.beizi.ad.internal.f.c cVar2;
                    com.beizi.ad.internal.f.c cVar3 = cVar;
                    boolean z = false;
                    boolean z2 = cVar3 != null && cVar3.h();
                    if (g.this.b() != null && !g.this.b().isEmpty()) {
                        z = true;
                    }
                    Log.d("lance", z2 + "=====" + z);
                    if (!z2 && !z) {
                        adViewImpl.getAdDispatcher().a(3);
                        return;
                    }
                    Log.d("lance", "getMediaType:" + adViewImpl.getMediaType());
                    k mediaType = adViewImpl.getMediaType();
                    k kVar = k.BANNER;
                    if (mediaType.equals(kVar)) {
                        ((BannerAdViewImpl) adViewImpl).resetContainerIfNeeded();
                    }
                    if (z2) {
                        g.this.a(cVar.g());
                    }
                    if (g.this.b() == null || g.this.b().isEmpty()) {
                        if (cVar != null) {
                            Log.d("lance", "handleStandardAds");
                            g.this.a(adViewImpl, cVar);
                            return;
                        }
                        return;
                    }
                    com.beizi.ad.internal.d.a aVarI = g.this.i();
                    if (aVarI != null && (cVar2 = cVar) != null) {
                        aVarI.a(cVar2.j());
                    }
                    if (adViewImpl.getMediaType().equals(k.SPLASH)) {
                        g.this.f6555b = com.beizi.ad.internal.d.h.a(adViewImpl.getContext(), g.this, aVarI, adViewImpl.getAdDispatcher(), adViewImpl.getSplashParent(), cVar);
                        return;
                    }
                    if (adViewImpl.getMediaType().equals(kVar)) {
                        g.this.f6555b = com.beizi.ad.internal.d.c.a(adViewImpl.getContext(), g.this, aVarI, adViewImpl.getAdDispatcher(), cVar);
                    } else if (adViewImpl.getMediaType().equals(k.INTERSTITIAL)) {
                        g.this.f6555b = com.beizi.ad.internal.d.f.a(adViewImpl.getContext(), g.this, aVarI, adViewImpl.getAdDispatcher(), cVar);
                    } else {
                        adViewImpl.getAdDispatcher().a(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final AdViewImpl adViewImpl, final com.beizi.ad.internal.f.c cVar) {
        try {
            adViewImpl.getAdParameters().a(false);
            final AdWebView adWebView = new AdWebView(adViewImpl);
            if (adViewImpl.getMediaType().equals(k.SPLASH) || adViewImpl.getMediaType().equals(k.BANNER)) {
                adWebView.loadAd(cVar);
            }
            adViewImpl.createAdLogo(cVar.z(), cVar.A());
            if (adViewImpl.getMediaType().equals(k.BANNER)) {
                adViewImpl.addBannerCloseBtn();
                BannerAdViewImpl bannerAdViewImpl = (BannerAdViewImpl) adViewImpl;
                if (bannerAdViewImpl.getExpandsToFitScreenWidth()) {
                    bannerAdViewImpl.expandToFitScreenWidth(cVar.d(), cVar.c(), adWebView);
                }
            }
            a(new com.beizi.ad.internal.f.b() { // from class: com.beizi.ad.internal.g.2
                @Override // com.beizi.ad.internal.f.b
                public k a() {
                    return adViewImpl.getMediaType();
                }

                @Override // com.beizi.ad.internal.f.b
                public boolean b() {
                    return false;
                }

                @Override // com.beizi.ad.internal.f.b
                public com.beizi.ad.internal.view.c c() {
                    return (adViewImpl.getMediaType() == k.INTERSTITIAL || adViewImpl.getMediaType() == k.REWARDEDVIDEO) ? adWebView : adWebView.getRealDisplayable();
                }

                @Override // com.beizi.ad.internal.f.b
                public com.beizi.ad.i d() {
                    return null;
                }

                @Override // com.beizi.ad.internal.f.b
                public String e() {
                    return cVar.q();
                }

                @Override // com.beizi.ad.internal.f.b
                public String f() {
                    return cVar.e();
                }

                @Override // com.beizi.ad.internal.f.b
                public String g() {
                    return cVar.f();
                }

                @Override // com.beizi.ad.internal.f.b
                public void h() {
                    adWebView.destroy();
                }

                @Override // com.beizi.ad.internal.f.b
                public boolean i() {
                    return cVar.P();
                }

                @Override // com.beizi.ad.internal.f.b
                public com.beizi.ad.internal.f.c j() {
                    return cVar;
                }

                @Override // com.beizi.ad.internal.f.b
                public String k() {
                    com.beizi.ad.internal.f.c cVar2 = cVar;
                    if (cVar2 == null) {
                        return null;
                    }
                    return cVar2.W();
                }
            });
        } catch (Exception e) {
            Log.d("lance", "========Exception=========:" + e);
            a(0);
        }
    }

    public void a(com.beizi.ad.internal.f.b bVar) {
        h();
        if (this.f6555b != null) {
            this.f6555b = null;
        }
        AdViewImpl adViewImpl = this.f6554a.get();
        if (adViewImpl != null) {
            adViewImpl.getAdDispatcher().a(bVar);
        } else {
            bVar.h();
        }
    }
}
