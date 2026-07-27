package l1;

import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import java.util.Collections;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f11890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1.a0 f11892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f11893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11894e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11902m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f11895f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u f11896g = new u(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f11897h = new u(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f11898i = new u(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u f11899j = new u(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u f11900k = new u(40, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11903n = new com.google.android.exoplayer2.util.y();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1.a0 f11904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f11905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f11908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11909f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f11910g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f11911h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f11912i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f11913j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f11914k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f11915l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f11916m;

        public a(c1.a0 a0Var) {
            this.f11904a = a0Var;
        }

        private static boolean b(int i6) {
            return (32 <= i6 && i6 <= 35) || i6 == 39;
        }

        private static boolean c(int i6) {
            return i6 < 32 || i6 == 40;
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
            boolean z5 = this.f11916m;
            this.f11904a.d(this.f11915l, z5 ? 1 : 0, (int) (this.f11905b - this.f11914k), i6, null);
        }

        public void a(long j6, int i6, boolean z5) {
            if (this.f11913j && this.f11910g) {
                this.f11916m = this.f11906c;
                this.f11913j = false;
            } else if (this.f11911h || this.f11910g) {
                if (z5 && this.f11912i) {
                    d(i6 + ((int) (j6 - this.f11905b)));
                }
                this.f11914k = this.f11905b;
                this.f11915l = this.f11908e;
                this.f11916m = this.f11906c;
                this.f11912i = true;
            }
        }

        public void e(byte[] bArr, int i6, int i7) {
            if (this.f11909f) {
                int i8 = this.f11907d;
                int i9 = (i6 + 2) - i8;
                if (i9 >= i7) {
                    this.f11907d = i8 + (i7 - i6);
                } else {
                    this.f11910g = (bArr[i9] & 128) != 0;
                    this.f11909f = false;
                }
            }
        }

        public void f() {
            this.f11909f = false;
            this.f11910g = false;
            this.f11911h = false;
            this.f11912i = false;
            this.f11913j = false;
        }

        public void g(long j6, int i6, int i7, long j7, boolean z5) {
            this.f11910g = false;
            this.f11911h = false;
            this.f11908e = j7;
            this.f11907d = 0;
            this.f11905b = j6;
            if (!c(i7)) {
                if (this.f11912i && !this.f11913j) {
                    if (z5) {
                        d(i6);
                    }
                    this.f11912i = false;
                }
                if (b(i7)) {
                    this.f11911h = !this.f11913j;
                    this.f11913j = true;
                }
            }
            boolean z6 = i7 >= 16 && i7 <= 21;
            this.f11906c = z6;
            this.f11909f = z6 || i7 <= 9;
        }
    }

    public q(d0 d0Var) {
        this.f11890a = d0Var;
    }

    private void b() {
        com.google.android.exoplayer2.util.a.i(this.f11892c);
        s0.j(this.f11893d);
    }

    private void g(long j6, int i6, int i7, long j7) {
        this.f11893d.a(j6, i6, this.f11894e);
        if (!this.f11894e) {
            this.f11896g.b(i7);
            this.f11897h.b(i7);
            this.f11898i.b(i7);
            if (this.f11896g.c() && this.f11897h.c() && this.f11898i.c()) {
                this.f11892c.e(i(this.f11891b, this.f11896g, this.f11897h, this.f11898i));
                this.f11894e = true;
            }
        }
        if (this.f11899j.b(i7)) {
            u uVar = this.f11899j;
            this.f11903n.K(this.f11899j.f11959d, com.google.android.exoplayer2.util.r.k(uVar.f11959d, uVar.f11960e));
            this.f11903n.N(5);
            this.f11890a.a(j7, this.f11903n);
        }
        if (this.f11900k.b(i7)) {
            u uVar2 = this.f11900k;
            this.f11903n.K(this.f11900k.f11959d, com.google.android.exoplayer2.util.r.k(uVar2.f11959d, uVar2.f11960e));
            this.f11903n.N(5);
            this.f11890a.a(j7, this.f11903n);
        }
    }

    private void h(byte[] bArr, int i6, int i7) {
        this.f11893d.e(bArr, i6, i7);
        if (!this.f11894e) {
            this.f11896g.a(bArr, i6, i7);
            this.f11897h.a(bArr, i6, i7);
            this.f11898i.a(bArr, i6, i7);
        }
        this.f11899j.a(bArr, i6, i7);
        this.f11900k.a(bArr, i6, i7);
    }

    private static com.google.android.exoplayer2.s0 i(String str, u uVar, u uVar2, u uVar3) {
        int i6 = uVar.f11960e;
        byte[] bArr = new byte[uVar2.f11960e + i6 + uVar3.f11960e];
        System.arraycopy(uVar.f11959d, 0, bArr, 0, i6);
        System.arraycopy(uVar2.f11959d, 0, bArr, uVar.f11960e, uVar2.f11960e);
        System.arraycopy(uVar3.f11959d, 0, bArr, uVar.f11960e + uVar2.f11960e, uVar3.f11960e);
        com.google.android.exoplayer2.util.z zVar = new com.google.android.exoplayer2.util.z(uVar2.f11959d, 0, uVar2.f11960e);
        zVar.l(44);
        int iE = zVar.e(3);
        zVar.k();
        zVar.l(88);
        zVar.l(8);
        int i7 = 0;
        for (int i8 = 0; i8 < iE; i8++) {
            if (zVar.d()) {
                i7 += 89;
            }
            if (zVar.d()) {
                i7 += 8;
            }
        }
        zVar.l(i7);
        if (iE > 0) {
            zVar.l((8 - iE) * 2);
        }
        zVar.h();
        int iH = zVar.h();
        if (iH == 3) {
            zVar.k();
        }
        int iH2 = zVar.h();
        int iH3 = zVar.h();
        if (zVar.d()) {
            int iH4 = zVar.h();
            int iH5 = zVar.h();
            int iH6 = zVar.h();
            int iH7 = zVar.h();
            iH2 -= ((iH == 1 || iH == 2) ? 2 : 1) * (iH4 + iH5);
            iH3 -= (iH == 1 ? 2 : 1) * (iH6 + iH7);
        }
        zVar.h();
        zVar.h();
        int iH8 = zVar.h();
        int i9 = zVar.d() ? 0 : iE;
        while (true) {
            zVar.h();
            zVar.h();
            zVar.h();
            if (i9 > iE) {
                break;
            }
            i9++;
        }
        zVar.h();
        zVar.h();
        zVar.h();
        if (zVar.d() && zVar.d()) {
            j(zVar);
        }
        zVar.l(2);
        if (zVar.d()) {
            zVar.l(8);
            zVar.h();
            zVar.h();
            zVar.k();
        }
        k(zVar);
        if (zVar.d()) {
            for (int i10 = 0; i10 < zVar.h(); i10++) {
                zVar.l(iH8 + 4 + 1);
            }
        }
        zVar.l(2);
        float f6 = 1.0f;
        if (zVar.d() && zVar.d()) {
            int iE2 = zVar.e(8);
            if (iE2 == 255) {
                int iE3 = zVar.e(16);
                int iE4 = zVar.e(16);
                if (iE3 != 0 && iE4 != 0) {
                    f6 = iE3 / iE4;
                }
            } else {
                float[] fArr = com.google.android.exoplayer2.util.r.f4781b;
                if (iE2 < fArr.length) {
                    f6 = fArr[iE2];
                } else {
                    StringBuilder sb = new StringBuilder(46);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(iE2);
                    com.google.android.exoplayer2.util.n.h("H265Reader", sb.toString());
                }
            }
        }
        return new s0.b().S(str).e0("video/hevc").j0(iH2).Q(iH3).a0(f6).T(Collections.singletonList(bArr)).E();
    }

    private static void j(com.google.android.exoplayer2.util.z zVar) {
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = 0;
            while (i7 < 6) {
                int i8 = 1;
                if (zVar.d()) {
                    int iMin = Math.min(64, 1 << ((i6 << 1) + 4));
                    if (i6 > 1) {
                        zVar.g();
                    }
                    for (int i9 = 0; i9 < iMin; i9++) {
                        zVar.g();
                    }
                } else {
                    zVar.h();
                }
                if (i6 == 3) {
                    i8 = 3;
                }
                i7 += i8;
            }
        }
    }

    private static void k(com.google.android.exoplayer2.util.z zVar) {
        int iH = zVar.h();
        boolean zD = false;
        int i6 = 0;
        for (int i7 = 0; i7 < iH; i7++) {
            if (i7 != 0) {
                zD = zVar.d();
            }
            if (zD) {
                zVar.k();
                zVar.h();
                for (int i8 = 0; i8 <= i6; i8++) {
                    if (zVar.d()) {
                        zVar.k();
                    }
                }
            } else {
                int iH2 = zVar.h();
                int iH3 = zVar.h();
                int i9 = iH2 + iH3;
                for (int i10 = 0; i10 < iH2; i10++) {
                    zVar.h();
                    zVar.k();
                }
                for (int i11 = 0; i11 < iH3; i11++) {
                    zVar.h();
                    zVar.k();
                }
                i6 = i9;
            }
        }
    }

    private void l(long j6, int i6, int i7, long j7) {
        this.f11893d.g(j6, i6, i7, j7, this.f11894e);
        if (!this.f11894e) {
            this.f11896g.e(i7);
            this.f11897h.e(i7);
            this.f11898i.e(i7);
        }
        this.f11899j.e(i7);
        this.f11900k.e(i7);
    }

    @Override // l1.m
    public void a() {
        this.f11901l = 0L;
        com.google.android.exoplayer2.util.r.a(this.f11895f);
        this.f11896g.d();
        this.f11897h.d();
        this.f11898i.d();
        this.f11899j.d();
        this.f11900k.d();
        a aVar = this.f11893d;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        b();
        while (yVar.a() > 0) {
            int iD = yVar.d();
            int iE = yVar.e();
            byte[] bArrC = yVar.c();
            this.f11901l += (long) yVar.a();
            this.f11892c.a(yVar, yVar.a());
            while (iD < iE) {
                int iC = com.google.android.exoplayer2.util.r.c(bArrC, iD, iE, this.f11895f);
                if (iC == iE) {
                    h(bArrC, iD, iE);
                    return;
                }
                int iE2 = com.google.android.exoplayer2.util.r.e(bArrC, iC);
                int i6 = iC - iD;
                if (i6 > 0) {
                    h(bArrC, iD, iC);
                }
                int i7 = iE - iC;
                long j6 = this.f11901l - ((long) i7);
                g(j6, i7, i6 < 0 ? -i6 : 0, this.f11902m);
                l(j6, i7, iE2, this.f11902m);
                iD = iC + 3;
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11902m = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11891b = dVar.b();
        c1.a0 a0VarE = kVar.e(dVar.c(), 2);
        this.f11892c = a0VarE;
        this.f11893d = new a(a0VarE);
        this.f11890a.b(kVar, dVar);
    }
}
