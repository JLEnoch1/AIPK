package com.secret.prettyhezi.message;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Registration.AmpQEoT;
import com.secret.prettyhezi.Registration.XLP4p1wpM;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class LN8s2nY extends QxCkV {
    static com.secret.prettyhezi.ScoreExchange.b H;
    static com.secret.prettyhezi.ScoreExchange.b I;
    static long J;
    com.secret.prettyhezi.ScoreExchange.b B;
    com.secret.prettyhezi.ScoreExchange.b C;
    com.secret.prettyhezi.ScoreExchange.d D;
    LinearLayout E;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f8677s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.secret.prettyhezi.message.j f8678t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    EditText f8679u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f8680v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8681w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f8682x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f8683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    String f8684z;
    boolean A = false;
    TextView F = null;
    e0 G = new s();

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8685a;

        a(com.secret.prettyhezi.controls.x xVar) {
            this.f8685a = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            LN8s2nY.this.j(this.f8685a);
        }
    }

    static class a0 implements Serializable {
        public long chat_id;
        public String content;
        public String image;
        public long target;

        a0() {
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.k1();
        }
    }

    class b0 extends com.secret.prettyhezi.Server.w {
        public a data;

        public class a implements Serializable {
            String image;

            public a() {
            }
        }

        b0() {
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.j1();
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.o1();
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.q1();
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.s1();
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.p1();
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.l1();
        }
    }

    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.v1(false);
        }
    }

    class j extends g4.e {
        j() {
        }

        @Override // g4.e
        public void a(View view) {
            LN8s2nY.this.v1(true);
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LN8s2nY.this.d1();
        }
    }

    class l implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f8698b;

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8700a;

            /* JADX INFO: renamed from: com.secret.prettyhezi.message.LN8s2nY$l$a$a, reason: collision with other inner class name */
            class C0130a implements t.f {
                C0130a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    LN8s2nY.this.I("取消成功");
                    com.secret.prettyhezi.i.f8614j.h(0);
                    LN8s2nY.this.finish();
                }
            }

            class b implements t.f {
                b() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    LN8s2nY.this.I("取消成功");
                    com.secret.prettyhezi.i.f8614j.h(2);
                    LN8s2nY.this.finish();
                }
            }

            a(int i6) {
                this.f8700a = i6;
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                LN8s2nY.this.J0();
                if (LN8s2nY.this.B == null) {
                    com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "registration/buyer/json", new com.secret.prettyhezi.Registration.h(LN8s2nY.this.C.id, this.f8700a), true, new t.e(LN8s2nY.this, new b()));
                    return;
                }
                com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "transaction/buyer/cancel/json?id=" + LN8s2nY.this.B.id + "&t=" + this.f8700a, true, new t.e(LN8s2nY.this, new C0130a()));
            }
        }

        l(com.secret.prettyhezi.controls.x xVar, String[] strArr) {
            this.f8697a = xVar;
            this.f8698b = strArr;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            LN8s2nY.this.j(this.f8697a);
            LN8s2nY.this.D("确定" + this.f8698b[i6], new String[]{"取消", this.f8698b[i6]}, new a(i6), true);
        }
    }

    class m extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f8704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8705b;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                com.secret.prettyhezi.Server.z zVar = (com.secret.prettyhezi.Server.z) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.z.class);
                if (zVar.code != 200) {
                    f(zVar.err);
                } else {
                    LN8s2nY.this.I("处理完成");
                    LN8s2nY.this.finish();
                }
            }
        }

        m(boolean z5, boolean z6) {
            this.f8704a = z5;
            this.f8705b = z6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            String str = this.f8704a ? "appeal/c2c/buyer/violation/json" : "appeal/c2c/seller/violation/json";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("?t=");
            sb.append(this.f8705b ? "1" : "2");
            sb.append("&id=");
            sb.append((this.f8705b ? LN8s2nY.this.B : LN8s2nY.this.C).id);
            String string = sb.toString();
            LN8s2nY.this.J0();
            com.secret.prettyhezi.j.m(com.secret.prettyhezi.Server.v.f7323a + string, new a(LN8s2nY.this));
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        protected void a(View view) {
            LN8s2nY.this.F.setVisibility(8);
            LN8s2nY.this.t1();
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            if (System.currentTimeMillis() - LN8s2nY.J < 3000) {
                LN8s2nY.this.I("请不要频繁发送消息");
                return;
            }
            LN8s2nY.J = System.currentTimeMillis();
            String strTrim = LN8s2nY.this.f8679u.getText().toString().trim();
            if (strTrim.length() == 0) {
                LN8s2nY.this.r1();
            } else if (strTrim.length() < 1) {
                LN8s2nY.this.I("消息内容太短");
            } else {
                LN8s2nY.this.u1(strTrim, null);
            }
        }
    }

    class p extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f8710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8711c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Yclh4J3zF yclh4J3zF, Bitmap bitmap, String str) {
            super(yclh4J3zF);
            this.f8710b = bitmap;
            this.f8711c = str;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            b0 b0Var = (b0) com.secret.prettyhezi.f.d(str, b0.class);
            if (b0Var.code != 200) {
                f(b0Var.err);
                return;
            }
            com.secret.prettyhezi.message.e eVar = new com.secret.prettyhezi.message.e();
            LN8s2nY lN8s2nY = LN8s2nY.this;
            if (lN8s2nY.f8681w == 0) {
                eVar.target = lN8s2nY.f8683y;
            } else {
                eVar.chat_id = lN8s2nY.f8682x;
            }
            eVar.sender = MainApplication.f();
            if (this.f8710b == null) {
                eVar.content = this.f8711c;
            } else {
                eVar.image = b0Var.data.image;
                String str2 = g4.h.j().getFilesDir() + File.separator + "tmpSessionFile" + eVar.image + System.currentTimeMillis() + ".jpg";
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(str2);
                    if (this.f8710b.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream)) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                } catch (Exception e6) {
                    LN8s2nY.this.q("未知错误: " + e6.getMessage());
                }
                g4.b.g().a(eVar.GetFakeUrl(), str2, true);
            }
            eVar.created_at = System.currentTimeMillis() / 1000;
            LN8s2nY.this.f8678t.T(eVar);
            LN8s2nY.this.f8679u.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        }
    }

    class q implements Yclh4J3zF.r {
        q() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void a() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void b(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > height * 3 || height > width * 4) {
                LN8s2nY.this.z("请不要发太长的图");
                return;
            }
            if (width + height > 3072) {
                while (width + height > 3072) {
                    width /= 2;
                    height /= 2;
                }
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 2, bitmap.getHeight() / 2, false);
                bitmap.recycle();
                bitmap = bitmapCreateScaledBitmap;
            }
            LN8s2nY.this.u1(null, bitmap);
        }
    }

    class r extends Yclh4J3zF.s {
        r() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LN8s2nY.this.finish();
        }
    }

    class s extends e0 {
        s() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LN8s2nY.this.f8680v.a(LN8s2nY.this.f8679u.getText().toString().trim().length() > 0 ? R.drawable.send : R.drawable.image);
        }
    }

    class t extends Yclh4J3zF.s {

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY lN8s2nY = LN8s2nY.this;
                lN8s2nY.B.status = 2;
                lN8s2nY.t1();
                LN8s2nY.this.x1();
                com.secret.prettyhezi.i.f8614j.h(0);
                LN8s2nY.this.I("操作成功");
            }
        }

        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY lN8s2nY = LN8s2nY.this;
                lN8s2nY.C.status = 2;
                lN8s2nY.t1();
                LN8s2nY.this.x1();
                com.secret.prettyhezi.i.f8614j.h(2);
                LN8s2nY.this.I("操作成功");
            }
        }

        t() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LN8s2nY lN8s2nY = LN8s2nY.this;
            if (lN8s2nY.A) {
                com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "registration/buyer/json", new com.secret.prettyhezi.Registration.j("d", LN8s2nY.this.C.id), true, new t.e(LN8s2nY.this, new b()));
                return;
            }
            lN8s2nY.J0();
            com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "transaction/buyer/payment/json?id=" + LN8s2nY.this.B.id, true, new t.e(LN8s2nY.this, new a()));
        }
    }

    class u extends Yclh4J3zF.s {

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY.this.finish();
            }
        }

        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY.this.finish();
            }
        }

        u() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LN8s2nY lN8s2nY = LN8s2nY.this;
            if (lN8s2nY.A) {
                com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "registration/buyer/json", new com.secret.prettyhezi.Registration.j("f", LN8s2nY.this.C.id), true, new t.e(LN8s2nY.this, new b()));
                return;
            }
            lN8s2nY.J0();
            com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "transaction/buyer/nopayment/json?id=" + LN8s2nY.this.B.id, true, new t.e(LN8s2nY.this, new a()));
        }
    }

    class v extends Yclh4J3zF.s {

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.message.LN8s2nY$v$a$a, reason: collision with other inner class name */
            class C0131a implements t.f {
                C0131a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    LN8s2nY.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "transaction/seller/confirm/json?id=" + LN8s2nY.this.B.id, new v.f(), true, new t.e(LN8s2nY.this, new C0131a()));
            }
        }

        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY.this.I("操作成功");
                LN8s2nY.this.finish();
            }
        }

        v() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LN8s2nY lN8s2nY = LN8s2nY.this;
            if (!lN8s2nY.A) {
                com.secret.prettyhezi.Device.a.b(lN8s2nY, new a());
                return;
            }
            com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "registration/seller/json", new com.secret.prettyhezi.Registration.n("d", LN8s2nY.this.C.id), true, new t.e(LN8s2nY.this, new b()));
        }
    }

    class w implements t.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f8726a;

        w(boolean z5) {
            this.f8726a = z5;
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            if (this.f8726a) {
                XLP4p1wpM.f7173x = false;
            } else {
                AmpQEoT.f7057z = false;
            }
            LN8s2nY lN8s2nY = LN8s2nY.this;
            lN8s2nY.C.status = 4;
            lN8s2nY.x1();
            LN8s2nY.this.t1();
            LN8s2nY.this.I("已申诉");
        }
    }

    class x extends Yclh4J3zF.s {

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                LN8s2nY.this.f1();
            }
        }

        x() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            LN8s2nY lN8s2nY = LN8s2nY.this;
            if (lN8s2nY.f8681w == 2) {
                com.secret.prettyhezi.Device.a.b(lN8s2nY, new a());
            } else {
                lN8s2nY.f1();
            }
        }
    }

    class y implements t.f {
        y() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            LN8s2nY lN8s2nY = LN8s2nY.this;
            lN8s2nY.B.status = 4;
            lN8s2nY.x1();
            LN8s2nY.this.t1();
        }
    }

    class z extends Yclh4J3zF.s {

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                LN8s2nY.this.I("举报成功");
            }
        }

        z() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "chat/report/json?id=" + LN8s2nY.this.f8682x, true, new t.e(LN8s2nY.this, new a()));
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF, int i6, long j6, long j7, String str) {
        Intent intent = new Intent(yclh4J3zF, (Class<?>) LN8s2nY.class);
        Bundle bundle = new Bundle();
        bundle.putInt("keyTalkType", i6);
        bundle.putLong("id", j6);
        bundle.putLong("keyTarget", j7);
        bundle.putString("keyTargetName", str);
        intent.putExtras(bundle);
        yclh4J3zF.startActivity(intent);
    }

    public static void U0(Yclh4J3zF yclh4J3zF, int i6, long j6, com.secret.prettyhezi.ScoreExchange.b bVar) {
        H = bVar;
        T0(yclh4J3zF, i6, j6, -1L, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public static void V0(Yclh4J3zF yclh4J3zF, long j6, long j7, String str) {
        T0(yclh4J3zF, 0, j6, j7, str);
    }

    public static void W0(Yclh4J3zF yclh4J3zF, int i6, long j6, com.secret.prettyhezi.ScoreExchange.b bVar) {
        I = bVar;
        T0(yclh4J3zF, i6, j6, -1L, HttpUrl.FRAGMENT_ENCODE_SET);
    }

    void X0() {
        if (this.f8681w == 1) {
            com.secret.prettyhezi.ScoreExchange.b bVar = this.B;
            this.D = new com.secret.prettyhezi.ScoreExchange.d(this, bVar != null ? bVar : this.C, bVar != null);
            this.f8676r.addView(this.D, new LinearLayout.LayoutParams(-1, -2));
        }
        LinearLayout linearLayout = new LinearLayout(this);
        this.E = linearLayout;
        linearLayout.setPadding(g4.h.r(2.0f), g4.h.r(2.0f), g4.h.r(2.0f), g4.h.r(2.0f));
        this.E.setOrientation(0);
        this.E.setGravity(16);
        this.f8676r.addView(this.E, new LinearLayout.LayoutParams(-1, -2));
        x1();
    }

    void Y0() {
        if (this.f8681w == 5) {
            TextView textViewC = g4.d.c(this, 14, -1, "新消息,点击查看", 17);
            this.F = textViewC;
            textViewC.setBackground(g4.h.b(-16776961, 5.0f));
            this.F.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.rightMargin = g4.h.r(6.0f);
            int iR = g4.h.r(6.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            layoutParams.addRule(11, -1);
            this.F.setOnClickListener(new n());
            this.f8677s.addView(this.F, layoutParams);
            this.F.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setPadding(g4.h.r(6.0f), g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(6.0f));
        this.f8676r.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        EditText editText = new EditText(this);
        this.f8679u = editText;
        editText.setTextSize(16.0f);
        this.f8679u.setHint("消息内容");
        this.f8679u.setTextColor(Color.parseColor("#333333"));
        this.f8679u.setPadding(g4.h.r(5.0f), g4.h.r(5.0f), g4.h.r(5.0f), g4.h.r(5.0f));
        this.f8679u.setBackground(Yclh4J3zF.h0(Color.parseColor("#f0f0f0"), 6.0f, Color.parseColor("#cccccc"), 1.0f));
        this.f8679u.setMinHeight(g4.h.r(40.0f));
        this.f8679u.setMaxHeight(g4.h.r(110.0f));
        this.f8679u.addTextChangedListener(this.G);
        com.secret.prettyhezi.controls.j.a(this.f8679u, 200, 15);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = g4.h.r(4.0f);
        linearLayout.addView(this.f8679u, layoutParams2);
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(this, R.drawable.image);
        this.f8680v = zVar;
        linearLayout.addView(zVar, new ViewGroup.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f)));
        this.f8680v.setOnClickListener(new o());
    }

    void Z0() {
        TextView textViewE1 = e1(this.f8681w == 1 ? "支付方式" : "订单详情", true);
        textViewE1.setOnClickListener(new h());
        this.E.addView(textViewE1);
    }

    void a1() {
        com.secret.prettyhezi.message.a aVarD = com.secret.prettyhezi.message.c.d(this.f8682x);
        if (aVarD != null) {
            H(aVarD.getTypeName(), aVarD.description, "我知道了", null, false, 1);
        }
        d1();
    }

    void b1() {
        TextView textViewE1 = e1("举报", true);
        textViewE1.setOnClickListener(new g());
        this.E.addView(textViewE1);
    }

    void c1() {
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "transaction/dispute/json?id=" + this.B.id, new v.f(), true, new t.e(this, new y()));
    }

    void d1() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (this.F.getVisibility() != 0) {
            com.secret.prettyhezi.message.c.b();
        } else {
            m1();
        }
        this.f8676r.postDelayed(new k(), 5000L);
    }

    TextView e1(String str, boolean z5) {
        LinearLayout.LayoutParams layoutParams;
        TextView textViewC = g4.d.c(this, 16, -16777216, str, 17);
        textViewC.setBackground(g4.h.d(g4.h.c(-1, 10.0f, -16777216, 1.0f), g4.h.c(-3355444, 10.0f, -16777216, 1.0f)));
        if (z5) {
            layoutParams = new LinearLayout.LayoutParams(-2, g4.h.r(36.0f));
            textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
        } else {
            layoutParams = new LinearLayout.LayoutParams(0, g4.h.r(36.0f), 1.0f);
        }
        int iR = g4.h.r(2.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        textViewC.setLayoutParams(layoutParams);
        return textViewC;
    }

    void f1() {
        if (this.A) {
            i1();
        } else {
            c1();
        }
    }

    public long g1() {
        if (this.f8681w != 3) {
            return -1L;
        }
        com.secret.prettyhezi.ScoreExchange.b bVar = this.B;
        if (bVar == null) {
            bVar = this.C;
        }
        return bVar.seller_id;
    }

    t.g h1(String str, Bitmap bitmap) {
        return new p(this, bitmap, str);
    }

    void i1() {
        boolean z5 = MainApplication.f6868r.r().grade == 0;
        StringBuilder sb = new StringBuilder();
        sb.append(com.secret.prettyhezi.Server.v.f7323a);
        sb.append(z5 ? "registration/buyer/json" : "registration/seller/json");
        com.secret.prettyhezi.j.r(sb.toString(), z5 ? new com.secret.prettyhezi.Registration.j("e", this.C.id) : new com.secret.prettyhezi.Registration.n("e", this.C.id), true, new t.e(this, new w(z5)));
    }

    void j1() {
        D("确认已付款？ \n\n虚假操作会禁止交易或封号处理。", new String[]{t0(R.string.cancel), "已付款"}, new t(), false);
    }

    void k1() {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.i("请选择取消原因", "请如实选择取消原因，每日最多允许取消交易3次。取消交易不影响诚信值。");
        String[] strArr = {"不想买了", "无法支付"};
        xVar.d(strArr, new l(xVar, strArr));
        y(xVar, null, true);
    }

    void l1() {
        com.secret.prettyhezi.ScoreExchange.d dVar;
        int i6 = 0;
        if (this.f8681w == 1) {
            if (this.D.getVisibility() == 0) {
                dVar = this.D;
                i6 = 8;
            } else {
                dVar = this.D;
            }
            dVar.setVisibility(i6);
            return;
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        linearLayout.addView(this.A ? com.secret.prettyhezi.Registration.a.p(this, this.C) : com.secret.prettyhezi.ScoreExchange.e.p(this, this.B), new LinearLayout.LayoutParams(-2, -2));
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.e(linearLayout);
        xVar.d(new String[]{t0(R.string.ok)}, new a(xVar));
        y(xVar, null, true);
    }

    void m1() {
        com.secret.prettyhezi.message.a aVarD;
        if (this.f8681w != 5 || (aVarD = com.secret.prettyhezi.message.c.d(this.f8682x)) == null || aVarD.msgs <= 0) {
            return;
        }
        if (!this.f8678t.R()) {
            this.F.setVisibility(0);
        } else {
            this.F.setVisibility(8);
            t1();
        }
    }

    public void n1() {
        int i6 = this.f8681w;
        if (i6 == 0 || i6 == 5) {
            return;
        }
        if (com.secret.prettyhezi.i.f8614j.e(this.f8682x) > 0) {
            t1();
            com.secret.prettyhezi.i.f8614j.b(this.f8682x);
        }
        int i7 = this.f8681w;
        int i8 = 1;
        if (i7 == 1 && this.B != null) {
            i8 = 0;
        } else if (i7 != 2) {
            i8 = -1;
        } else if (this.B == null) {
            i8 = 3;
        }
        if (i8 != -1) {
            com.secret.prettyhezi.ScoreExchange.b bVarD = com.secret.prettyhezi.i.f8614j.d(i8, this.f8682x);
            if (bVarD != null && !bVarD.canTalk()) {
                bVarD = null;
            }
            if (bVarD == null) {
                E("交易已结束", new r(), false);
            } else if (this.B != null) {
                this.B = bVarD;
            } else if (this.C != null) {
                this.C = bVarD;
            }
            x1();
        }
    }

    void o1() {
        D("确认自己未付款且不想买了？ 若你想继续购买，可以支付给卖家让卖家确认收款即可成交", new String[]{"再想想", "未付款且不买了"}, new u(), false).f8603e.setGravity(3);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String string;
        StringBuilder sb;
        String str;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        String str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        if (extras != null) {
            this.f8681w = extras.getInt("keyTalkType");
            this.f8682x = extras.getLong("id");
            this.f8683y = extras.getLong("keyTarget");
            String string2 = extras.getString("keyTargetName");
            this.f8684z = string2;
            if (string2 == null) {
                this.f8684z = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            int i6 = this.f8681w;
            if (i6 == 1) {
                sb = new StringBuilder();
                str = "卖家";
            } else if (i6 == 2) {
                sb = new StringBuilder();
                str = "买家";
            } else if (i6 == 3) {
                string = H != null ? "积分" : "注册码";
                this.f8684z = string;
            }
            sb.append(str);
            sb.append(this.f8684z);
            string = sb.toString();
            this.f8684z = string;
        }
        com.secret.prettyhezi.ScoreExchange.b bVar = H;
        this.B = bVar;
        com.secret.prettyhezi.ScoreExchange.b bVar2 = I;
        this.C = bVar2;
        H = null;
        I = null;
        this.A = bVar == null && bVar2 != null;
        if (this.f8681w == 0 && MainApplication.f6868r.r().grade == 0) {
            this.A = true;
        }
        com.secret.prettyhezi.ScoreExchange.b bVar3 = this.B;
        boolean z5 = bVar3 != null && bVar3.status == 4;
        com.secret.prettyhezi.ScoreExchange.b bVar4 = this.C;
        if (bVar4 != null && bVar4.status == 4) {
            z5 = true;
        }
        if (z5) {
            this.f8684z += "(仲裁中)";
        }
        LinearLayout linearLayoutD0 = D0();
        this.f8676r = linearLayoutD0;
        this.f8677s = N(linearLayoutD0, this.f8684z);
        com.secret.prettyhezi.message.j jVar = new com.secret.prettyhezi.message.j(this, this.f8682x, this.f8681w);
        this.f8678t = jVar;
        jVar.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.f8676r.addView(this.f8678t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        int i7 = this.f8681w;
        if (i7 != 0 && i7 != 5) {
            X0();
        }
        Y0();
        if (this.f8681w == 5) {
            a1();
        }
        int i8 = this.f8681w;
        if (i8 == 1 || i8 == 2) {
            if (i8 == 1) {
                str2 = "与卖家沟通时，请勿谈论与订单无关的信息，请注意隐私安全，不要泄漏个人信息，如果确认自己该订单未付款且不想交易，请点击下方“我未付款”按钮，如果沟通无果，可以点击“申请仲裁”按钮";
            } else if (i8 == 2) {
                str2 = "与买家沟通时，请勿谈论与订单无关的信息，请注意隐私安全，不要泄漏个人信息，如果确认自己该订单已收到款，请点击下方“已收到款”按钮，如果沟通无果，可以点击“申请仲裁”按钮";
            }
            H("提示", str2, "我知道了", null, false, 1).f8604f.setGravity(3);
        }
    }

    void p1() {
        D("对方在聊天中有发送与订单无关的信息？如果恶意举报，会被系统处罚。", new String[]{"取消", "举报"}, new z(), false);
    }

    void q1() {
        D(this.A ? "确认自己已收到款，把注册码给买家？" : "确认自己已收到款，把积分给买家？", new String[]{"暂不处理", "已收到款"}, new v(), false);
    }

    void r1() {
        w(new q());
    }

    void s1() {
        long j6 = (this.A ? this.C : this.B).update_time;
        if (j6 <= 0 || (System.currentTimeMillis() / 1000) - (j6 + ((long) g4.h.o())) >= 300) {
            D(MainApplication.f6868r.r().grade > 0 ? "系统仲裁会比较慢，请尽量自行沟通解决，沟通无法解决的才申请仲裁。申请系统仲裁后，需要买卖双方提交各自的证据给系统做仲裁，不诚信的一方会受到系统的处罚，可能会冻结积分或封号" : "系统仲裁会比较慢，请尽量自行沟通解决，沟通无法解决的才申请仲裁。申请系统仲裁后，需要买卖双方提交各自的证据给系统做仲裁，不诚信的一方会受到系统的处罚，可能会封设备", new String[]{"取消", "申请仲裁"}, new x(), false).f8603e.setGravity(3);
        } else {
            E("沟通时间少于5分钟不接受系统仲裁，请先与对方沟通，5分钟内无法沟通成功的再考虑系统仲裁", null, true);
        }
    }

    public void t1() {
        this.f8678t.V();
    }

    void u1(String str, Bitmap bitmap) {
        J0();
        a0 a0Var = new a0();
        if (this.f8681w == 0) {
            a0Var.target = this.f8683y;
        } else {
            a0Var.chat_id = this.f8682x;
        }
        if (bitmap == null) {
            a0Var.content = str;
        } else {
            a0Var.image = com.secret.prettyhezi.share.b.a(bitmap);
        }
        com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + (this.f8681w == 0 ? "notify/message/new/json" : "chat/new/json"), a0Var, true, h1(str, bitmap));
    }

    void v1(boolean z5) {
        boolean z6 = this.B != null;
        StringBuilder sb = new StringBuilder();
        sb.append("确定此");
        sb.append(z6 ? "积分" : "注册码");
        sb.append("交易");
        sb.append(z5 ? "买家" : "卖家");
        sb.append("违规?");
        C(sb.toString(), new m(z5, z6), false);
    }

    void w1() {
        TextView textViewE1 = e1("卖家违规", false);
        textViewE1.setOnClickListener(new i());
        this.E.addView(textViewE1);
        TextView textViewE12 = e1("买家违规", false);
        textViewE12.setOnClickListener(new j());
        this.E.addView(textViewE12);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void x1() {
        com.secret.prettyhezi.ScoreExchange.b bVar;
        TextView textViewE1;
        View.OnClickListener eVar;
        com.secret.prettyhezi.ScoreExchange.b bVar2;
        this.E.removeAllViews();
        int i6 = this.f8681w;
        if (i6 == 3) {
            w1();
        } else {
            com.secret.prettyhezi.ScoreExchange.b bVar3 = this.B;
            boolean z5 = false;
            boolean z6 = (bVar3 != null && bVar3.status > 1) || ((bVar = this.C) != null && bVar.status > 1);
            if (i6 != 1) {
                if (i6 == 2) {
                    textViewE1 = e1("已收到款", false);
                    eVar = new e();
                }
                if (z6) {
                    com.secret.prettyhezi.ScoreExchange.b bVar4 = this.B;
                    if ((bVar4 != null && bVar4.status == 4) || ((bVar2 = this.C) != null && bVar2.status == 4)) {
                        z5 = true;
                    }
                    if (!z5) {
                        TextView textViewE12 = e1("申请仲裁", true);
                        textViewE12.setOnClickListener(new f());
                        this.E.addView(textViewE12);
                    }
                }
                b1();
            } else if (z6) {
                textViewE1 = e1("我未付款", false);
                eVar = new d();
            } else {
                TextView textViewE13 = e1(t0(R.string.cancel), false);
                textViewE13.setOnClickListener(new b());
                this.E.addView(textViewE13);
                textViewE1 = e1("已付款", false);
                eVar = new c();
            }
            textViewE1.setOnClickListener(eVar);
            this.E.addView(textViewE1);
            if (z6) {
            }
            b1();
        }
        Z0();
    }
}
