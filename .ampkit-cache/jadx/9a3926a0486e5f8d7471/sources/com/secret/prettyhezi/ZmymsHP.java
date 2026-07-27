package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import c.abc;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.controls.PullToRefresh.f;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class ZmymsHP extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.controls.PullToRefresh.i f8316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f8317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int[] f8318u = {1, 2};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String[] f8319v = {"积分", "注册码"};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f8320w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.View.n f8321x;

    class a implements n.b {
        a() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            ZmymsHP zmymsHP = ZmymsHP.this;
            zmymsHP.f8320w = i6;
            zmymsHP.f8316s.p(true, 0L);
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            ZmymsHP.this.f8316s.p(true, 0L);
        }
    }

    class b extends f.h {
        b() {
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.f.h
        public void a(com.secret.prettyhezi.controls.PullToRefresh.f fVar) {
            super.a(fVar);
            ZmymsHP.this.T0();
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void d(String str) {
            super.d(str);
            ZmymsHP.this.f8316s.z();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            ZmymsHP.this.f8316s.z();
            ZmymsHP.this.f8317t.removeAllViews();
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                f(cVar.err);
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr = cVar.data;
            if (bVarArr == null || bVarArr.length == 0) {
                ZmymsHP.this.U0();
                return;
            }
            for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
                com.secret.prettyhezi.View.u eVar = ZmymsHP.this.f8320w == 0 ? new com.secret.prettyhezi.ScoreExchange.e(ZmymsHP.this) : new com.secret.prettyhezi.Registration.a(ZmymsHP.this);
                eVar.b(bVar);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, eVar.getItemHeight());
                layoutParams.topMargin = g4.h.r(6.0f);
                ZmymsHP.this.f8317t.addView(eVar, layoutParams);
            }
        }
    }

    void T0() {
        j.m(com.secret.prettyhezi.Server.v.f7323a + "appeal/c2c/json?t=" + this.f8318u[this.f8320w], new c(this));
    }

    void U0() {
        this.f8317t.addView(g4.d.c(this, 18, -16777216, t0(R.string.no_data), 17), new LinearLayout.LayoutParams(-1, g4.h.r(120.0f)));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f8315r = linearLayoutD0;
        N(linearLayoutD0, abc.ams("s11"));
        this.f8321x = new com.secret.prettyhezi.View.n(this, this.f8319v, new a());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(1.0f);
        this.f8315r.addView(this.f8321x, layoutParams);
        com.secret.prettyhezi.controls.PullToRefresh.i iVar = new com.secret.prettyhezi.controls.PullToRefresh.i(this);
        this.f8316s = iVar;
        iVar.setScrollBarSize(0);
        this.f8315r.addView(this.f8316s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f8317t = linearLayout;
        linearLayout.setOrientation(1);
        this.f8317t.setPadding(0, 0, 0, g4.h.r(20.0f));
        this.f8316s.setOnRefreshListener(new b());
        ((ScrollView) this.f8316s.getRefreshableView()).addView(this.f8317t, new LinearLayout.LayoutParams(-1, -2));
        this.f8317t.setGravity(1);
        this.f8317t.setPadding(0, 0, 0, g4.h.r(20.0f));
        this.f8317t.setBackgroundColor(Color.parseColor("#f0f0f0"));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f8320w == -1) {
            this.f8321x.setCurrentTab(0);
        } else {
            this.f8316s.p(true, 0L);
        }
    }
}
