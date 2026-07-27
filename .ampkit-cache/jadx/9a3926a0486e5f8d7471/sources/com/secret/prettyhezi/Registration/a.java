package com.secret.prettyhezi.Registration;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZmymsHP;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.y;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.message.LN8s2nY;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
public class a extends u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f7186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static long f7187q;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Yclh4J3zF f7188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.secret.prettyhezi.ScoreExchange.b f7189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f7190o;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.a$a, reason: collision with other inner class name */
    class C0095a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7191a;

        C0095a(x xVar) {
            this.f7191a = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            a.this.f7188m.j(this.f7191a);
            if (i6 == 1) {
                a.this.s();
            }
        }
    }

    class b implements t.f {
        b() {
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            a.f7186p = null;
            a.f7187q = 0L;
            com.secret.prettyhezi.i.f8614j.g(2);
            if (a.this.f7188m instanceof XLP4p1wpM) {
                ((XLP4p1wpM) a.this.f7188m).T0();
            }
        }
    }

    class c extends t.e {
        c(Yclh4J3zF yclh4J3zF, t.f fVar) {
            super(yclh4J3zF, fVar);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            a.f7186p = str;
            a.f7187q = System.currentTimeMillis();
            super.f(str);
        }
    }

    class d extends g4.e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.a$d$a, reason: collision with other inner class name */
        class C0096a extends Yclh4J3zF.s {
            C0096a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                a.this.f7188m.N0(BdjWNIeF.class);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.t();
            }
        }

        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (a.f7187q > 0 && System.currentTimeMillis() - a.f7187q < 60000 && a.f7186p != null) {
                a.this.f7188m.z(com.secret.prettyhezi.c.b(a.f7186p));
            } else if (BdjWNIeF.T0()) {
                a.this.f7188m.s(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new b());
            } else {
                a.this.f7188m.E("请先阅读购买流程\n并点击下方“我已阅读”按钮", new C0096a(), true);
            }
        }
    }

    class e extends g4.e {

        /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.a$e$a, reason: collision with other inner class name */
        class C0097a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.a$e$a$a, reason: collision with other inner class name */
            class C0098a implements a.g {

                /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.a$e$a$a$a, reason: collision with other inner class name */
                class C0099a implements t.f {
                    C0099a() {
                    }

                    @Override // com.secret.prettyhezi.t.f
                    public void a(String str) {
                        if (a.this.f7188m instanceof AmpQEoT) {
                            ((AmpQEoT) a.this.f7188m).T0();
                        }
                    }
                }

                C0098a() {
                }

                @Override // com.secret.prettyhezi.Device.a.g
                public void a(String str) {
                    com.secret.prettyhezi.j.r(v.f7323a + "registration/seller/json", new n("c", a.this.f7189n.id), true, new t.e(a.this.f7188m, new C0099a()));
                }
            }

            C0097a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.b(a.this.f7188m, new C0098a());
            }
        }

        e() {
        }

        @Override // g4.e
        public void a(View view) {
            if ((System.currentTimeMillis() / 1000) - a.this.f7189n.create_time < 600) {
                a.this.f7188m.z("挂单10分钟后才能取消");
            } else {
                a.this.f7188m.D("取消卖单？\n\n每天最多取消3次卖单，否则会暂停交易权限", new String[]{"暂不取消", "取消卖单"}, new C0097a(), true);
            }
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            a.this.u();
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        public void a(View view) {
            a.this.f7188m.I("请确保收款方式有效");
            a.this.f7188m.N0(HRIkwzDBN.class);
        }
    }

    public a(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f7188m = yclh4J3zF;
        setBackground(null);
        setPadding(g4.h.r(2.0f), g4.h.r(2.0f), g4.h.r(2.0f), g4.h.r(2.0f));
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f7190o = relativeLayout;
        relativeLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        this.f7190o.setBackground(g4.h.b(-1, 5.0f));
        addView(this.f7190o, new LinearLayout.LayoutParams(-1, -1));
    }

    public static LinearLayout p(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.ScoreExchange.b bVar) {
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        new LinearLayout.LayoutParams(g4.h.r(100.0f), -2).rightMargin = g4.h.r(2.0f);
        linearLayout2.addView(g4.d.b(yclh4J3zF, 16.0f, -65536, g4.h.B(bVar.price) + "元"), new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
        String str = bVar.payment;
        if (str != null && str.length() > 0) {
            for (String str2 : bVar.payment.split(",")) {
                z zVar = new z(yclh4J3zF, com.secret.prettyhezi.Payment.d.c(Integer.parseInt(str2)));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(12.0f), g4.h.r(12.0f));
                layoutParams.rightMargin = g4.h.r(4.0f);
                linearLayout2.addView(zVar, layoutParams);
            }
        }
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        linearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(100.0f), -2);
        layoutParams2.rightMargin = g4.h.r(2.0f);
        linearLayout3.addView(g4.d.b(yclh4J3zF, 10.0f, -7829368, "发布：" + g4.h.v(bVar.create_time)), layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(100.0f), -2);
        if (bVar.update_time > 0) {
            int i6 = bVar.status;
            linearLayout3.addView(g4.d.b(yclh4J3zF, 10.0f, -7829368, (i6 == 1 ? "下单" : i6 == 2 ? "付款" : i6 == 4 ? "申诉" : i6 == 3 ? "成交" : "更新") + "：" + g4.h.v(bVar.update_time)), layoutParams3);
        }
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        int iR = g4.h.r(6.0f);
        layoutParams4.bottomMargin = iR;
        layoutParams4.topMargin = iR;
        linearLayout.addView(linearLayout3, layoutParams4);
        return linearLayout;
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        TextView textViewR;
        View.OnClickListener gVar;
        com.secret.prettyhezi.ScoreExchange.b bVar = (com.secret.prettyhezi.ScoreExchange.b) nVar;
        this.f7189n = bVar;
        setBackground(bVar.canTalk() ? g4.h.c(0, 6.0f, -65536, 1.0f) : null);
        this.f7190o.removeAllViews();
        this.f7190o.addView(p(this.f7188m, this.f7189n), new RelativeLayout.LayoutParams(-2, -1));
        LinearLayout linearLayout = new LinearLayout(this.f7188m);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int iR = g4.h.r(60.0f);
        int iR2 = g4.h.r(36.0f);
        com.secret.prettyhezi.ScoreExchange.b bVar2 = this.f7189n;
        int i6 = bVar2.status;
        if (i6 == 0) {
            if (MainApplication.f6868r.r().grade == 0) {
                TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(this.f7188m, "买入");
                textViewQ.setOnClickListener(new d());
                linearLayout.addView(textViewQ, new LinearLayout.LayoutParams(iR, iR2));
            } else {
                textViewR = com.secret.prettyhezi.ScoreExchange.e.r(this.f7188m, "取消");
                linearLayout.addView(textViewR, new LinearLayout.LayoutParams(iR, iR2));
                gVar = new e();
                textViewR.setOnClickListener(gVar);
            }
        } else if (i6 == 1 || i6 == 4 || i6 == 2) {
            linearLayout.setOrientation(0);
            z zVar = new z(this.f7188m, R.drawable.chat_user);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR2, iR2);
            layoutParams.rightMargin = g4.h.r(6.0f);
            linearLayout.addView(zVar, layoutParams);
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(this.f7188m, this.f7189n.Status());
            textViewQ2.setTextSize(12.0f);
            textViewQ2.setTextColor(-65536);
            linearLayout.addView(textViewQ2, new LinearLayout.LayoutParams(iR, iR2));
            int iE = com.secret.prettyhezi.i.f8614j.e(this.f7189n.chat_id);
            if (iE > 0) {
                y yVar = new y(this.f7188m);
                yVar.b(iE);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(20.0f));
                layoutParams2.rightMargin = g4.h.r(2.0f);
                linearLayout.addView(yVar, 0, layoutParams2);
            }
            setOnClickListener(new f());
        } else {
            textViewR = com.secret.prettyhezi.ScoreExchange.e.r(this.f7188m, bVar2.Status());
            textViewR.setTextColor(-65536);
            textViewR.setTextSize(14.0f);
            linearLayout.addView(textViewR, new LinearLayout.LayoutParams(iR, iR2));
            if (this.f7189n.status == -3 && (this.f7188m instanceof AmpQEoT)) {
                gVar = new g();
                textViewR.setOnClickListener(gVar);
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11, -1);
        layoutParams3.addRule(15, -1);
        this.f7190o.addView(linearLayout, layoutParams3);
        this.f8158b = g4.h.r(linearLayout.getChildCount() > 1 ? 80.0f : 54.0f);
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f7190o;
    }

    void s() {
        com.secret.prettyhezi.j.r(v.f7323a + "registration/buyer/json", new i("b", this.f7189n.id), true, new c(this.f7188m, new b()));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void t() {
        x xVar = new x(this.f7188m);
        LinearLayout linearLayout = new LinearLayout(this.f7188m);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        xVar.e(linearLayout);
        TextView textViewB = g4.d.b(this.f7188m, 16.0f, -16777216, "交易须知");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        linearLayout.addView(textViewB, layoutParams);
        linearLayout.addView(g4.d.b(this.f7188m, 14.0f, -16777216, XLP4p1wpM.U0()), new LinearLayout.LayoutParams(-1, -2));
        xVar.d(new String[]{"暂不买入", "确认买入"}, new C0095a(xVar));
        xVar.c(1, 5);
        this.f7188m.y(xVar, null, false);
    }

    public void u() {
        Yclh4J3zF yclh4J3zF = this.f7188m;
        if (yclh4J3zF instanceof ZmymsHP) {
            com.secret.prettyhezi.ScoreExchange.b bVar = this.f7189n;
            LN8s2nY.W0(yclh4J3zF, 3, bVar.chat_id, bVar);
            return;
        }
        boolean z5 = MainApplication.f6868r.r().grade == 0;
        com.secret.prettyhezi.i.f8614j.b(this.f7189n.chat_id);
        Yclh4J3zF yclh4J3zF2 = this.f7188m;
        int i6 = z5 ? 1 : 2;
        com.secret.prettyhezi.ScoreExchange.b bVar2 = this.f7189n;
        LN8s2nY.W0(yclh4J3zF2, i6, bVar2.chat_id, bVar2);
    }

    public a(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.ScoreExchange.b bVar) {
        this(yclh4J3zF);
        a(bVar);
    }
}
