package com.secret.prettyhezi.message;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.JQqz5C;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.N7hXgY;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.Server.q;
import com.secret.prettyhezi.Server.r;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.View.a0;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.u;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.message.d;
import com.secret.prettyhezi.t;
import e4.c;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Did3OM extends QxCkV implements x0.b {
    static final String[] B = {"公告", "会话", "通知", "系统", "群聊"};
    static f[] C = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f8658r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f8659s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    x0.a f8660t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f8661u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    a0[] f8662v = new a0[5];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f8663w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f8664x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    h f8665y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    e4.c f8666z = null;
    int A = 0;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8667d;

        a(int i6) {
            this.f8667d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            Did3OM did3OM = Did3OM.this;
            a0[] a0VarArr = did3OM.f8662v;
            int i6 = this.f8667d;
            if (a0VarArr[i6].f7969f) {
                did3OM.f8660t.scrollTo(0, 0);
            } else {
                did3OM.b1(i6);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            Did3OM.this.w0();
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q f8670d;

        c(q qVar) {
            this.f8670d = qVar;
        }

        @Override // g4.e
        public void a(View view) {
            Did3OM.this.O0(N7hXgY.class, this.f8670d.id);
        }
    }

    class d extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f8673e;

        d(int i6, String str) {
            this.f8672d = i6;
            this.f8673e = str;
        }

        @Override // g4.e
        public void a(View view) {
            long j6;
            ArrayList arrayList = Did3OM.this.f8665y.f8133f;
            if (arrayList != null) {
                long jF = MainApplication.f();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    com.secret.prettyhezi.message.e eVar = (com.secret.prettyhezi.message.e) ((n) it.next());
                    com.secret.prettyhezi.message.e eVar2 = eVar.notify;
                    long j7 = eVar2.target;
                    int i6 = this.f8672d;
                    if ((j7 == i6 && jF == eVar2.sender) || (eVar2.sender == i6 && jF == j7)) {
                        j6 = eVar.id;
                        break;
                    }
                }
                j6 = 0;
            } else {
                j6 = 0;
            }
            LN8s2nY.V0(Did3OM.this, j6, this.f8672d, this.f8673e);
        }
    }

    class e extends t.g {
        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code != 200) {
                f(gVar.err);
            } else {
                Did3OM.C = gVar.data;
                Did3OM.this.Y0();
            }
        }
    }

    static class f implements Serializable {
        public String name;
        public int target;

        f() {
        }
    }

    static class g extends w {
        public f[] data;

        g() {
        }
    }

    void U0() {
        u uVarA = u.a(new z(this, R.drawable.ic_back), 32, 32);
        uVarA.setBackground(g4.h.d(new ColorDrawable(-1), g4.h.b(Color.parseColor("#cccccc"), 20.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
        layoutParams.leftMargin = g4.h.r(6.0f);
        this.f8659s.addView(uVarA, layoutParams);
        uVarA.setId(11);
        uVarA.setOnClickListener(new b());
    }

    void V0(int i6, String str) {
        this.f8662v[i6] = new a0(this, str);
        this.f8659s.addView(this.f8662v[i6], new LinearLayout.LayoutParams(0, -1, 1.0f));
        this.f8662v[i6].setOnClickListener(new a(i6));
    }

    void W0() {
        if (this.f8663w == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.f8663w = linearLayout;
            linearLayout.setOrientation(1);
            this.f8663w.setPadding(0, 0, 0, g4.h.r(10.0f));
            this.f8663w.setBackgroundColor(Color.parseColor("#f0f0f0"));
            r rVar = r.notices;
            if (rVar != null) {
                q[] qVarArr = rVar.data.items;
                if (qVarArr.length == 0) {
                    return;
                }
                for (q qVar : qVarArr) {
                    k kVar = new k(this, qVar.name);
                    this.f8663w.addView(kVar, new LinearLayout.LayoutParams(-1, -2));
                    X(this.f8663w, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
                    kVar.setOnClickListener(new c(qVar));
                }
            }
        }
    }

    void X0() {
        this.f8666z = new e4.c(this);
        Y0();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(8.0f);
        layoutParams.bottomMargin = g4.h.r(6.0f);
        this.f8658r.addView(this.f8666z, 2, layoutParams);
    }

    void Y0() {
        int i6;
        if (C == null) {
            a1();
            return;
        }
        if (this.f8666z.getChildCount() != 0) {
            return;
        }
        int i7 = o().x;
        int iR = g4.h.r(12.0f);
        int iR2 = g4.h.r(110.0f);
        int i8 = iR * 3;
        if (i7 < (iR2 * 2) + i8) {
            i6 = 1;
        } else {
            int i9 = iR * 4;
            if (i7 < (iR2 * 3) + i9) {
                int i10 = (i7 - i8) / 2;
                i6 = 2;
            } else {
                int i11 = (i7 - i9) / 3;
                i6 = 3;
            }
        }
        int i12 = i6 + 1;
        int i13 = (i7 - (iR * i12)) / i6;
        int iR3 = g4.h.r(180.0f);
        if (i13 > iR3) {
            i13 = iR3;
        }
        int i14 = (i7 - (i6 * i13)) / i12;
        int i15 = 0;
        while (true) {
            f[] fVarArr = C;
            if (i15 >= fVarArr.length) {
                return;
            }
            f fVar = fVarArr[i15];
            String str = fVar.name;
            int i16 = fVar.target;
            TextView textViewC = g4.d.c(this, 14, -1, str, 17);
            textViewC.setBackground(g4.h.d(g4.h.b(-16777216, 6.0f), g4.h.b(Color.parseColor("#666666"), 6.0f)));
            textViewC.setOnClickListener(new d(i16, str));
            c.a aVar = new c.a(i13, g4.h.r(36.0f));
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = g4.h.r(6.0f);
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = i14;
            this.f8666z.addView(textViewC, aVar);
            i15++;
        }
    }

    public void Z0() {
        boolean zF = com.secret.prettyhezi.message.c.f();
        this.f8662v[4].setVisibility(zF ? 0 : 8);
        if (this.f8664x == 4 && !zF) {
            b1(0);
        }
        if (zF) {
            this.f8662v[4].d(com.secret.prettyhezi.message.c.e());
            if (this.f8664x == 4) {
                b1(4);
            }
        }
    }

    @Override // x0.b
    public void a(x0.c cVar) {
    }

    void a1() {
        com.secret.prettyhezi.j.m(v.f7323a + "notify/message/list/json", new e(this));
    }

    @Override // x0.b
    public void b() {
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
    void b1(int i6) {
        this.f8664x = i6;
        this.f8661u.setVisibility(i6 == 1 ? 0 : 8);
        int i7 = 0;
        while (true) {
            a0[] a0VarArr = this.f8662v;
            if (i7 >= a0VarArr.length) {
                break;
            }
            a0VarArr[i7].b(i6 == i7);
            i7++;
        }
        this.f8660t.removeAllViews();
        if (i6 == 0) {
            W0();
            this.f8660t.addView(this.f8663w, new FrameLayout.LayoutParams(-1, -2));
        } else if (i6 == 4) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(g4.h.r(10.0f), g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(2.0f));
            this.f8660t.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            for (com.secret.prettyhezi.message.a aVar : com.secret.prettyhezi.message.c.f8741a) {
                com.secret.prettyhezi.message.b bVar = new com.secret.prettyhezi.message.b(this);
                bVar.a(aVar);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = g4.h.r(4.0f);
                linearLayout.addView(bVar, layoutParams);
            }
        } else {
            h hVar = new h(this, i6);
            this.f8665y = hVar;
            this.f8660t.addView(hVar, new FrameLayout.LayoutParams(-1, -2));
            if (i6 == 3 || i6 == 2) {
                this.f8662v[i6].d(0);
                d.a aVar2 = MainApplication.f6872v;
                if (aVar2 != null) {
                    if (i6 == 3) {
                        aVar2.announce = 0;
                    } else if (i6 == 2) {
                        aVar2.remind = 0;
                    }
                }
            } else {
                this.f8665y.f("  ");
            }
        }
        c1(i6 == 1);
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.A == i6) {
            return;
        }
        this.A = i6;
        if (this.f8660t.getChildCount() > 0) {
            View childAt = this.f8660t.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).D(i6);
            }
        }
    }

    void c1(boolean z5) {
        e4.c cVar;
        int i6;
        if (z5) {
            if (this.f8666z == null) {
                X0();
            }
            cVar = this.f8666z;
            i6 = 0;
        } else {
            cVar = this.f8666z;
            if (cVar == null) {
                return;
            } else {
                i6 = 8;
            }
        }
        cVar.setVisibility(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f8658r = C0(3, 4);
        LinearLayout linearLayout = new LinearLayout(this);
        this.f8659s = linearLayout;
        int i6 = 0;
        linearLayout.setOrientation(0);
        this.f8659s.setBackgroundColor(-1);
        this.f8659s.setGravity(16);
        this.f8658r.addView(this.f8659s, new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        this.f8661u = JQqz5C.T0(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(8.0f);
        int iR = g4.h.r(12.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        this.f8658r.addView(this.f8661u, layoutParams);
        x0.a aVar = new x0.a(this);
        this.f8660t = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f8658r.addView(this.f8660t, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        U0();
        for (int i7 = 0; i7 < this.f8662v.length; i7++) {
            V0(i7, B[i7]);
        }
        boolean zF = com.secret.prettyhezi.message.c.f();
        this.f8662v[4].setVisibility(zF ? 0 : 8);
        if (zF) {
            this.f8662v[4].d(com.secret.prettyhezi.message.c.e());
        }
        d.a aVar2 = MainApplication.f6872v;
        int i8 = 1;
        if (aVar2 != null) {
            this.f8662v[3].d(aVar2.announce);
            this.f8662v[2].d(aVar2.remind);
            this.f8662v[1].d(aVar2.message);
        }
        if (r.GetNoticeVersion() > g4.f.a().d(r.keyCheckedNoticeVersion, 0)) {
            this.f8662v[0].d(1);
            g4.f.a().o(r.keyCheckedNoticeVersion, r.GetNoticeVersion());
        }
        while (true) {
            a0[] a0VarArr = this.f8662v;
            if (i8 >= a0VarArr.length) {
                break;
            }
            if (a0VarArr[i8].a() > 0) {
                i6 = i8;
                break;
            }
            i8++;
        }
        b1(i6);
        g4.f.a().q("keyLastPopupNoticeDateALL", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        int i6 = this.f8664x;
        if (i6 == 1) {
            b1(i6);
        }
        Z0();
    }
}
