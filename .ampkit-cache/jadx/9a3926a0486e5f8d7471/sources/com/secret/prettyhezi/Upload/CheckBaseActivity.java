package com.secret.prettyhezi.Upload;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.s;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class CheckBaseActivity extends QxCkV {
    TextView A;
    int B = g4.h.r(8.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f7414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f7415s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f7416t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7417u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public LinearLayout f7418v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f7419w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    TextView f7420x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    TextView f7421y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    TextView f7422z;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (CheckBaseActivity.this.isDestroyed() || CheckBaseActivity.this.isFinishing()) {
                return;
            }
            CheckBaseActivity.this.b1(str);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            s.a aVarGetItem = com.secret.prettyhezi.Server.s.GetItem(com.secret.prettyhezi.Upload.k.a(CheckBaseActivity.this.f7415s));
            if (aVarGetItem != null) {
                x xVarF = CheckBaseActivity.this.F(aVarGetItem.name, aVarGetItem.content, null, true);
                xVarF.b();
                xVarF.f8604f.setGravity(3);
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        protected void a(View view) {
            CheckBaseActivity.this.d1(1);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            CheckBaseActivity.this.d1(0);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            CheckBaseActivity.this.d1(2);
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        protected void a(View view) {
            CheckBaseActivity.this.Y0(true);
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        protected void a(View view) {
            CheckBaseActivity.this.Y0(false);
        }
    }

    class h extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7430a;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                if (CheckBaseActivity.this.isDestroyed() || CheckBaseActivity.this.isFinishing()) {
                    return;
                }
                z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                if (zVar.code != 200) {
                    d(zVar.err);
                    return;
                }
                int size = Yclh4J3zF.f8217n.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    Activity activity = (Activity) Yclh4J3zF.f8217n.get(size);
                    if (activity instanceof AJVbdjmiL) {
                        ((AJVbdjmiL) activity).T0();
                        break;
                    }
                    size--;
                }
                CheckBaseActivity.this.finish();
            }
        }

        h(int i6) {
            this.f7430a = i6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            CheckBaseActivity.this.J0();
            StringBuilder sb = new StringBuilder();
            sb.append(v.f7323a);
            sb.append(CheckBaseActivity.this.f7416t ? "appeal" : "report");
            sb.append("/audit/json");
            com.secret.prettyhezi.j.r(sb.toString(), CheckBaseActivity.this.new k(this.f7430a), true, new a(CheckBaseActivity.this));
        }
    }

    class i extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f7433a;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                if (CheckBaseActivity.this.isDestroyed() || CheckBaseActivity.this.isFinishing()) {
                    return;
                }
                z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                if (zVar.code == 200) {
                    CheckBaseActivity.this.I("操作成功!");
                } else {
                    d(zVar.err);
                }
            }
        }

        i(boolean z5) {
            this.f7433a = z5;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            CheckBaseActivity.this.J0();
            com.secret.prettyhezi.j.r(v.f7323a + "report/perm/json", CheckBaseActivity.this.new j(this.f7433a), true, new a(CheckBaseActivity.this));
        }
    }

    class j implements Serializable {
        public long id;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f7436p;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7437t;

        j(boolean z5) {
            this.id = CheckBaseActivity.this.f7414r;
            this.f7437t = CheckBaseActivity.this.f7415s;
            this.f7436p = z5 ? 1 : 2;
        }
    }

    class k implements Serializable {
        public long id;
        public int ok;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f7438t;

        k(int i6) {
            this.id = CheckBaseActivity.this.f7414r;
            this.f7438t = CheckBaseActivity.this.f7415s;
            this.ok = i6;
        }
    }

    void T0() {
        V(this.f7418v, "违规", 30, 50).setOnClickListener(new c());
        TextView textViewV = V(this.f7418v, "不违规", 30, 50);
        textViewV.setBackground(g4.h.e(Yclh4J3zF.g0(Color.parseColor("#00dd00"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#00ff00"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#cccccc"), 2.5f)));
        textViewV.setOnClickListener(new d());
        if (this.f7416t) {
            return;
        }
        TextView textViewV2 = V(this.f7418v, "不确定", 30, 50);
        textViewV2.setBackground(g4.h.e(Yclh4J3zF.g0(Color.parseColor("#000000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#555555"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#cccccc"), 2.5f)));
        textViewV2.setOnClickListener(new e());
        TextView textViewV3 = V(this.f7418v, "取消上传者上传权限", 60, 50);
        textViewV3.setBackground(g4.h.e(Yclh4J3zF.g0(Color.parseColor("#b00000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#800000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#cccccc"), 2.5f)));
        textViewV3.setOnClickListener(new f());
        TextView textViewV4 = V(this.f7418v, "取消举报者举报权限", 30, 50);
        textViewV4.setBackground(g4.h.e(Yclh4J3zF.g0(Color.parseColor("#b00000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#800000"), 2.5f), Yclh4J3zF.g0(Color.parseColor("#cccccc"), 2.5f)));
        textViewV4.setOnClickListener(new g());
    }

    void U0() {
        this.f7419w = g4.d.b(this, 12.0f, -16777216, "ID: ");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(4.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        layoutParams.leftMargin = this.B;
        this.f7418v.addView(this.f7419w, layoutParams);
    }

    void V0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        this.f7418v.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA = g4.d.a(this, 14.0f, -16777216);
        this.f7420x = textViewA;
        textViewA.setPadding(this.B, g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f));
        this.f7420x.setSingleLine();
        this.f7420x.setGravity(16);
        linearLayout.addView(this.f7420x, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA2 = g4.d.a(this, 14.0f, -16777216);
        this.f7421y = textViewA2;
        textViewA2.setPadding(this.B, 0, g4.h.r(2.0f), 0);
        linearLayout.addView(this.f7421y, new LinearLayout.LayoutParams(-1, -2));
    }

    protected void W0() {
    }

    void X0() {
        this.f7422z = g4.d.b(this, 14.0f, -65536, "被举报原因：");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(20.0f);
        layoutParams.bottomMargin = g4.h.r(20.0f);
        int i6 = this.B;
        layoutParams.rightMargin = i6;
        layoutParams.leftMargin = i6;
        this.f7418v.addView(this.f7422z, layoutParams);
        if (this.f7416t) {
            this.A = g4.d.b(this, 14.0f, -65536, "申诉理由：");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = g4.h.r(20.0f);
            layoutParams2.bottomMargin = g4.h.r(20.0f);
            int i7 = this.B;
            layoutParams2.rightMargin = i7;
            layoutParams2.leftMargin = i7;
            this.f7418v.addView(this.A, layoutParams2);
        }
    }

    void Y0(boolean z5) {
        D(z5 ? "取消上传者上传权限?" : "取消举报者举报权限？", new String[]{"再想想", t0(R.string.ok)}, new i(z5), true);
    }

    protected int Z0() {
        return Math.min(g4.h.r(320.0f), (o().y * 6) / 10);
    }

    void a1() {
        O(this.f7417u, this.f7416t ? abc.ams("s12") : "审核", "规则", new b());
    }

    protected void b1(String str) {
    }

    void c1() {
        H0();
        StringBuilder sb = new StringBuilder();
        sb.append(v.f7323a);
        sb.append(this.f7416t ? "appeal" : "report");
        sb.append("/show/json?t=");
        sb.append(this.f7415s);
        sb.append("&id=");
        sb.append(this.f7414r);
        com.secret.prettyhezi.j.m(sb.toString(), new a(this));
    }

    void d1(int i6) {
        String strAms;
        String strAms2;
        if (i6 == 0) {
            strAms = abc.ams("s15");
            strAms2 = "不违规";
        } else if (i6 != 1) {
            strAms = abc.ams("s13");
            strAms2 = abc.ams("s14");
        } else {
            strAms = abc.ams("s16");
            strAms2 = "违规";
        }
        D(strAms, new String[]{t0(R.string.cancel), strAms2}, new h(i6), false);
    }

    protected void e1(long j6, String str, String str2, String str3, String str4) {
        boolean z5;
        this.f7419w.setText("ID：" + j6);
        this.f7422z.setText("被举报原因：" + str);
        if (this.f7416t && str2 != null) {
            this.A.setText("申诉理由：" + str2);
        }
        if (str3 == null || str3.isEmpty() || (str4 != null && str4.equals(str3))) {
            z5 = false;
        } else {
            this.f7420x.setText(str3);
            z5 = true;
        }
        this.f7420x.setVisibility(z5 ? 0 : 8);
        if (str4 == null || str4.isEmpty()) {
            this.f7421y.setVisibility(8);
            return;
        }
        this.f7421y.setText(t0(R.string.ContentIntroduce) + "：" + str4);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7414r = extras.getLong("id");
            this.f7415s = extras.getInt("type");
            this.f7416t = extras.getInt("extra") > 0;
        }
        this.f7417u = D0();
        a1();
        LinearLayout linearLayoutE = e(this.f7417u);
        this.f7418v = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7418v.setPadding(0, 0, 0, g4.h.r(20.0f));
        W0();
        U0();
        V0();
        X(this.f7418v, Color.parseColor("#aaaaaa"), 0.5f, 0, 10, 0);
        X0();
        T0();
        c1();
    }
}
