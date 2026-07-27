package com.secret.prettyhezi.Registration;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class XLP4p1wpM extends QxCkV {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static long f7172w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f7173x = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f7177u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    com.secret.prettyhezi.Registration.a f7178v = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            XLP4p1wpM.this.N0(BdjWNIeF.class);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - XLP4p1wpM.f7172w <= 3000) {
                XLP4p1wpM.this.A("请不要频繁刷新");
            } else {
                XLP4p1wpM.f7172w = jCurrentTimeMillis;
                XLP4p1wpM.this.T0();
            }
        }
    }

    class c extends t.g {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.Registration.a f7182a;

            a(com.secret.prettyhezi.Registration.a aVar) {
                this.f7182a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7182a.u();
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.ScoreExchange.c cVar = (com.secret.prettyhezi.ScoreExchange.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.ScoreExchange.c.class);
            if (cVar.code != 200) {
                f.a();
                d(cVar.err);
                return;
            }
            com.secret.prettyhezi.ScoreExchange.b[] bVarArr = cVar.data;
            if (bVarArr != null && bVarArr.length > 0) {
                com.secret.prettyhezi.ScoreExchange.b bVar = null;
                for (com.secret.prettyhezi.ScoreExchange.b bVar2 : bVarArr) {
                    int i6 = bVar2.status;
                    if (i6 == 1 || i6 == 2 || i6 == 4) {
                        bVar = bVar2;
                    }
                    com.secret.prettyhezi.Registration.a aVar = new com.secret.prettyhezi.Registration.a(XLP4p1wpM.this, bVar2);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, aVar.getItemHeight());
                    int iR = g4.h.r(2.0f);
                    layoutParams.bottomMargin = iR;
                    layoutParams.topMargin = iR;
                    XLP4p1wpM.this.f7175s.addView(aVar, layoutParams);
                    if (bVar != null && bVar2 == bVar) {
                        XLP4p1wpM.this.f7178v = aVar;
                        if (!XLP4p1wpM.f7173x) {
                            XLP4p1wpM.f7173x = true;
                            aVar.postDelayed(new a(aVar), 50L);
                        }
                    }
                    com.secret.prettyhezi.i.f8614j.g(2);
                }
                if (bVar != null) {
                    return;
                }
            }
            XLP4p1wpM.this.J0();
            XLP4p1wpM.this.V0();
        }
    }

    class d extends t.g {
        d(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, com.secret.prettyhezi.ScoreExchange.b.class);
            if (oVarC.code != 200) {
                f.a();
                d(oVarC.err);
                return;
            }
            com.secret.prettyhezi.Server.n[] nVarArr = oVarC.data.items;
            if (nVarArr == null || nVarArr.length <= 0) {
                XLP4p1wpM.this.f7175s.addView(g4.d.c(XLP4p1wpM.this, 16, -16777216, "暂时没有卖单，请稍后再试...", 17), new LinearLayout.LayoutParams(-1, g4.h.r(160.0f)));
                return;
            }
            for (com.secret.prettyhezi.Server.n nVar : nVarArr) {
                com.secret.prettyhezi.Registration.a aVar = new com.secret.prettyhezi.Registration.a(XLP4p1wpM.this, (com.secret.prettyhezi.ScoreExchange.b) nVar);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, aVar.getItemHeight());
                int iR = g4.h.r(2.0f);
                layoutParams.bottomMargin = iR;
                layoutParams.topMargin = iR;
                XLP4p1wpM.this.f7175s.addView(aVar, layoutParams);
            }
        }
    }

    class e extends Yclh4J3zF.s {
        e() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            XLP4p1wpM.this.finish();
        }
    }

    static String U0() {
        return "本系统全自动运行，所有行为均为用户或者用户之间的行为。\n所以请一定严格按照规则操作，一旦违规系统的惩罚至少是封权限。\n虽然有仲裁机制，但是尽量不要走到仲裁这一步，因为我是不定期上线仲裁的。\n购买注册流程：\n1. 保存卖家收款码，或直接用另一个手机扫卖家收款码\n2. 用相应的付款软件严格按照订单金额付款\n3. 在沟通页面点击已付款\n4. 等待卖家确认后就可以注册账号了。\n5. 交易过程中卸载App会导致交易失败。";
    }

    public void T0() {
        if (System.currentTimeMillis() - this.f7177u < 1000) {
            return;
        }
        this.f7177u = System.currentTimeMillis();
        this.f7178v = null;
        this.f7175s.removeAllViews();
        J0();
        W0();
    }

    void V0() {
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "registration/json", true, new d(this));
    }

    void W0() {
        com.secret.prettyhezi.j.r(v.f7323a + "registration/buyer/json", new g("a"), true, new c(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7174r = linearLayoutD0;
        RelativeLayout relativeLayoutO = O(linearLayoutD0, "买注册码(刷新)", "帮助", new a());
        f7172w = System.currentTimeMillis();
        relativeLayoutO.setOnClickListener(new b());
        LinearLayout linearLayoutE = e(this.f7174r);
        this.f7176t = linearLayoutE;
        linearLayoutE.setGravity(1);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7175s = linearLayout;
        linearLayout.setOrientation(1);
        this.f7175s.setGravity(1);
        this.f7176t.addView(this.f7175s, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        T0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected void w0() {
        if (this.f7178v != null) {
            E("你正在购买注册码，请时时关注购买进度。", new e(), false);
        } else {
            super.w0();
        }
    }
}
