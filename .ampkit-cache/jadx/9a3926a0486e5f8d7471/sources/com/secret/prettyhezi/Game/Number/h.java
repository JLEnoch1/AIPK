package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.Number.k;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.t;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class h extends LinearLayout implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GFccD2FL f6432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.secret.prettyhezi.Game.Number.e[] f6435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f6436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    t f6437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.secret.prettyhezi.Game.Number.a f6438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f6439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    TextView f6440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f6441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LinearLayout f6442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6443m;

    class a implements com.secret.prettyhezi.e {
        a() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            h.this.g();
        }
    }

    class b implements com.secret.prettyhezi.e {
        b() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            h.this.i();
        }
    }

    class c implements com.secret.prettyhezi.e {
        c() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            h.this.i();
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                h.this.c();
            }
        }

        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            h.this.f6432b.C("重置所有选择？", new a(), false);
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            h.this.f();
        }
    }

    public h(GFccD2FL gFccD2FL, int i6) {
        super(gFccD2FL);
        this.f6432b = gFccD2FL;
        this.f6433c = i6;
        this.f6443m = gFccD2FL.M.pl.one_number_integral;
        setOrientation(1);
        k.a aVar = k.f6458a[i6];
        LinearLayout linearLayout = new LinearLayout(gFccD2FL);
        int i7 = 0;
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(Color.parseColor("#dddddd"));
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(30.0f)));
        linearLayout.addView(g4.d.c(gFccD2FL, 12, Color.parseColor("#333333"), aVar.f6461c, 16), new LinearLayout.LayoutParams(0, -1, 1.0f));
        g4.d.c(gFccD2FL, 12, -65536, "单注奖:" + gFccD2FL.M.pl.GetWinGold(i6), 16);
        new LinearLayout.LayoutParams(-2, -1);
        this.f6435e = new com.secret.prettyhezi.Game.Number.e[aVar.f6462d.length];
        while (true) {
            String[] strArr = aVar.f6462d;
            if (i7 >= strArr.length) {
                d();
                e();
                return;
            } else {
                this.f6435e[i7] = new com.secret.prettyhezi.Game.Number.e(gFccD2FL, strArr[i7], aVar.f6463e[i7], new a());
                addView(this.f6435e[i7], new LinearLayout.LayoutParams(-1, -2));
                gFccD2FL.W(this, Color.parseColor("#cccccc"), 0.5f, 0, 0);
                i7++;
            }
        }
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public LinearLayout a() {
        return this.f6442l;
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void b(int i6) {
        com.secret.prettyhezi.Game.Number.e eVar;
        com.secret.prettyhezi.Game.Number.e eVar2;
        c();
        int i7 = i6 / 100;
        int i8 = (i6 % 100) / 10;
        int i9 = i6 % 10;
        com.secret.prettyhezi.Game.Number.e[] eVarArr = this.f6435e;
        if (eVarArr.length == 1) {
            eVarArr[0].d(String.format("%03d", Integer.valueOf(i6)));
        }
        int i10 = this.f6433c;
        if (i10 == 0) {
            this.f6435e[0].c(i7);
            this.f6435e[1].c(i8);
            eVar2 = this.f6435e[2];
        } else if (i10 == 2) {
            this.f6435e[0].c(i8);
            eVar2 = this.f6435e[1];
        } else if (i10 == 4) {
            eVar2 = this.f6435e[0];
        } else if (i10 == 1) {
            eVar2 = this.f6435e[0];
            i9 = i9 + i8 + i7;
        } else {
            if (i10 != 3) {
                if (i10 == 5) {
                    if (((i7 == i8 && i7 == i9) || i9 != i8) && i9 != i7 && i8 != i7) {
                        return;
                    }
                    this.f6435e[0].c(i9);
                    this.f6435e[0].c(i8);
                    eVar = this.f6435e[0];
                } else {
                    if (i10 != 6 || i7 == i8 || i7 == i9 || i8 == i9) {
                        return;
                    }
                    this.f6435e[0].c(i9);
                    this.f6435e[0].c(i8);
                    eVar = this.f6435e[0];
                }
                eVar.c(i7);
                return;
            }
            eVar2 = this.f6435e[0];
            i9 += i8;
        }
        eVar2.c(i9);
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void c() {
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.e[] eVarArr = this.f6435e;
            if (i6 >= eVarArr.length) {
                break;
            }
            eVarArr[i6].a();
            i6++;
        }
        com.secret.prettyhezi.Game.Number.a aVar = this.f6438h;
        if (aVar != null) {
            aVar.c(1);
        }
        h(0L);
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
    void d() {
        LinearLayout linearLayout = new LinearLayout(this.f6432b);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(g4.h.c(Color.parseColor("#dddddd"), 5.0f, -16777216, 2.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(12.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        layoutParams.topMargin = g4.h.r(6.0f);
        addView(linearLayout, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this.f6432b);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(8.0f);
        layoutParams2.bottomMargin = g4.h.r(4.0f);
        linearLayout.addView(linearLayout2, layoutParams2);
        TextView textViewB = g4.d.b(this.f6432b, 14.0f, -16777216, "单注:");
        TextView textViewB2 = g4.d.b(this.f6432b, 14.0f, -65536, HttpUrl.FRAGMENT_ENCODE_SET + this.f6443m);
        TextView textViewB3 = g4.d.b(this.f6432b, 14.0f, -16777216, this.f6432b.e1() + "       单注返奖:");
        TextView textViewB4 = g4.d.b(this.f6432b, 14.0f, -65536, HttpUrl.FRAGMENT_ENCODE_SET + this.f6432b.M.pl.GetWinGold(this.f6433c));
        GFccD2FL gFccD2FL = this.f6432b;
        TextView textViewB5 = g4.d.b(gFccD2FL, 14.0f, -16777216, gFccD2FL.e1());
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(textViewB4, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(textViewB5, new LinearLayout.LayoutParams(-2, -2));
        this.f6432b.R(linearLayout, Color.parseColor("#666666"), 0.5f, 8, 4, 8);
        LinearLayout linearLayout3 = new LinearLayout(this.f6432b);
        linearLayout3.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = g4.h.r(6.0f);
        linearLayout.addView(linearLayout3, layoutParams3);
        float f6 = 14;
        this.f6436f = g4.d.b(this.f6432b, f6, -65536, "0");
        linearLayout3.addView(g4.d.b(this.f6432b, f6, -16777216, "共"), new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(this.f6436f, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(g4.d.b(this.f6432b, f6, -16777216, "注"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        int iGetBetLimit = this.f6432b.M.pl.GetBetLimit(this.f6433c);
        this.f6434d = iGetBetLimit;
        if (iGetBetLimit > 0) {
            TextView textViewC = g4.d.c(this.f6432b, 12, -65536, "(限投" + this.f6434d + "倍)", 16);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
            layoutParams4.rightMargin = g4.h.r(4.0f);
            linearLayout3.addView(textViewC, layoutParams4);
        }
        linearLayout3.addView(g4.d.b(this.f6432b, f6, -16777216, "投"), new LinearLayout.LayoutParams(-2, -2));
        GFccD2FL gFccD2FL2 = this.f6432b;
        int i6 = this.f6434d;
        if (i6 <= 0) {
            i6 = 9999;
        }
        this.f6437g = new t(gFccD2FL2, i6);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, g4.h.r(30.0f));
        int iR2 = g4.h.r(2.0f);
        layoutParams5.rightMargin = iR2;
        layoutParams5.leftMargin = iR2;
        linearLayout3.addView(this.f6437g, layoutParams5);
        this.f6437g.b(new b());
        linearLayout3.addView(g4.d.b(this.f6432b, f6, -16777216, "倍"), new LinearLayout.LayoutParams(-2, -2));
        this.f6432b.R(linearLayout, Color.parseColor("#666666"), 0.5f, 8, 4, 8);
        GFccD2FL gFccD2FL3 = this.f6432b;
        if (gFccD2FL3.M.buy_num > 1) {
            this.f6438h = new com.secret.prettyhezi.Game.Number.a(gFccD2FL3, new c());
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.topMargin = g4.h.r(2.0f);
            linearLayout.addView(this.f6438h, layoutParams6);
            this.f6432b.R(linearLayout, Color.parseColor("#666666"), 0.5f, 8, 4, 8);
        }
        LinearLayout linearLayout4 = new LinearLayout(this.f6432b);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
        linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-1, g4.h.r(42.0f)));
        linearLayout4.addView(g4.d.b(this.f6432b, f6, -16777216, "共"), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB6 = g4.d.b(this.f6432b, f6, -65536, "0");
        this.f6439i = textViewB6;
        linearLayout4.addView(textViewB6, new LinearLayout.LayoutParams(-2, -2));
        GFccD2FL gFccD2FL4 = this.f6432b;
        linearLayout4.addView(g4.d.b(gFccD2FL4, f6, -16777216, gFccD2FL4.e1()), new LinearLayout.LayoutParams(-2, -2));
        linearLayout4.addView(new View(this.f6432b), new LinearLayout.LayoutParams(0, g4.h.r(20.0f), 1.0f));
        TextView textViewF = com.secret.prettyhezi.Game.Number.c.f(this.f6432b, linearLayout4);
        this.f6440j = textViewF;
        textViewF.setOnClickListener(new d());
        TextView textViewD = com.secret.prettyhezi.Game.Number.c.d(this.f6432b, linearLayout4);
        this.f6441k = textViewD;
        textViewD.setOnClickListener(new e());
        this.f6441k.setEnabled(false);
        LinearLayout linearLayout5 = new LinearLayout(this.f6432b);
        this.f6442l = linearLayout5;
        linearLayout5.setOrientation(1);
        linearLayout.addView(this.f6442l, new LinearLayout.LayoutParams(-1, -2));
    }

    void e() {
        c();
        this.f6441k.setEnabled(this.f6432b.L.open == 0);
        this.f6432b.r1();
    }

    void f() {
        int i6 = Integer.parseInt(this.f6436f.getText().toString());
        int i7 = Integer.parseInt(this.f6439i.getText().toString());
        int iA = this.f6437g.a();
        k.b bVar = new k.b();
        bVar.id = this.f6432b.M.id;
        com.secret.prettyhezi.Game.Number.e[] eVarArr = this.f6435e;
        int length = eVarArr.length;
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        if (length > 1) {
            for (int i8 = 0; i8 < this.f6435e.length; i8++) {
                if (i8 > 0) {
                    str = str + ",";
                }
                ArrayList arrayListB = this.f6435e[i8].b();
                for (int i9 = 0; i9 < arrayListB.size(); i9++) {
                    str = str + arrayListB.get(i9);
                }
            }
        } else {
            ArrayList arrayListB2 = eVarArr[0].b();
            for (int i10 = 0; i10 < arrayListB2.size(); i10++) {
                if (i10 > 0) {
                    str = str + ",";
                }
                str = str + arrayListB2.get(i10);
            }
        }
        bVar.vote_con = str;
        bVar.vote_number = i6;
        bVar.vote_multiple = iA;
        bVar.vote_integral = i7;
        bVar.integralSum = i7;
        bVar.vote_type = k.f6458a[this.f6433c].f6459a;
        if (this.f6432b.M.buy_num > 1) {
            int iA2 = this.f6438h.a();
            bVar.num = iA2;
            bVar.vote_integral = i7 / iA2;
            bVar.is_bonus_stop = this.f6438h.b() ? 1 : 0;
        }
        this.f6432b.T0(bVar);
    }

    public void g() {
        int size;
        int size2;
        int i6;
        long j6;
        int size3;
        com.secret.prettyhezi.Game.Number.e eVar;
        int i7 = this.f6433c;
        if (i7 == 0) {
            size = this.f6435e[0].b().size() * this.f6435e[1].b().size();
            eVar = this.f6435e[2];
        } else {
            if (i7 != 2) {
                if (i7 == 4) {
                    size3 = this.f6435e[0].b().size();
                    j6 = size3;
                    h(j6);
                }
                long j7 = 0;
                if (i7 == 1) {
                    ArrayList arrayListB = this.f6435e[0].b();
                    if (arrayListB.size() != 0) {
                        i6 = 0;
                        for (int i8 = 0; i8 < arrayListB.size(); i8++) {
                            int iIntValue = ((Integer) arrayListB.get(i8)).intValue();
                            for (int i9 = 0; i9 <= 9; i9++) {
                                for (int i10 = 0; i10 <= 9; i10++) {
                                    for (int i11 = 0; i11 <= 9; i11++) {
                                        if (i9 + i10 + i11 == iIntValue) {
                                            i6++;
                                        }
                                    }
                                }
                            }
                        }
                        j6 = i6;
                    }
                    h(j7);
                    return;
                }
                if (i7 == 3) {
                    ArrayList arrayListB2 = this.f6435e[0].b();
                    if (arrayListB2.size() == 0) {
                        h(0L);
                    }
                    i6 = 0;
                    for (int i12 = 0; i12 < arrayListB2.size(); i12++) {
                        int iIntValue2 = ((Integer) arrayListB2.get(i12)).intValue();
                        for (int i13 = 0; i13 <= 9; i13++) {
                            for (int i14 = 0; i14 <= 9; i14++) {
                                if (i13 + i14 == iIntValue2) {
                                    i6++;
                                }
                            }
                        }
                    }
                    j6 = i6;
                } else {
                    if (i7 != 5) {
                        if (i7 == 6) {
                            int size4 = this.f6435e[0].b().size();
                            if (size4 >= 3) {
                                j7 = 1;
                                for (int i15 = 4; i15 <= size4; i15++) {
                                    j7 *= (long) i15;
                                }
                                for (int i16 = 2; i16 <= size4 - 3; i16++) {
                                    j7 /= (long) i16;
                                }
                            }
                            h(j7);
                            return;
                        }
                        return;
                    }
                    size = this.f6435e[0].b().size();
                    size2 = size - 1;
                    size3 = size * size2;
                    j6 = size3;
                }
                h(j6);
            }
            size = this.f6435e[0].b().size();
            eVar = this.f6435e[1];
        }
        size2 = eVar.b().size();
        size3 = size * size2;
        j6 = size3;
        h(j6);
    }

    void h(long j6) {
        this.f6436f.setText(j6 + HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6441k.setEnabled(j6 > 0 && this.f6432b.L.open == 0);
        i();
    }

    void i() {
        int iA = Integer.parseInt(this.f6436f.getText().toString()) * this.f6437g.a();
        if (this.f6432b.M.buy_num > 1) {
            iA *= this.f6438h.a();
        }
        int i6 = iA * this.f6443m;
        this.f6439i.setText(i6 + HttpUrl.FRAGMENT_ENCODE_SET);
    }

    @Override // com.secret.prettyhezi.Game.Number.i
    public void setGameEnabled(boolean z5) {
        boolean z6 = false;
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.Game.Number.e[] eVarArr = this.f6435e;
            if (i6 >= eVarArr.length) {
                break;
            }
            eVarArr[i6].setEnabled(z5);
            i6++;
        }
        if (this.f6432b.L.open == 0) {
            TextView textView = this.f6441k;
            if (z5 && Integer.parseInt(this.f6439i.getText().toString()) > 0) {
                z6 = true;
            }
            textView.setEnabled(z6);
        }
    }
}
