package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class UQ71C extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.controls.d f7375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f7376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f7377u = 0;

    class a extends e0 {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            UQ71C.this.f7376t.setEnabled(UQ71C.this.f7375s.f8426c.getText().toString().trim().length() >= 2);
        }
    }

    class b extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                UQ71C.this.U0(false);
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.Device.a.b(UQ71C.this, new a());
        }
    }

    class c extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7381b;

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                UQ71C.this.U0(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Yclh4J3zF yclh4J3zF, boolean z5) {
            super(yclh4J3zF);
            this.f7381b = z5;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.b bVar = (com.secret.prettyhezi.Server.b) f.d(str, com.secret.prettyhezi.Server.b.class);
            if (bVar.code == 200) {
                MainApplication.f6868r.r().count.box++;
                if (this.f7381b) {
                    MainApplication.f6868r.r().integral.all -= UQ71C.this.f7377u;
                }
                ZIgnJ.N.f8280r.j();
                ZIgnJ.N.f8280r.i();
                MainApplication.f6868r.x();
                View viewS0 = ZIgnJ.N.S0();
                if (viewS0 instanceof com.secret.prettyhezi.View.f) {
                    ((com.secret.prettyhezi.View.f) viewS0).y(bVar.data);
                }
                UQ71C.this.finish();
                return;
            }
            if (!bVar.err.equals("BoxIsMax")) {
                f(bVar.err);
                return;
            }
            UQ71C.this.D("已超过免费创建限额，需要" + UQ71C.this.f7377u + "积分创建", new String[]{UQ71C.this.t0(R.string.cancel), UQ71C.this.f7377u + "积分创建"}, new a(), false);
        }
    }

    static class d extends v.f {
        public boolean buy;
        public String name;

        public d(String str, boolean z5) {
            this.name = str;
            this.buy = z5;
        }
    }

    void T0() {
        String[] strArrSplit = MainApplication.f6868r.k().sys.max_box.split("\\|");
        if (strArrSplit.length == 2) {
            int i6 = Integer.parseInt(strArrSplit[0]);
            this.f7377u = Long.parseLong(strArrSplit[1]);
            TextView textViewC = g4.d.c(this, 12, -65536, "可以免费创建" + i6 + "个盒子，超额后需要花费" + this.f7377u + "积分创建盒子", 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = g4.h.r(20.0f);
            layoutParams.bottomMargin = g4.h.r(20.0f);
            this.f7374r.addView(textViewC, layoutParams);
        }
    }

    void U0(boolean z5) {
        J0();
        j.r(com.secret.prettyhezi.Server.v.f7323a + com.secret.prettyhezi.Server.v.a(), new d(this.f7375s.f8426c.getText().toString().trim(), z5), true, new c(this, z5));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        linearLayoutD0.setBackgroundColor(-1);
        N(linearLayoutD0, t0(R.string.add_box));
        this.f7374r = e(linearLayoutD0);
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#666666"), "\t\t\t\t" + t0(R.string.add_box_hint));
        textViewB.setPadding(g4.h.r(20.0f), g4.h.r(12.0f), g4.h.r(20.0f), 0);
        textViewB.setLineSpacing((float) g4.h.r(4.0f), 1.0f);
        this.f7374r.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7375s = dVar;
        dVar.f8426c.setHint(t0(R.string.BoxName));
        com.secret.prettyhezi.controls.j.a(this.f7375s.f8426c, 10, 7);
        this.f7375s.f8426c.addTextChangedListener(new a());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams.topMargin = g4.h.r(30.0f);
        int iR = g4.h.r(20.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        this.f7374r.addView(this.f7375s, layoutParams);
        TextView textViewV = V(this.f7374r, t0(R.string.Create), 20, 20);
        this.f7376t = textViewV;
        textViewV.setEnabled(false);
        this.f7376t.setOnClickListener(new b());
        T0();
    }
}
