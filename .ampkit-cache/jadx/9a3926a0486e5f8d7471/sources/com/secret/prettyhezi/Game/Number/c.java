package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.Game.Number.k;
import com.secret.prettyhezi.Game.j;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import e4.c;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class c extends LinearLayout implements i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f6392m = {"大", "小", "单", "双", "大单", "大双", "小单", "小双"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static int f6393n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GFccD2FL f6394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.secret.prettyhezi.Game.Number.b[] f6395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e4.c f6396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e4.c f6397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f6398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f6399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    TextView f6400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.secret.prettyhezi.Game.Number.a f6401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    TextView f6402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f6403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LinearLayout f6404l;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6405b;

        a(int i6) {
            this.f6405b = i6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.n(this.f6405b);
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6408c;

        b(boolean z5, int i6) {
            this.f6407b = z5;
            this.f6408c = i6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f6407b) {
                c cVar = c.this;
                cVar.f6399g += cVar.f6394b.L.buttons[this.f6408c];
                c.a aVar = new c.a(view.getWidth(), view.getHeight());
                ((ViewGroup.MarginLayoutParams) aVar).rightMargin = g4.h.r(4.0f);
                ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(4.0f);
                c cVar2 = c.this;
                cVar2.f6397e.addView(cVar2.j(this.f6408c, false), aVar);
            } else {
                c cVar3 = c.this;
                cVar3.f6399g -= cVar3.f6394b.L.buttons[this.f6408c];
                ((ViewGroup) view.getParent()).removeView(view);
            }
            c.this.m();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.Game.Number.c$c, reason: collision with other inner class name */
    class C0080c implements com.secret.prettyhezi.e {
        C0080c() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            c.this.m();
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                c.this.c();
            }
        }

        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            c.this.f6394b.C("清空所有下注筹码？", new a(), false);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            c.this.l();
        }
    }

    class f extends t.g {
        f(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (c.this.f6394b.f6363y != 7) {
                return;
            }
            k.g gVar = (k.g) com.secret.prettyhezi.f.d(str, k.g.class);
            if (gVar.code == 200) {
                com.secret.prettyhezi.Game.Number.b.c(c.this.f6395c, gVar.data);
            } else {
                f(gVar.err);
            }
        }
    }

    class g extends t.g {
        g(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.h hVar = (k.h) com.secret.prettyhezi.f.d(str, k.h.class);
            if (hVar.code != 200) {
                c.this.f6394b.x0(hVar);
            } else {
                c.f6393n = hVar.data.quota_integral;
                c.this.f6394b.r1();
            }
        }
    }

    public c(GFccD2FL gFccD2FL) {
        super(gFccD2FL);
        this.f6394b = gFccD2FL;
        setOrientation(1);
        h();
        i();
        g();
        k();
    }

    public static TextView d(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout) {
        return e(yclh4J3zF, "投注", linearLayout);
    }

    public static TextView e(Yclh4J3zF yclh4J3zF, String str, LinearLayout linearLayout) {
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -65536, str, 17);
        textViewC.setTextColor(g4.h.q(-65536, -65536, -65536, -1));
        textViewC.setBackground(g4.h.e(g4.h.b(-256, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#999999"), 5.0f)));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(70.0f), g4.h.r(32.0f)));
        return textViewC;
    }

    public static TextView f(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout) {
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -1, "清空", 17);
        textViewC.setBackground(g4.h.e(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#999999"), 5.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(70.0f), g4.h.r(32.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        linearLayout.addView(textViewC, layoutParams);
        return textViewC;
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public LinearLayout a() {
        return this.f6404l;
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void b(int i6) {
        String string;
        if (i6 > 0) {
            int i7 = (i6 / 100) + ((i6 % 100) / 10) + (i6 % 10);
            String str = i7 >= 14 ? "大" : "小";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(i7 % 2 == 1 ? "单" : "双");
            string = sb.toString();
        } else {
            string = "  ";
        }
        for (int i8 = 0; i8 < this.f6395c.length; i8++) {
            boolean zContains = string.contains(f6392m[i8]);
            this.f6395c[i8].setSelected(zContains);
            if (zContains) {
                this.f6394b.f(this.f6395c[i8], 0.8f);
            }
        }
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void c() {
        this.f6397e.removeAllViews();
        this.f6399g = 0;
        com.secret.prettyhezi.Game.Number.a aVar = this.f6401i;
        if (aVar != null) {
            aVar.c(1);
        }
        m();
    }

    void g() {
        int i6;
        int i7;
        int iR = this.f6394b.o().x - g4.h.r(20.0f);
        int iR2 = iR > g4.h.r(500.0f) ? g4.h.r(40.0f) : g4.h.r(10.0f);
        int iR3 = g4.h.r(16.0f);
        int i8 = (iR - (iR3 * 6)) / 5;
        int iR4 = g4.h.r(80.0f);
        if (i8 > iR4) {
            iR3 = (iR - (iR4 * 5)) / 6;
            i8 = iR4;
        }
        e4.c cVar = new e4.c(this.f6394b);
        this.f6396d = cVar;
        int i9 = iR2 / 2;
        cVar.setPadding(i9, g4.h.r(20.0f), i9, 0);
        addView(this.f6396d, new LinearLayout.LayoutParams(-1, -2));
        for (int i10 = 0; i10 < this.f6394b.L.buttons.length; i10++) {
            if (i10 >= 5) {
                i7 = (i8 * 5) / 4;
                i6 = (iR3 * 6) / 5;
            } else {
                i6 = iR3;
                i7 = i8;
            }
            RelativeLayout relativeLayoutJ = j(i10, true);
            c.a aVar = new c.a(i7, g4.h.r(40.0f));
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = i6;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(10.0f);
            this.f6396d.addView(relativeLayoutJ, aVar);
        }
    }

    void h() {
        int iR = ((this.f6394b.o().x - (g4.h.r(12.0f) * 2)) / 4) - g4.h.r(2.0f);
        int iR2 = g4.h.r(100.0f);
        if (iR > iR2) {
            iR = iR2;
        }
        LinearLayout linearLayout = new LinearLayout(this.f6394b);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, g4.h.r(1.0f), 0, g4.h.r(1.0f));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this.f6394b);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(0, g4.h.r(1.0f), 0, g4.h.r(1.0f));
        addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        this.f6395c = new com.secret.prettyhezi.Game.Number.b[8];
        for (int i6 = 0; i6 < 8; i6++) {
            this.f6395c[i6] = new com.secret.prettyhezi.Game.Number.b(this.f6394b, f6392m[i6]);
            this.f6395c[i6].setBackground(g4.h.h(g4.h.c(Color.parseColor("#888888"), 5.0f, Color.parseColor("#aaaaaa"), 4.0f), g4.h.c(-16777216, 5.0f, -65536, 4.0f), g4.h.c(-16777216, 5.0f, -65536, 4.0f)));
            this.f6395c[i6].setOnClickListener(new a(i6));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iR, g4.h.r(70.0f));
            if (i6 % 4 != 3) {
                layoutParams.rightMargin = g4.h.r(2.0f);
            }
            com.secret.prettyhezi.Game.Number.b[] bVarArr = this.f6395c;
            if (i6 < 4) {
                linearLayout.addView(bVarArr[i6], layoutParams);
            } else {
                linearLayout2.addView(bVarArr[i6], layoutParams);
            }
        }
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
    void i() {
        LinearLayout linearLayout = new LinearLayout(this.f6394b);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(g4.h.c(Color.parseColor("#dddddd"), 5.0f, -16777216, 2.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(12.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        layoutParams.topMargin = g4.h.r(6.0f);
        addView(linearLayout, layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this.f6394b);
        relativeLayout.setMinimumHeight(g4.h.r(60.0f));
        linearLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -2));
        e4.c cVar = new e4.c(this.f6394b);
        this.f6397e = cVar;
        cVar.setPadding(g4.h.r(8.0f), g4.h.r(8.0f), g4.h.r(8.0f), 0);
        this.f6397e.setMinimumHeight(g4.h.r(60.0f));
        relativeLayout.addView(this.f6397e, new RelativeLayout.LayoutParams(-1, -2));
        this.f6394b.R(linearLayout, Color.parseColor("#666666"), 0.5f, 8, 4, 8);
        GFccD2FL gFccD2FL = this.f6394b;
        if (gFccD2FL.M.buy_num > 1) {
            this.f6401i = new com.secret.prettyhezi.Game.Number.a(gFccD2FL, new C0080c());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = g4.h.r(2.0f);
            linearLayout.addView(this.f6401i, layoutParams2);
            this.f6394b.R(linearLayout, Color.parseColor("#666666"), 0.5f, 8, 4, 8);
        }
        LinearLayout linearLayout2 = new LinearLayout(this.f6394b);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(21);
        linearLayout2.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(42.0f)));
        this.f6398f = g4.d.b(this.f6394b, 14.0f, -65536, "请先选择投注方位");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.rightMargin = g4.h.r(10.0f);
        linearLayout2.addView(this.f6398f, layoutParams3);
        TextView textViewC = g4.d.c(this.f6394b, 16, -65536, "0" + this.f6394b.e1(), 17);
        this.f6400h = textViewC;
        textViewC.setMinWidth(g4.h.r(40.0f));
        linearLayout2.addView(this.f6400h, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(new View(this.f6394b), new LinearLayout.LayoutParams(0, g4.h.r(20.0f), 1.0f));
        TextView textViewF = f(this.f6394b, linearLayout2);
        this.f6402j = textViewF;
        textViewF.setOnClickListener(new d());
        TextView textViewD = d(this.f6394b, linearLayout2);
        this.f6403k = textViewD;
        textViewD.setOnClickListener(new e());
        LinearLayout linearLayout3 = new LinearLayout(this.f6394b);
        this.f6404l = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout.addView(this.f6404l, new LinearLayout.LayoutParams(-1, -2));
    }

    RelativeLayout j(int i6, boolean z5) {
        com.secret.prettyhezi.Game.Number.d dVar = new com.secret.prettyhezi.Game.Number.d(this.f6394b, this.f6394b.L.buttons[i6], z5);
        dVar.setOnClickListener(new b(z5, i6));
        return dVar;
    }

    void k() {
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.b[] bVarArr = this.f6395c;
            if (i6 >= bVarArr.length) {
                break;
            }
            bVarArr[i6].d(i6 < 4 ? this.f6394b.M.pl.vote_type8 : this.f6394b.M.pl.vote_type9);
            i6++;
        }
        int i7 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.b[] bVarArr2 = this.f6395c;
            if (i7 >= bVarArr2.length) {
                break;
            }
            bVarArr2[i7].setSelected(false);
            i7++;
        }
        this.f6403k.setEnabled(this.f6394b.L.open == 0);
        q();
        p();
    }

    void l() {
        if (f6393n - this.f6394b.b1() < this.f6399g) {
            this.f6394b.q("下注金额超过最大配额");
            return;
        }
        k.b bVar = new k.b();
        k.f.a aVar = this.f6394b.M;
        bVar.id = aVar.id;
        if (aVar.buy_num > 1) {
            int iA = this.f6401i.a();
            bVar.num = iA;
            bVar.integralSum = this.f6399g * iA;
            bVar.is_bonus_stop = this.f6401i.b() ? 1 : 0;
        } else {
            bVar.integralSum = this.f6399g;
        }
        if (!com.secret.prettyhezi.Game.Number.b.a(this.f6395c, bVar, this.f6399g)) {
            this.f6394b.q("请选择投注方位");
        } else {
            bVar.vote_type = bVar.calcDXType();
            this.f6394b.T0(bVar);
        }
    }

    void m() {
        int iA = this.f6399g;
        if (this.f6394b.M.buy_num > 1) {
            iA *= this.f6401i.a();
        }
        this.f6400h.setText(iA + this.f6394b.e1());
    }

    void n(int i6) {
        if (this.f6394b.f6358t != 1) {
            return;
        }
        int i7 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.b[] bVarArr = this.f6395c;
            if (i7 >= bVarArr.length) {
                q();
                return;
            } else {
                bVarArr[i7].setSelected(i6 == i7);
                i7++;
            }
        }
    }

    void o() {
        if (this.f6394b.f6363y != 7) {
            return;
        }
        com.secret.prettyhezi.j.q(this.f6394b.k1() + abc.amu("u0") + "id=" + this.f6394b.M.id, com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new f(this.f6394b));
    }

    void p() {
        com.secret.prettyhezi.j.t(this.f6394b.k1() + "order/quota/json", com.secret.prettyhezi.f.e(new j.b()), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new g(this.f6394b));
    }

    void q() {
        String str;
        TextView textView;
        float f6;
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.b[] bVarArr = this.f6395c;
            if (i6 >= bVarArr.length) {
                str = HttpUrl.FRAGMENT_ENCODE_SET;
                break;
            } else {
                if (bVarArr[i6].isSelected()) {
                    str = f6392m[i6];
                    break;
                }
                i6++;
            }
        }
        if (str.length() > 0) {
            this.f6398f.setText(str);
            textView = this.f6398f;
            f6 = 18.0f;
        } else {
            this.f6398f.setText("请先选择投注方位");
            textView = this.f6398f;
            f6 = 14.0f;
        }
        textView.setTextSize(f6);
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void setGameEnabled(boolean z5) {
        int childCount = this.f6396d.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            this.f6396d.getChildAt(i6).setEnabled(z5);
        }
        this.f6402j.setEnabled(z5);
        if (this.f6394b.L.open == 0) {
            this.f6403k.setEnabled(z5 && this.f6399g > 0);
        }
        int i7 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.b[] bVarArr = this.f6395c;
            if (i7 >= bVarArr.length) {
                return;
            }
            bVarArr[i7].setEnabled(z5);
            if (!z5) {
                this.f6395c[i7].setSelected(false);
            }
            i7++;
        }
    }
}
