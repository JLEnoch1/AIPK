package defpackage;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import com.umeng.analytics.pro.ei;
import defpackage.c14;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class vb1 implements sn0 {
    private static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cz3 f27038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final z44 f27039c;

    @Nullable
    private final cq2 d;

    @Nullable
    private final id2 e;
    private final boolean[] f;
    private final a g;
    private long h;
    private boolean i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private long n;
    private boolean o;
    private boolean p;

    private static final class a {
        private static final byte[] e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f27040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27042c;
        public byte[] d;

        public a(int i) {
            this.d = new byte[i];
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f27040a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i4 = this.f27041b;
                if (length < i4 + i3) {
                    this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.d, this.f27041b, i3);
                this.f27041b += i3;
            }
        }

        public boolean b(int i, int i2) {
            if (this.f27040a) {
                int i3 = this.f27041b - i2;
                this.f27041b = i3;
                if (this.f27042c != 0 || i != 181) {
                    this.f27040a = false;
                    return true;
                }
                this.f27042c = i3;
            } else if (i == 179) {
                this.f27040a = true;
            }
            byte[] bArr = e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f27040a = false;
            this.f27041b = 0;
            this.f27042c = 0;
        }
    }

    public vb1() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair<v0, Long> b(a aVar, String str) {
        float f;
        int i;
        float f2;
        int i2;
        long j;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.d, aVar.f27041b);
        int i3 = bArrCopyOf[4] & 255;
        int i4 = bArrCopyOf[5] & 255;
        int i5 = (i3 << 4) | (i4 >> 4);
        int i6 = ((i4 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i7 = (bArrCopyOf[7] & 240) >> 4;
        if (i7 == 2) {
            f = i6 * 4;
            i = i5 * 3;
        } else if (i7 == 3) {
            f = i6 * 16;
            i = i5 * 9;
        } else {
            if (i7 != 4) {
                f2 = 1.0f;
                v0 v0VarG = new v0.b().U(str).g0("video/mpeg2").n0(i5).S(i6).c0(f2).V(Collections.singletonList(bArrCopyOf)).G();
                i2 = (bArrCopyOf[7] & ei.m) - 1;
                if (i2 < 0) {
                    double[] dArr = q;
                    if (i2 < dArr.length) {
                        double d = dArr[i2];
                        byte b2 = bArrCopyOf[aVar.f27042c + 9];
                        int i8 = (b2 & 96) >> 5;
                        int i9 = b2 & 31;
                        if (i8 != i9) {
                            d *= (((double) i8) + 1.0d) / ((double) (i9 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    } else {
                        j = 0;
                    }
                }
                return Pair.create(v0VarG, Long.valueOf(j));
            }
            f = i6 * 121;
            i = i5 * 100;
        }
        f2 = f / i;
        v0 v0VarG2 = new v0.b().U(str).g0("video/mpeg2").n0(i5).S(i6).c0(f2).V(Collections.singletonList(bArrCopyOf)).G();
        i2 = (bArrCopyOf[7] & ei.m) - 1;
        if (i2 < 0) {
        }
        return Pair.create(v0VarG2, Long.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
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
    @Override // defpackage.sn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(cq2 cq2Var) {
        int i;
        long j;
        int i2;
        mf.i(this.f27038b);
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        byte[] bArrE = cq2Var.e();
        this.h += (long) cq2Var.a();
        this.f27038b.a(cq2Var, cq2Var.a());
        while (true) {
            int iC = jd2.c(bArrE, iF, iG, this.f);
            if (iC == iG) {
                break;
            }
            int i3 = iC + 3;
            int i4 = cq2Var.e()[i3] & 255;
            int i5 = iC - iF;
            if (!this.j) {
                if (i5 > 0) {
                    this.g.a(bArrE, iF, iC);
                }
                if (this.g.b(i4, i5 < 0 ? -i5 : 0)) {
                    Pair<v0, Long> pairB = b(this.g, (String) mf.e(this.f27037a));
                    this.f27038b.d((v0) pairB.first);
                    this.k = ((Long) pairB.second).longValue();
                    this.j = true;
                }
            }
            id2 id2Var = this.e;
            if (id2Var != null) {
                if (i5 > 0) {
                    id2Var.a(bArrE, iF, iC);
                    i2 = 0;
                } else {
                    i2 = -i5;
                }
                if (this.e.b(i2)) {
                    id2 id2Var2 = this.e;
                    ((cq2) p54.j(this.d)).Q(this.e.d, jd2.q(id2Var2.d, id2Var2.e));
                    ((z44) p54.j(this.f27039c)).a(this.n, this.d);
                }
                if (i4 == 178 && cq2Var.e()[iC + 2] == 1) {
                    this.e.e(i4);
                }
            }
            if (i4 == 0 || i4 == 179) {
                int i6 = iG - iC;
                if (this.p && this.j) {
                    long j2 = this.n;
                    if (j2 != -9223372036854775807L) {
                        i = i4;
                        this.f27038b.b(j2, this.o ? 1 : 0, ((int) (this.h - this.m)) - i6, i6, null);
                    }
                    if (this.i) {
                        this.m = this.h - ((long) i6);
                        j = this.l;
                        if (j == -9223372036854775807L) {
                        }
                        this.n = j;
                        this.o = false;
                        this.l = -9223372036854775807L;
                        this.i = true;
                        this.p = i == 0;
                    }
                } else {
                    i = i4;
                    if (this.i || this.p) {
                        this.m = this.h - ((long) i6);
                        j = this.l;
                        if (j == -9223372036854775807L) {
                            long j3 = this.n;
                            j = j3 != -9223372036854775807L ? j3 + this.k : -9223372036854775807L;
                        }
                        this.n = j;
                        this.o = false;
                        this.l = -9223372036854775807L;
                        this.i = true;
                    }
                    this.p = i == 0;
                }
            } else if (i4 == 184) {
                this.o = true;
            }
            iF = i3;
        }
        if (!this.j) {
            this.g.a(bArrE, iF, iG);
        }
        id2 id2Var3 = this.e;
        if (id2Var3 != null) {
            id2Var3.a(bArrE, iF, iG);
        }
    }

    @Override // defpackage.sn0
    public void c() {
        jd2.a(this.f);
        this.g.c();
        id2 id2Var = this.e;
        if (id2Var != null) {
            id2Var.d();
        }
        this.h = 0L;
        this.i = false;
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.sn0
    public void d(ps0 ps0Var, c14.d dVar) {
        dVar.a();
        this.f27037a = dVar.b();
        this.f27038b = ps0Var.f(dVar.c(), 2);
        z44 z44Var = this.f27039c;
        if (z44Var != null) {
            z44Var.b(ps0Var, dVar);
        }
    }

    @Override // defpackage.sn0
    public void e() {
    }

    @Override // defpackage.sn0
    public void f(long j, int i) {
        this.l = j;
    }

    vb1(@Nullable z44 z44Var) {
        this.f27039c = z44Var;
        this.f = new boolean[4];
        this.g = new a(128);
        if (z44Var != null) {
            this.e = new id2(178, 128);
            this.d = new cq2();
        } else {
            this.e = null;
            this.d = null;
        }
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }
}
