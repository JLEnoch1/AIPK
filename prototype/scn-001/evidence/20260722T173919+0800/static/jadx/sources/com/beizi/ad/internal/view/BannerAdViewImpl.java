package com.beizi.ad.internal.view;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.beizi.ad.internal.animation.Animator;
import com.beizi.ad.internal.f.a;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.k;
import com.beizi.ad.internal.video.AdVideoView;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.R;

/* JADX INFO: loaded from: classes2.dex */
public class BannerAdViewImpl extends AdViewImpl {
    private c A;
    private a B;
    protected boolean m;
    protected int n;
    protected int o;
    private int p;
    private boolean q;
    private boolean r;
    private BroadcastReceiver s;
    private boolean t;
    private boolean u;
    private boolean v;
    private Animator w;
    private boolean x;
    private AdWebView y;
    private boolean z;

    /* JADX INFO: renamed from: com.beizi.ad.internal.view.BannerAdViewImpl$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6867a;

        static {
            int[] iArr = new int[a.values().length];
            f6867a = iArr;
            try {
                iArr[a.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6867a[a.TOP_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6867a[a.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6867a[a.CENTER_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6867a[a.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6867a[a.CENTER_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6867a[a.BOTTOM_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6867a[a.BOTTOM_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6867a[a.BOTTOM_RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum a {
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,
        CENTER_LEFT,
        CENTER,
        CENTER_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_CENTER,
        BOTTOM_RIGHT;

        int a() {
            switch (AnonymousClass2.f6867a[ordinal()]) {
                case 1:
                    return 51;
                case 2:
                    return 49;
                case 3:
                    return 53;
                case 4:
                    return 19;
                case 5:
                default:
                    return 17;
                case 6:
                    return 21;
                case 7:
                    return 83;
                case 8:
                    return 81;
                case 9:
                    return 85;
            }
        }
    }

    class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f6872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Animator f6873c;

        b(c cVar, Animator animator) {
            this.f6872b = cVar;
            this.f6873c = animator;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.setAnimationListener(null);
            final c cVar = this.f6872b;
            final Animator animator = this.f6873c;
            if (cVar == null || animator == null) {
                return;
            }
            cVar.getView().getHandler().post(new Runnable() { // from class: com.beizi.ad.internal.view.BannerAdViewImpl.b.1
                @Override // java.lang.Runnable
                public void run() {
                    animator.clearAnimation();
                    cVar.destroy();
                    animator.setAnimation();
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public BannerAdViewImpl(Context context) {
        super(context);
        this.z = true;
    }

    private void j() {
        this.q = false;
        this.p = -1;
        this.r = false;
        this.x = true;
    }

    private void k() {
        if (this.s != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        this.s = new BroadcastReceiver() { // from class: com.beizi.ad.internal.view.BannerAdViewImpl.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                        BannerAdViewImpl.this.h();
                    } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                        if (BannerAdViewImpl.this.p > 0) {
                            BannerAdViewImpl.this.g();
                        } else if (BannerAdViewImpl.this.r) {
                            BannerAdViewImpl.this.h();
                            BannerAdViewImpl.this.g();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        try {
            m.c("BeiZisAd", "before registerReceiver");
            getContext().registerReceiver(this.s, intentFilter);
        } catch (Throwable unused) {
            m.c("BeiZisAd", "ignore error");
        }
    }

    private void l() {
        if (this.p > 0) {
            k();
        }
    }

    private void m() {
        StringBuilder sb = new StringBuilder();
        sb.append("enter dismantleBroadcast mReceiver == null ? ");
        sb.append(this.s == null);
        m.c("BeiZisAd", sb.toString());
        if (this.s == null) {
            return;
        }
        try {
            getContext().unregisterReceiver(this.s);
            m.c("BeiZisAd", "after unregisterReceiver");
        } catch (IllegalArgumentException unused) {
            m.c("BeiZisAd", "got IllegalArgumentException");
        }
        this.s = null;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnDestroy() {
        c cVar = this.A;
        if (cVar != null) {
            cVar.onDestroy();
            this.A = null;
        }
        m.c("BeiZisAd", "enter activityOnDestroy before dismantleBroadcast");
        m();
        if (this.mAdFetcher != null) {
            h();
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnPause() {
        c cVar = this.A;
        if (cVar != null) {
            cVar.onPause();
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public void activityOnResume() {
        c cVar = this.A;
        if (cVar != null) {
            cVar.onResume();
        }
    }

    public void cancel() {
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void clickArea() {
        AdWebView adWebView = this.y;
        if (adWebView != null) {
            adWebView.handleClickView(null, System.currentTimeMillis(), System.currentTimeMillis() + 10);
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    boolean d() {
        return true;
    }

    public void disableFullClick(View.OnTouchListener onTouchListener) {
        AdWebView adWebView = this.y;
        if (adWebView != null) {
            adWebView.setOnTouchListener(onTouchListener);
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    boolean e() {
        return false;
    }

    @SuppressLint({"NewApi"})
    public void expandToFitScreenWidth(int i, int i2, c cVar) {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i3 = point.x;
        int iFloor = (int) Math.floor(i2 * (i3 / i));
        this.n = getLayoutParams().height;
        this.o = getLayoutParams().width;
        if (getLayoutParams().width > 0 || getLayoutParams().width == -2) {
            getLayoutParams().width = i3;
        }
        getLayoutParams().height = iFloor;
        View view = cVar.getView();
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else {
            view.getLayoutParams().width = -1;
            view.getLayoutParams().height = -1;
        }
        view.invalidate();
        this.m = true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    void f() {
    }

    void g() {
        if (this.q) {
            return;
        }
        this.mAdFetcher.b();
        this.q = true;
    }

    public a getAdAlignment() {
        if (this.B == null) {
            this.B = a.CENTER;
        }
        return this.B;
    }

    public int getAdHeight() {
        return this.h.e();
    }

    public int getAdWidth() {
        return this.h.d();
    }

    public int getAutoRefreshInterval() {
        return this.p;
    }

    public boolean getExpandsToFitScreenWidth() {
        return this.t;
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.f6777a != null ? k.SPLASH : k.BANNER;
    }

    public boolean getResizeAdToFitContainer() {
        return this.u;
    }

    public boolean getShouldReloadOnResume() {
        return this.r;
    }

    public com.beizi.ad.internal.animation.g getTransitionDirection() {
        return this.w.getTransitionDirection();
    }

    public long getTransitionDuration() {
        return this.w.getTransitionDuration();
    }

    public com.beizi.ad.internal.animation.h getTransitionType() {
        return this.w.getTransitionType();
    }

    void h() {
        this.mAdFetcher.a();
        this.q = false;
    }

    protected void i() {
        this.m = false;
        if (getLayoutParams() != null) {
            getLayoutParams().height = this.n;
            getLayoutParams().width = this.o;
        }
    }

    public boolean isAutoRefresh() {
        return this.z;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    public boolean loadAd(a.C0131a c0131a) {
        if (!super.loadAd(c0131a)) {
            return false;
        }
        this.q = true;
        return true;
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.d) {
            this.d = false;
            return;
        }
        if (!this.v || z) {
            com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
            int iG = (int) (((i3 - i) / hVarA.g()) + 0.5f);
            int iH = (int) (((i4 - i2) / hVarA.h()) + 0.5f);
            if (iG < this.h.d() || (iH < this.h.e() && iG > 0 && iH > 0)) {
                c();
                com.beizi.ad.internal.d dVar = this.mAdFetcher;
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
            }
            this.h.c(iG);
            this.h.d(iH);
            if (!this.v) {
                c();
            }
            this.v = true;
        }
        if (this.q) {
            k();
            if (this.r) {
                g();
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            m.c("BeiZisAd", "enter onWindowVisibilityChanged before dismantleBroadcast");
            m();
            if (this.mAdFetcher != null && this.q) {
                h();
            }
            if (getChildAt(0) instanceof WebView) {
                x.c((WebView) getChildAt(0));
                return;
            }
            return;
        }
        k();
        if ((this.q || this.r || this.p > 0) && !this.f && !this.d && !a() && this.mAdFetcher != null) {
            g();
        }
        this.f = false;
        if (getChildAt(0) instanceof WebView) {
            x.b((WebView) getChildAt(0));
        }
    }

    public void resetContainerIfNeeded() {
        if (this.m) {
            i();
        }
    }

    @SuppressLint({"NewApi"})
    public void resizeWebViewToFitContainer(int i, int i2, c cVar) {
        int measuredWidth = getWidth() <= 0 ? getMeasuredWidth() : getWidth();
        int measuredHeight = getHeight() <= 0 ? getMeasuredHeight() : getHeight();
        if (measuredHeight <= 0 || measuredWidth <= 0) {
            return;
        }
        float f = i / measuredWidth;
        float f2 = i2 / measuredHeight;
        View view = cVar.getView();
        if (f < f2) {
            measuredWidth = (i * measuredHeight) / i2;
            if (view instanceof WebView) {
                ((WebView) view).setInitialScale((int) Math.ceil((measuredHeight * 100) / i2));
            }
        } else {
            measuredHeight = (i2 * measuredWidth) / i;
            if (view instanceof WebView) {
                ((WebView) view).setInitialScale((int) Math.ceil((measuredWidth * 100) / i));
            }
        }
        if (view.getLayoutParams() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(measuredWidth, measuredHeight);
            layoutParams.gravity = 17;
            view.setLayoutParams(layoutParams);
        } else {
            view.getLayoutParams().width = measuredWidth;
            view.getLayoutParams().height = measuredHeight;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 17;
        }
        view.invalidate();
    }

    public void setAdAlignment(a aVar) {
        this.B = aVar;
    }

    public void setAdSize(int i, int i2) {
        this.h.a(i);
        this.h.b(i2);
    }

    public void setAutoRefresh(boolean z) {
        this.z = z;
    }

    public void setAutoRefreshInterval(int i) {
        if (i > 0) {
            this.p = Math.max(10000, i);
        } else {
            this.p = i;
        }
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a(this.p);
        }
    }

    public void setExpandsToFitScreenWidth(boolean z) {
        this.t = z;
    }

    public void setResizeAdToFitContainer(boolean z) {
        this.u = z;
    }

    public void setScrollClick(View.OnTouchListener onTouchListener) {
        AdWebView adWebView = this.y;
        if (adWebView != null) {
            adWebView.setOnTouchListener(onTouchListener);
        }
    }

    public void setShouldReloadOnResume(boolean z) {
        this.r = z;
    }

    public void setTransitionDirection(com.beizi.ad.internal.animation.g gVar) {
        this.w.setTransitionDirection(gVar);
    }

    public void setTransitionDuration(long j) {
        this.w.setTransitionDuration(j);
    }

    public void setTransitionType(com.beizi.ad.internal.animation.h hVar) {
        this.w.setTransitionType(hVar);
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(Context context, AttributeSet attributeSet) {
        this.p = -1;
        this.m = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = new Animator(getContext(), com.beizi.ad.internal.animation.h.NONE, com.beizi.ad.internal.animation.g.UP, 500L);
        View view = (View) getParent();
        if (view != null) {
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = view.getMeasuredHeight();
            com.beizi.ad.internal.h hVarA = com.beizi.ad.internal.h.a();
            int iH = (int) ((measuredHeight / hVarA.h()) + 0.5f);
            this.h.c((int) ((measuredHeight2 / hVarA.g()) + 0.5f));
            this.h.d(iH);
        }
        super.a(context, attributeSet);
        l();
        this.h.a(this.f6777a != null ? k.SPLASH : k.BANNER);
        this.mAdFetcher.a(this.p);
        if (this.x) {
            this.mAdFetcher.b();
            this.q = true;
        }
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void b(Context context, AttributeSet attributeSet) {
        j();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AdView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.AdView_beizi_adUnitId) {
                setAdUnitId(typedArrayObtainStyledAttributes.getString(index));
            } else if (index == R.styleable.AdView_auto_refresh_interval) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                setAutoRefreshInterval(i2);
                if (i2 <= 0) {
                    this.x = true;
                }
            } else if (index == R.styleable.AdView_test) {
                com.beizi.ad.internal.h.a().d = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == R.styleable.AdView_beizi_adSize) {
                String string = typedArrayObtainStyledAttributes.getString(index);
                com.beizi.ad.c cVar = null;
                if (string != null && !string.isEmpty()) {
                    try {
                        cVar = (com.beizi.ad.c) com.beizi.ad.c.class.getDeclaredField(string).get(null);
                    } catch (Exception unused) {
                    }
                }
                if (cVar == null) {
                    cVar = com.beizi.ad.c.g;
                }
                setAdSize(cVar.b(), cVar.a());
            } else if (index == R.styleable.AdView_should_reload_on_resume) {
                setShouldReloadOnResume(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == R.styleable.AdView_opens_native_browser) {
                setOpensNativeBrowser(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == R.styleable.AdView_expands_to_fit_screen_width) {
                setExpandsToFitScreenWidth(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == R.styleable.AdView_resize_ad_to_fit_container) {
                setResizeAdToFitContainer(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == R.styleable.AdView_show_loading_indicator) {
                setShowLoadingIndicator(typedArrayObtainStyledAttributes.getBoolean(index, true));
            } else if (index == R.styleable.AdView_transition_type) {
                setTransitionType(com.beizi.ad.internal.animation.h.a(typedArrayObtainStyledAttributes.getInt(index, 0)));
            } else if (index == R.styleable.AdView_transition_direction) {
                setTransitionDirection(com.beizi.ad.internal.animation.g.a(typedArrayObtainStyledAttributes.getInt(index, 0)));
            } else if (index == R.styleable.AdView_transition_duration) {
                setTransitionDuration(typedArrayObtainStyledAttributes.getInt(index, 1000));
            } else if (index == R.styleable.AdView_load_landing_page_in_background) {
                setLoadsInBackground(typedArrayObtainStyledAttributes.getBoolean(index, true));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public BannerAdViewImpl(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
        this.z = true;
    }

    public void clickArea(com.beizi.ad.model.d dVar, int i) {
        AdWebView adWebView = this.y;
        if (adWebView != null) {
            adWebView.handleClickView(dVar, System.currentTimeMillis(), System.currentTimeMillis() + 10, i);
        }
    }

    public BannerAdViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = true;
    }

    public BannerAdViewImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = true;
    }

    public BannerAdViewImpl(Context context, int i) {
        super(context);
        this.z = true;
        setAutoRefreshInterval(i);
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(c cVar) {
        int refreshInterval;
        if (cVar != null && !cVar.failed() && cVar.getView() != null) {
            if (this.f6779c == cVar) {
                return;
            }
            this.A = cVar;
            if (getTransitionType() == com.beizi.ad.internal.animation.h.NONE) {
                removeAllViews();
                c cVar2 = this.f6779c;
                if (cVar2 != null) {
                    cVar2.destroy();
                }
                View view = cVar.getView();
                addView(view);
                if (view instanceof AdWebView) {
                    m.a("BeiZisAd", "set mAdWebView");
                    this.y = (AdWebView) view;
                }
                if (view.getLayoutParams() != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = getAdAlignment().a();
                }
                if (getMediaType() != k.SPLASH || (cVar.getView() instanceof AdVideoView)) {
                    cVar.visible();
                }
            } else {
                if (cVar.getView().getLayoutParams() != null) {
                    ((FrameLayout.LayoutParams) cVar.getView().getLayoutParams()).gravity = getAdAlignment().a();
                    this.w.setLayoutParams(cVar.getView().getLayoutParams());
                }
                if (getChildCount() != 0 && indexOfChild(this.w) != -1) {
                    if (getMediaType() != k.SPLASH || (cVar.getView() instanceof AdVideoView)) {
                        cVar.visible();
                    }
                    this.w.addView(cVar.getView());
                    this.w.showNext();
                } else {
                    removeAllViews();
                    if (getMediaType() != k.SPLASH || (cVar.getView() instanceof AdVideoView)) {
                        cVar.visible();
                    }
                    addView(this.w, 0);
                    this.w.addView(cVar.getView());
                }
                c cVar3 = this.f6779c;
                if (cVar3 != null) {
                    if (cVar3.getView().getAnimation() != null) {
                        cVar3.getView().getAnimation().setAnimationListener(new b(cVar3, this.w));
                    } else {
                        cVar3.destroy();
                    }
                }
            }
            b();
            if (this.f6777a == null && (refreshInterval = cVar.getRefreshInterval()) > 0 && this.z) {
                setAutoRefreshInterval(refreshInterval * 1000);
            }
            this.f6779c = cVar;
            return;
        }
        getAdListener().a(5);
    }

    @Override // com.beizi.ad.internal.view.AdViewImpl
    protected void a(com.beizi.ad.internal.d.e eVar) {
        a((c) eVar);
    }
}
