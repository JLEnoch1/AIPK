package com.secret.prettyhezi.View;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.o;
import com.secret.prettyhezi.View.s;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class t extends FrameLayout {
    public String A;
    Class B;
    int C;
    int D;
    public boolean E;
    public String F;
    private ArrayList G;
    private ArrayList H;
    protected boolean I;
    long J;
    long K;
    protected boolean L;
    protected boolean M;
    int N;
    String O;
    View P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Yclh4J3zF f8129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f8131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f8133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f8134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f8135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f8136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int[] f8137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f8138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f8140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f8141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f8142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private s.c f8143p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f8144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f8145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f8146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    TextView f8147t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    q f8148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f8149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f8150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8152y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8153z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.this.f8130c >= 0) {
                s sVarM = MainApplication.f6868r.m();
                t tVar = t.this;
                tVar.f8143p = sVarM.b(tVar.F);
                if (t.this.f8143p != null) {
                    t tVar2 = t.this;
                    if (sVarM.k(tVar2.F, tVar2)) {
                        return;
                    }
                }
                t.this.H();
            }
        }
    }

    class b extends t.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8155c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Yclh4J3zF yclh4J3zF, t tVar, int i6) {
            super(yclh4J3zF, tVar);
            this.f8155c = i6;
        }

        @Override // com.secret.prettyhezi.t.d, com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            super.a(iOException);
            t.this.I = false;
        }

        @Override // com.secret.prettyhezi.t.d, com.secret.prettyhezi.j.e
        public void b(int i6) {
            super.b(i6);
            t.this.I = false;
        }

        @Override // com.secret.prettyhezi.t.d
        public void f(String str) {
            com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, t.this.B);
            if (oVarC.code != 200) {
                e(oVarC.err);
                return;
            }
            int i6 = oVarC.data.total;
            if (i6 > 0 && this.f8155c == 1) {
                t.this.E(i6);
            }
            t tVar = t.this;
            o.a aVar = oVarC.data;
            tVar.f8130c = aVar.pages;
            tVar.k(aVar.items);
        }
    }

    public t(Yclh4J3zF yclh4J3zF, Class cls) {
        super(yclh4J3zF);
        this.f8130c = 0;
        this.f8131d = 1;
        this.f8133f = new ArrayList();
        this.f8134g = g4.h.r(10.0f);
        this.f8138k = 0L;
        this.f8139l = false;
        this.f8140m = com.secret.prettyhezi.Server.v.f7323a;
        this.f8141n = 1;
        this.f8142o = MainApplication.e();
        this.f8143p = null;
        this.f8144q = 0;
        this.f8146s = 0;
        this.f8147t = null;
        this.f8148u = null;
        this.f8149v = -1;
        this.f8150w = false;
        this.f8153z = false;
        this.C = 0;
        this.D = 0;
        this.E = true;
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = false;
        this.J = 0L;
        this.K = 0L;
        this.L = false;
        this.M = false;
        this.N = -1;
        this.O = null;
        this.P = null;
        this.f8129b = yclh4J3zF;
        this.B = cls;
        setPadding(0, 0, 0, this.f8134g);
        this.f8150w = com.secret.AD.c.b(2);
        Point pointO = this.f8129b.o();
        this.f8145r = pointO.y;
        int iA = a();
        this.f8135h = iA;
        this.f8136i = iA == 1 ? pointO.x : (pointO.x - ((iA + 1) * this.f8134g)) / iA;
        this.f8137j = new int[iA];
        this.f8151x = iA;
        int i6 = ((int) (((((((double) iA) / 2.6d) * ((double) pointO.y)) / ((double) pointO.x)) * 2.0d) + 0.2d)) * 2;
        this.f8152y = i6;
        if (i6 < 5) {
            this.f8152y = 5;
        }
        post(new a());
    }

    public void A() {
        this.I = false;
    }

    public void B() {
        this.H.clear();
        this.G.clear();
    }

    public void C() {
        int i6 = this.f8130c;
        if (i6 <= 5) {
            this.f8129b.I("Not supported");
            return;
        }
        int i7 = this.f8131d;
        if (i6 - i7 < 2) {
            i7 = 0;
        }
        int i8 = i6 - i7;
        o(i7 + (i8 / 10) + ((int) (Math.random() * ((double) (i8 / 3)))));
    }

    public void D(int i6) {
        M(i6, this.f8145r + i6);
        this.f8146s = i6;
    }

    protected void E(long j6) {
        this.f8132e = j6;
        Yclh4J3zF yclh4J3zF = this.f8129b;
        if (yclh4J3zF instanceof ZIgnJ) {
            ((ZIgnJ) yclh4J3zF).l1(j6);
        }
    }

    protected final void F(u uVar, com.secret.prettyhezi.Server.n nVar) {
        if (nVar instanceof com.secret.prettyhezi.Server.a) {
            this.H.add(uVar);
        } else {
            G(uVar, nVar);
        }
    }

    protected void G(u uVar, com.secret.prettyhezi.Server.n nVar) {
        this.G.add(uVar);
    }

    protected void H() {
        if (this.I) {
            return;
        }
        if (this.f8133f.size() > 10 && this.f8131d >= 3 && System.currentTimeMillis() - this.J < 4000) {
            if (System.currentTimeMillis() - this.K > 1500) {
                this.K = System.currentTimeMillis();
                g4.h.j().I("请不要刷的太快");
                return;
            }
            return;
        }
        this.I = true;
        q();
        this.J = System.currentTimeMillis();
        if (this.f8143p != null) {
            this.f8139l = true;
        }
    }

    public void I() {
        if (this.f8139l) {
            if (this.f8133f.size() == 0 || (this.f8133f.size() > 0 && ((com.secret.prettyhezi.Server.n) this.f8133f.get(0)).pageIndex == 1)) {
                this.f8139l = false;
                s sVarM = MainApplication.f6868r.m();
                String str = this.F;
                int i6 = this.f8130c;
                int i7 = this.f8131d;
                long jA = this.f8138k;
                if (jA <= 0) {
                    jA = this.f8143p.a();
                }
                sVarM.n(str, i6, i7, jA, this.f8132e, this.f8133f);
            }
        }
    }

    public void J(boolean z5) {
        this.L = z5;
        if (this.f8133f.size() == 0) {
            return;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((u) getChildAt(i6)).n(z5);
        }
    }

    public void K(boolean z5) {
        this.M = z5;
        if (this.f8133f.size() == 0) {
            return;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((u) getChildAt(i6)).o(z5);
        }
    }

    public void L() {
        int i6;
        for (int i7 = 0; i7 < this.f8135h; i7++) {
            this.f8137j[i7] = 0;
        }
        int size = this.f8133f.size();
        for (int i8 = 0; i8 < size; i8++) {
            com.secret.prettyhezi.Server.n nVar = (com.secret.prettyhezi.Server.n) this.f8133f.get(i8);
            FrameLayout.LayoutParams layoutParams = nVar.pa;
            if (layoutParams == null) {
                break;
            }
            int i9 = 1;
            int i10 = 0;
            while (true) {
                i6 = this.f8135h;
                if (i9 >= i6) {
                    break;
                }
                int[] iArr = this.f8137j;
                if (iArr[i9] < iArr[i10]) {
                    i10 = i9;
                }
                i9++;
            }
            if (i6 > 1) {
                layoutParams.leftMargin = ((i10 + 1) * this.f8134g) + (this.f8136i * i10);
            }
            layoutParams.topMargin = this.f8137j[i10] + this.f8134g;
            u uVar = nVar.view;
            if (uVar != null) {
                uVar.setLayoutParams(layoutParams);
            }
            this.f8137j[i10] = layoutParams.topMargin + layoutParams.height;
        }
        this.C = 0;
        int i11 = this.f8144q;
        M(i11, this.f8145r + i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void M(int i6, int i7) {
        int i8;
        int i9;
        boolean z5 = i6 >= this.f8144q || this.C == 0;
        this.f8144q = i6;
        int size = this.f8133f.size();
        if (!z5) {
            this.C = 0;
            int iMin = i7 + 10000;
            boolean z6 = true;
            for (int i10 = this.D; i10 >= 0; i10--) {
                com.secret.prettyhezi.Server.n nVar = (com.secret.prettyhezi.Server.n) this.f8133f.get(i10);
                FrameLayout.LayoutParams layoutParams = nVar.pa;
                int i11 = layoutParams.topMargin;
                if ((i6 <= layoutParams.height + i11 && i7 >= i11) || iMin < i11) {
                    if (z6) {
                        this.D = i10;
                        z6 = false;
                    }
                    if (nVar.view == null) {
                        addView(u(this.f8129b, nVar, this.f8136i), layoutParams);
                    }
                    iMin = Math.min(iMin, layoutParams.topMargin);
                } else {
                    int iW = w(layoutParams);
                    if (!z6 && this.C == 0 && iW % this.f8135h == 0) {
                        this.C = i10 + 1;
                    }
                    View view = nVar.view;
                    if (view != null) {
                        removeView(view);
                        F(nVar.view, nVar);
                        nVar.view = null;
                    } else if (!z6 && iW % this.f8135h == 0) {
                        return;
                    }
                }
            }
            return;
        }
        this.D = size - 1;
        boolean z7 = true;
        int i12 = -1;
        int iMax = -1;
        for (int i13 = this.C; i13 < size; i13++) {
            com.secret.prettyhezi.Server.n nVar2 = (com.secret.prettyhezi.Server.n) this.f8133f.get(i13);
            FrameLayout.LayoutParams layoutParams2 = nVar2.pa;
            if (layoutParams2 == null) {
                if (!z7 && i12 >= 0) {
                    break;
                }
                u uVarU = u(this.f8129b, nVar2, this.f8136i);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.f8136i, uVarU.getItemHeight());
                setupLayoutParameterForNewItem(layoutParams3);
                addView(uVarU, layoutParams3);
                nVar2.pa = layoutParams3;
                layoutParams2 = layoutParams3;
                i8 = layoutParams2.topMargin;
                i9 = layoutParams2.height;
                if (i6 > i8 + i9) {
                    if (!((i6 > i8 + i9 && i7 >= i8) || i8 + i9 < iMax)) {
                    }
                } else {
                    if (!((i6 > i8 + i9 && i7 >= i8) || i8 + i9 < iMax)) {
                    }
                }
            } else {
                i8 = layoutParams2.topMargin;
                i9 = layoutParams2.height;
                if (!((i6 > i8 + i9 && i7 >= i8) || i8 + i9 < iMax)) {
                    int iW2 = w(layoutParams2);
                    if (!z7 && i12 == -1 && iW2 % this.f8135h == 0) {
                        i12 = size - i13;
                        this.D = i13 - 1;
                    }
                    View view2 = nVar2.view;
                    if (view2 == null) {
                        if (!z7 && iW2 % this.f8135h == 0) {
                            break;
                        }
                    } else {
                        removeView(view2);
                        F(nVar2.view, nVar2);
                        nVar2.view = null;
                    }
                } else {
                    if (nVar2.view == null) {
                        addView(u(this.f8129b, nVar2, this.f8136i), layoutParams2);
                    }
                    if (z7) {
                        q qVar = this.f8148u;
                        if (qVar != null) {
                            qVar.a(nVar2.pageIndex);
                        }
                        this.f8149v = nVar2.pageIndex;
                        this.C = i13;
                        z7 = false;
                    }
                    iMax = Math.max(iMax, layoutParams2.topMargin + layoutParams2.height);
                }
            }
        }
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        int newHeight = getNewHeight();
        if (layoutParams4 == null) {
            setMinimumHeight(newHeight);
        } else if (newHeight != layoutParams4.height) {
            layoutParams4.height = newHeight;
            setMinimumHeight(newHeight);
            setLayoutParams(layoutParams4);
        }
        if (this.I || this.f8130c < this.f8131d || this.N >= 0 || i12 / 2 > getChildCount() || i12 >= 20) {
            return;
        }
        H();
    }

    protected int a() {
        return ((float) this.f8129b.o().x) / this.f8129b.getResources().getDisplayMetrics().density > 600.0f ? 3 : 2;
    }

    public void b() {
        B();
        Iterator it = this.f8133f.iterator();
        while (it.hasNext()) {
            ((com.secret.prettyhezi.Server.n) it.next()).Clear();
        }
    }

    public void c() {
        this.F += "&desc=1";
    }

    public void d() {
        this.f8141n = 3;
        this.f8140m = com.secret.prettyhezi.Game.j.a();
        this.f8142o = com.secret.prettyhezi.Game.j.f6687a.token.token;
    }

    public void e(q qVar, TextView textView) {
        this.f8148u = qVar;
        this.f8147t = textView;
        qVar.b(this);
        int i6 = this.f8130c;
        if (i6 > 0) {
            qVar.c(i6);
        }
        int i7 = this.f8149v;
        if (i7 > 0) {
            qVar.a(i7);
        }
    }

    public void f(String str) {
        this.O = str;
    }

    public void g(String str) {
        this.F = str;
    }

    public com.secret.prettyhezi.Server.n getFirstSelectedItem() {
        for (com.secret.prettyhezi.Server.n nVar : this.f8133f) {
            if (nVar.selected) {
                return nVar;
            }
        }
        return null;
    }

    protected int getNewHeight() {
        int i6 = 0;
        for (int i7 = 1; i7 < this.f8135h; i7++) {
            int[] iArr = this.f8137j;
            if (iArr[i7] > iArr[i6]) {
                i6 = i7;
            }
        }
        return this.f8137j[i6] + this.f8134g;
    }

    String getNoDataHint() {
        String str = this.O;
        return str == null ? this.f8129b.t0(R.string.no_data) : str;
    }

    public int getOldScrollY() {
        return this.f8146s;
    }

    public ArrayList<com.secret.prettyhezi.Server.n> getSelectedItems() {
        ArrayList<com.secret.prettyhezi.Server.n> arrayList = new ArrayList<>();
        for (com.secret.prettyhezi.Server.n nVar : this.f8133f) {
            if (nVar.selected) {
                arrayList.add(nVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public void h() {
        View view = this.P;
        if (view != null) {
            addView(view, new FrameLayout.LayoutParams(-1, -2));
            return;
        }
        String noDataHint = getNoDataHint();
        TextView textViewC = g4.d.c(this.f8129b, 18, -16777216, getNoDataHint(), 17);
        if (noDataHint.length() > 50) {
            textViewC.setPadding(g4.h.r(20.0f), g4.h.r(20.0f), g4.h.r(20.0f), g4.h.r(20.0f));
            textViewC.setGravity(16);
        }
        addView(textViewC, new FrameLayout.LayoutParams(-1, g4.h.r(120.0f)));
    }

    protected void k(com.secret.prettyhezi.Server.n[] nVarArr) {
        if (nVarArr != null && nVarArr.length > 0) {
            com.secret.AD.b.q();
            for (com.secret.prettyhezi.Server.n nVar : nVarArr) {
                nVar.pageIndex = this.f8131d;
                setupItem(nVar);
                this.f8133f.add(nVar);
                if (this.f8150w && this.f8133f.size() % this.f8152y == this.f8151x) {
                    this.f8133f.add(new com.secret.prettyhezi.Server.a());
                }
            }
        }
        r();
    }

    protected abstract u l(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.n nVar, int i6);

    public void m() {
        Iterator it = this.f8133f.iterator();
        while (it.hasNext()) {
            ((com.secret.prettyhezi.Server.n) it.next()).selected = false;
        }
    }

    void n() {
        int i6 = this.N;
        if (i6 >= 0 && i6 <= this.f8130c) {
            this.f8131d = Math.max(1, i6);
            this.f8133f.clear();
            removeAllViews();
            L();
            H();
        }
        this.N = -1;
    }

    public void o(int i6) {
        if (i6 > 1) {
            int i7 = this.f8130c;
            if (i6 >= i7 - 2) {
                i6 = i7 - 2;
            }
        }
        this.N = i6;
        if (this.I) {
            return;
        }
        n();
    }

    protected u p(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.n nVar, int i6) {
        u uVarS = s(nVar);
        return uVarS == null ? l(yclh4J3zF, nVar, i6) : uVarS;
    }

    protected void q() {
        com.secret.prettyhezi.j.q(this.f8140m + v(this.f8131d), this.f8142o, this.f8141n, new b(this.f8129b, this, this.f8131d));
    }

    protected void r() {
        this.I = false;
        if (this.f8131d == 1 && this.f8130c <= 0 && this.f8133f.size() == 0 && this.N < 0) {
            h();
            I();
            return;
        }
        if (this.f8131d == 1) {
            q qVar = this.f8148u;
            if (qVar != null) {
                qVar.c(this.f8130c);
            }
            TextView textView = this.f8147t;
            if (textView != null && this.f8130c < 5) {
                textView.setVisibility(8);
            }
        }
        this.f8131d++;
        int i6 = this.f8144q;
        M(i6, this.f8145r + i6);
        if (this.N >= 0) {
            n();
        }
        I();
    }

    protected u s(com.secret.prettyhezi.Server.n nVar) {
        if (this.G.isEmpty()) {
            return null;
        }
        u uVar = (u) this.G.get(0);
        this.G.remove(0);
        return uVar;
    }

    public void setItems(com.secret.prettyhezi.Server.n[] nVarArr) {
        this.f8130c = -1;
        k(nVarArr);
    }

    protected void setupItem(com.secret.prettyhezi.Server.n nVar) {
    }

    protected void setupLayoutParameterForNewItem(FrameLayout.LayoutParams layoutParams) {
        int i6;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            i6 = this.f8135h;
            if (i8 >= i6) {
                break;
            }
            int[] iArr = this.f8137j;
            if (iArr[i8] < iArr[i7]) {
                i7 = i8;
            }
            i8++;
        }
        if (i6 > 1) {
            layoutParams.leftMargin = ((i7 + 1) * this.f8134g) + (this.f8136i * i7);
        }
        int[] iArr2 = this.f8137j;
        int i9 = iArr2[i7] + this.f8134g;
        layoutParams.topMargin = i9;
        iArr2[i7] = i9 + layoutParams.height;
    }

    public u t(com.secret.prettyhezi.Server.n nVar) {
        u uVar = nVar.view;
        if (uVar == null || uVar.f8165i != nVar || indexOfChild(uVar) < 0) {
            return null;
        }
        return uVar;
    }

    protected final u u(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.Server.n nVar, int i6) {
        u uVarP;
        if (!(nVar instanceof com.secret.prettyhezi.Server.a)) {
            uVarP = p(yclh4J3zF, nVar, i6);
        } else if (this.H.isEmpty()) {
            uVarP = new com.secret.AD.b(this.f8129b, this.f8136i);
        } else {
            uVarP = (u) this.H.get(0);
            this.H.remove(0);
        }
        uVarP.f8159c = this.f8153z;
        uVarP.b(nVar);
        String str = this.A;
        if (str != null) {
            uVarP.f8163g = str;
        }
        uVarP.n(this.L);
        nVar.view = uVarP;
        if (this.M) {
            uVarP.o(true);
        }
        return uVarP;
    }

    protected String v(int i6) {
        String str = this.F;
        if (str == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return str.replace("page=999", "page=" + i6);
    }

    protected int w(FrameLayout.LayoutParams layoutParams) {
        int i6;
        int i7;
        if (this.f8135h <= 1 || (i6 = layoutParams.leftMargin) < (i7 = this.f8136i)) {
            return 0;
        }
        int i8 = this.f8134g;
        if (i6 < (i7 * 2) + i8) {
            return 1;
        }
        if (i6 < (i8 * 2) + (i7 * 3)) {
            return 2;
        }
        return i6 < (i8 * 3) + (i7 * 4) ? 3 : 0;
    }

    public void x(int i6, int i7, long j6, long j7, ArrayList arrayList) {
        this.f8130c = i6;
        int i8 = 1;
        if (i6 > 0) {
            this.f8131d = i7 - 1;
            E(j7);
            if (this.f8131d != 1) {
                q qVar = this.f8148u;
                if (qVar != null) {
                    qVar.c(this.f8130c);
                }
                TextView textView = this.f8147t;
                if (textView != null && this.f8130c < 5) {
                    textView.setVisibility(8);
                }
            }
        }
        this.f8138k = j6;
        this.f8133f = arrayList;
        com.secret.AD.b.q();
        int size = arrayList.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            com.secret.prettyhezi.Server.n nVar = (com.secret.prettyhezi.Server.n) arrayList.get(i10);
            if (nVar instanceof com.secret.prettyhezi.Server.a) {
                ((com.secret.prettyhezi.Server.a) nVar).ResetAD();
            } else {
                i9++;
                nVar.pageIndex = i8;
                if (i9 == 60) {
                    i8++;
                    i9 = 0;
                }
            }
        }
        r();
    }

    public void y(com.secret.prettyhezi.Server.n nVar) {
        if (this.f8133f.size() == 0 && getChildCount() > 0) {
            removeViewAt(0);
        }
        this.f8133f.add(0, nVar);
        u uVarU = u(this.f8129b, nVar, this.f8136i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f8136i, uVarU.getItemHeight());
        setupLayoutParameterForNewItem(layoutParams);
        addView(uVarU, layoutParams);
        nVar.pa = layoutParams;
        L();
    }

    public void z(com.secret.prettyhezi.Server.n nVar, u uVar) {
        nVar.view = null;
        nVar.pa = null;
        this.f8133f.remove(nVar);
        if (uVar != null) {
            removeView(uVar);
        }
        L();
    }
}
