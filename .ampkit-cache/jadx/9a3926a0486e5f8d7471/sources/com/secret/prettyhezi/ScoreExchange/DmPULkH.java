package com.secret.prettyhezi.ScoreExchange;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.ScoreExchange.f;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.i;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.message.LN8s2nY;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class DmPULkH extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7221r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7222s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f7223t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String[] f7224u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String[] f7225v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    n f7226w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f7227x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f7228y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.ScoreExchange.b f7229z = null;
    int A = 0;
    public long B = -1;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            DmPULkH.this.N0(RJ94ToSQ.class);
        }
    }

    class b implements com.secret.prettyhezi.e {
        b() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            DmPULkH.this.U0();
        }
    }

    class c implements n.b {
        c() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            String str;
            g.d dVar = MainApplication.f6868r.k().sys;
            if (i6 != 0) {
                DmPULkH dmPULkH = DmPULkH.this;
                if (dmPULkH.f7229z != null || dmPULkH.A >= dVar.mboptb) {
                    dmPULkH.f7226w.setCurrentTab(0);
                    DmPULkH dmPULkH2 = DmPULkH.this;
                    if (dmPULkH2.f7229z != null) {
                        str = "你有未支付的单，请与卖家及时沟通";
                    } else {
                        str = "你有" + DmPULkH.this.A + "个未完成的订单，请与卖家及时沟通";
                    }
                    dmPULkH2.q(str);
                    return;
                }
            }
            DmPULkH dmPULkH3 = DmPULkH.this;
            if (dmPULkH3.f7227x != i6) {
                dmPULkH3.W0(i6);
                DmPULkH.this.f7227x = i6;
            }
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            ((ScrollView) DmPULkH.this.f7222s.getParent()).scrollTo(0, 0);
        }
    }

    class d extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7233b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7233b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr;
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                d(cVar.err);
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr2 = cVar.data;
            if (bVarArr2 == null || bVarArr2.length <= 0) {
                DmPULkH.this.f7222s.addView(g4.d.c(DmPULkH.this, 16, -16777216, this.f7233b == 0 ? "您没有任何订单" : "暂时没有卖单，请稍候...", 17), new LinearLayout.LayoutParams(-1, h.r(100.0f)));
            } else {
                int i6 = 0;
                while (true) {
                    bVarArr = cVar.data;
                    if (i6 >= bVarArr.length) {
                        break;
                    }
                    if (i6 != 0) {
                        DmPULkH dmPULkH = DmPULkH.this;
                        dmPULkH.X(dmPULkH.f7222s, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
                    }
                    e eVar = new e(DmPULkH.this, cVar.data[i6]);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, eVar.getItemHeight());
                    layoutParams.topMargin = h.r(4.0f);
                    DmPULkH.this.f7222s.addView(eVar, layoutParams);
                    i6++;
                }
                if (this.f7233b == 0) {
                    DmPULkH dmPULkH2 = DmPULkH.this;
                    dmPULkH2.A = 0;
                    dmPULkH2.f7229z = null;
                    for (com.secret.prettyhezi.ScoreExchange.b bVar : bVarArr) {
                        int i7 = bVar.status;
                        if (i7 == 1) {
                            DmPULkH dmPULkH3 = DmPULkH.this;
                            dmPULkH3.f7229z = bVar;
                            long j6 = dmPULkH3.B;
                            if (j6 >= 0 && bVar.id == j6) {
                                dmPULkH3.B = -1L;
                                LN8s2nY.U0(dmPULkH3, 1, bVar.chat_id, bVar);
                            }
                        } else if (i7 == 2 || i7 == 4) {
                            DmPULkH.this.A++;
                        }
                    }
                }
            }
            DmPULkH dmPULkH4 = DmPULkH.this;
            if (dmPULkH4.f7223t) {
                dmPULkH4.f7223t = false;
                if (dmPULkH4.A == 0 && dmPULkH4.f7229z == null) {
                    dmPULkH4.f7226w.setCurrentTab(1);
                } else {
                    i.f8614j.g(0);
                }
            }
            if (this.f7233b == 0) {
                DmPULkH dmPULkH5 = DmPULkH.this;
                if (dmPULkH5.f7229z != null || dmPULkH5.A > 0) {
                    TextView textViewC = g4.d.c(dmPULkH5, 16, -65536, "您有未完成的买单，请与卖家及时沟通", 17);
                    textViewC.setBackgroundColor(Color.parseColor("#f0f0f0"));
                    DmPULkH.this.f7222s.addView(textViewC, 0, new LinearLayout.LayoutParams(-1, h.r(60.0f)));
                }
            }
        }
    }

    public void T0() {
        if (M0() || this.f7222s == null || System.currentTimeMillis() - this.f7228y < 1000) {
            return;
        }
        this.f7228y = System.currentTimeMillis();
        this.f7222s.removeAllViews();
        this.f7229z = null;
        this.A = 0;
        if (this.f7227x == 0) {
            W0(0);
        } else {
            this.f7226w.setCurrentTab(0);
        }
    }

    void U0() {
        V0();
        LinearLayout linearLayoutE = e(this.f7221r);
        this.f7222s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7222s.setBackgroundColor(-1);
        W0(this.f7227x);
    }

    void V0() {
        f.d[] dVarArr = f.f7289a.types;
        String[] strArr = new String[dVarArr.length + 1];
        this.f7224u = strArr;
        String[] strArr2 = new String[strArr.length];
        this.f7225v = strArr2;
        strArr[0] = "我的";
        strArr2[0] = "transaction/buyer/json";
        int i6 = 0;
        while (i6 < dVarArr.length) {
            int i7 = i6 + 1;
            this.f7224u[i7] = dVarArr[i6].amount + "区";
            this.f7225v[i7] = "transaction/json?t=" + dVarArr[i6].id;
            i6 = i7;
        }
        this.f7226w = new n(this, this.f7224u, new c());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, h.r(42.0f));
        layoutParams.topMargin = h.r(1.0f);
        this.f7221r.addView(this.f7226w, layoutParams);
        this.f7226w.setCurrentTab(0);
    }

    void W0(int i6) {
        this.f7222s.removeAllViews();
        J0();
        j.o(v.f7323a + this.f7225v[i6], true, new d(this, i6));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7221r = linearLayoutD0;
        this.f7223t = true;
        O(linearLayoutD0, "买积分", "帮助", new a());
        f.a(this, new b());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f7226w == null) {
            return;
        }
        this.f7228y = System.currentTimeMillis();
        if (M0()) {
            return;
        }
        W0(this.f7227x);
    }
}
