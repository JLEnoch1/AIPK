package com.beizi.ad.internal.view;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.activity.BeiZiInterstitialActivity;
import com.beizi.ad.internal.f.a;
import com.beizi.ad.internal.k;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.R;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class InterstitialAdViewImpl extends AdViewImpl {
    public static final String INTENT_KEY_CLOSE_BUTTON_DELAY = "CLOSE_BUTTON_DELAY";
    public static final String INTENT_KEY_TIME = "TIME";
    public static InterstitialAdViewImpl INTERSTITIALADVIEW_TO_USE = null;
    public static final long MAX_AGE = 270000;
    protected boolean m;
    protected boolean n;
    private int o;
    private int p;
    private boolean q;
    private Queue<e> r;
    private AdActivity.a s;
    private AdSpacesBean.BuyerBean t;

    public InterstitialAdViewImpl(Context context, boolean z, boolean z2) {
        super(context);
        this.o = 0;
        this.p = 10000;
        this.r = new LinkedList();
        this.s = null;
        this.m = false;
        this.n = false;
        this.j = z;
        this.k = z2;
        if (z) {
            this.o = ViewCompat.MEASURED_STATE_MASK;
        } else if (z2) {
            this.o = 0;
        } else {
            this.o = Color.argb(51, 0, 0, 0);
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(Context context, AttributeSet attributeSet) {
        super.a(context, attributeSet);
        this.mAdFetcher.a(-1);
        this.h.a(k.INTERSTITIAL);
        try {
            View view = (View) getParent();
            if (view != null) {
                int measuredHeight = view.getMeasuredHeight();
                int measuredHeight2 = view.getMeasuredHeight();
                com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
                int iH = (int) ((measuredHeight / hVarA.h()) + 0.5f);
                this.h.c((int) ((measuredHeight2 / hVarA.g()) + 0.5f));
                this.h.d(iH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnDestroy() {
        this.m = true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnPause() {
        this.n = true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnResume() {
        this.n = false;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AdView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.AdView_beizi_adUnitId) {
                setAdUnitId(typedArrayObtainStyledAttributes.getString(index));
            } else if (index == R.styleable.AdView_test) {
                com.beizi.ad.internal.h.a().d = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == R.styleable.AdView_opens_native_browser) {
                setOpensNativeBrowser(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == R.styleable.AdView_show_loading_indicator) {
                setShowLoadingIndicator(typedArrayObtainStyledAttributes.getBoolean(index, true));
            } else if (index == R.styleable.AdView_load_landing_page_in_background) {
                setLoadsInBackground(typedArrayObtainStyledAttributes.getBoolean(index, true));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void cancel() {
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
        INTERSTITIALADVIEW_TO_USE = null;
        this.r.clear();
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    boolean d() {
        return false;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void destroy() {
        super.destroy();
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
        this.r.clear();
        INTERSTITIALADVIEW_TO_USE = null;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    boolean e() {
        return true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    void f() {
        AdActivity.a aVar = this.s;
        if (aVar != null) {
            aVar.d();
        }
    }

    void g() {
        AdActivity.a aVar = this.s;
        if (aVar != null) {
            aVar.e();
        }
    }

    public AdSpacesBean.BuyerBean getAdBuyerBean() {
        return this.t;
    }

    public AdActivity.a getAdImplementation() {
        return this.s;
    }

    public Queue<e> getAdQueue() {
        return this.r;
    }

    public int getBackgroundColor() {
        return this.o;
    }

    public int getCloseButtonDelay() {
        return this.p;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public int getCreativeHeight() {
        return -1;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public int getCreativeWidth() {
        return -1;
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return k.INTERSTITIAL;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public boolean loadAd(a.C0131a c0131a) {
        com.beizi.ad.internal.d dVar;
        getAdParameters().a(false);
        this.i = c0131a;
        if (!isReadyToStart() || (dVar = this.mAdFetcher) == null) {
            return false;
        }
        dVar.a();
        this.mAdFetcher.b();
        this.loadCount = 1;
        this.clickCount = 0;
        return true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onCreateLifeCycle() {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onDestoryLifeCycle() {
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onPauseLifeCycle() {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onRestartLifeCycle() {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onResumeLifeCycle() {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onStartLifeCycle() {
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void onStopLifeCycle() {
    }

    public void setAdBuyerBean(AdSpacesBean.BuyerBean buyerBean) {
        this.t = buyerBean;
    }

    public void setAdImplementation(AdActivity.a aVar) {
        this.s = aVar;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.o = i;
    }

    public void setCloseButtonDelay(int i) {
        this.p = Math.min(i, 10000);
    }

    public void setDismissOnClick(boolean z) {
        this.q = z;
    }

    public boolean shouldDismissOnClick() {
        return this.q;
    }

    public int show() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zA = a(jCurrentTimeMillis);
        e eVarPeek = this.r.peek();
        if (eVarPeek != null && eVarPeek.b() && eVarPeek.c() != null) {
            eVarPeek.c().c();
            this.r.poll();
            return this.r.size();
        }
        if (!zA || this.m) {
            return this.r.size();
        }
        Intent intent = new Intent(getContext(), (Class<?>) AdActivity.a());
        intent.putExtra("ACTIVITY_TYPE", "INTERSTITIAL");
        intent.putExtra(INTENT_KEY_TIME, jCurrentTimeMillis);
        intent.putExtra(INTENT_KEY_CLOSE_BUTTON_DELAY, this.p);
        INTERSTITIALADVIEW_TO_USE = this;
        try {
            intent.setFlags(268435456);
            getContext().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            INTERSTITIALADVIEW_TO_USE = null;
        }
        return this.r.size() - 1;
    }

    public void showInterstitial(Context context) {
        m.c("BeiZisAd", "showInterstitial");
        INTERSTITIALADVIEW_TO_USE = this;
        context.startActivity(new Intent(context, (Class<?>) BeiZiInterstitialActivity.class));
    }

    public InterstitialAdViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = 0;
        this.p = 10000;
        this.r = new LinkedList();
        this.s = null;
        this.m = false;
        this.n = false;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(c cVar) {
        if (b(cVar)) {
            c cVar2 = this.f6779c;
            if (cVar2 != null) {
                cVar2.destroy();
            }
            if (!this.m && !this.n) {
                this.f6779c = cVar;
                this.r.add(new d(cVar, Long.valueOf(System.currentTimeMillis()), false, null));
            } else if (cVar != null) {
                cVar.destroy();
            }
        }
    }

    private boolean b(c cVar) {
        return (cVar == null || cVar.failed()) ? false : true;
    }

    public InterstitialAdViewImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 0;
        this.p = 10000;
        this.r = new LinkedList();
        this.s = null;
        this.m = false;
        this.n = false;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(com.beizi.ad.internal.d.e eVar) {
        if (b(eVar)) {
            c cVar = this.f6779c;
            if (cVar != null) {
                cVar.destroy();
            }
            if (!this.m && !this.n) {
                this.f6779c = eVar;
                this.r.add(new d(eVar, Long.valueOf(System.currentTimeMillis()), true, eVar.a()));
            } else if (eVar != null) {
                eVar.destroy();
            }
        }
    }

    private boolean a(long j) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.r) {
            if (eVar != null && j - eVar.a() <= MAX_AGE && j - eVar.a() >= 0 && (!eVar.b() || !eVar.c().d())) {
                z = true;
                break;
            }
            arrayList.add(eVar);
        }
        z = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.r.remove((e) it.next());
        }
        return z;
    }
}
