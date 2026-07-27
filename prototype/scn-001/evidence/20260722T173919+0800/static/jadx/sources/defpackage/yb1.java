package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.c14;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class yb1 implements sn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final de3 f28364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cz3 f28366c;
    private a d;
    private boolean e;
    private long l;
    private final boolean[] f = new boolean[3];
    private final id2 g = new id2(32, 128);
    private final id2 h = new id2(33, 128);
    private final id2 i = new id2(34, 128);
    private final id2 j = new id2(39, 128);
    private final id2 k = new id2(40, 128);
    private long m = -9223372036854775807L;
    private final cq2 n = new cq2();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cz3 f28367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f28368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f28369c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(cz3 cz3Var) {
            this.f28367a = cz3Var;
        }

        private static boolean b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        private static boolean c(int i) {
            return i < 32 || i == 40;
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
            long j = this.l;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.m;
            this.f28367a.b(j, z ? 1 : 0, (int) (this.f28368b - this.k), i, null);
        }

        public void a(long j, int i, boolean z) {
            if (this.j && this.g) {
                this.m = this.f28369c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z && this.i) {
                    d(i + ((int) (j - this.f28368b)));
                }
                this.k = this.f28368b;
                this.l = this.e;
                this.m = this.f28369c;
                this.i = true;
            }
        }

        public void e(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.d = i3 + (i2 - i);
                } else {
                    this.g = (bArr[i4] & 128) != 0;
                    this.f = false;
                }
            }
        }

        public void f() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void g(long j, int i, int i2, long j2, boolean z) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.f28368b = j;
            if (!c(i2)) {
                if (this.i && !this.j) {
                    if (z) {
                        d(i);
                    }
                    this.i = false;
                }
                if (b(i2)) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.f28369c = z2;
            this.f = z2 || i2 <= 9;
        }
    }

    public yb1(de3 de3Var) {
        this.f28364a = de3Var;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void b() {
        mf.i(this.f28366c);
        p54.j(this.d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j, int i, int i2, long j2) {
        this.d.a(j, i, this.e);
        if (!this.e) {
            this.g.b(i2);
            this.h.b(i2);
            this.i.b(i2);
            if (this.g.c() && this.h.c() && this.i.c()) {
                this.f28366c.d(i(this.f28365b, this.g, this.h, this.i));
                this.e = true;
            }
        }
        if (this.j.b(i2)) {
            id2 id2Var = this.j;
            this.n.Q(this.j.d, jd2.q(id2Var.d, id2Var.e));
            this.n.T(5);
            this.f28364a.a(j2, this.n);
        }
        if (this.k.b(i2)) {
            id2 id2Var2 = this.k;
            this.n.Q(this.k.d, jd2.q(id2Var2.d, id2Var2.e));
            this.n.T(5);
            this.f28364a.a(j2, this.n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i, int i2) {
        this.d.e(bArr, i, i2);
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private static v0 i(@Nullable String str, id2 id2Var, id2 id2Var2, id2 id2Var3) {
        int i = id2Var.e;
        byte[] bArr = new byte[id2Var2.e + i + id2Var3.e];
        System.arraycopy(id2Var.d, 0, bArr, 0, i);
        System.arraycopy(id2Var2.d, 0, bArr, id2Var.e, id2Var2.e);
        System.arraycopy(id2Var3.d, 0, bArr, id2Var.e + id2Var2.e, id2Var3.e);
        dq2 dq2Var = new dq2(id2Var2.d, 0, id2Var2.e);
        dq2Var.l(44);
        int iE = dq2Var.e(3);
        dq2Var.k();
        int iE2 = dq2Var.e(2);
        boolean zD = dq2Var.d();
        int iE3 = dq2Var.e(5);
        int i2 = 0;
        for (int i3 = 0; i3 < 32; i3++) {
            if (dq2Var.d()) {
                i2 |= 1 << i3;
            }
        }
        int[] iArr = new int[6];
        for (int i4 = 0; i4 < 6; i4++) {
            iArr[i4] = dq2Var.e(8);
        }
        int iE4 = dq2Var.e(8);
        int i5 = 0;
        for (int i6 = 0; i6 < iE; i6++) {
            if (dq2Var.d()) {
                i5 += 89;
            }
            if (dq2Var.d()) {
                i5 += 8;
            }
        }
        dq2Var.l(i5);
        if (iE > 0) {
            dq2Var.l((8 - iE) * 2);
        }
        dq2Var.h();
        int iH = dq2Var.h();
        if (iH == 3) {
            dq2Var.k();
        }
        int iH2 = dq2Var.h();
        int iH3 = dq2Var.h();
        if (dq2Var.d()) {
            int iH4 = dq2Var.h();
            int iH5 = dq2Var.h();
            int iH6 = dq2Var.h();
            int iH7 = dq2Var.h();
            iH2 -= ((iH == 1 || iH == 2) ? 2 : 1) * (iH4 + iH5);
            iH3 -= (iH == 1 ? 2 : 1) * (iH6 + iH7);
        }
        dq2Var.h();
        dq2Var.h();
        int iH8 = dq2Var.h();
        for (int i7 = dq2Var.d() ? 0 : iE; i7 <= iE; i7++) {
            dq2Var.h();
            dq2Var.h();
            dq2Var.h();
        }
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        if (dq2Var.d() && dq2Var.d()) {
            j(dq2Var);
        }
        dq2Var.l(2);
        if (dq2Var.d()) {
            dq2Var.l(8);
            dq2Var.h();
            dq2Var.h();
            dq2Var.k();
        }
        k(dq2Var);
        if (dq2Var.d()) {
            for (int i8 = 0; i8 < dq2Var.h(); i8++) {
                dq2Var.l(iH8 + 4 + 1);
            }
        }
        dq2Var.l(2);
        float f = 1.0f;
        if (dq2Var.d()) {
            if (dq2Var.d()) {
                int iE5 = dq2Var.e(8);
                if (iE5 == 255) {
                    int iE6 = dq2Var.e(16);
                    int iE7 = dq2Var.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f = iE6 / iE7;
                    }
                } else {
                    float[] fArr = jd2.f23022b;
                    if (iE5 < fArr.length) {
                        f = fArr[iE5];
                    } else {
                        yy1.i("H265Reader", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (dq2Var.d()) {
                dq2Var.k();
            }
            if (dq2Var.d()) {
                dq2Var.l(4);
                if (dq2Var.d()) {
                    dq2Var.l(24);
                }
            }
            if (dq2Var.d()) {
                dq2Var.h();
                dq2Var.h();
            }
            dq2Var.k();
            if (dq2Var.d()) {
                iH3 *= 2;
            }
        }
        return new v0.b().U(str).g0("video/hevc").K(ky.c(iE2, zD, iE3, i2, iArr, iE4)).n0(iH2).S(iH3).c0(f).V(Collections.singletonList(bArr)).G();
    }

    private static void j(dq2 dq2Var) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (dq2Var.d()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        dq2Var.g();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        dq2Var.g();
                    }
                } else {
                    dq2Var.h();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    private static void k(dq2 dq2Var) {
        int iH = dq2Var.h();
        boolean zD = false;
        int i = 0;
        for (int i2 = 0; i2 < iH; i2++) {
            if (i2 != 0) {
                zD = dq2Var.d();
            }
            if (zD) {
                dq2Var.k();
                dq2Var.h();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (dq2Var.d()) {
                        dq2Var.k();
                    }
                }
            } else {
                int iH2 = dq2Var.h();
                int iH3 = dq2Var.h();
                int i4 = iH2 + iH3;
                for (int i5 = 0; i5 < iH2; i5++) {
                    dq2Var.h();
                    dq2Var.k();
                }
                for (int i6 = 0; i6 < iH3; i6++) {
                    dq2Var.h();
                    dq2Var.k();
                }
                i = i4;
            }
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void l(long j, int i, int i2, long j2) {
        this.d.g(j, i, i2, j2, this.e);
        if (!this.e) {
            this.g.e(i2);
            this.h.e(i2);
            this.i.e(i2);
        }
        this.j.e(i2);
        this.k.e(i2);
    }

    @Override // defpackage.sn0
    public void a(cq2 cq2Var) {
        b();
        while (cq2Var.a() > 0) {
            int iF = cq2Var.f();
            int iG = cq2Var.g();
            byte[] bArrE = cq2Var.e();
            this.l += (long) cq2Var.a();
            this.f28366c.a(cq2Var, cq2Var.a());
            while (iF < iG) {
                int iC = jd2.c(bArrE, iF, iG, this.f);
                if (iC == iG) {
                    h(bArrE, iF, iG);
                    return;
                }
                int iE = jd2.e(bArrE, iC);
                int i = iC - iF;
                if (i > 0) {
                    h(bArrE, iF, iC);
                }
                int i2 = iG - iC;
                long j = this.l - ((long) i2);
                g(j, i2, i < 0 ? -i : 0, this.m);
                l(j, i2, iE, this.m);
                iF = iC + 3;
            }
        }
    }

    @Override // defpackage.sn0
    public void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        jd2.a(this.f);
        this.g.d();
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        a aVar = this.d;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.f28365b = dVar.b();
        cz3 cz3VarF = ps0Var.f(dVar.c(), 2);
        this.f28366c = cz3VarF;
        this.d = new a(cz3VarF);
        this.f28364a.b(ps0Var, dVar);
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        if (j != -9223372036854775807L) {
            this.m = j;
        }
    }
}
