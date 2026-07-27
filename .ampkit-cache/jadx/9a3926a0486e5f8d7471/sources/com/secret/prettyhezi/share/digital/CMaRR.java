package com.secret.prettyhezi.share.digital;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Registration.k;
import com.secret.prettyhezi.Registration.l;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class CMaRR extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9032r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9033s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9034t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    EditText f9035u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    EditText f9036v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f9037w;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            CMaRR.this.O0(JDBFXN.class, 1L);
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            char c6;
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code != 200) {
                d(gVar.err);
                return;
            }
            CMaRR.this.X0(gVar.data);
            com.secret.prettyhezi.share.digital.a[] aVarArr = gVar.data;
            int length = aVarArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    c6 = 0;
                    break;
                }
                int i7 = aVarArr[i6].status;
                c6 = 1;
                if (i7 == 0 || i7 == 1) {
                    break;
                } else {
                    i6++;
                }
            }
            CMaRR.this.f9034t.setVisibility(c6 > 0 ? 8 : 0);
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            CMaRR.this.U0();
        }
    }

    class d extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f9042b;

        d(String str, long j6) {
            this.f9041a = str;
            this.f9042b = j6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            CMaRR.this.V0(this.f9041a, this.f9042b);
        }
    }

    class e implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f9045b;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                if (zVar.code == 200) {
                    CMaRR.this.A("已提交申请");
                    CMaRR.this.W0();
                } else if (zVar.err.equals("TronAddressFormat")) {
                    CMaRR.this.z("请输入正确的TRC20-USDT地址");
                } else {
                    f(zVar.err);
                }
            }
        }

        e(String str, long j6) {
            this.f9044a = str;
            this.f9045b = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            CMaRR.this.J0();
            j.r(v.f7323a + "tron/json", new f(this.f9044a, this.f9045b), true, new a(CMaRR.this));
        }
    }

    static class f extends l {
        public String xg;
        public long xh;

        public f(String str, long j6) {
            super("g");
            this.xg = str;
            this.xh = j6;
        }
    }

    static class g extends w {
        public com.secret.prettyhezi.share.digital.a[] data;

        g() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9034t = linearLayout;
        linearLayout.setOrientation(1);
        this.f9034t.setGravity(1);
        this.f9033s.addView(this.f9034t, new LinearLayout.LayoutParams(-1, -2));
        EditText editText = new EditText(this);
        this.f9036v = editText;
        g4.d.d(editText, 14.0f, -16777216);
        this.f9036v.setHintTextColor(Color.parseColor("#666666"));
        this.f9036v.setHint("TRC20-USDT地址");
        this.f9036v.setBackground(h.c(-1, 5.0f, -16777216, 1.0f));
        this.f9036v.setPadding(h.r(6.0f), h.r(6.0f), 0, h.r(6.0f));
        com.secret.prettyhezi.controls.j.a(this.f9036v, 40, 7);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(320.0f), h.r(40.0f));
        layoutParams.topMargin = h.r(6.0f);
        this.f9034t.addView(this.f9036v, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(81);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = h.r(10.0f);
        layoutParams2.bottomMargin = h.r(6.0f);
        this.f9034t.addView(linearLayout2, layoutParams2);
        linearLayout2.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), "兑换数量:"), new LinearLayout.LayoutParams(-2, -2));
        EditText editText2 = new EditText(this);
        this.f9035u = editText2;
        g4.d.d(editText2, 16.0f, -16777216);
        this.f9035u.setText("1");
        this.f9035u.setBackground(h.c(-1, 5.0f, -16777216, 1.0f));
        this.f9035u.setPadding(h.r(5.0f), 0, h.r(5.0f), 0);
        this.f9035u.setGravity(17);
        this.f9035u.setInputType(2);
        com.secret.prettyhezi.controls.j.a(this.f9035u, 4, 2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h.r(40.0f), h.r(32.0f));
        int iR = h.r(6.0f);
        layoutParams3.rightMargin = iR;
        layoutParams3.leftMargin = iR;
        linearLayout2.addView(this.f9035u, layoutParams3);
        linearLayout2.addView(g4.d.b(this, 16.0f, -16777216, "00USDT"), new LinearLayout.LayoutParams(-2, -2));
        double d6 = MainApplication.f6868r.r().integral.all;
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#666666"), "当前积分:" + h.F(d6));
        long j6 = ((long) ((d6 / 100.0d) / 7.0d)) / 100;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.bottomMargin = h.r(12.0f);
        this.f9034t.addView(textViewB, layoutParams4);
        this.f9034t.addView(g4.d.c(this, 14, Color.parseColor("#333333"), "目前支持每次最少兑换100USDT，最多100000USDT", 17), new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(this, 16, -1, "兑换TRC20-USDT", 17);
        textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(h.r(200.0f), h.r(38.0f));
        layoutParams5.topMargin = h.r(10.0f);
        layoutParams5.bottomMargin = h.r(12.0f);
        this.f9034t.addView(textViewC, layoutParams5);
        textViewC.setOnClickListener(new c());
    }

    void U0() {
        String strTrim = this.f9036v.getText().toString().trim();
        if (strTrim.length() < 10) {
            z("请输入正确的TRC20-USDT地址");
            return;
        }
        String strTrim2 = this.f9035u.getText().toString().trim();
        if (strTrim2.isEmpty()) {
            z("请输入正确的USDT数量");
            return;
        }
        long j6 = Long.parseLong(strTrim2);
        if (j6 < 1 || j6 > 1000) {
            z("请输入1到1000之间的USDT数字");
            return;
        }
        long j7 = j6 * 100;
        if (6 * j7 * 100 > MainApplication.f6868r.r().integral.all) {
            z("当前积分不够兑换所需USDT");
            return;
        }
        C("确认兑换 " + j7 + " USDT?", new d(strTrim, j6), false);
    }

    void V0(String str, long j6) {
        com.secret.prettyhezi.Device.a.h();
        com.secret.prettyhezi.Device.a.b(this, new e(str, j6));
    }

    void W0() {
        J0();
        j.r(v.f7323a + "tron/json", new k("h"), true, new b(this));
    }

    void X0(com.secret.prettyhezi.share.digital.a[] aVarArr) {
        this.f9037w.removeAllViews();
        if (aVarArr == null || aVarArr.length == 0) {
            return;
        }
        for (com.secret.prettyhezi.share.digital.a aVar : aVarArr) {
            com.secret.prettyhezi.share.digital.b bVar = new com.secret.prettyhezi.share.digital.b(this, aVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iR = h.r(4.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            this.f9037w.addView(bVar, layoutParams);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f9032r = linearLayoutD0;
        O(linearLayoutD0, "兑换TRC20-USDT", "兑换说明", new a());
        LinearLayout linearLayoutE = e(this.f9032r);
        this.f9033s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9033s.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        T0();
        this.f9034t.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9037w = linearLayout;
        linearLayout.setOrientation(1);
        this.f9033s.addView(this.f9037w, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        W0();
    }
}
