package com.secret.prettyhezi.Game;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class ZEVY6ZI extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6604s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public x0.a f6605t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RelativeLayout f6606u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6609x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.View.t f6607v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f6608w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    b[] f6610y = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            ZEVY6ZI.this.f6605t.scrollTo(0, 0);
        }
    }

    class b extends com.secret.prettyhezi.View.a0 {

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ZEVY6ZI f6613d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f6614e;

            a(ZEVY6ZI zevy6zi, boolean z5) {
                this.f6613d = zevy6zi;
                this.f6614e = z5;
            }

            @Override // g4.e
            public void a(View view) {
                b bVar = b.this;
                boolean z5 = bVar.f7969f;
                ZEVY6ZI zevy6zi = ZEVY6ZI.this;
                if (z5) {
                    zevy6zi.f6605t.scrollTo(0, 0);
                } else {
                    zevy6zi.Y0(this.f6614e);
                }
            }
        }

        public b(String str, boolean z5) {
            super(ZEVY6ZI.this, str);
            setOnClickListener(new a(ZEVY6ZI.this, z5));
        }
    }

    public static void W0(Activity activity, LinearLayout linearLayout, String str) {
        int i6 = s.f6727y;
        View viewB = g4.d.b(activity, 14.0f, i6, "期号");
        View viewB2 = g4.d.b(activity, 14.0f, i6, "投注");
        View viewB3 = g4.d.b(activity, 14.0f, i6, str);
        View viewB4 = g4.d.b(activity, 14.0f, i6, "开奖");
        View viewB5 = g4.d.b(activity, 14.0f, i6, "奖金");
        linearLayout.addView(viewB, new LinearLayout.LayoutParams(0, -2, 4.0f));
        linearLayout.addView(viewB2, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(viewB3, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(viewB4, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(viewB5, new LinearLayout.LayoutParams(0, -2, 3.0f));
        View view = new View(activity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(7.0f), -1);
        layoutParams.leftMargin = g4.h.r(6.0f);
        linearLayout.addView(view, layoutParams);
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6604s = linearLayout;
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        this.f6604s.setOrientation(0);
        this.f6604s.setGravity(16);
        this.f6604s.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6603r.addView(this.f6604s, new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
    }

    void U0() {
        this.f6610y = new b[2];
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        this.f6610y[0] = new b("普通投注", false);
        this.f6610y[1] = new b("追号投注", true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(106.0f), -1);
        linearLayout.addView(this.f6610y[0], layoutParams);
        linearLayout.addView(this.f6610y[1], layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(14, -1);
        this.f6606u.addView(linearLayout, layoutParams2);
    }

    void V0() {
        int i6 = s.f6727y;
        TextView textViewB = g4.d.b(this, 14.0f, i6, "开始期号");
        TextView textViewB2 = g4.d.b(this, 14.0f, i6, "投注");
        TextView textViewB3 = g4.d.b(this, 14.0f, i6, "每期金币");
        TextView textViewB4 = g4.d.b(this, 14.0f, i6, "进度");
        TextView textViewB5 = g4.d.b(this, 14.0f, i6, "中奖即停");
        this.f6604s.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 4.0f));
        this.f6604s.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 3.0f));
        this.f6604s.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 3.0f));
        this.f6604s.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 3.0f));
        this.f6604s.addView(textViewB5, new LinearLayout.LayoutParams(0, -2, 3.0f));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(7.0f), -1);
        layoutParams.leftMargin = g4.h.r(6.0f);
        this.f6604s.addView(view, layoutParams);
    }

    public void X0(int i6) {
        com.secret.prettyhezi.View.t tVar = this.f6607v;
        if (tVar != null) {
            tVar.D(i6);
        }
    }

    void Y0(boolean z5) {
        com.secret.prettyhezi.View.t nVar;
        this.f6604s.removeAllViews();
        com.secret.prettyhezi.View.t tVar = this.f6607v;
        if (tVar != null) {
            this.f6605t.removeView(tVar);
            this.f6607v.b();
        }
        if (z5) {
            V0();
            nVar = new n(this);
        } else {
            W0(this, this.f6604s, this.f6608w ? "玩币" : "金币");
            nVar = new t(this, this.f6608w);
        }
        this.f6607v = nVar;
        this.f6605t.addView(this.f6607v);
        b[] bVarArr = this.f6610y;
        if (bVarArr != null) {
            if (z5) {
                bVarArr[0].b(false);
                this.f6610y[1].b(true);
            } else {
                bVarArr[0].b(true);
                this.f6610y[1].b(false);
            }
        }
    }

    @Override // x0.b
    public void a(x0.c cVar) {
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.f6609x == i6) {
            return;
        }
        this.f6609x = i6;
        X0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6608w = extras.getLong("id") == 1;
        } else {
            this.f6608w = false;
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6603r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, this.f6608w ? "我的投注记录" : HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6606u = relativeLayoutN;
        if (this.f6608w) {
            relativeLayoutN.setOnClickListener(new a());
        } else {
            U0();
        }
        T0();
        X(this.f6603r, Color.parseColor("#888888"), 0.5f, 0, 0, 0);
        x0.a aVar = new x0.a(this);
        this.f6605t = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6603r.addView(this.f6605t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        Y0(false);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.View.t tVar = this.f6607v;
        if (tVar != null) {
            tVar.b();
        }
    }
}
