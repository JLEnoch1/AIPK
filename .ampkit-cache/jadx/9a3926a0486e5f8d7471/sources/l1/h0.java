package l1;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import l1.i0;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements c1.i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c1.o f11711t = new c1.o() { // from class: l1.g0
        @Override // c1.o
        public final c1.i[] a() {
            return h0.x();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return c1.n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f11714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f11716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0.c f11717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray f11718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SparseBooleanArray f11719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseBooleanArray f11720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f0 f11721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e0 f11722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c1.k f11723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11725n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11726o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i0 f11728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11730s;

    private class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.x f11731a = new com.google.android.exoplayer2.util.x(new byte[4]);

        public a() {
        }

        @Override // l1.b0
        public void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, i0.d dVar) {
        }

        @Override // l1.b0
        public void c(com.google.android.exoplayer2.util.y yVar) {
            if (yVar.A() == 0 && (yVar.A() & 128) != 0) {
                yVar.N(6);
                int iA = yVar.a() / 4;
                for (int i6 = 0; i6 < iA; i6++) {
                    yVar.h(this.f11731a, 4);
                    int iH = this.f11731a.h(16);
                    this.f11731a.r(3);
                    if (iH == 0) {
                        this.f11731a.r(13);
                    } else {
                        int iH2 = this.f11731a.h(13);
                        if (h0.this.f11718g.get(iH2) == null) {
                            h0.this.f11718g.put(iH2, new c0(h0.this.new b(iH2)));
                            h0.l(h0.this);
                        }
                    }
                }
                if (h0.this.f11712a != 2) {
                    h0.this.f11718g.remove(0);
                }
            }
        }
    }

    private class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.x f11733a = new com.google.android.exoplayer2.util.x(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f11734b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f11735c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f11736d;

        public b(int i6) {
            this.f11736d = i6;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private i0.b a(com.google.android.exoplayer2.util.y yVar, int i6) {
            int iD = yVar.d();
            int i7 = i6 + iD;
            int i8 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (yVar.d() < i7) {
                int iA = yVar.A();
                int iD2 = yVar.d() + yVar.A();
                if (iD2 > i7) {
                    break;
                }
                if (iA == 5) {
                    long jC = yVar.C();
                    if (jC == 1094921523) {
                        i8 = 129;
                    } else if (jC == 1161904947) {
                        i8 = 135;
                    } else if (jC == 1094921524) {
                        i8 = 172;
                    } else if (jC == 1212503619) {
                        i8 = 36;
                    }
                } else if (iA != 106) {
                    if (iA != 122) {
                        if (iA == 127) {
                            if (yVar.A() == 21) {
                            }
                        } else if (iA == 123) {
                            i8 = 138;
                        } else if (iA == 10) {
                            strTrim = yVar.x(3).trim();
                        } else if (iA == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (yVar.d() < iD2) {
                                String strTrim2 = yVar.x(3).trim();
                                int iA2 = yVar.A();
                                byte[] bArr = new byte[4];
                                yVar.i(bArr, 0, 4);
                                arrayList2.add(new i0.a(strTrim2, iA2, bArr));
                            }
                            arrayList = arrayList2;
                            i8 = 89;
                        } else if (iA == 111) {
                            i8 = 257;
                        }
                    }
                }
                yVar.N(iD2 - yVar.d());
            }
            yVar.M(i7);
            return new i0.b(i8, strTrim, arrayList, Arrays.copyOfRange(yVar.c(), iD, i7));
        }

        @Override // l1.b0
        public void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, i0.d dVar) {
        }

        @Override // l1.b0
        public void c(com.google.android.exoplayer2.util.y yVar) {
            com.google.android.exoplayer2.util.k0 k0Var;
            if (yVar.A() != 2) {
                return;
            }
            if (h0.this.f11712a == 1 || h0.this.f11712a == 2 || h0.this.f11724m == 1) {
                k0Var = (com.google.android.exoplayer2.util.k0) h0.this.f11714c.get(0);
            } else {
                k0Var = new com.google.android.exoplayer2.util.k0(((com.google.android.exoplayer2.util.k0) h0.this.f11714c.get(0)).c());
                h0.this.f11714c.add(k0Var);
            }
            if ((yVar.A() & 128) == 0) {
                return;
            }
            yVar.N(1);
            int iG = yVar.G();
            int i6 = 3;
            yVar.N(3);
            yVar.h(this.f11733a, 2);
            this.f11733a.r(3);
            int i7 = 13;
            h0.this.f11730s = this.f11733a.h(13);
            yVar.h(this.f11733a, 2);
            int i8 = 4;
            this.f11733a.r(4);
            yVar.N(this.f11733a.h(12));
            if (h0.this.f11712a == 2 && h0.this.f11728q == null) {
                i0.b bVar = new i0.b(21, null, null, s0.f4806f);
                h0 h0Var = h0.this;
                h0Var.f11728q = h0Var.f11717f.b(21, bVar);
                h0.this.f11728q.b(k0Var, h0.this.f11723l, new i0.d(iG, 21, Segment.SIZE));
            }
            this.f11734b.clear();
            this.f11735c.clear();
            int iA = yVar.a();
            while (iA > 0) {
                yVar.h(this.f11733a, 5);
                int iH = this.f11733a.h(8);
                this.f11733a.r(i6);
                int iH2 = this.f11733a.h(i7);
                this.f11733a.r(i8);
                int iH3 = this.f11733a.h(12);
                i0.b bVarA = a(yVar, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarA.f11763a;
                }
                iA -= iH3 + 5;
                int i9 = h0.this.f11712a == 2 ? iH : iH2;
                if (!h0.this.f11719h.get(i9)) {
                    i0 i0VarB = (h0.this.f11712a == 2 && iH == 21) ? h0.this.f11728q : h0.this.f11717f.b(iH, bVarA);
                    if (h0.this.f11712a != 2 || iH2 < this.f11735c.get(i9, Segment.SIZE)) {
                        this.f11735c.put(i9, iH2);
                        this.f11734b.put(i9, i0VarB);
                    }
                }
                i6 = 3;
                i8 = 4;
                i7 = 13;
            }
            int size = this.f11735c.size();
            for (int i10 = 0; i10 < size; i10++) {
                int iKeyAt = this.f11735c.keyAt(i10);
                int iValueAt = this.f11735c.valueAt(i10);
                h0.this.f11719h.put(iKeyAt, true);
                h0.this.f11720i.put(iValueAt, true);
                i0 i0Var = (i0) this.f11734b.valueAt(i10);
                if (i0Var != null) {
                    if (i0Var != h0.this.f11728q) {
                        i0Var.b(k0Var, h0.this.f11723l, new i0.d(iG, iKeyAt, Segment.SIZE));
                    }
                    h0.this.f11718g.put(iValueAt, i0Var);
                }
            }
            if (h0.this.f11712a != 2) {
                h0.this.f11718g.remove(this.f11736d);
                h0 h0Var2 = h0.this;
                h0Var2.f11724m = h0Var2.f11712a == 1 ? 0 : h0.this.f11724m - 1;
                if (h0.this.f11724m != 0) {
                    return;
                } else {
                    h0.this.f11723l.g();
                }
            } else {
                if (h0.this.f11725n) {
                    return;
                }
                h0.this.f11723l.g();
                h0.this.f11724m = 0;
            }
            h0.this.f11725n = true;
        }
    }

    public h0() {
        this(0);
    }

    private boolean A(int i6) {
        return this.f11712a == 2 || this.f11725n || !this.f11720i.get(i6, false);
    }

    static /* synthetic */ int l(h0 h0Var) {
        int i6 = h0Var.f11724m;
        h0Var.f11724m = i6 + 1;
        return i6;
    }

    private boolean v(c1.j jVar) {
        byte[] bArrC = this.f11715d.c();
        if (9400 - this.f11715d.d() < 188) {
            int iA = this.f11715d.a();
            if (iA > 0) {
                System.arraycopy(bArrC, this.f11715d.d(), bArrC, 0, iA);
            }
            this.f11715d.K(bArrC, iA);
        }
        while (this.f11715d.a() < 188) {
            int iE = this.f11715d.e();
            int i6 = jVar.read(bArrC, iE, 9400 - iE);
            if (i6 == -1) {
                return false;
            }
            this.f11715d.L(iE + i6);
        }
        return true;
    }

    private int w() throws f1 {
        int iD = this.f11715d.d();
        int iE = this.f11715d.e();
        int iA = j0.a(this.f11715d.c(), iD, iE);
        this.f11715d.M(iA);
        int i6 = iA + 188;
        if (i6 > iE) {
            int i7 = this.f11729r + (iA - iD);
            this.f11729r = i7;
            if (this.f11712a == 2 && i7 > 376) {
                throw new f1("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f11729r = 0;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] x() {
        return new c1.i[]{new h0()};
    }

    private void y(long j6) {
        c1.k kVar;
        c1.x bVar;
        if (this.f11726o) {
            return;
        }
        this.f11726o = true;
        if (this.f11721j.b() != -9223372036854775807L) {
            e0 e0Var = new e0(this.f11721j.c(), this.f11721j.b(), j6, this.f11730s, this.f11713b);
            this.f11722k = e0Var;
            kVar = this.f11723l;
            bVar = e0Var.b();
        } else {
            kVar = this.f11723l;
            bVar = new x.b(this.f11721j.b());
        }
        kVar.r(bVar);
    }

    private void z() {
        this.f11719h.clear();
        this.f11718g.clear();
        SparseArray sparseArrayA = this.f11717f.a();
        int size = sparseArrayA.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f11718g.put(sparseArrayA.keyAt(i6), (i0) sparseArrayA.valueAt(i6));
        }
        this.f11718g.put(0, new c0(new a()));
        this.f11728q = null;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.f11723l = kVar;
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        e0 e0Var;
        com.google.android.exoplayer2.util.a.g(this.f11712a != 2);
        int size = this.f11714c.size();
        for (int i6 = 0; i6 < size; i6++) {
            com.google.android.exoplayer2.util.k0 k0Var = (com.google.android.exoplayer2.util.k0) this.f11714c.get(i6);
            if ((k0Var.e() == -9223372036854775807L) || (k0Var.e() != 0 && k0Var.c() != j7)) {
                k0Var.g();
                k0Var.h(j7);
            }
        }
        if (j7 != 0 && (e0Var = this.f11722k) != null) {
            e0Var.h(j7);
        }
        this.f11715d.I(0);
        this.f11716e.clear();
        for (int i7 = 0; i7 < this.f11718g.size(); i7++) {
            ((i0) this.f11718g.valueAt(i7)).a();
        }
        this.f11729r = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef  */
    @Override // c1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int g(c1.j jVar, c1.w wVar) throws f1 {
        long jA = jVar.a();
        if (this.f11725n) {
            if (((jA == -1 || this.f11712a == 2) ? false : true) && !this.f11721j.d()) {
                return this.f11721j.e(jVar, wVar, this.f11730s);
            }
            y(jA);
            if (this.f11727p) {
                this.f11727p = false;
                d(0L, 0L);
                if (jVar.p() != 0) {
                    wVar.f3375a = 0L;
                    return 1;
                }
            }
            e0 e0Var = this.f11722k;
            if (e0Var != null && e0Var.d()) {
                return this.f11722k.c(jVar, wVar);
            }
        }
        if (!v(jVar)) {
            return -1;
        }
        int iW = w();
        int iE = this.f11715d.e();
        if (iW > iE) {
            return 0;
        }
        int iK = this.f11715d.k();
        if ((8388608 & iK) == 0) {
            int i6 = ((4194304 & iK) != 0 ? 1 : 0) | 0;
            int i7 = (2096896 & iK) >> 8;
            boolean z5 = (iK & 32) != 0;
            i0 i0Var = (iK & 16) != 0 ? (i0) this.f11718g.get(i7) : null;
            if (i0Var != null) {
                if (this.f11712a != 2) {
                    int i8 = iK & 15;
                    int i9 = this.f11716e.get(i7, i8 - 1);
                    this.f11716e.put(i7, i8);
                    if (i9 != i8) {
                        if (i8 != ((i9 + 1) & 15)) {
                            i0Var.a();
                        }
                        if (z5) {
                            int iA = this.f11715d.A();
                            i6 |= (this.f11715d.A() & 64) != 0 ? 2 : 0;
                            this.f11715d.N(iA - 1);
                        }
                        boolean z6 = this.f11725n;
                        if (A(i7)) {
                            this.f11715d.L(iW);
                            i0Var.c(this.f11715d, i6);
                            this.f11715d.L(iE);
                        }
                        if (this.f11712a != 2 && !z6 && this.f11725n && jA != -1) {
                            this.f11727p = true;
                        }
                    }
                } else {
                    if (z5) {
                    }
                    boolean z62 = this.f11725n;
                    if (A(i7)) {
                    }
                    if (this.f11712a != 2) {
                        this.f11727p = true;
                    }
                }
            }
        }
        this.f11715d.M(iW);
        return 0;
    }

    @Override // c1.i
    public boolean h(c1.j jVar) {
        boolean z5;
        byte[] bArrC = this.f11715d.c();
        jVar.n(bArrC, 0, 940);
        for (int i6 = 0; i6 < 188; i6++) {
            int i7 = 0;
            while (true) {
                if (i7 >= 5) {
                    z5 = true;
                    break;
                }
                if (bArrC[(i7 * 188) + i6] != 71) {
                    z5 = false;
                    break;
                }
                i7++;
            }
            if (z5) {
                jVar.h(i6);
                return true;
            }
        }
        return false;
    }

    public h0(int i6) {
        this(1, i6, 112800);
    }

    public h0(int i6, int i7, int i8) {
        this(i6, new com.google.android.exoplayer2.util.k0(0L), new j(i7), i8);
    }

    public h0(int i6, com.google.android.exoplayer2.util.k0 k0Var, i0.c cVar) {
        this(i6, k0Var, cVar, 112800);
    }

    public h0(int i6, com.google.android.exoplayer2.util.k0 k0Var, i0.c cVar, int i7) {
        this.f11717f = (i0.c) com.google.android.exoplayer2.util.a.e(cVar);
        this.f11713b = i7;
        this.f11712a = i6;
        if (i6 == 1 || i6 == 2) {
            this.f11714c = Collections.singletonList(k0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f11714c = arrayList;
            arrayList.add(k0Var);
        }
        this.f11715d = new com.google.android.exoplayer2.util.y(new byte[9400], 0);
        this.f11719h = new SparseBooleanArray();
        this.f11720i = new SparseBooleanArray();
        this.f11718g = new SparseArray();
        this.f11716e = new SparseIntArray();
        this.f11721j = new f0(i7);
        this.f11730s = -1;
        z();
    }
}
