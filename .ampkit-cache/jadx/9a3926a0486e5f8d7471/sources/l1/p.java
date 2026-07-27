package l1;

import android.util.SparseArray;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Arrays;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f11841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11843c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11847g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f11849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c1.a0 f11850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f11851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11852l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11853m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11854n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f11848h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f11844d = new u(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f11845e = new u(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f11846f = new u(6, 128);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11855o = new com.google.android.exoplayer2.util.y();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1.a0 f11856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f11857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f11858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray f11859d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray f11860e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.z f11861f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f11862g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f11863h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f11864i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f11865j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f11866k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f11867l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f11868m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f11869n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f11870o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f11871p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f11872q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f11873r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f11874a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f11875b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private r.b f11876c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f11877d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f11878e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f11879f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f11880g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f11881h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f11882i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f11883j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f11884k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f11885l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f11886m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f11887n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f11888o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f11889p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i6;
                int i7;
                int i8;
                boolean z5;
                if (!this.f11874a) {
                    return false;
                }
                if (!aVar.f11874a) {
                    return true;
                }
                r.b bVar = (r.b) com.google.android.exoplayer2.util.a.i(this.f11876c);
                r.b bVar2 = (r.b) com.google.android.exoplayer2.util.a.i(aVar.f11876c);
                return (this.f11879f == aVar.f11879f && this.f11880g == aVar.f11880g && this.f11881h == aVar.f11881h && (!this.f11882i || !aVar.f11882i || this.f11883j == aVar.f11883j) && (((i6 = this.f11877d) == (i7 = aVar.f11877d) || (i6 != 0 && i7 != 0)) && (((i8 = bVar.f4797k) != 0 || bVar2.f4797k != 0 || (this.f11886m == aVar.f11886m && this.f11887n == aVar.f11887n)) && ((i8 != 1 || bVar2.f4797k != 1 || (this.f11888o == aVar.f11888o && this.f11889p == aVar.f11889p)) && (z5 = this.f11884k) == aVar.f11884k && (!z5 || this.f11885l == aVar.f11885l))))) ? false : true;
            }

            public void b() {
                this.f11875b = false;
                this.f11874a = false;
            }

            public boolean d() {
                int i6;
                return this.f11875b && ((i6 = this.f11878e) == 7 || i6 == 2);
            }

            public void e(r.b bVar, int i6, int i7, int i8, int i9, boolean z5, boolean z6, boolean z7, boolean z8, int i10, int i11, int i12, int i13, int i14) {
                this.f11876c = bVar;
                this.f11877d = i6;
                this.f11878e = i7;
                this.f11879f = i8;
                this.f11880g = i9;
                this.f11881h = z5;
                this.f11882i = z6;
                this.f11883j = z7;
                this.f11884k = z8;
                this.f11885l = i10;
                this.f11886m = i11;
                this.f11887n = i12;
                this.f11888o = i13;
                this.f11889p = i14;
                this.f11874a = true;
                this.f11875b = true;
            }

            public void f(int i6) {
                this.f11878e = i6;
                this.f11875b = true;
            }
        }

        public b(c1.a0 a0Var, boolean z5, boolean z6) {
            this.f11856a = a0Var;
            this.f11857b = z5;
            this.f11858c = z6;
            this.f11868m = new a();
            this.f11869n = new a();
            byte[] bArr = new byte[128];
            this.f11862g = bArr;
            this.f11861f = new com.google.android.exoplayer2.util.z(bArr, 0, 0);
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
        private void d(int i6) {
            boolean z5 = this.f11873r;
            this.f11856a.d(this.f11872q, z5 ? 1 : 0, (int) (this.f11865j - this.f11871p), i6, null);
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
        public void a(byte[] bArr, int i6, int i7) {
            boolean z5;
            boolean z6;
            boolean zD;
            boolean z7;
            int iH;
            int i8;
            int i9;
            int i10;
            int iG;
            int iG2;
            if (this.f11866k) {
                int i11 = i7 - i6;
                byte[] bArr2 = this.f11862g;
                int length = bArr2.length;
                int i12 = this.f11863h;
                if (length < i12 + i11) {
                    this.f11862g = Arrays.copyOf(bArr2, (i12 + i11) * 2);
                }
                System.arraycopy(bArr, i6, this.f11862g, this.f11863h, i11);
                int i13 = this.f11863h + i11;
                this.f11863h = i13;
                this.f11861f.i(this.f11862g, 0, i13);
                if (this.f11861f.b(8)) {
                    this.f11861f.k();
                    int iE = this.f11861f.e(2);
                    this.f11861f.l(5);
                    if (this.f11861f.c()) {
                        this.f11861f.h();
                        if (this.f11861f.c()) {
                            int iH2 = this.f11861f.h();
                            if (!this.f11858c) {
                                this.f11866k = false;
                                this.f11869n.f(iH2);
                                return;
                            }
                            if (this.f11861f.c()) {
                                int iH3 = this.f11861f.h();
                                if (this.f11860e.indexOfKey(iH3) < 0) {
                                    this.f11866k = false;
                                    return;
                                }
                                r.a aVar = (r.a) this.f11860e.get(iH3);
                                r.b bVar = (r.b) this.f11859d.get(aVar.f4785b);
                                if (bVar.f4794h) {
                                    if (!this.f11861f.b(2)) {
                                        return;
                                    } else {
                                        this.f11861f.l(2);
                                    }
                                }
                                if (this.f11861f.b(bVar.f4796j)) {
                                    int iE2 = this.f11861f.e(bVar.f4796j);
                                    if (bVar.f4795i) {
                                        z5 = false;
                                    } else {
                                        if (!this.f11861f.b(1)) {
                                            return;
                                        }
                                        boolean zD2 = this.f11861f.d();
                                        if (zD2) {
                                            if (this.f11861f.b(1)) {
                                                z5 = zD2;
                                                zD = this.f11861f.d();
                                                z6 = true;
                                                z7 = this.f11864i != 5;
                                                if (z7) {
                                                    iH = 0;
                                                } else if (!this.f11861f.c()) {
                                                    return;
                                                } else {
                                                    iH = this.f11861f.h();
                                                }
                                                i8 = bVar.f4797k;
                                                if (i8 != 0) {
                                                    if (!this.f11861f.b(bVar.f4798l)) {
                                                        return;
                                                    }
                                                    int iE3 = this.f11861f.e(bVar.f4798l);
                                                    if (aVar.f4786c && !z5) {
                                                        if (this.f11861f.c()) {
                                                            iG = this.f11861f.g();
                                                            i9 = iE3;
                                                            i10 = 0;
                                                            iG2 = 0;
                                                            this.f11869n.e(bVar, iE, iH2, iE2, iH3, z5, z6, zD, z7, iH, i9, iG, i10, iG2);
                                                            this.f11866k = false;
                                                        }
                                                        return;
                                                    }
                                                    i9 = iE3;
                                                } else {
                                                    if (i8 == 1 && !bVar.f4799m) {
                                                        if (this.f11861f.c()) {
                                                            int iG3 = this.f11861f.g();
                                                            if (!aVar.f4786c || z5) {
                                                                i10 = iG3;
                                                                i9 = 0;
                                                                iG = 0;
                                                                iG2 = 0;
                                                                this.f11869n.e(bVar, iE, iH2, iE2, iH3, z5, z6, zD, z7, iH, i9, iG, i10, iG2);
                                                                this.f11866k = false;
                                                            }
                                                            if (this.f11861f.c()) {
                                                                iG2 = this.f11861f.g();
                                                                i10 = iG3;
                                                                i9 = 0;
                                                                iG = 0;
                                                                this.f11869n.e(bVar, iE, iH2, iE2, iH3, z5, z6, zD, z7, iH, i9, iG, i10, iG2);
                                                                this.f11866k = false;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    i9 = 0;
                                                }
                                                iG = 0;
                                                i10 = 0;
                                                iG2 = 0;
                                                this.f11869n.e(bVar, iE, iH2, iE2, iH3, z5, z6, zD, z7, iH, i9, iG, i10, iG2);
                                                this.f11866k = false;
                                            }
                                            return;
                                        }
                                        z5 = zD2;
                                    }
                                    z6 = false;
                                    zD = false;
                                    if (this.f11864i != 5) {
                                    }
                                    if (z7) {
                                    }
                                    i8 = bVar.f4797k;
                                    if (i8 != 0) {
                                    }
                                    iG = 0;
                                    i10 = 0;
                                    iG2 = 0;
                                    this.f11869n.e(bVar, iE, iH2, iE2, iH3, z5, z6, zD, z7, iH, i9, iG, i10, iG2);
                                    this.f11866k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j6, int i6, boolean z5, boolean z6) {
            boolean z7 = false;
            if (this.f11864i == 9 || (this.f11858c && this.f11869n.c(this.f11868m))) {
                if (z5 && this.f11870o) {
                    d(i6 + ((int) (j6 - this.f11865j)));
                }
                this.f11871p = this.f11865j;
                this.f11872q = this.f11867l;
                this.f11873r = false;
                this.f11870o = true;
            }
            if (this.f11857b) {
                z6 = this.f11869n.d();
            }
            boolean z8 = this.f11873r;
            int i7 = this.f11864i;
            if (i7 == 5 || (z6 && i7 == 1)) {
                z7 = true;
            }
            boolean z9 = z8 | z7;
            this.f11873r = z9;
            return z9;
        }

        public boolean c() {
            return this.f11858c;
        }

        public void e(r.a aVar) {
            this.f11860e.append(aVar.f4784a, aVar);
        }

        public void f(r.b bVar) {
            this.f11859d.append(bVar.f4790d, bVar);
        }

        public void g() {
            this.f11866k = false;
            this.f11870o = false;
            this.f11869n.b();
        }

        public void h(long j6, int i6, long j7) {
            this.f11864i = i6;
            this.f11867l = j7;
            this.f11865j = j6;
            if (!this.f11857b || i6 != 1) {
                if (!this.f11858c) {
                    return;
                }
                if (i6 != 5 && i6 != 1 && i6 != 2) {
                    return;
                }
            }
            a aVar = this.f11868m;
            this.f11868m = this.f11869n;
            this.f11869n = aVar;
            aVar.b();
            this.f11863h = 0;
            this.f11866k = true;
        }
    }

    public p(d0 d0Var, boolean z5, boolean z6) {
        this.f11841a = d0Var;
        this.f11842b = z5;
        this.f11843c = z6;
    }

    private void b() {
        com.google.android.exoplayer2.util.a.i(this.f11850j);
        s0.j(this.f11851k);
    }

    private void g(long j6, int i6, int i7, long j7) {
        u uVar;
        if (!this.f11852l || this.f11851k.c()) {
            this.f11844d.b(i7);
            this.f11845e.b(i7);
            if (this.f11852l) {
                if (this.f11844d.c()) {
                    u uVar2 = this.f11844d;
                    this.f11851k.f(com.google.android.exoplayer2.util.r.i(uVar2.f11959d, 3, uVar2.f11960e));
                    uVar = this.f11844d;
                } else if (this.f11845e.c()) {
                    u uVar3 = this.f11845e;
                    this.f11851k.e(com.google.android.exoplayer2.util.r.h(uVar3.f11959d, 3, uVar3.f11960e));
                    uVar = this.f11845e;
                }
            } else if (this.f11844d.c() && this.f11845e.c()) {
                ArrayList arrayList = new ArrayList();
                u uVar4 = this.f11844d;
                arrayList.add(Arrays.copyOf(uVar4.f11959d, uVar4.f11960e));
                u uVar5 = this.f11845e;
                arrayList.add(Arrays.copyOf(uVar5.f11959d, uVar5.f11960e));
                u uVar6 = this.f11844d;
                r.b bVarI = com.google.android.exoplayer2.util.r.i(uVar6.f11959d, 3, uVar6.f11960e);
                u uVar7 = this.f11845e;
                r.a aVarH = com.google.android.exoplayer2.util.r.h(uVar7.f11959d, 3, uVar7.f11960e);
                this.f11850j.e(new s0.b().S(this.f11849i).e0("video/avc").I(com.google.android.exoplayer2.util.d.a(bVarI.f4787a, bVarI.f4788b, bVarI.f4789c)).j0(bVarI.f4791e).Q(bVarI.f4792f).a0(bVarI.f4793g).T(arrayList).E());
                this.f11852l = true;
                this.f11851k.f(bVarI);
                this.f11851k.e(aVarH);
                this.f11844d.d();
                uVar = this.f11845e;
            }
            uVar.d();
        }
        if (this.f11846f.b(i7)) {
            u uVar8 = this.f11846f;
            this.f11855o.K(this.f11846f.f11959d, com.google.android.exoplayer2.util.r.k(uVar8.f11959d, uVar8.f11960e));
            this.f11855o.M(4);
            this.f11841a.a(j7, this.f11855o);
        }
        if (this.f11851k.b(j6, i6, this.f11852l, this.f11854n)) {
            this.f11854n = false;
        }
    }

    private void h(byte[] bArr, int i6, int i7) {
        if (!this.f11852l || this.f11851k.c()) {
            this.f11844d.a(bArr, i6, i7);
            this.f11845e.a(bArr, i6, i7);
        }
        this.f11846f.a(bArr, i6, i7);
        this.f11851k.a(bArr, i6, i7);
    }

    private void i(long j6, int i6, long j7) {
        if (!this.f11852l || this.f11851k.c()) {
            this.f11844d.e(i6);
            this.f11845e.e(i6);
        }
        this.f11846f.e(i6);
        this.f11851k.h(j6, i6, j7);
    }

    @Override // l1.m
    public void a() {
        this.f11847g = 0L;
        this.f11854n = false;
        com.google.android.exoplayer2.util.r.a(this.f11848h);
        this.f11844d.d();
        this.f11845e.d();
        this.f11846f.d();
        b bVar = this.f11851k;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        b();
        int iD = yVar.d();
        int iE = yVar.e();
        byte[] bArrC = yVar.c();
        this.f11847g += (long) yVar.a();
        this.f11850j.a(yVar, yVar.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.r.c(bArrC, iD, iE, this.f11848h);
            if (iC == iE) {
                h(bArrC, iD, iE);
                return;
            }
            int iF = com.google.android.exoplayer2.util.r.f(bArrC, iC);
            int i6 = iC - iD;
            if (i6 > 0) {
                h(bArrC, iD, iC);
            }
            int i7 = iE - iC;
            long j6 = this.f11847g - ((long) i7);
            g(j6, i7, i6 < 0 ? -i6 : 0, this.f11853m);
            i(j6, iF, this.f11853m);
            iD = iC + 3;
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11853m = j6;
        this.f11854n |= (i6 & 2) != 0;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11849i = dVar.b();
        c1.a0 a0VarE = kVar.e(dVar.c(), 2);
        this.f11850j = a0VarE;
        this.f11851k = new b(a0VarE, this.f11842b, this.f11843c);
        this.f11841a.b(kVar, dVar);
    }
}
