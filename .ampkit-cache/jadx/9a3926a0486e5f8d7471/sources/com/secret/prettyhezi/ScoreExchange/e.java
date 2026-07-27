package com.secret.prettyhezi.ScoreExchange;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Payment.HRIkwzDBN;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZmymsHP;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.y;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.i;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.message.LN8s2nY;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class e extends u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static String f7269p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static long f7270q;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Yclh4J3zF f7271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.secret.prettyhezi.ScoreExchange.b f7272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f7273o;

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7274a;

        /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.e$a$a, reason: collision with other inner class name */
        class C0105a implements t.f {
            C0105a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                e.f7269p = null;
                e.f7270q = 0L;
                int i6 = Integer.parseInt(str);
                e.this.f7272n.status = 1;
                e.this.f7272n.chat_id = i6;
                e.this.f7272n.update_time = System.currentTimeMillis() / 1000;
                i.f8614j.g(0);
                if (e.this.f7271m instanceof DmPULkH) {
                    ((DmPULkH) e.this.f7271m).B = e.this.f7272n.id;
                    ((DmPULkH) e.this.f7271m).T0();
                }
            }
        }

        class b extends t.e {
            b(Yclh4J3zF yclh4J3zF, t.f fVar) {
                super(yclh4J3zF, fVar);
            }

            @Override // com.secret.prettyhezi.t.g
            public void f(String str) {
                e.f7269p = str;
                e.f7270q = System.currentTimeMillis();
                super.f(str);
            }
        }

        a(x xVar) {
            this.f7274a = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            e.this.f7271m.j(this.f7274a);
            if (i6 == 1) {
                j.o(v.f7323a + "transaction/buyer/place/json?id=" + e.this.f7272n.id, true, new b(e.this.f7271m, new C0105a()));
            }
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }
        }

        /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.e$b$b, reason: collision with other inner class name */
        class C0106b extends Yclh4J3zF.s {
            C0106b() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                e.this.f7271m.N0(RJ94ToSQ.class);
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.u();
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            double d6 = MainApplication.f6868r.r().integral.all;
            int i6 = MainApplication.f6868r.k().sys.max_score;
            if (e.f7270q > 0 && System.currentTimeMillis() - e.f7270q < 60000 && e.f7269p != null) {
                e.this.f7271m.z(com.secret.prettyhezi.c.b(e.f7269p));
                return;
            }
            if (d6 < i6) {
                if (RJ94ToSQ.T0()) {
                    e.this.f7271m.s(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new c());
                    return;
                } else {
                    e.this.f7271m.E("请先阅读购买流程\n并点击下方“我已阅读”按钮", new C0106b(), true);
                    return;
                }
            }
            e.this.f7271m.E("您已有" + h.F(d6) + "积分，不需要购买，请先消费掉部分积分", new a(), true);
        }
    }

    class c extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.e$c$a$a, reason: collision with other inner class name */
            class C0107a implements a.g {

                /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.e$c$a$a$a, reason: collision with other inner class name */
                class C0108a implements t.f {
                    C0108a() {
                    }

                    @Override // com.secret.prettyhezi.t.f
                    public void a(String str) {
                        if (e.this.f7271m instanceof XWO8XRKV) {
                            ((XWO8XRKV) e.this.f7271m).T0();
                        }
                    }
                }

                C0107a() {
                }

                @Override // com.secret.prettyhezi.Device.a.g
                public void a(String str) {
                    j.r(v.f7323a + "transaction/seller/cancel/json?id=" + e.this.f7272n.id, new v.f(), true, new t.e(e.this.f7271m, new C0108a()));
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                com.secret.prettyhezi.Device.a.h();
                com.secret.prettyhezi.Device.a.b(e.this.f7271m, new C0107a());
            }
        }

        c() {
        }

        @Override // g4.e
        public void a(View view) {
            if ((System.currentTimeMillis() / 1000) - e.this.f7272n.create_time < 600) {
                e.this.f7271m.z("挂单10分钟后才能取消");
            } else {
                e.this.f7271m.D("取消卖单？\n\n每天最多取消3次卖单，否则会暂停交易权限", new String[]{"暂不取消", "取消卖单"}, new a(), true);
            }
        }
    }

    class d extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f7286d;

        d(boolean z5) {
            this.f7286d = z5;
        }

        @Override // g4.e
        public void a(View view) {
            i.f8614j.b(e.this.f7272n.chat_id);
            LN8s2nY.U0(e.this.f7271m, e.this.f7271m instanceof ZmymsHP ? 3 : this.f7286d ? 1 : 2, e.this.f7272n.chat_id, e.this.f7272n);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.ScoreExchange.e$e, reason: collision with other inner class name */
    class C0109e extends g4.e {
        C0109e() {
        }

        @Override // g4.e
        public void a(View view) {
            e.this.f7271m.I("请确保收款方式有效");
            e.this.f7271m.N0(HRIkwzDBN.class);
        }
    }

    public e(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        this.f7271m = yclh4J3zF;
        setBackground(null);
        setPadding(h.r(2.0f), h.r(2.0f), h.r(2.0f), h.r(2.0f));
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f7273o = relativeLayout;
        relativeLayout.setPadding(h.r(12.0f), 0, h.r(12.0f), 0);
        this.f7273o.setBackground(h.b(-1, 5.0f));
        addView(this.f7273o, new LinearLayout.LayoutParams(-1, -1));
    }

    public static LinearLayout p(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.ScoreExchange.b bVar) {
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(100.0f), -2);
        layoutParams.rightMargin = h.r(2.0f);
        linearLayout2.addView(g4.d.b(yclh4J3zF, 16.0f, -16777216, bVar.amount + "积分"), layoutParams);
        linearLayout2.addView(g4.d.b(yclh4J3zF, 16.0f, -65536, h.B(bVar.price) + "元"), new LinearLayout.LayoutParams(h.r(80.0f), -2));
        String str = bVar.payment;
        if (str != null && str.length() > 0) {
            for (String str2 : bVar.payment.split(",")) {
                z zVar = new z(yclh4J3zF, com.secret.prettyhezi.Payment.d.c(Integer.parseInt(str2)));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(12.0f), h.r(12.0f));
                layoutParams2.rightMargin = h.r(4.0f);
                linearLayout2.addView(zVar, layoutParams2);
            }
        }
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        linearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h.r(100.0f), -2);
        layoutParams3.rightMargin = h.r(2.0f);
        linearLayout3.addView(g4.d.b(yclh4J3zF, 10.0f, -7829368, "发布：" + h.v(bVar.create_time)), layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(h.r(100.0f), -2);
        if (bVar.update_time > 0) {
            int i6 = bVar.status;
            linearLayout3.addView(g4.d.b(yclh4J3zF, 10.0f, -7829368, (i6 == 1 ? "下单" : i6 == 2 ? "支付" : i6 == 4 ? "申诉" : i6 == 3 ? "成交" : "更新") + ": " + h.v(bVar.update_time)), layoutParams4);
        }
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        int iR = h.r(6.0f);
        layoutParams5.bottomMargin = iR;
        layoutParams5.topMargin = iR;
        linearLayout.addView(linearLayout3, layoutParams5);
        return linearLayout;
    }

    public static TextView q(Yclh4J3zF yclh4J3zF, String str) {
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, str, 17);
        textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        return textViewC;
    }

    public static TextView r(Yclh4J3zF yclh4J3zF, String str) {
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, str, 17);
        textViewC.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
        return textViewC;
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        TextView textViewR;
        View.OnClickListener c0109e;
        com.secret.prettyhezi.ScoreExchange.b bVar = (com.secret.prettyhezi.ScoreExchange.b) nVar;
        this.f7272n = bVar;
        setBackground(bVar.canTalk() ? h.c(0, 6.0f, -65536, 1.0f) : null);
        this.f7273o.removeAllViews();
        this.f7273o.addView(p(this.f7271m, this.f7272n), new RelativeLayout.LayoutParams(-2, -1));
        LinearLayout linearLayout = new LinearLayout(this.f7271m);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int iR = h.r(60.0f);
        int iR2 = h.r(36.0f);
        Yclh4J3zF yclh4J3zF = this.f7271m;
        boolean z5 = yclh4J3zF instanceof DmPULkH;
        com.secret.prettyhezi.ScoreExchange.b bVar2 = this.f7272n;
        int i6 = bVar2.status;
        if (i6 == 0) {
            if (z5) {
                TextView textViewQ = q(yclh4J3zF, "买入");
                textViewQ.setOnClickListener(new b());
                linearLayout.addView(textViewQ, new LinearLayout.LayoutParams(iR, iR2));
            } else {
                textViewR = r(yclh4J3zF, "取消");
                linearLayout.addView(textViewR, new LinearLayout.LayoutParams(iR, iR2));
                c0109e = new c();
                textViewR.setOnClickListener(c0109e);
            }
        } else if (i6 == 1 || i6 == 4 || i6 == 2) {
            linearLayout.setOrientation(0);
            z zVar = new z(this.f7271m, R.drawable.chat_user);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR2, iR2);
            layoutParams.rightMargin = h.r(6.0f);
            linearLayout.addView(zVar, layoutParams);
            TextView textViewQ2 = q(this.f7271m, this.f7272n.Status());
            textViewQ2.setTextSize(12.0f);
            textViewQ2.setTextColor(-65536);
            linearLayout.addView(textViewQ2, new LinearLayout.LayoutParams(iR, iR2));
            int iE = i.f8614j.e(this.f7272n.chat_id);
            if (iE > 0) {
                y yVar = new y(this.f7271m);
                yVar.b(iE);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(24.0f), h.r(20.0f));
                layoutParams2.rightMargin = h.r(2.0f);
                linearLayout.addView(yVar, 0, layoutParams2);
            }
            setOnClickListener(new d(z5));
        } else {
            textViewR = r(yclh4J3zF, bVar2.Status());
            textViewR.setTextColor(-65536);
            textViewR.setTextSize(14.0f);
            linearLayout.addView(textViewR, new LinearLayout.LayoutParams(iR, iR2));
            if (this.f7272n.status == -3 && (this.f7271m instanceof XWO8XRKV)) {
                c0109e = new C0109e();
                textViewR.setOnClickListener(c0109e);
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11, -1);
        layoutParams3.addRule(15, -1);
        this.f7273o.addView(linearLayout, layoutParams3);
        this.f8158b = h.r(linearLayout.getChildCount() > 1 ? 70.0f : 54.0f);
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f7273o;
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
    void u() {
        x xVar = new x(this.f7271m);
        LinearLayout linearLayout = new LinearLayout(this.f7271m);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        xVar.e(linearLayout);
        TextView textViewB = g4.d.b(this.f7271m, 16.0f, -16777216, "交易须知");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = h.r(10.0f);
        linearLayout.addView(textViewB, layoutParams);
        linearLayout.addView(g4.d.b(this.f7271m, 14.0f, -16777216, "1. 买家须抱着诚信为本的原则交易。\n2. 买家下单后请及时支付款项并点击已付款。\n3. 支付有问题，及时取消交易，重新下单，不要超时。\n4. 不要有任何作弊行为，本系统经过长期实践完善，各种作弊方式都经历过。\n4. 超时未付款，作弊等行为会有惩罚措施，封禁交易权限1天 - 永久。"), new LinearLayout.LayoutParams(-1, -2));
        xVar.d(new String[]{"暂不买入", "确认买入"}, new a(xVar));
        this.f7271m.y(xVar, null, true);
    }

    public e(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.ScoreExchange.b bVar) {
        this(yclh4J3zF);
        a(bVar);
    }
}
