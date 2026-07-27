package com.secret.prettyhezi.Game;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.FCd0Bs2CH;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class Pg9LpZuWU extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f6468r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    y f6470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f6471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public LinearLayout f6472v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d0 f6473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LinearLayout f6474x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.Game.a f6475y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f6469s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public LinearLayout f6476z = null;
    TextView A = null;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            n nVar = (n) com.secret.prettyhezi.f.d(str, n.class);
            if (nVar.code != 200) {
                Pg9LpZuWU.this.e1();
                if (!nVar.err.equals("GameEndedErr")) {
                    f(nVar.err);
                    return;
                } else {
                    Pg9LpZuWU.this.A("已抢完");
                    Pg9LpZuWU.this.d1();
                    return;
                }
            }
            Pg9LpZuWU.this.A("恭喜您抢到" + nVar.data.num + "注");
            Pg9LpZuWU.this.U0(nVar.data);
            int iPrice = nVar.data.num * Pg9LpZuWU.this.f6470t.Price();
            m0 m0Var = com.secret.prettyhezi.Game.j.f6687a;
            m0Var.integral = m0Var.integral - iPrice;
            Pg9LpZuWU.this.A.setText(com.secret.prettyhezi.Game.j.f6687a.integral + HttpUrl.FRAGMENT_ENCODE_SET);
            Pg9LpZuWU.this.e1();
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code != 200) {
                f(pVar.err);
                return;
            }
            Pg9LpZuWU pg9LpZuWU = Pg9LpZuWU.this;
            y yVar = pg9LpZuWU.f6470t;
            long j6 = yVar.id;
            p.a aVar = pVar.data;
            if (j6 == aVar.id) {
                yVar.sy_share = aVar.sy_share;
                pg9LpZuWU.f6473w.b(yVar);
                Pg9LpZuWU pg9LpZuWU2 = Pg9LpZuWU.this;
                if (pg9LpZuWU2.f6470t.sy_share == 0) {
                    pg9LpZuWU2.d1();
                }
            }
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            o oVar = (o) com.secret.prettyhezi.f.d(str, o.class);
            if (oVar.code != 200) {
                f(oVar.err);
                return;
            }
            w[] wVarArr = oVar.data;
            if (wVarArr == null || wVarArr.length <= 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                w[] wVarArr2 = oVar.data;
                if (i6 >= wVarArr2.length) {
                    return;
                }
                Pg9LpZuWU.this.U0(wVarArr2[i6]);
                i6++;
            }
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(Pg9LpZuWU.this, (Class<?>) ZMGlL.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", Pg9LpZuWU.this.f6469s);
            bundle.putString("extra", Pg9LpZuWU.this.f6470t.title);
            intent.putExtras(bundle);
            Pg9LpZuWU.this.startActivity(intent);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            Pg9LpZuWU.this.b1();
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        protected void a(View view) {
            Pg9LpZuWU.this.O0(I848yB.class, 0L);
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        protected void a(View view) {
            Pg9LpZuWU.this.N0(XUDZFR.class);
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        protected void a(View view) {
            Pg9LpZuWU.this.P0(FCd0Bs2CH.class, r5.f6470t.win_user.user_id, 1);
        }
    }

    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        protected void a(View view) {
            Pg9LpZuWU pg9LpZuWU = Pg9LpZuWU.this;
            pg9LpZuWU.O0(EtG7tLLR.class, pg9LpZuWU.f6470t.id);
        }
    }

    class j extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f0 f6486d;

        j(f0 f0Var) {
            this.f6486d = f0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(Pg9LpZuWU.this, (Class<?>) StIlU2J.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", this.f6486d.number_id);
            bundle.putString("extra", this.f6486d.number_no);
            intent.putExtras(bundle);
            Pg9LpZuWU.this.startActivity(intent);
        }
    }

    class k extends t.g {

        class a extends g4.e {
            a() {
            }

            @Override // g4.e
            protected void a(View view) {
                Pg9LpZuWU.this.d1();
            }
        }

        k(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                Pg9LpZuWU.this.x0(zVar);
                return;
            }
            Pg9LpZuWU pg9LpZuWU = Pg9LpZuWU.this;
            y yVar = zVar.data;
            pg9LpZuWU.f6470t = yVar;
            pg9LpZuWU.f6473w.a(yVar);
            Pg9LpZuWU.this.f6474x.removeAllViews();
            Pg9LpZuWU pg9LpZuWU2 = Pg9LpZuWU.this;
            y yVar2 = pg9LpZuWU2.f6470t;
            int i6 = yVar2.open;
            if (i6 == 1 || (i6 == 2 && yVar2.result == 0)) {
                pg9LpZuWU2.A(i6 == 1 ? "暂时不能下注，请稍后再来" : "你已经暂停夺宝游戏，不能夺宝");
            }
            Pg9LpZuWU pg9LpZuWU3 = Pg9LpZuWU.this;
            int i7 = pg9LpZuWU3.f6470t.result;
            if (i7 == 0) {
                pg9LpZuWU3.T0();
            } else if (i7 == 1) {
                TextView textViewC = g4.d.c(pg9LpZuWU3, 22, -65536, "正在生成抽奖结果", 17);
                Pg9LpZuWU.this.f6474x.addView(textViewC, new LinearLayout.LayoutParams(-1, g4.h.r(100.0f)));
                textViewC.setOnClickListener(new a());
            } else if (i7 > 1) {
                pg9LpZuWU3.Y0();
                Pg9LpZuWU.this.X0();
            }
            Pg9LpZuWU pg9LpZuWU4 = Pg9LpZuWU.this;
            pg9LpZuWU4.a1(pg9LpZuWU4.f6468r);
        }
    }

    class l extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6490a;

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                l lVar = l.this;
                Pg9LpZuWU.this.c1(lVar.f6490a);
            }
        }

        l(int i6) {
            this.f6490a = i6;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.b(Pg9LpZuWU.this, new a());
        }
    }

    static class m implements Serializable {
        int buyNums;
        long id;
        String passwd = com.secret.prettyhezi.Device.a.a();

        public m(long j6, int i6) {
            this.id = j6;
            this.buyNums = i6;
        }
    }

    static class n extends com.secret.prettyhezi.Server.w {
        public w data;

        n() {
        }
    }

    static class o extends com.secret.prettyhezi.Server.w {
        public w[] data;

        o() {
        }
    }

    static class p extends com.secret.prettyhezi.Server.w {
        a data;

        static class a implements Serializable {
            public long id;
            public int sy_share;

            a() {
            }
        }

        p() {
        }
    }

    void T0() {
        this.f6475y = new com.secret.prettyhezi.Game.a(this, "下", "注");
        this.f6474x.addView(this.f6475y, new LinearLayout.LayoutParams(-2, g4.h.r(42.0f)));
        TextView textViewC = g4.d.c(this, 16, -1, "立即夺宝", 17);
        textViewC.setBackground(g4.h.e(g4.h.b(-65536, 5.0f), g4.h.b(Color.parseColor("#aa0000"), 5.0f), g4.h.b(Color.parseColor("#cccccc"), 5.0f)));
        int i6 = this.f6470t.open;
        if (i6 == 1 || i6 == 2) {
            textViewC.setEnabled(false);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(150.0f), g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(20.0f);
        textViewC.setOnClickListener(new e());
        this.f6474x.addView(textViewC, layoutParams);
        R(this.f6474x, Color.parseColor("#cccccc"), 0.5f, 12, 20, 12);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(0, g4.h.r(12.0f), 0, g4.h.r(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        this.f6474x.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#555555"), "  我的金币: ");
        this.A = g4.d.a(this, 14.0f, Color.parseColor("#ffcc00"));
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.A, new LinearLayout.LayoutParams(-2, -2));
        this.A.setText(com.secret.prettyhezi.Game.j.f6687a.integral + HttpUrl.FRAGMENT_ENCODE_SET);
        TextView textViewC2 = g4.d.c(this, 14, -1, "充币", 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(32.0f));
        layoutParams2.leftMargin = g4.h.r(12.0f);
        textViewC2.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 6.0f)));
        linearLayout.addView(textViewC2, layoutParams2);
        linearLayout.setOnClickListener(new f());
        TextView textViewC3 = g4.d.c(this, 14, -1, "我的夺宝", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(32.0f));
        layoutParams3.leftMargin = g4.h.r(12.0f);
        textViewC3.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 6.0f)));
        linearLayout.addView(textViewC3, layoutParams3);
        textViewC3.setOnClickListener(new g());
    }

    void U0(w wVar) {
        if (this.f6476z == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.f6476z = linearLayout;
            linearLayout.setPadding(g4.h.r(12.0f), g4.h.r(20.0f), g4.h.r(12.0f), 0);
            this.f6476z.setOrientation(1);
            new LinearLayout.LayoutParams(-1, -2).topMargin = g4.h.r(16.0f);
            this.f6472v.addView(this.f6476z);
            this.f6476z.addView(g4.d.b(this, 16.0f, -16777216, "我的夺宝号码"));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = g4.h.r(10.0f);
            this.f6476z.addView(x.a(this), layoutParams);
            X(this.f6476z, Color.parseColor("#cccccc"), 0.5f, 0, 10, 0);
        }
        x xVar = new x(this);
        xVar.b(wVar);
        this.f6476z.addView(xVar, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
        R(this.f6476z, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
    }

    LinearLayout V0(String str) {
        return StIlU2J.T0(this, this.f6474x, str, 65);
    }

    void W0(String str, String str2) {
        StIlU2J.V0(this, this.f6474x, str, str2, 65);
    }

    void X0() {
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, "开奖详情:");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = g4.h.r(8.0f);
        layoutParams.leftMargin = g4.h.r(12.0f);
        this.f6474x.addView(textViewB, layoutParams);
        f0 f0Var = this.f6470t.open_award;
        W0("起止号码", HttpUrl.FRAGMENT_ENCODE_SET + f0Var.begin_number);
        LinearLayout linearLayoutV0 = V0("时间求和");
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayoutV0.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), f0Var.limit_n_num + " - "), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB2 = g4.d.b(this, 12.0f, Color.parseColor("#0000ff"), "夺宝下注详情");
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(任选50条订单时间求和,不足50取全部订单)"), new LinearLayout.LayoutParams(-2, -2));
        textViewB2.setOnClickListener(new i());
        LinearLayout linearLayoutV02 = V0("5位数字");
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        linearLayoutV02.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
        linearLayout4.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), f0Var.str_sum + " - "), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB3 = g4.d.b(this, 12.0f, Color.parseColor("#0000ff"), "数字游戏详情");
        linearLayout4.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(同期数字游戏开奖串五位数字)"), new LinearLayout.LayoutParams(-2, -2));
        textViewB3.setOnClickListener(new j(f0Var));
        LinearLayout linearLayoutV03 = V0("余数计算");
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(1);
        linearLayoutV03.addView(linearLayout5, new LinearLayout.LayoutParams(0, -2, 1.0f));
        long j6 = (f0Var.limit_n_num + Long.parseLong(f0Var.str_sum)) % ((long) this.f6470t.share);
        linearLayout5.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), "(" + f0Var.limit_n_num + k5.d.ANY_NON_NULL_MARKER + f0Var.str_sum + ")%" + this.f6470t.share + "=" + j6), new LinearLayout.LayoutParams(-2, -2));
        linearLayout5.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(时间之和+五位数字) 除以 总注数 取余数"), new LinearLayout.LayoutParams(-2, -2));
        StringBuilder sb = new StringBuilder();
        sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
        sb.append(j6);
        W0("余数", sb.toString());
        LinearLayout linearLayoutV04 = V0("幸运数字");
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(1);
        linearLayoutV04.addView(linearLayout6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout6.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), f0Var.begin_number + k5.d.ANY_NON_NULL_MARKER + j6 + "=" + (f0Var.begin_number + j6)), new LinearLayout.LayoutParams(-2, -2));
        linearLayout6.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(起止号码 + 余数)"), new LinearLayout.LayoutParams(-2, -2));
    }

    void Y0() {
        if (this.f6470t.win_user != null) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setBackground(g4.h.d(g4.h.b(Color.parseColor("#ff0000"), 10.0f), g4.h.b(Color.parseColor("#ee0000"), 10.0f)));
            linearLayout.setPadding(0, 0, 0, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(100.0f));
            int iR = g4.h.r(12.0f);
            layoutParams.rightMargin = iR;
            layoutParams.leftMargin = iR;
            layoutParams.topMargin = g4.h.r(12.0f);
            layoutParams.bottomMargin = g4.h.r(20.0f);
            this.f6474x.addView(linearLayout, layoutParams);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(81);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
            linearLayout2.addView(g4.d.c(this, 14, Color.parseColor("#f0f0f0"), "幸运号码:", 5), new LinearLayout.LayoutParams(g4.h.r(80.0f), -2));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(190.0f), -2);
            layoutParams2.leftMargin = g4.h.r(10.0f);
            linearLayout2.addView(g4.d.b(this, 28.0f, Color.parseColor("#f0f0f0"), HttpUrl.FRAGMENT_ENCODE_SET + this.f6470t.open_award.lucky_number), layoutParams2);
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(81);
            linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
            linearLayout3.addView(g4.d.c(this, 14, Color.parseColor("#f0f0f0"), "中奖人:", 5), new LinearLayout.LayoutParams(g4.h.r(80.0f), -2));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(190.0f), -2);
            layoutParams3.leftMargin = g4.h.r(10.0f);
            TextView textViewB = g4.d.b(this, 28.0f, Color.parseColor("#f0f0f0"), HttpUrl.FRAGMENT_ENCODE_SET + this.f6470t.win_user.username);
            textViewB.setSingleLine();
            linearLayout3.addView(textViewB, layoutParams3);
            linearLayout.setOnClickListener(new h());
        }
    }

    void Z0() {
        LinearLayout linearLayout = this.f6476z;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 3) {
                return;
            } else {
                this.f6476z.removeViewAt(childCount);
            }
        }
    }

    public void a1(long j6) {
        Z0();
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Game.j.a() + "loot/record/json?lootid=" + j6, com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new c(this));
    }

    void b1() {
        long j6 = this.f6470t.pn;
        if (j6 > 0 && j6 > System.currentTimeMillis() / 1000) {
            A("您的对应权限未过期，不能夺宝本内容");
            return;
        }
        int iA = this.f6475y.a();
        if (iA <= 0) {
            q("请填写正确的下注额");
            return;
        }
        C("确定花" + (this.f6470t.Price() * iA) + "金币下" + iA + "注" + this.f6470t.title + "?", new l(iA), false);
    }

    void c1(int i6) {
        J0();
        com.secret.prettyhezi.j.t(com.secret.prettyhezi.Game.j.a() + "loot/bet/json", com.secret.prettyhezi.f.e(new m(this.f6470t.id, i6)), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new a(this));
    }

    void d1() {
        J0();
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Game.j.a() + "loot/view/json?id=" + this.f6468r, com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new k(this));
    }

    void e1() {
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Game.j.a() + "loot/syshare/json?id=" + this.f6470t.id, com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new b(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6468r = extras.getLong("id");
            this.f6469s = extras.getInt("type", -1);
        }
        LinearLayout linearLayoutD0 = D0();
        this.f6471u = linearLayoutD0;
        if (this.f6469s == -1) {
            N(linearLayoutD0, "夺宝详情");
        } else {
            O(linearLayoutD0, "夺宝游戏", "往期回顾", new d());
        }
        X(this.f6471u, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
        LinearLayout linearLayoutE = e(this.f6471u);
        this.f6472v = linearLayoutE;
        linearLayoutE.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.f6472v.setPadding(0, 0, 0, g4.h.r(20.0f));
        this.f6472v.setBackgroundColor(-1);
        d0 d0Var = new d0(this);
        this.f6473w = d0Var;
        this.f6472v.addView(d0Var, new LinearLayout.LayoutParams(-1, -2));
        X(this.f6472v, Color.parseColor("#cccccc"), 0.5f, 12, 12, 12);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6474x = linearLayout;
        linearLayout.setOrientation(1);
        this.f6474x.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(12.0f);
        this.f6472v.addView(this.f6474x, layoutParams);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        y yVar = this.f6470t;
        if (yVar == null || yVar.result < 2) {
            d1();
        }
    }
}
