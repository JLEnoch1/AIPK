package com.secret.prettyhezi.share.digital;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.k;
import com.secret.prettyhezi.Registration.l;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class ChpV0sOD extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f9055r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f9057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f9058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    long f9059v = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            ChpV0sOD.this.N0(JDBFXN.class);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.share.digital.d f9061d;

        b(com.secret.prettyhezi.share.digital.d dVar) {
            this.f9061d = dVar;
        }

        @Override // g4.e
        public void a(View view) {
            ChpV0sOD.this.O0(TXtUFIZ.class, this.f9061d.id);
        }
    }

    class c extends t.g {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f9064a;

            a(long j6) {
                this.f9064a = j6;
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                ChpV0sOD chpV0sOD = ChpV0sOD.this;
                long j6 = this.f9064a;
                chpV0sOD.f9059v = j6;
                chpV0sOD.O0(TXtUFIZ.class, j6);
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.share.digital.c cVar = (com.secret.prettyhezi.share.digital.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.share.digital.c.class);
            if (cVar.code != 200) {
                d(cVar.err);
                return;
            }
            ChpV0sOD.this.X0(cVar.data);
            com.secret.prettyhezi.share.digital.d dVar = null;
            int i6 = 0;
            for (com.secret.prettyhezi.share.digital.d dVar2 : cVar.data) {
                if (dVar2.status == 0) {
                    i6++;
                    dVar = dVar2;
                }
            }
            ChpV0sOD.this.f9057t.setVisibility(i6 > 0 ? 8 : 0);
            if (dVar != null) {
                long j6 = dVar.id;
                ChpV0sOD chpV0sOD = ChpV0sOD.this;
                if (j6 != chpV0sOD.f9059v) {
                    chpV0sOD.E("有未支付的订单，请尽快支付", new a(j6), false);
                }
            }
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            ChpV0sOD.this.U0();
        }
    }

    class e implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f9067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f9068b;

        e(x xVar, EditText editText) {
            this.f9067a = xVar;
            this.f9068b = editText;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            ChpV0sOD chpV0sOD;
            String str;
            if (i6 == 0) {
                ChpV0sOD.this.j(this.f9067a);
                return;
            }
            String strTrim = this.f9068b.getText().toString().trim();
            if (strTrim.length() == 0) {
                chpV0sOD = ChpV0sOD.this;
                str = "请输入积分数目";
            } else {
                long j6 = Long.parseLong(strTrim);
                if (j6 >= 1 && j6 <= 1000) {
                    ChpV0sOD.this.j(this.f9067a);
                    ChpV0sOD.this.V0(j6 * 10000);
                    return;
                } else {
                    chpV0sOD = ChpV0sOD.this;
                    str = "请输入1到1000之间的数字";
                }
            }
            chpV0sOD.z(str);
        }
    }

    class f implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9070a;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                h hVar = (h) com.secret.prettyhezi.f.d(str, h.class);
                if (hVar.code != 200) {
                    f(hVar.err);
                    return;
                }
                ChpV0sOD chpV0sOD = ChpV0sOD.this;
                long j6 = hVar.data.id;
                chpV0sOD.f9059v = j6;
                chpV0sOD.O0(TXtUFIZ.class, j6);
            }
        }

        f(long j6) {
            this.f9070a = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            ChpV0sOD.this.J0();
            j.r(v.f7323a + "tron/json", new g(this.f9070a), true, new a(ChpV0sOD.this));
        }
    }

    static class g extends l {
        public long xd;

        public g(long j6) {
            super("c");
            this.xd = j6;
        }
    }

    static class h extends w {
        public com.secret.prettyhezi.share.digital.d data;

        h() {
        }
    }

    void T0() {
        TextView textViewC = g4.d.c(this, 16, -1, "TRC20-USDT兑换积分", 17);
        this.f9057t = textViewC;
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(38.0f));
        layoutParams.topMargin = g4.h.r(6.0f);
        layoutParams.bottomMargin = g4.h.r(12.0f);
        this.f9056s.addView(this.f9057t, layoutParams);
        this.f9057t.setOnClickListener(new d());
    }

    void U0() {
        x xVar = new x(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(g4.d.b(this, 18.0f, -16777216, "兑换积分数量"), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        EditText editText = new EditText(this);
        editText.setText("5");
        editText.setTextColor(-16777216);
        editText.setTextSize(18.0f);
        editText.setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        editText.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        editText.setGravity(16);
        editText.setInputType(2);
        com.secret.prettyhezi.controls.j.a(editText, 4, 2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(36.0f));
        int iR = g4.h.r(6.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        int iR2 = g4.h.r(10.0f);
        layoutParams.bottomMargin = iR2;
        layoutParams.topMargin = iR2;
        linearLayout2.addView(editText, layoutParams);
        linearLayout2.addView(g4.d.b(this, 18.0f, -16777216, "0000积分"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.c(this, 14, Color.parseColor("#333333"), "目前支持每次最少兑换1万，最多1000万", 3), new LinearLayout.LayoutParams(-2, -2));
        xVar.e(linearLayout);
        xVar.d(new String[]{t0(R.string.cancel), t0(R.string.ok)}, new e(xVar, editText));
        y(xVar, null, true);
    }

    void V0(long j6) {
        com.secret.prettyhezi.Device.a.b(this, new f(j6));
    }

    void W0() {
        j.r(v.f7323a + "tron/json", new k("b"), true, new c(this));
    }

    void X0(com.secret.prettyhezi.share.digital.d[] dVarArr) {
        this.f9058u.removeAllViews();
        if (dVarArr == null || dVarArr.length == 0) {
            return;
        }
        for (com.secret.prettyhezi.share.digital.d dVar : dVarArr) {
            com.secret.prettyhezi.share.digital.e eVar = new com.secret.prettyhezi.share.digital.e(this);
            eVar.b(dVar);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int iR = g4.h.r(4.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            this.f9058u.addView(eVar, layoutParams);
            if (dVar.status != -2) {
                eVar.setOnClickListener(new b(dVar));
            }
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f9055r = linearLayoutD0;
        O(linearLayoutD0, "TRC20-USDT兑换积分", "兑换说明", new a());
        LinearLayout linearLayoutE = e(this.f9055r);
        this.f9056s = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9056s.setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(20.0f));
        T0();
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9058u = linearLayout;
        linearLayout.setOrientation(1);
        this.f9056s.addView(this.f9058u, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        J0();
        W0();
    }
}
