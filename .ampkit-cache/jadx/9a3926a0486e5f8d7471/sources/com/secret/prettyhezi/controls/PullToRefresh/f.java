package com.secret.prettyhezi.controls.PullToRefresh;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f8345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.secret.prettyhezi.controls.PullToRefresh.e f8346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.secret.prettyhezi.controls.PullToRefresh.e f8347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.secret.prettyhezi.controls.PullToRefresh.d f8356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.secret.prettyhezi.controls.PullToRefresh.d f8357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f8358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i f8359q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FrameLayout f8360r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f8361s;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            f.this.E();
            f.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.requestLayout();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.setInterceptTouchEventEnabled(true);
            f.this.f8346d.setState(com.secret.prettyhezi.controls.PullToRefresh.d.RESET);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.setInterceptTouchEventEnabled(true);
            f.this.f8347e.setState(com.secret.prettyhezi.controls.PullToRefresh.d.RESET);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f8366a;

        e(boolean z5) {
            this.f8366a = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = -f.this.f8348f;
            int i7 = this.f8366a ? 150 : 0;
            f.this.N();
            f.this.L(i6, i7, 0L);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.controls.PullToRefresh.f$f, reason: collision with other inner class name */
    class RunnableC0127f implements Runnable {
        RunnableC0127f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f8345c.a(f.this);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.f8345c.b(f.this);
        }
    }

    public static abstract class h {
        public void a(f fVar) {
        }

        public void b(f fVar) {
        }
    }

    final class i implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f8372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f8373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8374e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f8375f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8376g = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Interpolator f8370a = new DecelerateInterpolator();

        public i(int i6, int i7, long j6) {
            this.f8372c = i6;
            this.f8371b = i7;
            this.f8373d = j6;
        }

        public void a() {
            this.f8374e = false;
            f.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8373d <= 0) {
                f.this.J(0, this.f8371b);
                return;
            }
            long j6 = this.f8375f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j6 == -1) {
                this.f8375f = jCurrentTimeMillis;
            } else {
                int iRound = this.f8372c - Math.round((this.f8372c - this.f8371b) * this.f8370a.getInterpolation(Math.max(Math.min(((jCurrentTimeMillis - this.f8375f) * 1000) / this.f8373d, 1000L), 0L) / 1000.0f));
                this.f8376g = iRound;
                f.this.J(0, iRound);
            }
            if (!this.f8374e || this.f8371b == this.f8376g) {
                return;
            }
            f.this.postDelayed(this, 16L);
        }
    }

    public f(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f8344b = -1.0f;
        this.f8350h = true;
        this.f8351i = false;
        this.f8352j = false;
        this.f8353k = true;
        this.f8354l = false;
        com.secret.prettyhezi.controls.PullToRefresh.d dVar = com.secret.prettyhezi.controls.PullToRefresh.d.NONE;
        this.f8356n = dVar;
        this.f8357o = dVar;
        this.f8361s = false;
        q(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        com.secret.prettyhezi.controls.PullToRefresh.e eVar = this.f8346d;
        int contentSize = eVar != null ? eVar.getContentSize() : 0;
        com.secret.prettyhezi.controls.PullToRefresh.e eVar2 = this.f8347e;
        int contentSize2 = eVar2 != null ? eVar2.getContentSize() : 0;
        if (contentSize < 0) {
            contentSize = 0;
        }
        if (contentSize2 < 0) {
            contentSize2 = 0;
        }
        this.f8348f = contentSize;
        this.f8349g = contentSize2;
        com.secret.prettyhezi.controls.PullToRefresh.e eVar3 = this.f8346d;
        int measuredHeight = eVar3 != null ? eVar3.getMeasuredHeight() : 0;
        com.secret.prettyhezi.controls.PullToRefresh.e eVar4 = this.f8347e;
        int measuredHeight2 = eVar4 != null ? eVar4.getMeasuredHeight() : 0;
        if (measuredHeight2 == 0) {
            measuredHeight2 = this.f8349g;
        }
        int paddingLeft = getPaddingLeft();
        getPaddingTop();
        int paddingRight = getPaddingRight();
        getPaddingBottom();
        setPadding(paddingLeft, -measuredHeight, paddingRight, -measuredHeight2);
    }

    private void I(int i6, int i7) {
        scrollBy(i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(int i6, int i7) {
        scrollTo(i6, i7);
    }

    private void K(int i6) {
        L(i6, getSmoothScrollDuration(), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(int i6, long j6, long j7) {
        i iVar = this.f8359q;
        if (iVar != null) {
            iVar.a();
        }
        int scrollYValue = getScrollYValue();
        boolean z5 = scrollYValue != i6;
        if (z5) {
            this.f8359q = new i(scrollYValue, i6, j6);
        }
        if (z5) {
            i iVar2 = this.f8359q;
            if (j7 > 0) {
                postDelayed(iVar2, j7);
            } else {
                post(iVar2);
            }
        }
    }

    private int getScrollYValue() {
        return getScrollY();
    }

    private void q(Context context, AttributeSet attributeSet) {
        setOrientation(1);
        this.f8355m = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f8346d = n(context, attributeSet);
        this.f8347e = m(context, attributeSet);
        View viewO = o(context, attributeSet);
        this.f8358p = viewO;
        if (viewO == null) {
            throw new NullPointerException("Refreshable view can not be null.");
        }
        k(context, viewO);
        j(context);
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private boolean r() {
        return this.f8353k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInterceptTouchEventEnabled(boolean z5) {
        this.f8353k = z5;
    }

    public void A() {
        if (t()) {
            com.secret.prettyhezi.controls.PullToRefresh.d dVar = com.secret.prettyhezi.controls.PullToRefresh.d.RESET;
            this.f8357o = dVar;
            B(dVar, false);
            postDelayed(new d(), getSmoothScrollDuration());
            G();
            setInterceptTouchEventEnabled(false);
        }
    }

    protected void B(com.secret.prettyhezi.controls.PullToRefresh.d dVar, boolean z5) {
    }

    protected void C(float f6) {
        int scrollYValue = getScrollYValue();
        if (f6 > 0.0f && scrollYValue - f6 <= 0.0f) {
            J(0, 0);
            return;
        }
        I(0, -((int) f6));
        if (this.f8347e != null && this.f8349g != 0) {
            this.f8347e.d(Math.abs(getScrollYValue()) / this.f8349g);
        }
        int iAbs = Math.abs(getScrollYValue());
        if (!s() || t()) {
            return;
        }
        this.f8357o = iAbs > this.f8349g ? com.secret.prettyhezi.controls.PullToRefresh.d.RELEASE_TO_REFRESH : com.secret.prettyhezi.controls.PullToRefresh.d.PULL_TO_REFRESH;
        this.f8347e.setState(this.f8357o);
        B(this.f8357o, false);
    }

    protected void D(float f6) {
        int scrollYValue = getScrollYValue();
        if (f6 < 0.0f && scrollYValue - f6 >= 0.0f) {
            J(0, 0);
            return;
        }
        I(0, -((int) f6));
        if (this.f8346d != null && this.f8348f != 0) {
            this.f8346d.d(Math.abs(getScrollYValue()) / this.f8348f);
        }
        int iAbs = Math.abs(getScrollYValue());
        if (!u() || v()) {
            return;
        }
        this.f8356n = iAbs > this.f8348f ? com.secret.prettyhezi.controls.PullToRefresh.d.RELEASE_TO_REFRESH : com.secret.prettyhezi.controls.PullToRefresh.d.PULL_TO_REFRESH;
        this.f8346d.setState(this.f8356n);
        B(this.f8356n, true);
    }

    protected void F(int i6, int i7) {
        FrameLayout frameLayout = this.f8360r;
        if (frameLayout != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams.height != i7) {
                layoutParams.height = i7;
                this.f8360r.requestLayout();
            }
        }
    }

    protected void G() {
        int iAbs = Math.abs(getScrollYValue());
        boolean zT = t();
        if (zT && iAbs <= this.f8349g) {
            K(0);
        } else if (zT) {
            K(this.f8349g);
        } else {
            K(0);
        }
    }

    protected void H() {
        int iAbs = Math.abs(getScrollYValue());
        boolean zV = v();
        if (zV && iAbs <= this.f8348f) {
            K(0);
        } else if (zV) {
            K(-this.f8348f);
        } else {
            K(0);
        }
    }

    protected void M() {
        if (t()) {
            return;
        }
        com.secret.prettyhezi.controls.PullToRefresh.d dVar = com.secret.prettyhezi.controls.PullToRefresh.d.REFRESHING;
        this.f8357o = dVar;
        B(dVar, false);
        com.secret.prettyhezi.controls.PullToRefresh.e eVar = this.f8347e;
        if (eVar != null) {
            eVar.setState(dVar);
        }
        if (this.f8345c != null) {
            postDelayed(new g(), getSmoothScrollDuration());
        }
    }

    protected void N() {
        if (v()) {
            return;
        }
        com.secret.prettyhezi.controls.PullToRefresh.d dVar = com.secret.prettyhezi.controls.PullToRefresh.d.REFRESHING;
        this.f8356n = dVar;
        B(dVar, true);
        com.secret.prettyhezi.controls.PullToRefresh.e eVar = this.f8346d;
        if (eVar != null) {
            eVar.setState(dVar);
        }
        if (this.f8345c != null) {
            postDelayed(new RunnableC0127f(), getSmoothScrollDuration());
        }
    }

    public com.secret.prettyhezi.controls.PullToRefresh.e getFooterLoadingLayout() {
        return this.f8347e;
    }

    public com.secret.prettyhezi.controls.PullToRefresh.e getHeaderLoadingLayout() {
        return this.f8346d;
    }

    protected int getMarginOfCoverView() {
        return 0;
    }

    public View getRefreshableView() {
        return this.f8358p;
    }

    protected long getSmoothScrollDuration() {
        return 150L;
    }

    protected void i(View view) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundColor(Color.parseColor("#f0f0f0"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = getMarginOfCoverView();
        this.f8360r.addView(linearLayout, layoutParams);
        linearLayout.setGravity(1);
        linearLayout.addView(view, new FrameLayout.LayoutParams(-2, -2));
        this.f8361s = true;
    }

    protected void j(Context context) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        com.secret.prettyhezi.controls.PullToRefresh.e eVar = this.f8346d;
        com.secret.prettyhezi.controls.PullToRefresh.e eVar2 = this.f8347e;
        if (eVar != null) {
            if (this == eVar.getParent()) {
                removeView(eVar);
            }
            addView(eVar, 0, layoutParams);
        }
        if (eVar2 != null) {
            if (this == eVar2.getParent()) {
                removeView(eVar2);
            }
            addView(eVar2, -1, layoutParams);
        }
    }

    protected void k(Context context, View view) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f8360r = frameLayout;
        frameLayout.addView(view, -1, -1);
        addView(this.f8360r, new LinearLayout.LayoutParams(-1, 10));
    }

    protected void l() {
        if (this.f8360r.getChildCount() == 2) {
            FrameLayout frameLayout = this.f8360r;
            frameLayout.removeView(frameLayout.getChildAt(1));
            this.f8361s = false;
        }
    }

    protected com.secret.prettyhezi.controls.PullToRefresh.e m(Context context, AttributeSet attributeSet) {
        return new com.secret.prettyhezi.controls.PullToRefresh.a(context);
    }

    protected com.secret.prettyhezi.controls.PullToRefresh.e n(Context context, AttributeSet attributeSet) {
        return new com.secret.prettyhezi.controls.PullToRefresh.c(context);
    }

    protected abstract View o(Context context, AttributeSet attributeSet);

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!r()) {
            return false;
        }
        if (!s() && !u()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f8354l = false;
            return false;
        }
        if (action != 0 && this.f8354l) {
            return true;
        }
        if (action != 0) {
            if (action == 2) {
                float y5 = motionEvent.getY() - this.f8344b;
                if (Math.abs(y5) > this.f8355m || v() || t()) {
                    this.f8344b = motionEvent.getY();
                    if (u() && w()) {
                        z = Math.abs(getScrollYValue()) > 0 || y5 > 0.5f;
                        this.f8354l = z;
                        if (z) {
                            this.f8358p.onTouchEvent(motionEvent);
                        }
                    } else if (s() && x()) {
                        if (Math.abs(getScrollYValue()) > 0 || y5 < -0.5f) {
                            z = true;
                        }
                    }
                }
            }
            return this.f8354l;
        }
        this.f8344b = motionEvent.getY();
        this.f8354l = z;
        return this.f8354l;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        E();
        F(i6, i7);
        post(new b());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z5 = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y5 = motionEvent.getY() - this.f8344b;
                    this.f8344b = motionEvent.getY();
                    if (u() && w()) {
                        D(y5 / 2.5f);
                    } else if (s() && x()) {
                        C(y5 / 2.5f);
                    }
                    return true;
                }
                if (action != 3) {
                    return false;
                }
            }
            if (!this.f8354l) {
                return false;
            }
            this.f8354l = false;
            if (w()) {
                if (this.f8350h && this.f8356n == com.secret.prettyhezi.controls.PullToRefresh.d.RELEASE_TO_REFRESH) {
                    N();
                    z5 = true;
                }
                H();
                return z5;
            }
            if (!x()) {
                return false;
            }
            if (s() && this.f8357o == com.secret.prettyhezi.controls.PullToRefresh.d.RELEASE_TO_REFRESH) {
                M();
                z5 = true;
            }
            G();
            return z5;
        }
        this.f8344b = motionEvent.getY();
        this.f8354l = false;
        return false;
    }

    public void p(boolean z5, long j6) {
        postDelayed(new e(z5), j6);
    }

    public boolean s() {
        return this.f8351i && this.f8347e != null;
    }

    public void setLastUpdatedLabel(CharSequence charSequence) {
        com.secret.prettyhezi.controls.PullToRefresh.e eVar = this.f8346d;
        if (eVar != null) {
            eVar.setLastUpdatedLabel(charSequence);
        }
        com.secret.prettyhezi.controls.PullToRefresh.e eVar2 = this.f8347e;
        if (eVar2 != null) {
            eVar2.setLastUpdatedLabel(charSequence);
        }
    }

    public void setOnRefreshListener(h hVar) {
        this.f8345c = hVar;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i6) {
        if (1 != i6) {
            throw new IllegalArgumentException("This class only supports VERTICAL orientation.");
        }
        super.setOrientation(i6);
    }

    public void setPullLoadEnabled(boolean z5) {
        this.f8351i = z5;
    }

    public void setPullRefreshEnabled(boolean z5) {
        this.f8350h = z5;
    }

    public void setScrollLoadEnabled(boolean z5) {
        this.f8352j = z5;
    }

    protected boolean t() {
        return this.f8357o == com.secret.prettyhezi.controls.PullToRefresh.d.REFRESHING;
    }

    public boolean u() {
        return this.f8350h && this.f8346d != null;
    }

    protected boolean v() {
        return this.f8356n == com.secret.prettyhezi.controls.PullToRefresh.d.REFRESHING;
    }

    protected abstract boolean w();

    protected abstract boolean x();

    public boolean y() {
        return this.f8352j;
    }

    public void z() {
        if (v()) {
            com.secret.prettyhezi.controls.PullToRefresh.d dVar = com.secret.prettyhezi.controls.PullToRefresh.d.RESET;
            this.f8356n = dVar;
            B(dVar, true);
            postDelayed(new c(), getSmoothScrollDuration());
            H();
            setInterceptTouchEventEnabled(false);
        }
    }
}
