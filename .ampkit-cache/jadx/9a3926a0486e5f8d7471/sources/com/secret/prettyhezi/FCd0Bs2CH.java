package com.secret.prettyhezi;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.n0;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.b0;
import com.secret.prettyhezi.Server.c0;
import com.secret.prettyhezi.View.e0;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.l;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class FCd0Bs2CH extends QxCkV {
    int A;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    FrameLayout f6292r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f6293s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f6294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    q f6295u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.controls.l f6296v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    c0 f6297w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f6298x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    LinearLayout f6300z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f6299y = false;
    com.secret.prettyhezi.View.f B = null;
    com.secret.prettyhezi.View.f C = null;
    e0 D = null;
    n0 E = null;
    l.f F = new e();

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            b0 b0Var = (b0) com.secret.prettyhezi.f.d(str, b0.class);
            if (b0Var.code != 200) {
                d(b0Var.err);
                return;
            }
            FCd0Bs2CH fCd0Bs2CH = FCd0Bs2CH.this;
            fCd0Bs2CH.f6297w = b0Var.data;
            fCd0Bs2CH.T0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            FCd0Bs2CH.this.N0(IfiGsMFRT.class);
        }
    }

    class c extends g4.e {

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                FCd0Bs2CH.this.f6295u.b(false);
            }
        }

        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                FCd0Bs2CH.this.f6295u.b(true);
                MainApplication.f6868r.r().integral.all -= 2.0d;
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
            }
        }

        c() {
        }

        @Override // g4.e
        public void a(View view) {
            FCd0Bs2CH fCd0Bs2CH = FCd0Bs2CH.this;
            if (fCd0Bs2CH.f6295u.f8867d) {
                t.g(fCd0Bs2CH.f6298x, fCd0Bs2CH, new a());
            } else {
                t.c(fCd0Bs2CH.f6298x, fCd0Bs2CH, new b());
            }
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.FCd0Bs2CH$d$a$a, reason: collision with other inner class name */
            class C0078a implements t.f {
                C0078a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    FCd0Bs2CH.this.I("操作成功");
                    FCd0Bs2CH.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                FCd0Bs2CH.this.J0();
                j.o(com.secret.prettyhezi.Server.v.f7323a + "user/status/json?id=" + FCd0Bs2CH.this.f6298x, true, new t.e(FCd0Bs2CH.this, new C0078a()));
            }
        }

        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            FCd0Bs2CH.this.C("关闭该用户?", new a(), true);
        }
    }

    class e implements l.f {
        e() {
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public int a() {
            return FCd0Bs2CH.this.A;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String b(int i6) {
            FCd0Bs2CH fCd0Bs2CH;
            int i7;
            if (i6 == 0) {
                fCd0Bs2CH = FCd0Bs2CH.this;
                i7 = R.string.Boxes;
            } else if (i6 == 1) {
                fCd0Bs2CH = FCd0Bs2CH.this;
                i7 = R.string.Followed_Boxes;
            } else {
                if (i6 == 2) {
                    return "中奖记录";
                }
                if (i6 != 3) {
                    return "错误";
                }
                fCd0Bs2CH = FCd0Bs2CH.this;
                i7 = R.string.Followed_Users;
            }
            return fCd0Bs2CH.t0(i7);
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String c(int i6) {
            StringBuilder sb;
            int i7;
            if (i6 == 0) {
                sb = new StringBuilder();
                i7 = FCd0Bs2CH.this.f6297w.tj.box;
            } else if (i6 == 1) {
                sb = new StringBuilder();
                i7 = FCd0Bs2CH.this.f6297w.tj.box_follow;
            } else {
                if (i6 == 2) {
                    return "最新";
                }
                if (i6 != 3) {
                    return "0";
                }
                sb = new StringBuilder();
                i7 = FCd0Bs2CH.this.f6297w.tj.follow;
            }
            sb.append(i7);
            sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
            return sb.toString();
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View d(int i6) {
            if (i6 == 0) {
                FCd0Bs2CH fCd0Bs2CH = FCd0Bs2CH.this;
                if (fCd0Bs2CH.f6297w.tj.box == 0) {
                    return fCd0Bs2CH.f6296v.r();
                }
                if (fCd0Bs2CH.B == null) {
                    fCd0Bs2CH.B = new com.secret.prettyhezi.View.f(FCd0Bs2CH.this);
                    FCd0Bs2CH fCd0Bs2CH2 = FCd0Bs2CH.this;
                    fCd0Bs2CH2.B.g(com.secret.prettyhezi.Server.v.k(fCd0Bs2CH2.f6298x, 999));
                    FCd0Bs2CH.this.B.S = true;
                }
                return FCd0Bs2CH.this.B;
            }
            if (i6 == 1) {
                FCd0Bs2CH fCd0Bs2CH3 = FCd0Bs2CH.this;
                if (fCd0Bs2CH3.f6297w.tj.box_follow == 0) {
                    return fCd0Bs2CH3.f6296v.r();
                }
                if (fCd0Bs2CH3.C == null) {
                    fCd0Bs2CH3.C = new com.secret.prettyhezi.View.f(FCd0Bs2CH.this);
                    FCd0Bs2CH fCd0Bs2CH4 = FCd0Bs2CH.this;
                    fCd0Bs2CH4.C.g(com.secret.prettyhezi.Server.v.f(fCd0Bs2CH4.f6298x, 999));
                }
                return FCd0Bs2CH.this.C;
            }
            if (i6 == 2) {
                FCd0Bs2CH fCd0Bs2CH5 = FCd0Bs2CH.this;
                if (fCd0Bs2CH5.E == null) {
                    FCd0Bs2CH fCd0Bs2CH6 = FCd0Bs2CH.this;
                    fCd0Bs2CH5.E = new n0(fCd0Bs2CH6, fCd0Bs2CH6.f6298x);
                }
                return FCd0Bs2CH.this.E;
            }
            if (i6 != 3) {
                return null;
            }
            FCd0Bs2CH fCd0Bs2CH7 = FCd0Bs2CH.this;
            if (fCd0Bs2CH7.f6297w.tj.follow == 0) {
                return fCd0Bs2CH7.f6296v.r();
            }
            if (fCd0Bs2CH7.D == null) {
                fCd0Bs2CH7.D = new e0(FCd0Bs2CH.this);
                FCd0Bs2CH fCd0Bs2CH8 = FCd0Bs2CH.this;
                fCd0Bs2CH8.D.g(com.secret.prettyhezi.Server.v.h(fCd0Bs2CH8.f6298x, 999));
            }
            return FCd0Bs2CH.this.D;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View e() {
            return FCd0Bs2CH.this.f6300z;
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            FCd0Bs2CH fCd0Bs2CH = FCd0Bs2CH.this;
            if (yclh4J3zFJ != fCd0Bs2CH) {
                fCd0Bs2CH.f6296v.t();
            }
        }
    }

    void T0() {
        a0 a0VarR;
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6300z = linearLayout;
        linearLayout.setOrientation(1);
        this.f6300z.setBackgroundColor(-1);
        RelativeLayout relativeLayoutN = N(this.f6300z, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6293s = relativeLayoutN;
        this.f6294t = (TextView) relativeLayoutN.findViewById(12);
        this.A = this.f6293s.getLayoutParams().height;
        boolean z5 = MainApplication.f() == this.f6298x;
        q qVar = new q(this);
        this.f6295u = qVar;
        qVar.f8865b.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(11, -1);
        this.f6293s.addView(this.f6295u, layoutParams);
        if (z5) {
            View zVar = new z(this, R.drawable.ic_settings);
            int iR = g4.h.r(8.0f);
            zVar.setPadding(iR, iR, iR, iR);
            zVar.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#cccccc"), 4.0f)));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
            layoutParams2.rightMargin = g4.h.r(12.0f);
            zVar.setLayoutParams(layoutParams2);
            q qVar2 = this.f6295u;
            qVar2.removeView(qVar2.f8865b);
            this.f6295u.addView(zVar);
            zVar.setOnClickListener(new b());
        } else {
            this.f6295u.f8865b.setOnClickListener(new c());
            this.f6295u.b(this.f6297w.is_follow);
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(g4.h.r(16.0f), 0, 0, 0);
        this.f6300z.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        View dVar = new com.secret.prettyhezi.View.d(this);
        float f6 = 64;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(f6), g4.h.r(f6));
        int iR2 = g4.h.r(10.0f);
        layoutParams3.bottomMargin = iR2;
        layoutParams3.topMargin = iR2;
        linearLayout2.addView(dVar, layoutParams3);
        this.A += g4.h.r(84);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = g4.h.r(6.0f);
        linearLayout2.addView(linearLayout3, layoutParams4);
        TextView textViewB = g4.d.b(this, 18.0f, -16777216, this.f6297w.nk);
        textViewB.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        linearLayout3.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        com.secret.prettyhezi.controls.l lVar = new com.secret.prettyhezi.controls.l(this, 3, this.F);
        this.f6296v = lVar;
        lVar.f(this.f6299y ? 2 : 0);
        this.f6292r.addView(this.f6296v, new FrameLayout.LayoutParams(-1, -1));
        if (IfiGsMFRT.f6777z && (a0VarR = MainApplication.f6868r.r()) != null && a0VarR.mas) {
            this.f6295u.setVisibility(8);
            TextView textViewC = g4.d.c(this, 14, -1, "关闭", 17);
            textViewC.setBackground(g4.h.d(g4.h.b(-65536, 5.0f), g4.h.b(Color.parseColor("#88ff0000"), 5.0f)));
            textViewC.setOnClickListener(new d());
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(36.0f));
            layoutParams5.addRule(11, -1);
            layoutParams5.addRule(15, -1);
            layoutParams5.rightMargin = g4.h.r(12.0f);
            this.f6293s.addView(textViewC, layoutParams5);
        }
    }

    void U0(Intent intent) {
        this.B = null;
        this.C = null;
        J0();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.f6298x = extras.getLong("id");
            this.f6299y = extras.getInt("type") > 0;
        }
        j.o(com.secret.prettyhezi.Server.v.f7323a + com.secret.prettyhezi.Server.v.l(this.f6298x), true, new a(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6292r = B0(3, 4);
        U0(getIntent());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.View.f fVar = this.B;
        if (fVar != null) {
            fVar.b();
        }
        com.secret.prettyhezi.View.f fVar2 = this.C;
        if (fVar2 != null) {
            fVar2.b();
        }
        e0 e0Var = this.D;
        if (e0Var != null) {
            e0Var.b();
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f6292r.removeAllViews();
        U0(intent);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.secret.prettyhezi.controls.l lVar = this.f6296v;
        if (lVar != null) {
            lVar.postDelayed(new f(), 1000L);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        if (this.f6296v == null || System.currentTimeMillis() - this.f6296v.A >= 500) {
            super.startActivity(intent);
        }
    }
}
