package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.t;
import e4.c;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class JDlkMCY extends QxCkV {
    static long E;
    LinearLayout A;
    LinearLayout B;
    e4.c C;
    e4.c D;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f6809r = {100, 5, 2, 4, 1, 6, 3, 7};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f6810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f6811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f6812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    RelativeLayout f6813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.prettyhezi.View.n f6814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LinearLayout f6815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.controls.d f6816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ArrayList f6817z;

    class a implements n.b {
        a() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            JDlkMCY jDlkMCY = JDlkMCY.this;
            jDlkMCY.f6811t = jDlkMCY.f6809r[i6];
            jDlkMCY.V0();
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            String strTrim = JDlkMCY.this.f6816y.f8426c.getText().toString().trim();
            if (strTrim.length() == 0) {
                JDlkMCY.this.z("Please input search text");
            } else {
                JDlkMCY.this.T0(strTrim, true);
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            String strTrim = JDlkMCY.this.f6816y.f8426c.getText().toString().trim();
            if (strTrim.length() == 0) {
                JDlkMCY.this.z("Please input search text");
            } else {
                JDlkMCY.this.T0(strTrim, true);
            }
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                JDlkMCY.this.f6817z.clear();
                JDlkMCY.this.d1();
                JDlkMCY.this.c1();
            }
        }

        d() {
        }

        @Override // g4.e
        public void a(View view) {
            JDlkMCY.this.C("清空搜索记录？", new a(), true);
        }
    }

    class e extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f6823d;

        e(String str) {
            this.f6823d = str;
        }

        @Override // g4.e
        public void a(View view) {
            JDlkMCY.this.T0(this.f6823d, true);
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            JDlkMCY.this.b1();
        }
    }

    class g extends t.g {
        g(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
            if (pVar.code == 200) {
                JDlkMCY.this.Y0(str);
            } else {
                f(pVar.err);
            }
        }
    }

    class h extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f6827d;

        h(String str) {
            this.f6827d = str;
        }

        @Override // g4.e
        public void a(View view) {
            JDlkMCY.this.T0(this.f6827d, false);
        }
    }

    void T0(String str, boolean z5) {
        if (System.currentTimeMillis() - E < 5000) {
            z("请不要频繁搜索");
            return;
        }
        E = System.currentTimeMillis();
        DPn7B.T0(this, str, "api/search/json?name=" + str + "&t=" + a1() + "&page=999", this.f6811t);
        if (z5) {
            this.f6817z.remove(str);
            if (this.f6817z.size() >= 10) {
                this.f6817z.remove(r7.size() - 1);
            }
            this.f6817z.add(0, str);
            d1();
            c1();
        }
    }

    int U0(int i6) {
        int i7 = 0;
        while (true) {
            int[] iArr = this.f6809r;
            if (i7 >= iArr.length) {
                return 0;
            }
            if (iArr[i7] == i6) {
                return i7;
            }
            i7++;
        }
    }

    void V0() {
        String[] strArr;
        this.f6817z = new ArrayList();
        String strI = g4.f.a().i("searchHistory" + this.f6811t, HttpUrl.FRAGMENT_ENCODE_SET);
        if (strI.length() > 1 && (strArr = ((o) com.secret.prettyhezi.f.d(strI, o.class)).items) != null && strArr.length > 0) {
            for (String str : strArr) {
                this.f6817z.add(str);
            }
        }
        d1();
        this.C.removeAllViews();
        b1();
    }

    void W0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.A = linearLayout;
        linearLayout.setBackgroundColor(-1);
        this.A.setOrientation(1);
        this.A.setPadding(0, 0, 0, g4.h.r(8.0f));
        this.f6815x.addView(this.A, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        this.A.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(this, 14.0f, -7829368, "最近搜索");
        textViewB.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), 0, g4.h.r(12.0f));
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(this, 14, -16777216, "清空", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(32.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        int iR = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        textViewC.setBackground(g4.h.b(Color.parseColor("#f0f0f0"), 8.0f));
        linearLayout2.addView(textViewC, layoutParams);
        textViewC.setOnClickListener(new d());
        e4.c cVar = new e4.c(this);
        this.D = cVar;
        cVar.setPadding(g4.h.r(12.0f), 0, 0, 0);
        this.A.addView(this.D, new LinearLayout.LayoutParams(-1, -2));
        X(this.A, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
    }

    void X0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.B = linearLayout;
        linearLayout.setBackgroundColor(-1);
        this.B.setOrientation(1);
        this.B.setPadding(g4.h.r(12.0f), 0, 0, g4.h.r(8.0f));
        this.f6815x.addView(this.B, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        this.B.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(this, 14.0f, -7829368, "热门搜索");
        textViewB.setPadding(0, g4.h.r(12.0f), 0, g4.h.r(12.0f));
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(this, 14, -65536, t0(R.string.Switch), 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(32.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        int iR = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        textViewC.setBackground(g4.h.b(Color.parseColor("#f0f0f0"), 8.0f));
        linearLayout2.addView(textViewC, layoutParams);
        textViewC.setOnClickListener(new f());
        e4.c cVar = new e4.c(this);
        this.C = cVar;
        this.B.addView(cVar, new LinearLayout.LayoutParams(-1, -2));
    }

    void Y0(String str) {
        p pVar = (p) com.secret.prettyhezi.f.d(str, p.class);
        this.C.removeAllViews();
        String[] strArr = pVar.data;
        if (strArr == null) {
            return;
        }
        for (String str2 : strArr) {
            TextView textViewC = g4.d.c(this, 14, Color.parseColor("#333333"), str2, 17);
            textViewC.setSingleLine();
            textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
            c.a aVar = new c.a(-2, g4.h.r(32.0f));
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = g4.h.r(6.0f);
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(10.0f);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#f0f0f0"), 8.0f), g4.h.b(Color.parseColor("#aaaaaa"), 8.0f)));
            this.C.addView(textViewC, aVar);
            textViewC.setOnClickListener(new h(str2));
        }
    }

    public String Z0(int i6) {
        int i7;
        if (i6 != 100) {
            switch (i6) {
                case 1:
                    i7 = R.string.Image;
                    break;
                case 2:
                    i7 = R.string.ShortVideo;
                    break;
                case 3:
                    i7 = R.string.Novel;
                    break;
                case 4:
                    i7 = R.string.Film;
                    break;
                case 5:
                    i7 = R.string.LongVideo;
                    break;
                case 6:
                    i7 = R.string.Gallery;
                    break;
                case 7:
                    i7 = R.string.Audios;
                    break;
                default:
                    return HttpUrl.FRAGMENT_ENCODE_SET;
            }
        } else {
            i7 = R.string.Box;
        }
        return t0(i7);
    }

    int a1() {
        int i6 = this.f6811t;
        if (i6 == 100) {
            return 8;
        }
        return i6;
    }

    void b1() {
        j.m(com.secret.prettyhezi.Server.v.f7323a + "api/search/tags/rand/json?t=" + a1(), new g(this));
    }

    void c1() {
        o oVar = new o();
        String[] strArr = new String[this.f6817z.size()];
        oVar.items = strArr;
        oVar.items = (String[]) this.f6817z.toArray(strArr);
        g4.f.a().q("searchHistory" + this.f6811t, com.secret.prettyhezi.f.e(oVar));
    }

    void d1() {
        if (this.f6817z.size() == 0) {
            this.A.setVisibility(8);
            return;
        }
        this.A.setVisibility(0);
        this.D.removeAllViews();
        for (String str : this.f6817z) {
            TextView textViewC = g4.d.c(this, 14, Color.parseColor("#333333"), str, 17);
            textViewC.setSingleLine();
            textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
            c.a aVar = new c.a(-2, g4.h.r(32.0f));
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = g4.h.r(6.0f);
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(10.0f);
            textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#f0f0f0"), 8.0f), g4.h.b(Color.parseColor("#aaaaaa"), 8.0f)));
            this.D.addView(textViewC, aVar);
            textViewC.setOnClickListener(new e(str));
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        com.secret.prettyhezi.controls.u uVarA;
        View.OnClickListener cVar;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f6810s = true;
        if (extras != null) {
            this.f6811t = extras.getInt("type");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f6812u = linearLayoutD0;
        if (this.f6810s) {
            this.f6813v = N(linearLayoutD0, HttpUrl.FRAGMENT_ENCODE_SET);
            String[] strArr = new String[this.f6809r.length];
            int i6 = 0;
            while (true) {
                int[] iArr = this.f6809r;
                if (i6 >= iArr.length) {
                    break;
                }
                strArr[i6] = Z0(iArr[i6]);
                i6++;
            }
            this.f6814w = new com.secret.prettyhezi.View.n(this, strArr, 14, new a());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
            layoutParams.topMargin = g4.h.r(1.0f);
            this.f6812u.addView(this.f6814w, layoutParams);
            W(this.f6812u, Color.parseColor("#cccc00"), 2.0f, 0, 1);
            this.f6815x = e(this.f6812u);
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setPadding(g4.h.r(50.0f), 0, 0, 0);
            linearLayout.setBackgroundColor(-1);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(0);
            this.f6813v.addView(linearLayout, 0, new RelativeLayout.LayoutParams(-1, -1));
            com.secret.prettyhezi.controls.d dVar = new com.secret.prettyhezi.controls.d(this);
            this.f6816y = dVar;
            dVar.setBackground(Yclh4J3zF.g0(Color.parseColor("#f2f2f2"), 19.0f));
            this.f6816y.f8426c.setTextSize(14.0f);
            linearLayout.addView(this.f6816y, new LinearLayout.LayoutParams(0, g4.h.r(40.0f), 1.0f));
            com.secret.prettyhezi.controls.j.a(this.f6816y.f8426c, 16, 23);
            uVarA = com.secret.prettyhezi.controls.u.a(new z(this, R.drawable.ic_search), 26, 26);
            linearLayout.addView(uVarA, new LinearLayout.LayoutParams(g4.h.r(48.0f), g4.h.r(48.0f)));
            cVar = new b();
        } else {
            this.f6813v = N(linearLayoutD0, t0(R.string.Search) + " " + Z0(this.f6811t));
            W(this.f6812u, Color.parseColor("#cccccc"), 0.5f, 0, 0);
            this.f6815x = e(this.f6812u);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setBackgroundColor(-1);
            linearLayout2.setGravity(17);
            linearLayout2.setOrientation(0);
            this.f6815x.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(70.0f)));
            com.secret.prettyhezi.controls.d dVar2 = new com.secret.prettyhezi.controls.d(this);
            this.f6816y = dVar2;
            dVar2.setBackground(Yclh4J3zF.g0(Color.parseColor("#f2f2f2"), 19.0f));
            this.f6816y.f8426c.setTextSize(14.0f);
            int iR = g4.h.r(260.0f);
            int iR2 = o().x - g4.h.r(160.0f);
            if (iR2 < iR) {
                iR = iR2;
            }
            linearLayout2.addView(this.f6816y, new LinearLayout.LayoutParams(iR, g4.h.r(40.0f)));
            com.secret.prettyhezi.controls.j.a(this.f6816y.f8426c, 16, 23);
            uVarA = com.secret.prettyhezi.controls.u.a(new z(this, R.drawable.ic_search), 26, 26);
            linearLayout2.addView(uVarA, new LinearLayout.LayoutParams(g4.h.r(48.0f), g4.h.r(48.0f)));
            cVar = new c();
        }
        uVarA.setOnClickListener(cVar);
        W0();
        X0();
        if (this.f6810s) {
            this.f6814w.setCurrentTab(U0(this.f6811t));
        } else {
            V0();
        }
    }
}
