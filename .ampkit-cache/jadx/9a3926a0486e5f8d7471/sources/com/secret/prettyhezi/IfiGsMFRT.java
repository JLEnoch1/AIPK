package com.secret.prettyhezi;

import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.User.DGrteWQ;
import com.secret.prettyhezi.User.DkxXZP;
import com.secret.prettyhezi.User.UytRUHE;
import com.secret.prettyhezi.controls.z;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class IfiGsMFRT extends QxCkV {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f6777z = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6778r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6779s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f6780t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f6781u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.controls.m f6782v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f6783w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6784x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    EditText f6785y;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            IfiGsMFRT.this.Y0();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IfiGsMFRT.this.X0();
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            IfiGsMFRT.this.N0(XqHnBW.class);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (com.secret.prettyhezi.Upload.r.d()) {
                IfiGsMFRT ifiGsMFRT = IfiGsMFRT.this;
                ifiGsMFRT.G("还有上传的视频没有结束，请等待上传结束或者取消上传", null, ifiGsMFRT.t0(R.string.IKnow), null, true);
                return;
            }
            MainApplication.f6868r.A(null);
            ZIgnJ.N.f8280r.j();
            ZIgnJ.N.g1(100, 0, false);
            g4.f.a().l(HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, null);
            com.secret.prettyhezi.Upload.r.m();
            MainApplication.f6868r.m().l();
            com.secret.prettyhezi.Game.j.f6687a = null;
            IfiGsMFRT.this.a0();
            IfiGsMFRT.this.N0(CfTs9fWO.class);
        }
    }

    class e extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f6790d;

        e(TextView textView) {
            this.f6790d = textView;
        }

        @Override // g4.e
        public void a(View view) {
            EditText editText;
            StringBuilder sb;
            if (!IfiGsMFRT.this.f6785y.isEnabled()) {
                IfiGsMFRT.this.f6785y.setEnabled(true);
                IfiGsMFRT.this.f6785y.setText("G");
                IfiGsMFRT.this.f6785y.requestFocus();
                this.f6790d.setText(IfiGsMFRT.this.t0(R.string.Save));
                ((InputMethodManager) IfiGsMFRT.this.getSystemService("input_method")).showSoftInput(IfiGsMFRT.this.f6785y, 2);
                return;
            }
            String strTrim = IfiGsMFRT.this.f6785y.getText().toString().trim();
            if (strTrim.length() < 2) {
                editText = IfiGsMFRT.this.f6785y;
                sb = new StringBuilder();
            } else {
                if (strTrim.endsWith("G")) {
                    strTrim = strTrim.substring(0, strTrim.length() - 1);
                }
                int i6 = Integer.parseInt(strTrim);
                if (i6 > 0 && i6 <= 20) {
                    IfiGsMFRT.this.f6785y.setText(i6 + "G");
                    IfiGsMFRT.this.A("修改成功，下次启动后生效");
                    g4.f.a().o("keyCurrentVideoCache", i6);
                    IfiGsMFRT.this.f6785y.setEnabled(false);
                    this.f6790d.setText(IfiGsMFRT.this.t0(R.string.edit));
                    ((InputMethodManager) IfiGsMFRT.this.getSystemService("input_method")).hideSoftInputFromWindow(IfiGsMFRT.this.f6785y.getWindowToken(), 0);
                }
                IfiGsMFRT.this.z("请输入1到20的整数");
                editText = IfiGsMFRT.this.f6785y;
                sb = new StringBuilder();
            }
            sb.append(IfiGsMFRT.T0());
            sb.append("G");
            editText.setText(sb.toString());
            IfiGsMFRT.this.f6785y.setEnabled(false);
            this.f6790d.setText(IfiGsMFRT.this.t0(R.string.edit));
            ((InputMethodManager) IfiGsMFRT.this.getSystemService("input_method")).hideSoftInputFromWindow(IfiGsMFRT.this.f6785y.getWindowToken(), 0);
        }
    }

    class f extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LinearLayout f6792d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String[] f6793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f6794f;

        f(LinearLayout linearLayout, String[] strArr, int i6) {
            this.f6792d = linearLayout;
            this.f6793e = strArr;
            this.f6794f = i6;
        }

        @Override // g4.e
        public void a(View view) {
            IfiGsMFRT.this.j(this.f6792d);
            IfiGsMFRT.this.v(this.f6793e[this.f6794f]);
            Intent intent = new Intent(IfiGsMFRT.this, (Class<?>) ZIgnJ.class);
            intent.setFlags(268468224);
            IfiGsMFRT.this.startActivity(intent);
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        public void a(View view) {
            IfiGsMFRT.this.N0(UytRUHE.class);
        }
    }

    class h extends g4.e {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                IfiGsMFRT.this.N0(DkxXZP.class);
            }
        }

        h() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.Device.a.b(IfiGsMFRT.this, new a());
        }
    }

    class i extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6799d;

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                IfiGsMFRT.this.N0(BrmpD.class);
            }
        }

        i(a0 a0Var) {
            this.f6799d = a0Var;
        }

        @Override // g4.e
        public void a(View view) {
            if (!this.f6799d.payment_password) {
                BrmpD.T0(IfiGsMFRT.this);
            } else if (!IfiGsMFRT.this.q0(com.secret.prettyhezi.Device.a.p()) && this.f6799d.bindstatus == 2) {
                IfiGsMFRT.this.r();
            } else {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.c(IfiGsMFRT.this, "请输入旧支付密码", new a(), false);
            }
        }
    }

    class j extends g4.e {
        j() {
        }

        @Override // g4.e
        public void a(View view) {
            if (IfiGsMFRT.this.Y()) {
                return;
            }
            IfiGsMFRT.this.N0(DGrteWQ.class);
        }
    }

    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        public void a(View view) {
            if (IfiGsMFRT.this.Y()) {
                return;
            }
            IfiGsMFRT.this.N0(HRIkwzDBN.class);
        }
    }

    class l implements CompoundButton.OnCheckedChangeListener {
        l() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            g4.f.a().m("keyVideoAutoLandscape", z5);
        }
    }

    class m extends g4.e {
        m() {
        }

        @Override // g4.e
        public void a(View view) {
            TT1Mz2uDC.S0(IfiGsMFRT.this, true);
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            IfiGsMFRT.this.J0();
            new p(IfiGsMFRT.this, null).execute(new Void[0]);
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.d.clearAll();
            IfiGsMFRT.this.I("Done");
        }
    }

    private class p extends AsyncTask {
        private p() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            g4.c.a(g4.b.g().h(), false);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            IfiGsMFRT.this.k0();
        }

        /* synthetic */ p(IfiGsMFRT ifiGsMFRT, g gVar) {
            this();
        }
    }

    public static int T0() {
        return g4.f.a().d("keyCurrentVideoCache", 5);
    }

    View U0(LinearLayout linearLayout, String str) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        linearLayout2.setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        linearLayout2.setPadding(g4.h.r(16.0f), 0, g4.h.r(8.0f), 0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, str);
        textViewB.setGravity(16);
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(0, g4.h.r(48.0f), 1.0f));
        linearLayout2.addView(new z(this, R.drawable.icn_right), new LinearLayout.LayoutParams(g4.h.r(20.0f), g4.h.r(18.0f)));
        return linearLayout2;
    }

    LinearLayout V0(LinearLayout linearLayout, String str, String str2) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(g4.h.r(16.0f), 0, g4.h.r(12.0f), 0);
        linearLayout2.addView(g4.d.b(this, 16.0f, -16777216, str), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(g4.d.b(this, 16.0f, -16777216, str2), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        return linearLayout2;
    }

    void W0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(g4.h.r(16.0f), 0, g4.h.r(12.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(g4.d.b(this, 16.0f, -16777216, "视频缓存大小:"), new LinearLayout.LayoutParams(-2, -2));
        EditText editText = new EditText(this);
        this.f6785y = editText;
        com.secret.prettyhezi.controls.j.b(editText, 3);
        this.f6785y.setTextColor(-16777216);
        this.f6785y.setTextSize(16.0f);
        this.f6785y.setText(T0() + "G");
        this.f6785y.setGravity(17);
        this.f6785y.setBackground(g4.h.c(0, 2.0f, Color.parseColor("#f0f0f0"), 1.0f));
        this.f6785y.setEnabled(false);
        this.f6785y.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(52.0f), g4.h.r(32.0f));
        layoutParams.leftMargin = g4.h.r(6.0f);
        layoutParams.rightMargin = g4.h.r(10.0f);
        linearLayout.addView(this.f6785y, layoutParams);
        TextView textViewC = g4.d.c(this, 16, -16777216, t0(R.string.edit), 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#cccccc"), 5.0f), g4.h.b(Color.parseColor("#888888"), 5.0f)));
        textViewC.setOnClickListener(new e(textViewC));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(32.0f)));
        this.f6780t.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        W(this.f6780t, Color.parseColor("#cccccc"), 0.5f, 12, 0);
    }

    void X0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i6 = this.f6784x;
        if (i6 <= 0 || jCurrentTimeMillis - this.f6783w >= 500) {
            this.f6784x = 1;
            this.f6783w = jCurrentTimeMillis;
            return;
        }
        int i7 = i6 + 1;
        this.f6784x = i7;
        this.f6783w = jCurrentTimeMillis;
        if (i7 >= 3) {
            f6777z = true;
            ZIgnJ.N.f8280r.j();
            I(abc.ams("s4"));
        }
    }

    void Y0() {
        TextView textView;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(Yclh4J3zF.g0(Color.parseColor("#cc000000"), 5.0f));
        linearLayout.setGravity(16);
        String strI = i();
        int[] iArr = {R.string.English, R.string.traditional_chinese, R.string.simplified_chinese};
        String[] strArr = {"en", "zh-rTW", "zh"};
        int i6 = 0;
        for (int i7 = 3; i6 < i7; i7 = 3) {
            TextView textViewB = g4.d.b(this, 16.0f, -16777216, t0(iArr[i6]));
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(48.0f));
            textViewB.setGravity(17);
            linearLayout.addView(textViewB, layoutParams);
            linearLayout.setBackgroundColor(-1);
            if (i6 != 2) {
                textView = textViewB;
                X(linearLayout, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
            } else {
                textView = textViewB;
            }
            textView.setBackground(g4.h.i(0, Color.parseColor("#999999"), Color.parseColor("#aaaaaa")));
            textView.setSelected(strArr[i6].equals(strI));
            textView.setOnClickListener(new f(linearLayout, strArr, i6));
            i6++;
        }
        y(linearLayout, null, true);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6778r = linearLayoutD0;
        this.f6779s = N(linearLayoutD0, t0(R.string.Settings));
        LinearLayout linearLayoutE = e(this.f6778r);
        this.f6781u = linearLayoutE;
        linearLayoutE.setPadding(0, 0, 0, g4.h.r(40.0f));
        if (MainApplication.f6868r.r() != null) {
            T(this.f6781u, t0(R.string.UserSettings));
            U0(this.f6781u, t0(R.string.AccountAndPassword)).setOnClickListener(new g());
            W(this.f6781u, Color.parseColor("#cccccc"), 0.5f, 12, 0);
            U0(this.f6781u, t0(R.string.ChangePassword)).setOnClickListener(new h());
            W(this.f6781u, Color.parseColor("#cccccc"), 0.5f, 12, 0);
            a0 a0VarR = MainApplication.f6868r.r();
            U0(this.f6781u, a0VarR.payment_password ? "修改支付密码" : "设置支付密码").setOnClickListener(new i(a0VarR));
            W(this.f6781u, Color.parseColor("#cccccc"), 0.5f, 12, 0);
            U0(this.f6781u, "设备管理").setOnClickListener(new j());
            W(this.f6781u, Color.parseColor("#cccccc"), 0.5f, 12, 0);
            U0(this.f6781u, "收款方式").setOnClickListener(new k());
        }
        T(this.f6781u, t0(R.string.VideoFilmPlay));
        com.secret.prettyhezi.controls.m mVar = new com.secret.prettyhezi.controls.m(this, t0(R.string.AutoLandscape), 16, 12);
        this.f6782v = mVar;
        mVar.setBackgroundColor(-1);
        this.f6782v.f8532b.setChecked(g4.f.a().b("keyVideoAutoLandscape"));
        this.f6781u.addView(this.f6782v, new RelativeLayout.LayoutParams(-1, g4.h.r(48.0f)));
        this.f6782v.f8532b.setOnCheckedChangeListener(new l());
        LinearLayout linearLayoutU = U(this.f6781u, t0(R.string.SystemSettings));
        this.f6780t = linearLayoutU;
        U0(linearLayoutU, t0(R.string.ScreenLockSetup)).setOnClickListener(new m());
        W(this.f6780t, Color.parseColor("#cccccc"), 0.5f, 12, 0);
        W0();
        View viewU0 = U0(this.f6780t, t0(R.string.ClearCache));
        W(this.f6780t, Color.parseColor("#cccccc"), 0.5f, 12, 0);
        View viewU02 = U0(this.f6780t, t0(R.string.ClearHistory));
        viewU0.setOnClickListener(new n());
        viewU02.setOnClickListener(new o());
        W(this.f6780t, Color.parseColor("#cccccc"), 0.5f, 12, 0);
        U0(this.f6780t, t0(R.string.Language)).setOnClickListener(new a());
        LinearLayout linearLayoutU2 = U(this.f6781u, t0(R.string.SystemInfo));
        LinearLayout linearLayoutV0 = V0(linearLayoutU2, t0(R.string.Version), g4.a.c());
        if (!f6777z && MainApplication.f6868r.r() != null) {
            a0 a0VarR2 = MainApplication.f6868r.r();
            if (a0VarR2.rer || a0VarR2.isb) {
                linearLayoutV0.setOnClickListener(new b());
            }
        }
        W(linearLayoutU2, Color.parseColor("#cccccc"), 0.5f, 12, 0);
        U0(linearLayoutU2, t0(R.string.About)).setOnClickListener(new c());
        W(this.f6781u, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        if (MainApplication.f6868r.r() != null) {
            V(this.f6781u, t0(R.string.SignOut), 20, 12).setOnClickListener(new d());
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.f6785y.isEnabled()) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f6785y.getWindowToken(), 0);
        }
    }
}
