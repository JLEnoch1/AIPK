package com.secret.prettyhezi.User;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.r;
import com.secret.prettyhezi.Server.p;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.a0;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.controls.v;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class Erz2upqUN extends QxCkV {
    private TextView A;
    private TextView B;
    TextView D;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7681s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7683u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7684v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private v f7685w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LinearLayout f7686x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7687y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.secret.prettyhezi.controls.d f7688z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f7682t = null;
    String C = null;
    TextWatcher E = new i();

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Erz2upqUN.this.N0(CfTs9fWO.class);
            Erz2upqUN.this.finish();
        }
    }

    class b extends g4.e {

        class a extends a0.f {

            /* JADX INFO: renamed from: com.secret.prettyhezi.User.Erz2upqUN$b$a$a, reason: collision with other inner class name */
            class C0114a extends Yclh4J3zF.s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ String f7692a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f7693b;

                C0114a(String str, String str2) {
                    this.f7692a = str;
                    this.f7693b = str2;
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    Erz2upqUN.this.g1(this.f7692a, this.f7693b);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.controls.a0.f
            public void b(String str, String str2) {
                Erz2upqUN erz2upqUN = Erz2upqUN.this;
                erz2upqUN.C(erz2upqUN.t0(R.string.sign_up_hint), new C0114a(str, str2), true);
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            Erz2upqUN.this.c1();
            String strTrim = Erz2upqUN.this.f7685w.f8594b.getText().toString().trim();
            if (strTrim.length() < 6 || strTrim.length() > 16) {
                Erz2upqUN erz2upqUN = Erz2upqUN.this;
                erz2upqUN.z(erz2upqUN.t0(R.string.PasswordHint));
                Erz2upqUN.this.f7685w.f8594b.requestFocus();
                return;
            }
            String strTrim2 = Erz2upqUN.this.f7687y.f8426c.getText().toString().trim();
            if (strTrim2.length() > 0 && strTrim2.length() < 6) {
                Erz2upqUN.this.z(com.secret.prettyhezi.c.b("RegistrationCode.Format"));
                Erz2upqUN.this.f7687y.f8426c.requestFocus();
                return;
            }
            String strTrim3 = Erz2upqUN.this.f7688z.f8426c.getText().toString().trim();
            if (strTrim3.length() <= 0 || strTrim3.length() >= 5) {
                Erz2upqUN.this.B(new a());
            } else {
                Erz2upqUN.this.z("邀请码不存在");
                Erz2upqUN.this.f7688z.f8426c.requestFocus();
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            Erz2upqUN erz2upqUN = Erz2upqUN.this;
            erz2upqUN.f1(erz2upqUN.f7681s);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Erz2upqUN.this.a1();
        }
    }

    class e implements Runnable {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Erz2upqUN.this.finish();
            }
        }

        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Erz2upqUN erz2upqUN = Erz2upqUN.this;
            erz2upqUN.E(erz2upqUN.t0(R.string.SignUpNotAllowed), new a(), false);
        }
    }

    class f implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String[] f7702d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MainApplication.f6868r.r().grade > 0) {
                    BrmpD.T0(Erz2upqUN.this);
                } else {
                    Erz2upqUN.this.N0(ZIgnJ.class);
                    Erz2upqUN.this.finish();
                }
            }
        }

        f(x xVar, String str, String str2, String[] strArr) {
            this.f7699a = xVar;
            this.f7700b = str;
            this.f7701c = str2;
            this.f7702d = strArr;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (Erz2upqUN.this.j(this.f7699a)) {
                Paint paint = new Paint();
                paint.setColor(Color.parseColor("#000000"));
                paint.setTextSize(48.0f);
                paint.setAntiAlias(true);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(480, 400, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawText(this.f7700b, 100.0f, 80.0f, paint);
                canvas.drawText(this.f7701c, 100.0f, 160.0f, paint);
                paint.setColor(Color.parseColor("#0000ff"));
                paint.setTextSize(60.0f);
                canvas.drawText("BeautyBox", 100.0f, 330.0f, paint);
                Erz2upqUN.this.l(bitmapCreateBitmap, "你的照片已保存");
                Erz2upqUN.this.B.setEnabled(false);
                Erz2upqUN.this.f7680r.postDelayed(new a(), Erz2upqUN.this.q0(this.f7702d) ? 1000L : 5000L);
            }
        }
    }

    class g extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7706c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Yclh4J3zF yclh4J3zF, String str, String str2) {
            super(yclh4J3zF);
            this.f7705b = str;
            this.f7706c = str2;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            Erz2upqUN erz2upqUN;
            EditText editText;
            com.secret.prettyhezi.controls.d dVar;
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code == 200) {
                UytRUHE.V0();
                MainApplication.f6868r.A(pVar.data);
                g4.f.a().l(this.f7705b, this.f7706c, pVar.data.token);
                Erz2upqUN.this.j1(this.f7705b, this.f7706c);
                return;
            }
            MainApplication.f6868r.A(null);
            String str2 = pVar.err;
            if (str2 != null) {
                if (str2.equals("InvalidAccount.Format")) {
                    erz2upqUN = Erz2upqUN.this;
                    dVar = erz2upqUN.f7683u;
                } else if (str2.equals("InvalidAccount.Used")) {
                    Erz2upqUN.this.f7683u.f8426c.requestFocus();
                } else if (str2.equals("InvalidNickname.Format")) {
                    erz2upqUN = Erz2upqUN.this;
                    dVar = erz2upqUN.f7684v;
                } else if (str2.equals("InvalidPassword.Format")) {
                    erz2upqUN = Erz2upqUN.this;
                    editText = erz2upqUN.f7685w.f8594b;
                    erz2upqUN.Z0(editText);
                } else if (str2.equals("RegistrationCode.Format")) {
                    Erz2upqUN erz2upqUN2 = Erz2upqUN.this;
                    erz2upqUN2.Z0(erz2upqUN2.f7687y.f8426c);
                    Erz2upqUN.this.f7687y.f8426c.setEnabled(true);
                }
                editText = dVar.f8426c;
                erz2upqUN.Z0(editText);
            }
            if (str2.equals("InvalidAccount.Used")) {
                Erz2upqUN.this.E(com.secret.prettyhezi.c.b(str2), null, false);
            } else {
                f(str2);
            }
        }
    }

    class h extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7708b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Yclh4J3zF yclh4J3zF, String str) {
            super(yclh4J3zF);
            this.f7708b = str;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k kVar = (k) com.secret.prettyhezi.f.d(str, k.class);
            if (kVar.code == 200 && kVar.data) {
                Erz2upqUN.this.i1(this.f7708b);
            }
        }
    }

    class i extends e0 {
        i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Erz2upqUN.this.h1();
        }
    }

    static class j extends com.secret.prettyhezi.Registration.k {
        public String xk;

        public j(String str) {
            super("f");
            this.xk = str;
        }
    }

    static class k extends w {
        public boolean data;

        k() {
        }
    }

    public static boolean e1(String str) {
        return str != null && str.length() >= 5 && str.length() <= 7;
    }

    void Z0(EditText editText) {
        editText.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        editText.requestFocus();
    }

    boolean a1() {
        String strM = Yclh4J3zF.m();
        if (!e1(strM)) {
            return false;
        }
        k1(strM);
        return true;
    }

    t.g b1(String str, String str2) {
        return new g(this, str, str2);
    }

    void c1() {
        r0(this.f7683u.f8426c);
        r0(this.f7684v.f8426c);
        r0(this.f7685w.f8594b);
        r0(this.f7687y.f8426c);
        r0(this.f7688z.f8426c);
    }

    void d1() {
        String strI = g4.f.a().i("inviteCode", HttpUrl.FRAGMENT_ENCODE_SET);
        if (e1(strI)) {
            i1(strI);
            return;
        }
        this.f7683u.f8426c.requestFocus();
        if (a1()) {
            return;
        }
        this.f7683u.postDelayed(new d(), 100L);
    }

    void f1(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        k(bitmapCreateBitmap);
    }

    void g1(String str, String str2) {
        String strTrim = this.f7683u.f8426c.getText().toString().trim();
        String strTrim2 = this.f7684v.f8426c.getText().toString().trim();
        String strTrim3 = this.f7687y.f8426c.getText().toString().trim();
        String strTrim4 = this.f7685w.f8594b.getText().toString().trim();
        String str3 = this.C;
        String strTrim5 = (str3 == null || str3.length() <= 0) ? this.f7688z.f8426c.getText().toString().trim() : this.C;
        J0();
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new r(strTrim, strTrim4, strTrim2, strTrim3, strTrim5, str, str2), false, b1(strTrim, strTrim4));
    }

    void h1() {
        boolean z5 = (this.f7683u.f8426c.getText().toString().trim().isEmpty() || this.f7684v.f8426c.getText().toString().trim().isEmpty() || this.f7685w.f8594b.getText().toString().trim().isEmpty()) ? false : true;
        this.B.setEnabled(z5);
        this.D.setEnabled(z5);
    }

    void i1(String str) {
        this.C = str;
        this.A.setVisibility(0);
        this.A.setText("邀请码：" + str);
        this.f7688z.setVisibility(8);
    }

    void j1(String str, String str2) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        TextView textViewC = g4.d.c(this, 16, -16777216, str, 17);
        TextView textViewC2 = g4.d.c(this, 16, -16777216, str2, 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, g4.h.r(40.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, g4.h.r(40.0f));
        linearLayout.addView(textViewC, layoutParams);
        linearLayout.addView(textViewC2, layoutParams2);
        TextView textViewC3 = g4.d.c(this, 20, -16776961, "BeautyBox", 17);
        linearLayout.addView(textViewC3, new LinearLayout.LayoutParams(-2, g4.h.r(60.0f)));
        textViewC3.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC4 = g4.d.c(this, 14, Color.parseColor("#333333"), "请注意保存好你的账号密码照片，点击确认，将会保存你的账号密码图片到相册", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = g4.h.r(20.0f);
        linearLayout2.addView(textViewC4, layoutParams3);
        x xVar = new x(this);
        xVar.e(linearLayout2);
        xVar.d(new String[]{t0(R.string.ok)}, new f(xVar, str, str2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}));
        y(xVar, null, false);
    }

    void k1(String str) {
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "auth/json", new j(str), false, new h(this, str));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7680r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        O(this.f7680r, t0(R.string.sign_up), t0(R.string.sign_in), new a());
        LinearLayout linearLayoutE = e(this.f7680r);
        this.f7681s = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        this.f7681s.setBackgroundColor(-1);
        TextView textViewB = g4.d.b(this, 14.0f, Color.parseColor("#f00000"), "\t\t\t\t" + t0(R.string.sign_up_hint));
        this.f7682t = textViewB;
        textViewB.setLineSpacing((float) g4.h.r(4.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        this.f7681s.addView(this.f7682t, layoutParams);
        com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7683u = dVar;
        dVar.f8426c.setHint(t0(R.string.AccountHint));
        com.secret.prettyhezi.controls.j.a(this.f7683u.f8426c, 32, 6);
        this.f7681s.addView(this.f7683u, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        com.secret.prettyhezi.controls.d dVar2 = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7684v = dVar2;
        dVar2.f8426c.setHint(t0(R.string.NickNameHint));
        this.f7684v.setMaxLength(10);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams2.topMargin = g4.h.r(10.0f);
        this.f7681s.addView(this.f7684v, layoutParams2);
        v vVar = new v(this, 0);
        this.f7685w = vVar;
        vVar.f8594b.setHint(t0(R.string.PasswordHint));
        this.f7685w.setMaxLength(32);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams3.topMargin = g4.h.r(10.0f);
        this.f7681s.addView(this.f7685w, layoutParams3);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7686x = linearLayout;
        linearLayout.setOrientation(0);
        this.f7686x.setGravity(16);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = g4.h.r(10.0f);
        this.f7681s.addView(this.f7686x, layoutParams4);
        com.secret.prettyhezi.controls.d dVar3 = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7687y = dVar3;
        dVar3.f8426c.setHint(t0(R.string.RegistrationCode));
        com.secret.prettyhezi.controls.j.a(this.f7687y.f8426c, 8, 6);
        this.f7686x.addView(this.f7687y, new LinearLayout.LayoutParams(0, g4.h.r(48.0f), 1.0f));
        TextView textViewB2 = g4.d.b(this, 12.0f, -65536, "* 有邀请码的用户可以免费观看部分短视频 *");
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = g4.h.r(10.0f);
        this.f7681s.addView(textViewB2, layoutParams5);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
        layoutParams6.topMargin = g4.h.r(4.0f);
        this.f7681s.addView(linearLayout2, layoutParams6);
        TextView textViewC = g4.d.c(this, 16, Color.parseColor("#333333"), "邀请码： ", 16);
        this.A = textViewC;
        textViewC.setBackground(g4.h.b(Color.parseColor("#f2f2f2"), 4.0f));
        this.A.setPadding(g4.h.r(12.0f), 0, 0, 0);
        this.A.setVisibility(8);
        linearLayout2.addView(this.A, new LinearLayout.LayoutParams(-1, -1));
        com.secret.prettyhezi.controls.d dVar4 = new com.secret.prettyhezi.controls.d(this, 0);
        this.f7688z = dVar4;
        dVar4.f8426c.setHint(t0(R.string.InviteCode));
        com.secret.prettyhezi.controls.j.a(this.f7688z.f8426c, 7, 6);
        linearLayout2.addView(this.f7688z, new LinearLayout.LayoutParams(-1, -1));
        TextView textViewV = V(this.f7681s, t0(R.string.sign_up), 10, 0);
        this.B = textViewV;
        textViewV.setEnabled(false);
        this.B.setOnClickListener(new b());
        TextView textViewV2 = V(this.f7681s, t0(R.string.CaptureScreenAndSave), g4.h.r(10.0f), 0);
        this.D = textViewV2;
        textViewV2.setEnabled(false);
        this.D.setOnClickListener(new c());
        this.f7683u.f8426c.addTextChangedListener(this.E);
        this.f7684v.f8426c.addTextChangedListener(this.E);
        this.f7685w.f8594b.addTextChangedListener(this.E);
        d1();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (MainApplication.f6868r.c()) {
            return;
        }
        this.f7680r.postDelayed(new e(), 200L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.Yclh4J3zF
    public void w0() {
        if (Yclh4J3zF.f8217n.size() == 1) {
            N0(CfTs9fWO.class);
            finish();
        } else {
            a0();
            N0(CfTs9fWO.class);
        }
    }
}
