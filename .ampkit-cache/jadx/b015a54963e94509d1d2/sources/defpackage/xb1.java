package defpackage;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import defpackage.jd2;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class xb1 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final de3 f27703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27705c;
    private long g;
    private String i;
    private cz3 j;
    private b k;
    private boolean l;
    private boolean n;
    private final boolean[] h = new boolean[3];
    private final id2 d = new id2(7, 128);
    private final id2 e = new id2(8, 128);
    private final id2 f = new id2(6, 128);
    private long m = -9223372036854775807L;
    private final cq2 o = new cq2();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cz3 f27706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f27708c;
        private final SparseArray<jd2.c> d = new SparseArray<>();
        private final SparseArray<jd2.b> e = new SparseArray<>();
        private final dq2 f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private a m;
        private a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f27709a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f27710b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private jd2.c f27711c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f27709a) {
                    return false;
                }
                if (!aVar.f27709a) {
                    return true;
                }
                jd2.c cVar = (jd2.c) mf.i(this.f27711c);
                jd2.c cVar2 = (jd2.c) mf.i(aVar.f27711c);
                return (this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && (!this.i || !aVar.i || this.j == aVar.j) && (((i = this.d) == (i2 = aVar.d) || (i != 0 && i2 != 0)) && (((i3 = cVar.l) != 0 || cVar2.l != 0 || (this.m == aVar.m && this.n == aVar.n)) && ((i3 != 1 || cVar2.l != 1 || (this.o == aVar.o && this.p == aVar.p)) && (z = this.k) == aVar.k && (!z || this.l == aVar.l))))) ? false : true;
            }

            public void b() {
                this.f27710b = false;
                this.f27709a = false;
            }

            public boolean d() {
                int i;
                return this.f27710b && ((i = this.e) == 7 || i == 2);
            }

            public void e(jd2.c cVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f27711c = cVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.f27709a = true;
                this.f27710b = true;
            }

            public void f(int i) {
                this.e = i;
                this.f27710b = true;
            }
        }

        public b(cz3 cz3Var, boolean z, boolean z2) {
            this.f27706a = cz3Var;
            this.f27707b = z;
            this.f27708c = z2;
            this.m = new a();
            this.n = new a();
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new dq2(bArr, 0, 0);
            g();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void d(int i) {
            long j = this.q;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.r;
            this.f27706a.b(j, z ? 1 : 0, (int) (this.j - this.p), i, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean zD;
            boolean z3;
            int iH;
            int i3;
            int i4;
            int i5;
            int iG;
            int iG2;
            if (this.k) {
                int i6 = i2 - i;
                byte[] bArr2 = this.g;
                int length = bArr2.length;
                int i7 = this.h;
                if (length < i7 + i6) {
                    this.g = Arrays.copyOf(bArr2, (i7 + i6) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i6);
                int i8 = this.h + i6;
                this.h = i8;
                this.f.i(this.g, 0, i8);
                if (this.f.b(8)) {
                    this.f.k();
                    int iE = this.f.e(2);
                    this.f.l(5);
                    if (this.f.c()) {
                        this.f.h();
                        if (this.f.c()) {
                            int iH2 = this.f.h();
                            if (!this.f27708c) {
                                this.k = false;
                                this.n.f(iH2);
                                return;
                            }
                            if (this.f.c()) {
                                int iH3 = this.f.h();
                                if (this.e.indexOfKey(iH3) < 0) {
                                    this.k = false;
                                    return;
                                }
                                jd2.b bVar = this.e.get(iH3);
                                jd2.c cVar = this.d.get(bVar.f23028b);
                                if (cVar.i) {
                                    if (!this.f.b(2)) {
                                        return;
                                    } else {
                                        this.f.l(2);
                                    }
                                }
                                if (this.f.b(cVar.k)) {
                                    int iE2 = this.f.e(cVar.k);
                                    if (cVar.j) {
                                        z = false;
                                    } else {
                                        if (!this.f.b(1)) {
                                            return;
                                        }
                                        boolean zD2 = this.f.d();
                                        if (zD2) {
                                            if (this.f.b(1)) {
                                                z = zD2;
                                                zD = this.f.d();
                                                z2 = true;
                                                z3 = this.i != 5;
                                                if (z3) {
                                                    iH = 0;
                                                } else if (!this.f.c()) {
                                                    return;
                                                } else {
                                                    iH = this.f.h();
                                                }
                                                i3 = cVar.l;
                                                if (i3 != 0) {
                                                    if (!this.f.b(cVar.m)) {
                                                        return;
                                                    }
                                                    int iE3 = this.f.e(cVar.m);
                                                    if (bVar.f23029c && !z) {
                                                        if (this.f.c()) {
                                                            iG = this.f.g();
                                                            i4 = iE3;
                                                            i5 = 0;
                                                            iG2 = 0;
                                                            this.n.e(cVar, iE, iH2, iE2, iH3, z, z2, zD, z3, iH, i4, iG, i5, iG2);
                                                            this.k = false;
                                                        }
                                                        return;
                                                    }
                                                    i4 = iE3;
                                                } else {
                                                    if (i3 == 1 && !cVar.n) {
                                                        if (this.f.c()) {
                                                            int iG3 = this.f.g();
                                                            if (!bVar.f23029c || z) {
                                                                i5 = iG3;
                                                                i4 = 0;
                                                                iG = 0;
                                                                iG2 = 0;
                                                                this.n.e(cVar, iE, iH2, iE2, iH3, z, z2, zD, z3, iH, i4, iG, i5, iG2);
                                                                this.k = false;
                                                            }
                                                            if (this.f.c()) {
                                                                iG2 = this.f.g();
                                                                i5 = iG3;
                                                                i4 = 0;
                                                                iG = 0;
                                                                this.n.e(cVar, iE, iH2, iE2, iH3, z, z2, zD, z3, iH, i4, iG, i5, iG2);
                                                                this.k = false;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    i4 = 0;
                                                }
                                                iG = 0;
                                                i5 = 0;
                                                iG2 = 0;
                                                this.n.e(cVar, iE, iH2, iE2, iH3, z, z2, zD, z3, iH, i4, iG, i5, iG2);
                                                this.k = false;
                                            }
                                            return;
                                        }
                                        z = zD2;
                                    }
                                    z2 = false;
                                    zD = false;
                                    if (this.i != 5) {
                                    }
                                    if (z3) {
                                    }
                                    i3 = cVar.l;
                                    if (i3 != 0) {
                                    }
                                    iG = 0;
                                    i5 = 0;
                                    iG2 = 0;
                                    this.n.e(cVar, iE, iH2, iE2, iH3, z, z2, zD, z3, iH, i4, iG, i5, iG2);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.i == 9 || (this.f27708c && this.n.c(this.m))) {
                if (z && this.o) {
                    d(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            if (this.f27707b) {
                z2 = this.n.d();
            }
            boolean z4 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.r = z5;
            return z5;
        }

        public boolean c() {
            return this.f27708c;
        }

        public void e(jd2.b bVar) {
            this.e.append(bVar.f23027a, bVar);
        }

        public void f(jd2.c cVar) {
            this.d.append(cVar.d, cVar);
        }

        public void g() {
            this.k = false;
            this.o = false;
            this.n.b();
        }

        public void h(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.f27707b || i != 1) {
                if (!this.f27708c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.b();
            this.h = 0;
            this.k = true;
        }
    }

    public xb1(de3 de3Var, boolean z, boolean z2) {
        this.f27703a = de3Var;
        this.f27704b = z;
        this.f27705c = z2;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void b() {
        mf.i(this.j);
        p54.j(this.k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j, int i, int i2, long j2) {
        if (!this.l || this.k.c()) {
            this.d.b(i2);
            this.e.b(i2);
            if (this.l) {
                if (this.d.c()) {
                    id2 id2Var = this.d;
                    this.k.f(jd2.l(id2Var.d, 3, id2Var.e));
                    this.d.d();
                } else if (this.e.c()) {
                    id2 id2Var2 = this.e;
                    this.k.e(jd2.j(id2Var2.d, 3, id2Var2.e));
                    this.e.d();
                }
            } else if (this.d.c() && this.e.c()) {
                ArrayList arrayList = new ArrayList();
                id2 id2Var3 = this.d;
                arrayList.add(Arrays.copyOf(id2Var3.d, id2Var3.e));
                id2 id2Var4 = this.e;
                arrayList.add(Arrays.copyOf(id2Var4.d, id2Var4.e));
                id2 id2Var5 = this.d;
                jd2.c cVarL = jd2.l(id2Var5.d, 3, id2Var5.e);
                id2 id2Var6 = this.e;
                jd2.b bVarJ = jd2.j(id2Var6.d, 3, id2Var6.e);
                this.j.d(new v0.b().U(this.i).g0("video/avc").K(ky.a(cVarL.f23030a, cVarL.f23031b, cVarL.f23032c)).n0(cVarL.f).S(cVarL.g).c0(cVarL.h).V(arrayList).G());
                this.l = true;
                this.k.f(cVarL);
                this.k.e(bVarJ);
                this.d.d();
                this.e.d();
            }
        }
        if (this.f.b(i2)) {
            id2 id2Var7 = this.f;
            this.o.Q(this.f.d, jd2.q(id2Var7.d, id2Var7.e));
            this.o.S(4);
            this.f27703a.a(j2, this.o);
        }
        if (this.k.b(j, i, this.l, this.n)) {
            this.n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.c()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    @RequiresNonNull({"sampleReader"})
    private void i(long j, int i, long j2) {
        if (!this.l || this.k.c()) {
            this.d.e(i);
            this.e.e(i);
        }
        this.f.e(i);
        this.k.h(j, i, j2);
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        b();
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        byte[] bArrE = cq2Var.e();
        this.g += (long) cq2Var.a();
        this.j.a(cq2Var, cq2Var.a());
        while (true) {
            int iC = jd2.c(bArrE, iF, iG, this.h);
            if (iC == iG) {
                h(bArrE, iF, iG);
                return;
            }
            int iF2 = jd2.f(bArrE, iC);
            int i = iC - iF;
            if (i > 0) {
                h(bArrE, iF, iC);
            }
            int i2 = iG - iC;
            long j = this.g - ((long) i2);
            g(j, i2, i < 0 ? -i : 0, this.m);
            i(j, iF2, this.m);
            iF = iC + 3;
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jd2.a(this.h);
        this.d.d();
        this.e.d();
        this.f.d();
        b bVar = this.k;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.i = dVar.b();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 2);
        this.j = cz3VarF;
        this.k = new b(cz3VarF, this.f27704b, this.f27705c);
        this.f27703a.b(ps0Var, dVar);
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.m = j;
        }
        this.n |= (i & 2) != 0;
    }
}
