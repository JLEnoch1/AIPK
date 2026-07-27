package com.secret.prettyhezi.share;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class l extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f9221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f9222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    k f9223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f9224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f9225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f9226r;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            l.this.p();
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9228a;

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.l$b$a$a, reason: collision with other inner class name */
            class C0151a extends t.g {

                /* JADX INFO: renamed from: com.secret.prettyhezi.share.l$b$a$a$a, reason: collision with other inner class name */
                class C0152a extends Yclh4J3zF.s {
                    C0152a() {
                    }

                    @Override // com.secret.prettyhezi.Yclh4J3zF.s
                    public void b() {
                        b.this.f9228a.finish();
                    }
                }

                C0151a(Yclh4J3zF yclh4J3zF) {
                    super(yclh4J3zF);
                }

                @Override // com.secret.prettyhezi.t.g
                public void g(String str) {
                    d dVar = (d) com.secret.prettyhezi.f.d(str, d.class);
                    if (dVar.code != 200) {
                        f(dVar.err);
                        return;
                    }
                    if (dVar.data.integral != null) {
                        MainApplication.f6868r.r().integral = dVar.data.integral;
                    }
                    if (dVar.data.permission != null) {
                        MainApplication.f6868r.r().permission = dVar.data.permission;
                    }
                    if (dVar.data.expire != null) {
                        MainApplication.f6868r.r().expire = dVar.data.expire;
                    }
                    if (l.this.f9223o.download) {
                        a0 a0VarR = MainApplication.f6868r.r();
                        if (l.this.f9223o.type == 1) {
                            a0VarR.py1 = 1;
                        } else {
                            a0VarR.py2 = 1;
                        }
                    }
                    MainApplication.f6868r.x();
                    ZIgnJ.N.f8280r.j();
                    ZIgnJ.N.f8280r.i();
                    b.this.f9228a.G(" 你已兑换了" + l.this.f9223o.name + "，你也可以通过邀请他人兑换权限获取积分。", null, b.this.f9228a.t0(R.string.IKnow), new C0152a(), false);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                b.this.f9228a.J0();
                com.secret.prettyhezi.j.r(v.f7323a + "user/order/buy/json", new v.g(l.this.f9223o.id), true, new C0151a(b.this.f9228a));
            }
        }

        b(Yclh4J3zF yclh4J3zF) {
            this.f9228a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.b(this.f9228a, new a());
        }
    }

    public l(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setOrientation(0);
        setGravity(16);
        setBackground(g4.h.c(-1, 5.0f, -16777216, 1.0f));
        setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View viewC = g4.d.c(yclh4J3zF, 18, -1, "兑换", 17);
        viewC.setOnClickListener(new a());
        viewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(40.0f));
        layoutParams.leftMargin = g4.h.r(6.0f);
        int iR = g4.h.r(6.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        addView(viewC, layoutParams);
        this.f9221m = g4.d.c(yclh4J3zF, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        this.f9222n = g4.d.c(yclh4J3zF, 14, Color.parseColor("#ff0000"), HttpUrl.FRAGMENT_ENCODE_SET, 16);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(this.f9221m, new LinearLayout.LayoutParams(0, g4.h.r(36.0f), 1.0f));
        linearLayout2.addView(this.f9222n, new LinearLayout.LayoutParams(-2, g4.h.r(30.0f)));
        View view = new View(yclh4J3zF);
        this.f9224p = view;
        view.setBackgroundColor(Color.parseColor("#aaaaaa"));
        linearLayout.addView(this.f9224p, new LinearLayout.LayoutParams(-1, g4.h.r(0.5f)));
        this.f9225q = g4.d.c(yclh4J3zF, 14, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        this.f9226r = g4.d.c(yclh4J3zF, 14, -16777216, "下载", 16);
        linearLayout.addView(this.f9225q, new LinearLayout.LayoutParams(-2, g4.h.r(26.0f)));
        linearLayout.addView(this.f9226r, new LinearLayout.LayoutParams(-2, g4.h.r(26.0f)));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        k kVar = (k) nVar;
        this.f9223o = kVar;
        this.f9221m.setText(kVar.name);
        this.f9222n.setText(this.f9223o.GetPrice());
        float f6 = this.f9223o.signin;
        this.f9224p.setVisibility(f6 > 0.0f ? 0 : 8);
        this.f9225q.setVisibility(f6 > 0.0f ? 0 : 8);
        if (f6 > 0.0f) {
            this.f9225q.setText("每次登陆积分+" + g4.h.F(f6));
        }
        if (!this.f9223o.download) {
            this.f9226r.setVisibility(8);
        } else {
            this.f9226r.setVisibility(0);
            this.f9226r.setText(this.f9223o.type == 1 ? "下载部分影视视频" : "下载部分解锁后的上传区视频");
        }
    }

    void p() {
        a0.e eVar = MainApplication.f6868r.r().integral;
        double d6 = eVar.all;
        k kVar = this.f9223o;
        if (d6 < kVar.value) {
            ((Yclh4J3zF) getContext()).q("积分不够");
            return;
        }
        double d7 = eVar.contribution;
        double d8 = kVar.contribution;
        Yclh4J3zF yclh4J3zF = (Yclh4J3zF) getContext();
        if (d7 < d8) {
            yclh4J3zF.q("推广贡献值不够");
            return;
        }
        String str = String.format("你将花费" + this.f9223o.GetPrice() + "兑换" + this.f9223o.name, new Object[0]);
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\n\n");
        fVar.a(sb.toString(), -16777216, 16.0f);
        fVar.a(this.f9223o.type == 1 ? "注：此权限不包含上传区内容" : "注：此权限不包含采集量达到999的图片，短视频，影视，小说等非上传区内容。", -65536, 16.0f);
        yclh4J3zF.C(str, new b(yclh4J3zF), true).f8603e.setText(fVar.f8442d);
    }
}
