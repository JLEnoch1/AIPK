package com.secret.prettyhezi.User;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.FCd0Bs2CH;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.User.Ticket.O3FiaPAJ;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class NWkqT extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7736r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f7737s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7738t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    EditText f7739u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f7740v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f7741w = g4.h.r(12.0f);

    class a extends e0 {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strTrim = NWkqT.this.f7739u.getText().toString().trim();
            NWkqT.this.f7740v.setVisibility((strTrim.length() <= 0 || strTrim.equals(MainApplication.f6868r.r().nickname)) ? 4 : 0);
        }
    }

    class b extends g4.e {

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
            public void a(IOException iOException) {
                super.a(iOException);
                NWkqT.this.l0();
            }

            @Override // com.secret.prettyhezi.t.g, com.secret.prettyhezi.j.e
            public void b(int i6) {
                super.b(i6);
                NWkqT.this.l0();
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
                if (pVar.code != 200) {
                    f(pVar.err);
                    return;
                }
                MainApplication.f6868r.A(pVar.data);
                ZIgnJ.N.f8280r.j();
                NWkqT nWkqT = NWkqT.this;
                nWkqT.I(nWkqT.t0(R.string.SaveSuccessfully));
                NWkqT.this.f7740v.setVisibility(4);
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            String strTrim = NWkqT.this.f7739u.getText().toString().trim();
            NWkqT.this.J0();
            v.A(strTrim, new a(NWkqT.this));
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            NWkqT.this.O0(FCd0Bs2CH.class, MainApplication.f());
        }
    }

    class d extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                NWkqT.this.N0(DkxXZP.class);
            }
        }

        d() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.Device.a.b(NWkqT.this, new a());
        }
    }

    class e extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                NWkqT.this.N0(BrmpD.class);
            }
        }

        e() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.Device.a.h();
            com.secret.prettyhezi.Device.a.c(NWkqT.this, "请输入旧支付密码", new a(), false);
        }
    }

    class f extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Class f7750d;

        f(Class cls) {
            this.f7750d = cls;
        }

        @Override // g4.e
        public void a(View view) {
            Class cls = this.f7750d;
            if ((cls == HRIkwzDBN.class || cls == O3FiaPAJ.class) && NWkqT.this.Y()) {
                return;
            }
            NWkqT.this.N0(this.f7750d);
        }
    }

    LinearLayout T0(String str) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, str);
        textViewB.setPadding(this.f7741w, 0, 0, 0);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
        return linearLayout;
    }

    TextView U0(String str, Class cls) {
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, str);
        textViewB.setPadding(this.f7741w, 0, 0, 0);
        textViewB.setGravity(19);
        textViewB.setBackgroundColor(Color.parseColor("#f0f0f0"));
        if (cls != null) {
            textViewB.setOnClickListener(new f(cls));
        }
        return textViewB;
    }

    void V0() {
        this.f7738t.removeAllViews();
        LinearLayout linearLayoutT0 = T0(t0(R.string.Account) + ":");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(10.0f);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        this.f7738t.addView(linearLayoutT0, layoutParams);
        linearLayoutT0.addView(g4.d.b(this, 14.0f, -16777216, MainApplication.f6868r.r().username), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayoutT02 = T0(t0(R.string.NickName) + "：");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = g4.h.r(10.0f);
        this.f7738t.addView(linearLayoutT02, layoutParams2);
        EditText editText = new EditText(this);
        this.f7739u = editText;
        editText.setBackground(Yclh4J3zF.h0(-1, 2.0f, -7829368, 0.5f));
        this.f7739u.setText(MainApplication.f6868r.r().nickname);
        this.f7739u.setGravity(16);
        this.f7739u.setTextSize(14.0f);
        this.f7739u.addTextChangedListener(new a());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(100.0f), g4.h.r(30.0f));
        this.f7739u.setPadding(g4.h.r(2.0f), 0, g4.h.r(2.0f), 0);
        linearLayoutT02.addView(this.f7739u, layoutParams3);
        TextView textViewB = g4.d.b(this, 16.0f, -1, t0(R.string.Save));
        this.f7740v = textViewB;
        textViewB.setGravity(17);
        this.f7740v.setBackground(g4.h.d(g4.h.b(-65536, 2.0f), g4.h.c(Color.parseColor("#aa000000"), 2.0f, -65536, 1.0f)));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(30.0f));
        layoutParams4.rightMargin = this.f7741w;
        linearLayoutT02.addView(new View(this), new LinearLayout.LayoutParams(0, g4.h.r(2.0f), 1.0f));
        linearLayoutT02.addView(this.f7740v, layoutParams4);
        this.f7740v.setVisibility(4);
        this.f7740v.setOnClickListener(new b());
        int iR = g4.h.r(10.0f);
        TextView textViewU0 = U0("我的主页", null);
        this.f7738t.addView(textViewU0, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        textViewU0.setOnClickListener(new c());
        TextView textViewU02 = U0(t0(R.string.ChangePassword), null);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, g4.h.r(36.0f));
        layoutParams5.topMargin = iR;
        this.f7738t.addView(textViewU02, layoutParams5);
        textViewU02.setOnClickListener(new d());
        TextView textViewU03 = U0("修改支付密码", null);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, g4.h.r(36.0f));
        layoutParams6.topMargin = iR;
        this.f7738t.addView(textViewU03, layoutParams6);
        textViewU03.setOnClickListener(new e());
        TextView textViewU04 = U0("收款方式", HRIkwzDBN.class);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, g4.h.r(36.0f));
        layoutParams7.topMargin = iR;
        this.f7738t.addView(textViewU04, layoutParams7);
        TextView textViewU05 = U0(t0(R.string.MyTickets), O3FiaPAJ.class);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, g4.h.r(36.0f));
        layoutParams8.topMargin = iR;
        this.f7738t.addView(textViewU05, layoutParams8);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7736r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f7737s = N(this.f7736r, t0(R.string.MyProfile));
        ScrollView scrollView = new ScrollView(this);
        this.f7736r.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7738t = linearLayout;
        linearLayout.setOrientation(1);
        this.f7738t.setGravity(1);
        this.f7738t.setPadding(0, 0, 0, g4.h.r(12.0f));
        scrollView.addView(this.f7738t, new ViewGroup.LayoutParams(-1, -2));
        V0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        V0();
    }
}
