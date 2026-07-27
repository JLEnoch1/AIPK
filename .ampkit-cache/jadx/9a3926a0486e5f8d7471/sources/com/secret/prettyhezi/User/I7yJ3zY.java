package com.secret.prettyhezi.User;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.o;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.a0;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.controls.v;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class I7yJ3zY extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v f7715u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f7716v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f7717w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String[] f7718x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextWatcher f7719y = new f();

    class a extends g4.e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.User.I7yJ3zY$a$a, reason: collision with other inner class name */
        class C0115a extends a0.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.User.I7yJ3zY$a$a$a, reason: collision with other inner class name */
            class C0116a extends Yclh4J3zF.s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f7722a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f7723b;

                /* JADX INFO: renamed from: com.secret.prettyhezi.User.I7yJ3zY$a$a$a$a, reason: collision with other inner class name */
                class C0117a implements a.g {
                    C0117a() {
                    }

                    @Override // com.secret.prettyhezi.Device.a.g
                    public void a(String str) {
                        C0116a c0116a = C0116a.this;
                        I7yJ3zY.this.X0(c0116a.f7722a, c0116a.f7723b);
                    }
                }

                C0116a(String str, String str2) {
                    this.f7722a = str;
                    this.f7723b = str2;
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    com.secret.prettyhezi.Device.a.h();
                    com.secret.prettyhezi.Device.a.b(I7yJ3zY.this, new C0117a());
                }
            }

            C0115a() {
            }

            @Override // com.secret.prettyhezi.controls.a0.f
            public void b(String str, String str2) {
                I7yJ3zY i7yJ3zY = I7yJ3zY.this;
                i7yJ3zY.C(i7yJ3zY.t0(R.string.sign_up_hint), new C0116a(str, str2), true);
            }
        }

        a() {
        }

        @Override // g4.e
        public void a(View view) {
            String strTrim = I7yJ3zY.this.f7714t.f8426c.getText().toString().trim();
            boolean z5 = false;
            int i6 = 0;
            while (true) {
                String[] strArr = I7yJ3zY.this.f7718x;
                if (i6 >= strArr.length) {
                    break;
                }
                if (strTrim.contains(strArr[i6].replace(k5.d.ANY_MARKER, HttpUrl.FRAGMENT_ENCODE_SET))) {
                    z5 = true;
                    break;
                }
                i6++;
            }
            I7yJ3zY i7yJ3zY = I7yJ3zY.this;
            if (z5) {
                i7yJ3zY.B(new C0115a());
            } else {
                i7yJ3zY.z("不能在此设备修改所填账号密码");
            }
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f7726a;

        b(String[] strArr) {
            this.f7726a = strArr;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            I7yJ3zY.this.finish();
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            I7yJ3zY.this.requestPermissions(this.f7726a, 1);
        }
    }

    class c implements com.secret.prettyhezi.e {
        c() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            I7yJ3zY.this.w0();
        }
    }

    class d extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                I7yJ3zY.this.w0();
            }
        }

        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.k kVar = (com.secret.prettyhezi.Server.k) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.k.class);
            if (kVar.code != 200) {
                f(kVar.err);
                return;
            }
            String[] strArr = kVar.data;
            if (strArr == null || strArr.length == 0) {
                I7yJ3zY.this.E("此设备没有绑定的账户", new a(), false);
                return;
            }
            I7yJ3zY.this.f7718x = strArr;
            String str2 = "请尝试设置这些账号的密码：" + kVar.data[0];
            for (int i6 = 1; i6 < kVar.data.length; i6++) {
                str2 = str2 + "," + kVar.data[i6];
            }
            I7yJ3zY.this.f7717w.setText(str2);
        }
    }

    class e extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7732c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (I7yJ3zY.this.isDestroyed()) {
                    return;
                }
                I7yJ3zY.this.N0(ZIgnJ.class);
                I7yJ3zY.this.finish();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Yclh4J3zF yclh4J3zF, String str, String str2) {
            super(yclh4J3zF);
            this.f7731b = str;
            this.f7732c = str2;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            I7yJ3zY i7yJ3zY;
            EditText editText;
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code == 200) {
                MainApplication.f6868r.A(pVar.data);
                g4.f.a().l(this.f7731b, this.f7732c, pVar.data.token);
                I7yJ3zY i7yJ3zY2 = I7yJ3zY.this;
                i7yJ3zY2.I(i7yJ3zY2.t0(R.string.SetupSuccess));
                I7yJ3zY.this.f7712r.postDelayed(new a(), 200L);
                return;
            }
            MainApplication.f6868r.A(null);
            String str2 = pVar.err;
            if (str2 != null) {
                if (str2.equals("NotFound")) {
                    I7yJ3zY i7yJ3zY3 = I7yJ3zY.this;
                    i7yJ3zY3.W0(i7yJ3zY3.f7714t.f8426c);
                    str2 = "账号不存在";
                } else {
                    if (str2.equals("InvalidAccount.Format")) {
                        i7yJ3zY = I7yJ3zY.this;
                        editText = i7yJ3zY.f7714t.f8426c;
                    } else if (str2.equals("InvalidPassword.Format")) {
                        i7yJ3zY = I7yJ3zY.this;
                        editText = i7yJ3zY.f7715u.f8594b;
                    }
                    i7yJ3zY.W0(editText);
                }
            }
            f(str2);
        }
    }

    class f extends e0 {
        f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            I7yJ3zY.this.Y0();
        }
    }

    void W0(EditText editText) {
        editText.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        editText.requestFocus();
    }

    void X0(String str, String str2) {
        String strTrim = this.f7714t.f8426c.getText().toString().trim();
        String strTrim2 = this.f7715u.f8594b.getText().toString().trim();
        J0();
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new o(strTrim, strTrim2, str, str2), false, new e(this, strTrim, strTrim2));
    }

    void Y0() {
        this.f7716v.setEnabled((this.f7714t.f8426c.getText().toString().trim().isEmpty() || this.f7715u.f8594b.getText().toString().trim().isEmpty()) ? false : true);
    }

    void Z0() {
        J0();
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new com.secret.prettyhezi.Registration.k("d"), false, new d(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7712r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        N(this.f7712r, t0(R.string.ChangePassword));
        LinearLayout linearLayoutE = e(this.f7712r);
        this.f7713s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        this.f7713s.setBackgroundColor(-1);
        this.f7717w = g4.d.a(this, 14.0f, -16777216);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(12.0f);
        this.f7713s.addView(this.f7717w, layoutParams);
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7714t = dVar;
        dVar.f8426c.setHint(t0(R.string.Account));
        com.secret.prettyhezi.controls.j.a(this.f7714t.f8426c, 32, 6);
        this.f7713s.addView(this.f7714t, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        v vVar = new v(this, 0);
        this.f7715u = vVar;
        vVar.f8594b.setHint(t0(R.string.NewPassword));
        this.f7715u.setMaxLength(32);
        this.f7715u.setHidden(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams2.topMargin = g4.h.r(10.0f);
        this.f7713s.addView(this.f7715u, layoutParams2);
        TextView textViewV = V(this.f7713s, t0(R.string.ChangePassword), 10, 0);
        this.f7716v = textViewV;
        textViewV.setEnabled(false);
        this.f7716v.setOnClickListener(new a());
        this.f7714t.f8426c.addTextChangedListener(this.f7719y);
        this.f7715u.f8594b.addTextChangedListener(this.f7719y);
        String[] strArrP = com.secret.prettyhezi.Device.a.p();
        if (q0(strArrP)) {
            Z0();
        } else {
            C("找回密码需要存储权限查看绑定信息", new b(strArrP), false);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (i6 != 1) {
            return;
        }
        if (!q0(com.secret.prettyhezi.Device.a.p())) {
            com.secret.prettyhezi.User.f.l(this, "无法获取存储权限，请在下次打开应用时允许，或在设置中打开该应用的权限", new c());
        } else {
            com.secret.prettyhezi.Device.a.e();
            Z0();
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.secret.prettyhezi.Device.a.h();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected void w0() {
        if (Yclh4J3zF.f8217n.size() == 1) {
            N0(CfTs9fWO.class);
            finish();
        } else {
            a0();
            N0(CfTs9fWO.class);
        }
    }
}
