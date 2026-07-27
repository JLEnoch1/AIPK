package com.secret.prettyhezi.Upload;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.View.t;

/* JADX INFO: loaded from: classes.dex */
public class YWZxnhU extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    RelativeLayout f7545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7546s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public x0.a f7547t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    t f7548u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.View.q f7549v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int[] f7550w = {6, 7, 5};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int[] f7551x = {R.string.Gallery, R.string.Audios, R.string.LongVideo};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f7552y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f7553z;

    class a implements n.b {
        a() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            t tVar;
            YWZxnhU yWZxnhU = YWZxnhU.this;
            t tVar2 = yWZxnhU.f7548u;
            if (tVar2 != null) {
                yWZxnhU.f7547t.removeView(tVar2);
                YWZxnhU.this.f7548u.b();
                YWZxnhU.this.f7548u = null;
            }
            if (i6 != 0 && i6 != 2) {
                if (i6 == 1) {
                    YWZxnhU yWZxnhU2 = YWZxnhU.this;
                    com.secret.prettyhezi.View.k kVar = new com.secret.prettyhezi.View.k(yWZxnhU2, yWZxnhU2.f7550w[i6]);
                    kVar.R();
                    tVar = kVar;
                }
                YWZxnhU yWZxnhU3 = YWZxnhU.this;
                yWZxnhU3.f7548u.e(yWZxnhU3.f7549v, null);
                YWZxnhU yWZxnhU4 = YWZxnhU.this;
                yWZxnhU4.f7547t.addView(yWZxnhU4.f7548u, new ViewGroup.LayoutParams(-1, -2));
            }
            YWZxnhU yWZxnhU5 = YWZxnhU.this;
            com.secret.prettyhezi.View.j jVar = new com.secret.prettyhezi.View.j(yWZxnhU5, yWZxnhU5.f7550w[i6]);
            jVar.R();
            tVar = jVar;
            YWZxnhU.this.f7548u = tVar;
            YWZxnhU yWZxnhU32 = YWZxnhU.this;
            yWZxnhU32.f7548u.e(yWZxnhU32.f7549v, null);
            YWZxnhU yWZxnhU42 = YWZxnhU.this;
            yWZxnhU42.f7547t.addView(yWZxnhU42.f7548u, new ViewGroup.LayoutParams(-1, -2));
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            x0.a aVar = YWZxnhU.this.f7547t;
            if (aVar != null) {
                aVar.scrollTo(0, 0);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YWZxnhU.this.T0();
        }
    }

    void T0() {
        if (System.currentTimeMillis() - this.f7552y > 2900) {
            this.f7549v.setVisibility(8);
        }
    }

    void U0() {
        this.f7552y = System.currentTimeMillis();
        this.f7546s.postDelayed(new b(), 3000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Override // x0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(x0.c cVar) {
        boolean z5;
        if (this.f7547t.getScrollY() == 0) {
            cVar = x0.c.DOWN;
        }
        if (cVar == x0.c.DOWN) {
            View childAt = this.f7547t.getChildAt(0);
            z5 = (childAt instanceof t) && ((t) childAt).f8130c >= 5;
        }
        this.f7549v.setVisibility(z5 ? 0 : 8);
        if (z5) {
            U0();
        }
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.f7553z == i6) {
            return;
        }
        this.f7553z = i6;
        t tVar = this.f7548u;
        if (tVar != null) {
            tVar.D(i6);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7545r = E0(3, 4);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7546s = linearLayout;
        linearLayout.setOrientation(1);
        this.f7545r.addView(this.f7546s, new RelativeLayout.LayoutParams(-1, -1));
        N(this.f7546s, "已解锁");
        com.secret.prettyhezi.View.n nVar = new com.secret.prettyhezi.View.n(this, this.f7551x, new a());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(1.0f);
        this.f7546s.addView(nVar, layoutParams);
        x0.a aVar = new x0.a(this);
        this.f7547t = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f7546s.addView(this.f7547t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f7549v = new com.secret.prettyhezi.View.q(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(60.0f), -1);
        layoutParams2.addRule(11, -1);
        layoutParams2.topMargin = g4.h.r(52.0f);
        this.f7545r.addView(this.f7549v, layoutParams2);
        U0();
        nVar.setCurrentTab(0);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        t tVar = this.f7548u;
        if (tVar != null) {
            tVar.b();
        }
    }
}
