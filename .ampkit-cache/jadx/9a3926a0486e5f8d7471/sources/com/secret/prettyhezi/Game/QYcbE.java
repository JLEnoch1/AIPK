package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Game.Number.GFccD2FL;
import com.secret.prettyhezi.Game.Try.a;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class QYcbE extends QxCkV {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static long f6493x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static m f6494y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6496s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f6498u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f6497t = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6499v = Color.parseColor("#ffff00");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f6500w = null;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            n nVar = (n) com.secret.prettyhezi.f.d(str, n.class);
            if (nVar.code == 200) {
                QYcbE.f6494y = nVar.data;
                QYcbE.this.d1();
                QYcbE.this.a1();
            }
        }
    }

    class b implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f6503b;

        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                com.secret.prettyhezi.Server.z zVar = (com.secret.prettyhezi.Server.z) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.z.class);
                if (zVar.code == 200) {
                    QYcbE.this.Z0();
                } else {
                    f(zVar.err);
                }
            }
        }

        b(int i6, long j6) {
            this.f6502a = i6;
            this.f6503b = j6;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            QYcbE.this.J0();
            com.secret.prettyhezi.j.t(com.secret.prettyhezi.Game.j.a() + "auth/stop/json", com.secret.prettyhezi.f.e(new l(this.f6502a, this.f6503b)), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new a(QYcbE.this));
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.N0(GdIsbP.class);
            }
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.W0();
            }
        }
    }

    class e implements com.secret.prettyhezi.e {
        e() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            QYcbE.this.e1();
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.O0(I848yB.class, 0L);
            }
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.O0(I848yB.class, 1L);
            }
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.N0(ShvRu5E.class);
            }
        }
    }

    class i extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Class f6512d;

        i(Class cls) {
            this.f6512d = cls;
        }

        @Override // g4.e
        protected void a(View view) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                QYcbE.this.q("暂时不可用，请稍后再试");
            } else {
                QYcbE.this.N0(this.f6512d);
            }
        }
    }

    class j extends t.g {
        j(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (str == null) {
                f("游戏服务器暂时不可用，请稍后再试");
                return;
            }
            q qVar = (q) com.secret.prettyhezi.f.d(str, q.class);
            if (qVar.code != 200) {
                QYcbE.this.x0(qVar);
                return;
            }
            QYcbE.f6493x = System.currentTimeMillis();
            com.secret.prettyhezi.Game.j.f6687a = qVar.data;
            QYcbE.this.e1();
            QYcbE.this.b1();
            if (QYcbE.f6494y == null) {
                QYcbE.this.Z0();
            } else {
                QYcbE.this.d1();
            }
        }
    }

    class k extends t.g {
        k(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            a.c cVar = (a.c) com.secret.prettyhezi.f.d(str, a.c.class);
            if (cVar.code != 200) {
                f(cVar.err);
            } else {
                com.secret.prettyhezi.Game.Try.a.f6589a = cVar.data;
                QYcbE.this.O0(GFccD2FL.class, 1L);
            }
        }
    }

    static class l implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f6516d;
        public String passwd = com.secret.prettyhezi.Device.a.a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f6517t;

        l(int i6, long j6) {
            this.f6517t = i6;
            this.f6516d = j6;
        }
    }

    static class m implements Serializable {

        /* JADX INFO: renamed from: g1, reason: collision with root package name */
        public long f6518g1;
        public long g1_at;
        public long[] g1_button;

        /* JADX INFO: renamed from: g2, reason: collision with root package name */
        public long f6519g2;
        public long g2_at;
        public long[] g2_button;

        m() {
        }
    }

    static class n extends com.secret.prettyhezi.Server.w {
        public m data;

        n() {
        }
    }

    class o extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6520b;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ QYcbE f6522d;

            a(QYcbE qYcbE) {
                this.f6522d = qYcbE;
            }

            @Override // g4.e
            protected void a(View view) {
                o.this.b(false);
            }
        }

        class b extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.controls.c[] f6524d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f6525e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long[] f6526f;

            b(com.secret.prettyhezi.controls.c[] cVarArr, int i6, long[] jArr) {
                this.f6524d = cVarArr;
                this.f6525e = i6;
                this.f6526f = jArr;
            }

            @Override // g4.e
            protected void a(View view) {
                boolean zIsSelected = this.f6524d[this.f6525e].isSelected();
                if (!zIsSelected) {
                    for (int i6 = 0; i6 < this.f6526f.length; i6++) {
                        if (i6 != this.f6525e) {
                            this.f6524d[i6].setSelected(false);
                        }
                    }
                }
                this.f6524d[this.f6525e].setSelected(!zIsSelected);
            }
        }

        class c implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.controls.x f6528a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.controls.c[] f6529b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long[] f6530c;

            class a extends Yclh4J3zF.s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ long f6532a;

                a(long j6) {
                    this.f6532a = j6;
                }

                @Override // com.secret.prettyhezi.Yclh4J3zF.s
                public void b() {
                    o oVar = o.this;
                    QYcbE.this.c1(oVar.f6520b, this.f6532a);
                }
            }

            c(com.secret.prettyhezi.controls.x xVar, com.secret.prettyhezi.controls.c[] cVarArr, long[] jArr) {
                this.f6528a = xVar;
                this.f6529b = cVarArr;
                this.f6530c = jArr;
            }

            @Override // com.secret.prettyhezi.controls.x.c
            public void a(int i6) {
                long j6;
                QYcbE.this.j(this.f6528a);
                if (i6 == 1) {
                    int i7 = 0;
                    while (true) {
                        com.secret.prettyhezi.controls.c[] cVarArr = this.f6529b;
                        if (i7 >= cVarArr.length) {
                            j6 = 0;
                            break;
                        } else {
                            if (cVarArr[i7].isSelected()) {
                                j6 = this.f6530c[i7];
                                break;
                            }
                            i7++;
                        }
                    }
                    if (j6 == 0) {
                        QYcbE.this.q("请选择停用时长");
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("确定停用");
                    sb.append(o.this.f6520b == 1 ? "数字" : "夺宝");
                    sb.append("游戏");
                    sb.append(o.this.a(j6));
                    sb.append("?\n\n停用到期前无法再开启");
                    QYcbE.this.C(sb.toString(), new a(j6), false);
                }
            }
        }

        public o(int i6) {
            long j6;
            long j7;
            super(QYcbE.this);
            this.f6520b = i6;
            setOrientation(1);
            setGravity(1);
            m mVar = QYcbE.f6494y;
            if (i6 == 1) {
                j6 = mVar.f6518g1;
                j7 = mVar.g1_at;
            } else {
                j6 = mVar.f6519g2;
                j7 = mVar.g2_at;
            }
            if (j6 != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(i6 != 1 ? "夺宝" : "数字");
                sb.append("游戏已停用至:");
                sb.append(j6 >= 9999 ? "永久" : g4.h.u(j7));
                addView(g4.d.c(QYcbE.this, 12, Color.parseColor("#ff0000"), sb.toString(), 17), new LinearLayout.LayoutParams(g4.h.r(260.0f), g4.h.r(32.0f)));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("停用");
            sb2.append(i6 != 1 ? "夺宝" : "数字");
            sb2.append("游戏?");
            TextView textViewC = g4.d.c(QYcbE.this, 12, Color.parseColor("#888888"), sb2.toString(), 17);
            addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(100.0f), g4.h.r(32.0f)));
            textViewC.setOnClickListener(new a(QYcbE.this));
        }

        String a(long j6) {
            if (j6 < 7) {
                return j6 + "天";
            }
            if (j6 < 30) {
                return (j6 / 7) + "周";
            }
            if (j6 < 360) {
                return (j6 / 30) + "月";
            }
            if (j6 >= 9999) {
                return "永久";
            }
            return (j6 / 360) + "年";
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
        void b(boolean z5) {
            long[] jArr = this.f6520b == 1 ? QYcbE.f6494y.g1_button : QYcbE.f6494y.g2_button;
            LinearLayout linearLayout = new LinearLayout(QYcbE.this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            StringBuilder sb = new StringBuilder();
            sb.append("请选择停用");
            sb.append(this.f6520b == 1 ? "数字" : "夺宝");
            sb.append("游戏时长");
            String string = sb.toString();
            int iR = g4.h.r(90.0f);
            com.secret.prettyhezi.controls.c[] cVarArr = new com.secret.prettyhezi.controls.c[jArr.length];
            for (int i6 = 0; i6 < jArr.length; i6++) {
                com.secret.prettyhezi.controls.c cVar = new com.secret.prettyhezi.controls.c(QYcbE.this, R.drawable.gesture_normal_green, R.drawable.gesture_pressed_green, a(jArr[i6]));
                cVarArr[i6] = cVar;
                cVar.f8423b.setLayoutParams(new LinearLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(24.0f)));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR, -2);
                layoutParams.bottomMargin = g4.h.r(6.0f);
                cVarArr[i6].setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
                linearLayout.addView(cVarArr[i6], layoutParams);
                cVarArr[i6].setOnClickListener(new b(cVarArr, i6, jArr));
            }
            com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(QYcbE.this);
            xVar.h(string, linearLayout, 20);
            xVar.d(new String[]{QYcbE.this.t0(R.string.cancel), QYcbE.this.t0(R.string.ok)}, new c(xVar, cVarArr, jArr));
            QYcbE.this.y(xVar, null, true);
        }
    }

    class p implements Serializable {
        public String cert;
        public String password;
        public String username;

        public p() {
            init();
        }

        public void init() {
            this.cert = com.secret.prettyhezi.Device.a.i();
            this.username = g4.f.a().f();
            this.password = g4.f.a().g();
        }
    }

    class q extends com.secret.prettyhezi.Server.w {
        m0 data;

        q() {
        }
    }

    TextView T0(String str) {
        TextView textViewC = g4.d.c(this, 18, -1, str, 17);
        textViewC.setBackground(g4.h.e(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        return textViewC;
    }

    View U0(String str, String str2, int i6, Class cls) {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackground(g4.h.e(g4.h.c(-16777216, 10.0f, this.f6499v, 5.0f), g4.h.c(Color.parseColor("#666666"), 10.0f, this.f6499v, 5.0f), g4.h.c(Color.parseColor("#666666"), 10.0f, this.f6499v, 5.0f)));
        frameLayout.setOnClickListener(new i(cls));
        frameLayout.addView(g4.d.c(this, 30, this.f6499v, str, 17), new FrameLayout.LayoutParams(-1, -1));
        TextView textViewC = g4.d.c(this, 14, Color.parseColor("#f0f000"), str2, 17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (((double) i6) * 0.8d);
        frameLayout.addView(textViewC, 0, layoutParams);
        return frameLayout;
    }

    void V0() {
        J0();
        com.secret.prettyhezi.j.t(com.secret.prettyhezi.Game.j.a() + "auth/login/json", com.secret.prettyhezi.f.e(new p()), null, 3, new j(this));
    }

    void W0() {
        J0();
        com.secret.prettyhezi.j.t(com.secret.prettyhezi.Game.j.a() + "demo/auth/login/json", "{}", com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new k(this));
    }

    void X0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, g4.h.r(20.0f), 0, g4.h.r(20.0f));
        this.f6496s.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        int iR = g4.h.r(10.0f);
        int i6 = o().x;
        int i7 = (i6 - iR) / 2;
        int iR2 = g4.h.r(160.0f);
        if (i7 > iR2) {
            iR = (i6 - (iR2 * 2)) / 3;
            i7 = iR2;
        }
        View viewU0 = U0("数字\n游戏", "(猜大小)", i7, GFccD2FL.class);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i7, i7);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        linearLayout.addView(viewU0, layoutParams);
        View viewU02 = U0("夺宝\n游戏", "(以小博大)", i7, UaqlB.class);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i7);
        layoutParams2.rightMargin = iR;
        linearLayout.addView(viewU02, layoutParams2);
    }

    void Y0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        this.f6496s.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setBackgroundColor(Color.parseColor("#f0f0f0"));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(10.0f);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        linearLayout2.addView(g4.d.b(this, 16.0f, -16777216, "当前筹码:   "), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB = g4.d.b(this, 26.0f, -16777216, "0");
        this.f6498u = textViewB;
        textViewB.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.f6498u.setBackground(g4.h.b(this.f6499v, 5.0f));
        linearLayout2.addView(this.f6498u, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(g4.d.b(this, 16.0f, -16777216, "   金币"), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = g4.h.r(20.0f);
        linearLayout.addView(linearLayout3, layoutParams2);
        TextView textViewT0 = T0("充值");
        textViewT0.setOnClickListener(new f());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(38.0f));
        layoutParams3.rightMargin = g4.h.r(20.0f);
        linearLayout3.addView(textViewT0, layoutParams3);
        TextView textViewT02 = T0("提现");
        textViewT02.setOnClickListener(new g());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(38.0f));
        layoutParams4.rightMargin = g4.h.r(20.0f);
        linearLayout3.addView(textViewT02, layoutParams4);
        TextView textViewT03 = T0("记录");
        textViewT03.setOnClickListener(new h());
        linearLayout3.addView(textViewT03, new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f)));
    }

    void Z0() {
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Game.j.a() + "auth/button/close/json", com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new a(this));
    }

    void a1() {
        com.secret.prettyhezi.Game.j.b(this, new e());
    }

    void b1() {
        m0 m0Var = com.secret.prettyhezi.Game.j.f6687a;
        if (m0Var == null) {
            return;
        }
        String str = m0Var.notice;
        if (str == null || str.isEmpty()) {
            LinearLayout linearLayout = this.f6497t;
            if (linearLayout != null) {
                ((ViewGroup) linearLayout.getParent()).removeView(this.f6497t);
                this.f6497t = null;
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f6497t;
        if (linearLayout2 == null) {
            LinearLayout linearLayout3 = new LinearLayout(this);
            this.f6497t = linearLayout3;
            linearLayout3.setOrientation(1);
            this.f6497t.setGravity(17);
            this.f6497t.setBackgroundColor(-65536);
            this.f6497t.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f));
            this.f6496s.addView(this.f6497t, 0, new LinearLayout.LayoutParams(-1, -2));
        } else {
            linearLayout2.removeAllViews();
        }
        this.f6497t.addView(g4.d.b(this, 18.0f, -1, "公告"), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC = g4.d.c(this, 16, -1, str, 3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(8.0f);
        this.f6497t.addView(textViewC, layoutParams);
    }

    void c1(int i6, long j6) {
        com.secret.prettyhezi.Device.a.h();
        com.secret.prettyhezi.Device.a.b(this, new b(i6, j6));
    }

    void d1() {
        if (f6494y == null) {
            return;
        }
        if (this.f6500w == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.f6500w = linearLayout;
            linearLayout.setOrientation(1);
            this.f6500w.setGravity(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = g4.h.r(40.0f);
            this.f6496s.addView(this.f6500w, layoutParams);
        }
        this.f6500w.removeAllViews();
        this.f6500w.addView(new o(1), new LinearLayout.LayoutParams(-1, -2));
        this.f6500w.addView(new o(2), new LinearLayout.LayoutParams(-1, -2));
    }

    void e1() {
        this.f6498u.setText(com.secret.prettyhezi.Game.j.f6687a.integral + HttpUrl.FRAGMENT_ENCODE_SET);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f6495r = linearLayoutD0;
        N(linearLayoutD0, "金币游戏");
        this.f6495r.setBackgroundColor(-1);
        W(this.f6495r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f6495r);
        this.f6496s = linearLayoutE;
        linearLayoutE.setGravity(1);
        Y0();
        W(this.f6496s, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        X0();
        R(this.f6496s, Color.parseColor("#aaaaaa"), 0.5f, 12, 0, 12);
        TextView textViewB = g4.d.b(this, 20.0f, -16777216, "* 绝对公正 *");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(20.0f);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        this.f6496s.addView(textViewB, layoutParams);
        this.f6496s.addView(g4.d.b(this, 16.0f, -16777216, "小赌怡情  大赌伤身"), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackground(g4.h.d(g4.h.b(-65536, 10.0f), g4.h.b(Color.parseColor("#dd000000"), 10.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(200.0f), g4.h.r(100.0f));
        layoutParams2.topMargin = g4.h.r(30.0f);
        layoutParams2.bottomMargin = g4.h.r(20.0f);
        this.f6496s.addView(linearLayout, layoutParams2);
        linearLayout.addView(g4.d.c(this, 28, -1, "赢家榜", 17), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB2 = g4.d.b(this, 14.0f, -1, "看看大家都赢了多少");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = g4.h.r(6.0f);
        linearLayout.addView(textViewB2, layoutParams3);
        linearLayout.setOnClickListener(new c());
        com.secret.prettyhezi.Game.Try.a.b(this, this.f6496s).setOnClickListener(new d());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if ((System.currentTimeMillis() - f6493x) / 1000 > 3600 || com.secret.prettyhezi.Game.j.f6687a == null) {
            if (com.secret.prettyhezi.Game.j.f6687a == null) {
                f6494y = null;
            }
            V0();
        } else {
            e1();
            b1();
            a1();
            d1();
        }
    }
}
