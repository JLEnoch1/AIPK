package l1;

import android.util.Pair;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import java.util.Collections;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f11793q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1.a0 f11795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k0 f11796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f11798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f11799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f11800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11807n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11808o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11809p;

    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f11810e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f11814d;

        public a(int i6) {
            this.f11814d = new byte[i6];
        }

        public void a(byte[] bArr, int i6, int i7) {
            if (this.f11811a) {
                int i8 = i7 - i6;
                byte[] bArr2 = this.f11814d;
                int length = bArr2.length;
                int i9 = this.f11812b;
                if (length < i9 + i8) {
                    this.f11814d = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i6, this.f11814d, this.f11812b, i8);
                this.f11812b += i8;
            }
        }

        public boolean b(int i6, int i7) {
            if (this.f11811a) {
                int i8 = this.f11812b - i7;
                this.f11812b = i8;
                if (this.f11813c != 0 || i6 != 181) {
                    this.f11811a = false;
                    return true;
                }
                this.f11813c = i8;
            } else if (i6 == 179) {
                this.f11811a = true;
            }
            byte[] bArr = f11810e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f11811a = false;
            this.f11812b = 0;
            this.f11813c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair b(a aVar, String str) {
        float f6;
        int i6;
        float f7;
        int i7;
        long j6;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f11814d, aVar.f11812b);
        int i8 = bArrCopyOf[4] & 255;
        int i9 = bArrCopyOf[5] & 255;
        int i10 = (i8 << 4) | (i9 >> 4);
        int i11 = ((i9 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i12 = (bArrCopyOf[7] & 240) >> 4;
        if (i12 == 2) {
            f6 = i11 * 4;
            i6 = i10 * 3;
        } else if (i12 == 3) {
            f6 = i11 * 16;
            i6 = i10 * 9;
        } else {
            if (i12 != 4) {
                f7 = 1.0f;
                s0 s0VarE = new s0.b().S(str).e0("video/mpeg2").j0(i10).Q(i11).a0(f7).T(Collections.singletonList(bArrCopyOf)).E();
                i7 = (bArrCopyOf[7] & 15) - 1;
                if (i7 < 0) {
                    double[] dArr = f11793q;
                    if (i7 < dArr.length) {
                        double d6 = dArr[i7];
                        byte b6 = bArrCopyOf[aVar.f11813c + 9];
                        int i13 = (b6 & 96) >> 5;
                        int i14 = b6 & 31;
                        if (i13 != i14) {
                            d6 *= (((double) i13) + 1.0d) / ((double) (i14 + 1));
                        }
                        j6 = (long) (1000000.0d / d6);
                    } else {
                        j6 = 0;
                    }
                }
                return Pair.create(s0VarE, Long.valueOf(j6));
            }
            f6 = i11 * 121;
            i6 = i10 * 100;
        }
        f7 = f6 / i6;
        s0 s0VarE2 = new s0.b().S(str).e0("video/mpeg2").j0(i10).Q(i11).a0(f7).T(Collections.singletonList(bArrCopyOf)).E();
        i7 = (bArrCopyOf[7] & 15) - 1;
        if (i7 < 0) {
        }
        return Pair.create(s0VarE2, Long.valueOf(j6));
    }

    @Override // l1.m
    public void a() {
        com.google.android.exoplayer2.util.r.a(this.f11799f);
        this.f11800g.c();
        u uVar = this.f11798e;
        if (uVar != null) {
            uVar.d();
        }
        this.f11801h = 0L;
        this.f11802i = false;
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
    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        int i6;
        com.google.android.exoplayer2.util.a.i(this.f11795b);
        int iD = yVar.d();
        int iE = yVar.e();
        byte[] bArrC = yVar.c();
        this.f11801h += (long) yVar.a();
        this.f11795b.a(yVar, yVar.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.r.c(bArrC, iD, iE, this.f11799f);
            if (iC == iE) {
                break;
            }
            int i7 = iC + 3;
            int i8 = yVar.c()[i7] & 255;
            int i9 = iC - iD;
            if (!this.f11803j) {
                if (i9 > 0) {
                    this.f11800g.a(bArrC, iD, iC);
                }
                if (this.f11800g.b(i8, i9 < 0 ? -i9 : 0)) {
                    Pair pairB = b(this.f11800g, (String) com.google.android.exoplayer2.util.a.e(this.f11794a));
                    this.f11795b.e((s0) pairB.first);
                    this.f11804k = ((Long) pairB.second).longValue();
                    this.f11803j = true;
                }
            }
            u uVar = this.f11798e;
            if (uVar != null) {
                if (i9 > 0) {
                    uVar.a(bArrC, iD, iC);
                    i6 = 0;
                } else {
                    i6 = -i9;
                }
                if (this.f11798e.b(i6)) {
                    u uVar2 = this.f11798e;
                    ((com.google.android.exoplayer2.util.y) com.google.android.exoplayer2.util.s0.j(this.f11797d)).K(this.f11798e.f11959d, com.google.android.exoplayer2.util.r.k(uVar2.f11959d, uVar2.f11960e));
                    ((k0) com.google.android.exoplayer2.util.s0.j(this.f11796c)).a(this.f11807n, this.f11797d);
                }
                if (i8 == 178 && yVar.c()[iC + 2] == 1) {
                    this.f11798e.e(i8);
                }
            }
            if (i8 == 0 || i8 == 179) {
                int i10 = iE - iC;
                if (this.f11802i && this.f11809p && this.f11803j) {
                    this.f11795b.d(this.f11807n, this.f11808o ? 1 : 0, ((int) (this.f11801h - this.f11806m)) - i10, i10, null);
                }
                boolean z5 = this.f11802i;
                if (!z5 || this.f11809p) {
                    this.f11806m = this.f11801h - ((long) i10);
                    long j6 = this.f11805l;
                    if (j6 == -9223372036854775807L) {
                        j6 = z5 ? this.f11807n + this.f11804k : 0L;
                    }
                    this.f11807n = j6;
                    this.f11808o = false;
                    this.f11805l = -9223372036854775807L;
                    this.f11802i = true;
                }
                this.f11809p = i8 == 0;
            } else if (i8 == 184) {
                this.f11808o = true;
            }
            iD = i7;
        }
        if (!this.f11803j) {
            this.f11800g.a(bArrC, iD, iE);
        }
        u uVar3 = this.f11798e;
        if (uVar3 != null) {
            uVar3.a(bArrC, iD, iE);
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11805l = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11794a = dVar.b();
        this.f11795b = kVar.e(dVar.c(), 2);
        k0 k0Var = this.f11796c;
        if (k0Var != null) {
            k0Var.b(kVar, dVar);
        }
    }

    n(k0 k0Var) {
        com.google.android.exoplayer2.util.y yVar;
        this.f11796c = k0Var;
        this.f11799f = new boolean[4];
        this.f11800g = new a(128);
        if (k0Var != null) {
            this.f11798e = new u(178, 128);
            yVar = new com.google.android.exoplayer2.util.y();
        } else {
            yVar = null;
            this.f11798e = null;
        }
        this.f11797d = yVar;
    }
}
