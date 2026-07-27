package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.a0;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.Yclh4J3zF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class YejsEebRJ extends QxCkV implements x0.b {
    w C;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    RelativeLayout f8261r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f8262s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    RelativeLayout f8263t;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ArrayList f8269z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f8264u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int[] f8265v = {2, 4, 5};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int[] f8266w = {R.string.ShortVideo, R.string.Film, R.string.LongVideo};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f8267x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f8268y = true;
    d[] A = new d[2];
    x0.a B = null;
    int D = 0;

    class a implements n.b {
        a() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            YejsEebRJ yejsEebRJ = YejsEebRJ.this;
            yejsEebRJ.f8267x = i6;
            if (yejsEebRJ.B != null) {
                yejsEebRJ.X0(yejsEebRJ.f8265v[i6], yejsEebRJ.f8268y);
            }
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            x0.a aVar = YejsEebRJ.this.B;
            if (aVar != null) {
                aVar.scrollTo(0, 0);
            }
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.YejsEebRJ$b$a$a, reason: collision with other inner class name */
            class RunnableC0126a implements Runnable {
                RunnableC0126a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    YejsEebRJ.this.V0();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                g4.h.j().s(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new RunnableC0126a());
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            YejsEebRJ.this.C("转移后，所有视频会从这里删除，你可以在你的相册里找到它们。\n确定转移所有视频到相册？", new a(), false);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YejsEebRJ.this.W0();
        }
    }

    class d extends a0 {

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ YejsEebRJ f8276d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f8277e;

            a(YejsEebRJ yejsEebRJ, boolean z5) {
                this.f8276d = yejsEebRJ;
                this.f8277e = z5;
            }

            @Override // g4.e
            public void a(View view) {
                d dVar = d.this;
                boolean z5 = dVar.f7969f;
                YejsEebRJ yejsEebRJ = YejsEebRJ.this;
                if (z5) {
                    yejsEebRJ.B.scrollTo(0, 0);
                    return;
                }
                boolean z6 = this.f8277e;
                yejsEebRJ.f8268y = z6;
                yejsEebRJ.X0(yejsEebRJ.f8265v[yejsEebRJ.f8267x], z6);
            }
        }

        public d(String str, boolean z5) {
            super(YejsEebRJ.this, str);
            setOnClickListener(new a(YejsEebRJ.this, z5));
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        this.A[0] = new d(t0(R.string.Completed), true);
        this.A[1] = new d(t0(R.string.downloading), false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(106.0f), -1);
        linearLayout.addView(this.A[0], layoutParams);
        linearLayout.addView(this.A[1], layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(14, -1);
        this.f8263t.addView(linearLayout, layoutParams2);
        X0(this.f8265v[this.f8267x], true);
    }

    void U0() {
        com.secret.prettyhezi.View.n nVar = new com.secret.prettyhezi.View.n(this, this.f8266w, new a());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(1.0f);
        this.f8262s.addView(nVar, layoutParams);
        nVar.setCurrentTab(0);
    }

    void V0() {
        ArrayList arrayListD = MainApplication.f6868r.l().d(2, true);
        this.f8269z = arrayListD;
        if (arrayListD == null || arrayListD.size() <= 0) {
            return;
        }
        J0();
        W0();
    }

    void W0() {
        com.secret.prettyhezi.Cache.g gVar = (com.secret.prettyhezi.Cache.g) this.f8269z.get(0);
        this.f8269z.remove(0);
        f4.c.a(gVar.mp4File, false);
        MainApplication.f6868r.l().h(gVar, true);
        ArrayList arrayList = this.f8269z;
        if (arrayList != null && arrayList.size() != 0) {
            this.f8262s.postDelayed(new c(), 100L);
            return;
        }
        this.f8269z = null;
        X0(this.f8265v[this.f8267x], true);
        k0();
    }

    public void X0(int i6, boolean z5) {
        d[] dVarArr = this.A;
        if (z5) {
            dVarArr[0].b(true);
            this.A[1].b(false);
        } else {
            dVarArr[0].b(false);
            this.A[1].b(true);
        }
        TextView textView = this.f8264u;
        if (textView != null) {
            textView.setVisibility((z5 && i6 == 2) ? 0 : 8);
        }
        w wVar = this.C;
        if (wVar != null) {
            wVar.b();
        }
        this.B.removeAllViews();
        w wVar2 = new w(this, MainApplication.f6868r.l().d(i6, z5), i6, z5);
        this.C = wVar2;
        this.B.addView(wVar2, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // x0.b
    public void a(x0.c cVar) {
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.D == i6) {
            return;
        }
        this.D = i6;
        w wVar = this.C;
        if (wVar != null) {
            wVar.D(i6);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f8261r = E0(3, 4);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f8262s = linearLayout;
        linearLayout.setOrientation(1);
        this.f8261r.addView(this.f8262s, new RelativeLayout.LayoutParams(-1, -1));
        this.f8263t = M(this.f8262s);
        U0();
        x0.a aVar = new x0.a(this);
        this.B = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f8262s.addView(this.B, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        T0();
        TextView textViewC = g4.d.c(this, 14, -1, t0(R.string.MoveAllToAlbum), 17);
        this.f8264u = textViewC;
        textViewC.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(36.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        layoutParams.topMargin = g4.h.r(150.0f);
        this.f8261r.addView(this.f8264u, layoutParams);
        this.f8264u.setBackground(g4.h.b(Color.parseColor("#88ff0000"), 5.0f));
        this.f8264u.setOnClickListener(new b());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        w wVar = this.C;
        if (wVar != null) {
            wVar.b();
        }
    }
}
