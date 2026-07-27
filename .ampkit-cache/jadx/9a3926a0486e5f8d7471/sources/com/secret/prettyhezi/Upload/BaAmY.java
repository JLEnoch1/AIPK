package com.secret.prettyhezi.Upload;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.EkHbSOqG;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Upload.k;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BaAmY extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f7397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f7398s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    long f7399t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7400u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7401v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f7402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.controls.c[] f7403x;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k.a[] f7404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7405e;

        a(k.a[] aVarArr, int i6) {
            this.f7404d = aVarArr;
            this.f7405e = i6;
        }

        @Override // g4.e
        protected void a(View view) {
            view.setSelected(true);
            for (int i6 = 0; i6 < this.f7404d.length; i6++) {
                if (i6 != this.f7405e) {
                    BaAmY.this.f7403x[i6].setSelected(false);
                }
            }
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                double d6 = MainApplication.f6868r.r().integral.all;
                BaAmY baAmY = BaAmY.this;
                if (d6 < 20.0d) {
                    baAmY.E("积分不够", null, true);
                } else {
                    baAmY.T0();
                }
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            int iU0 = BaAmY.this.U0();
            if (iU0 == 0) {
                BaAmY.this.E("请选择举报原因", null, false);
            } else if (iU0 == 15) {
                BaAmY.this.E("最多只能选三项", null, false);
            } else {
                BaAmY baAmY = BaAmY.this;
                baAmY.D("举报将会扣除20积分作为保证金，举报被通过，返还保证金并奖励10积分，举报不通过，不会返还保证金", new String[]{baAmY.t0(R.string.cancel), BaAmY.this.t0(R.string.report)}, new a(), true);
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            BaAmY.this.finish();
        }
    }

    class d extends t.g {
        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.b bVar = (k.b) com.secret.prettyhezi.f.d(str, k.b.class);
            if (bVar.code != 200) {
                f(bVar.err);
            } else {
                k.c(BaAmY.this.f7397r, bVar.data);
                BaAmY.this.V0(bVar.data);
            }
        }
    }

    class e implements t.f {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainApplication.f6868r.r().integral.all -= 20.0d;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
                Yclh4J3zF yclh4J3zFY0 = BaAmY.this.y0();
                if (yclh4J3zFY0 != null && (yclh4J3zFY0 instanceof EkHbSOqG)) {
                    ((EkHbSOqG) yclh4J3zFY0).j1();
                }
                BaAmY.this.finish();
            }
        }

        e() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            BaAmY.this.f7400u.postDelayed(new a(), 500L);
        }
    }

    void T0() {
        J0();
        i iVar = new i();
        iVar.id = this.f7398s;
        iVar.f7614t = this.f7397r;
        new ArrayList();
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.controls.c[] cVarArr = this.f7403x;
            if (i6 >= cVarArr.length) {
                com.secret.prettyhezi.j.r(v.f7323a + "report/post/json", iVar, true, new t.e(this, new e()));
                return;
            }
            com.secret.prettyhezi.controls.c cVar = cVarArr[i6];
            if (cVar != null && cVar.isSelected()) {
                iVar.rid = ((k.a) this.f7403x[i6].getTag()).id;
            }
            i6++;
        }
    }

    int U0() {
        int i6 = 0;
        if (this.f7403x == null) {
            return 0;
        }
        int i7 = 0;
        while (true) {
            com.secret.prettyhezi.controls.c[] cVarArr = this.f7403x;
            if (i6 >= cVarArr.length) {
                return i7;
            }
            com.secret.prettyhezi.controls.c cVar = cVarArr[i6];
            if (cVar != null && cVar.isSelected()) {
                i7 += 1 << i6;
            }
            i6++;
        }
    }

    void V0(k.a[] aVarArr) {
        this.f7402w.removeAllViews();
        this.f7403x = new com.secret.prettyhezi.controls.c[aVarArr.length];
        for (int i6 = 0; i6 < aVarArr.length; i6++) {
            k.a aVar = aVarArr[i6];
            if (aVar.enable_at <= this.f7399t) {
                this.f7403x[i6] = new com.secret.prettyhezi.controls.c(this, R.drawable.gesture_normal_green, R.drawable.gesture_pressed_green, 24, aVarArr[i6].name);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                int iR = g4.h.r(6.0f);
                layoutParams.bottomMargin = iR;
                layoutParams.topMargin = iR;
                this.f7402w.addView(this.f7403x[i6], layoutParams);
                this.f7403x[i6].setTag(aVar);
                this.f7403x[i6].setOnClickListener(new a(aVarArr, i6));
            }
        }
    }

    void W0() {
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "report/json?t=" + this.f7397r, true, new d(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7397r = extras.getInt("type");
            this.f7398s = extras.getLong("id");
            this.f7399t = extras.getLong("extra");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7400u = linearLayoutD0;
        N(linearLayoutD0, "举报有奖");
        LinearLayout linearLayoutE = e(this.f7400u);
        this.f7401v = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        int i6 = this.f7397r;
        this.f7401v.addView(g4.d.c(this, 16, -16777216, ((i6 == 2 || i6 == 5) ? "视频" : "图片") + "内容，标题或简介包含以下信息：", 3), new LinearLayout.LayoutParams(-2, g4.h.r(30.0f)));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7402w = linearLayout;
        linearLayout.setOrientation(1);
        this.f7401v.addView(this.f7402w, new LinearLayout.LayoutParams(-1, -2));
        k.a[] aVarArrB = k.b(this.f7397r);
        if (aVarArrB == null) {
            W0();
        } else {
            V0(aVarArrB);
        }
        TextView textViewB = g4.d.b(this, 14.0f, -65536, "举报将会扣除20积分作为保证金，举报被通过，返还保证金并奖励10积分，举报不通过，不会返还保证金");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        this.f7401v.addView(textViewB, layoutParams);
        V(this.f7401v, t0(R.string.report), 20, 30).setOnClickListener(new b());
        V(this.f7401v, t0(R.string.cancel), 20, 30).setOnClickListener(new c());
    }
}
