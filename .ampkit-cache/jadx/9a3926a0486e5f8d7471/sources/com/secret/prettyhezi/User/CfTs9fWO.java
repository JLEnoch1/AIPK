package com.secret.prettyhezi.User;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.JQqz5C;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.a0;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.controls.v;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class CfTs9fWO extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v f7643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f7644v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextWatcher f7645w = new h();

    class a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7646a;

        a(Yclh4J3zF yclh4J3zF) {
            this.f7646a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f7646a.startActivity(new Intent(this.f7646a, (Class<?>) CfTs9fWO.class));
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            CfTs9fWO.this.N0(Erz2upqUN.class);
            CfTs9fWO.this.finish();
        }
    }

    class c extends g4.e {

        class a extends a0.f {
            a() {
            }

            @Override // com.secret.prettyhezi.controls.a0.f
            public void b(String str, String str2) {
                CfTs9fWO.this.W0(str, str2);
            }
        }

        c() {
        }

        @Override // g4.e
        public void a(View view) {
            CfTs9fWO cfTs9fWO = CfTs9fWO.this;
            cfTs9fWO.r0(cfTs9fWO.f7642t.f8426c);
            CfTs9fWO cfTs9fWO2 = CfTs9fWO.this;
            cfTs9fWO2.r0(cfTs9fWO2.f7643u.f8594b);
            CfTs9fWO.this.B(new a());
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            CfTs9fWO.this.N0(JQqz5C.class);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            CfTs9fWO.this.N0(I7yJ3zY.class);
            CfTs9fWO.this.finish();
        }
    }

    class f implements Runnable {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                CfTs9fWO.this.finish();
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CfTs9fWO cfTs9fWO = CfTs9fWO.this;
            cfTs9fWO.E(cfTs9fWO.t0(R.string.SignInNotAllowed), new a(), false);
        }
    }

    class g extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7655c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Yclh4J3zF yclh4J3zF, String str, String str2) {
            super(yclh4J3zF);
            this.f7654b = str;
            this.f7655c = str2;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                MainApplication.f6868r.A(null);
                f(pVar.err);
                return;
            }
            UytRUHE.V0();
            MainApplication.f6868r.A(pVar.data);
            g4.f.a().l(this.f7654b, this.f7655c, pVar.data.token);
            NbNhY.T0(null);
            com.secret.prettyhezi.Server.a0 a0VarR = MainApplication.f6868r.r();
            if (!a0VarR.payment_password && a0VarR.grade != 0) {
                BrmpD.T0(CfTs9fWO.this);
            } else {
                CfTs9fWO.this.N0(ZIgnJ.class);
                CfTs9fWO.this.finish();
            }
        }
    }

    class h extends e0 {
        h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CfTs9fWO.this.X0();
        }
    }

    public static void T0(String str) {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        if (yclh4J3zFJ == null) {
            return;
        }
        yclh4J3zFJ.D(str, new String[]{yclh4J3zFJ.t0(R.string.cancel), yclh4J3zFJ.t0(R.string.sign_in)}, new a(yclh4J3zFJ), true);
    }

    void W0(String str, String str2) {
        String strTrim = this.f7642t.f8426c.getText().toString().trim();
        String strTrim2 = this.f7643u.f8594b.getText().toString().trim();
        J0();
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new com.secret.prettyhezi.Registration.p(strTrim, strTrim2, str, str2), false, new g(this, strTrim, strTrim2));
    }

    void X0() {
        String strTrim = this.f7643u.f8594b.getText().toString().trim();
        this.f7644v.setEnabled((this.f7642t.f8426c.getText().toString().trim().isEmpty() || strTrim.isEmpty()) ? false : true);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7640r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        O(this.f7640r, t0(R.string.sign_in), t0(R.string.sign_up), new b());
        LinearLayout linearLayoutE = e(this.f7640r);
        this.f7641s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7642t = dVar;
        dVar.f8426c.setHint(t0(R.string.Account));
        this.f7641s.addView(this.f7642t, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        v vVar = new v(this, 0);
        this.f7643u = vVar;
        vVar.f8594b.setHint(t0(R.string.Password));
        this.f7643u.setMaxLength(32);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams.topMargin = g4.h.r(30.0f);
        this.f7641s.addView(this.f7643u, layoutParams);
        TextView textViewV = V(this.f7641s, t0(R.string.sign_in), 30, 0);
        this.f7644v = textViewV;
        textViewV.setEnabled(false);
        this.f7644v.setOnClickListener(new c());
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(30.0f);
        this.f7641s.addView(linearLayout, layoutParams2);
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#333333"), "留言反馈");
        textViewB.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        textViewB.setOnClickListener(new d());
        linearLayout.addView(new View(this), new LinearLayout.LayoutParams(0, 10, 1.0f));
        if (com.secret.prettyhezi.Device.a.i() != null) {
            TextView textViewB2 = g4.d.b(this, 14.0f, Color.parseColor("#333333"), t0(R.string.ForgetPassword) + "?");
            textViewB2.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
            linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
            textViewB2.setOnClickListener(new e());
        }
        this.f7642t.f8426c.addTextChangedListener(this.f7645w);
        this.f7643u.f8594b.addTextChangedListener(this.f7645w);
        String strF = g4.f.a().f();
        if (strF != null && !strF.isEmpty()) {
            this.f7642t.f8426c.setText(strF);
        }
        com.secret.prettyhezi.Device.a.h();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (MainApplication.f6868r.b()) {
            return;
        }
        this.f7640r.postDelayed(new f(), 200L);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected void w0() {
        m0();
    }
}
