package l1;

import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import java.util.Collections;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements m {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f11815l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f11818c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f11819d = new a(128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f11820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f11821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f11823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c1.a0 f11824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11826k;

    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f11827f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11831d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f11832e;

        public a(int i6) {
            this.f11832e = new byte[i6];
        }

        public void a(byte[] bArr, int i6, int i7) {
            if (this.f11828a) {
                int i8 = i7 - i6;
                byte[] bArr2 = this.f11832e;
                int length = bArr2.length;
                int i9 = this.f11830c;
                if (length < i9 + i8) {
                    this.f11832e = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i6, this.f11832e, this.f11830c, i8);
                this.f11830c += i8;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b(int i6, int i7) {
            int i8 = this.f11829b;
            if (i8 != 0) {
                int i9 = 2;
                if (i8 != 1) {
                    if (i8 != 2) {
                        i9 = 4;
                        if (i8 == 3) {
                            if ((i6 & 240) == 32) {
                                this.f11831d = this.f11830c;
                                this.f11829b = i9;
                            }
                            com.google.android.exoplayer2.util.n.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            if (i8 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i6 == 179 || i6 == 181) {
                                this.f11830c -= i7;
                                this.f11828a = false;
                                return true;
                            }
                        }
                    } else if (i6 > 31) {
                        com.google.android.exoplayer2.util.n.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f11829b = 3;
                    }
                } else if (i6 == 181) {
                    this.f11829b = i9;
                }
            } else if (i6 == 176) {
                this.f11829b = 1;
                this.f11828a = true;
            }
            byte[] bArr = f11827f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f11828a = false;
            this.f11830c = 0;
            this.f11829b = 0;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1.a0 f11833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f11835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f11838f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f11839g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f11840h;

        public b(c1.a0 a0Var) {
            this.f11833a = a0Var;
        }

        public void a(byte[] bArr, int i6, int i7) {
            if (this.f11835c) {
                int i8 = this.f11838f;
                int i9 = (i6 + 1) - i8;
                if (i9 >= i7) {
                    this.f11838f = i8 + (i7 - i6);
                } else {
                    this.f11836d = ((bArr[i9] & 192) >> 6) == 0;
                    this.f11835c = false;
                }
            }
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
        public void b(long j6, int i6, boolean z5) {
            if (this.f11837e == 182 && z5 && this.f11834b) {
                this.f11833a.d(this.f11840h, this.f11836d ? 1 : 0, (int) (j6 - this.f11839g), i6, null);
            }
            if (this.f11837e != 179) {
                this.f11839g = j6;
            }
        }

        public void c(int i6, long j6) {
            this.f11837e = i6;
            this.f11836d = false;
            this.f11834b = i6 == 182 || i6 == 179;
            this.f11835c = i6 == 182;
            this.f11838f = 0;
            this.f11840h = j6;
        }

        public void d() {
            this.f11834b = false;
            this.f11835c = false;
            this.f11836d = false;
            this.f11837e = -1;
        }
    }

    o(k0 k0Var) {
        com.google.android.exoplayer2.util.y yVar;
        this.f11816a = k0Var;
        if (k0Var != null) {
            this.f11820e = new u(178, 128);
            yVar = new com.google.android.exoplayer2.util.y();
        } else {
            yVar = null;
            this.f11820e = null;
        }
        this.f11817b = yVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static s0 b(a aVar, int i6, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f11832e, aVar.f11830c);
        com.google.android.exoplayer2.util.x xVar = new com.google.android.exoplayer2.util.x(bArrCopyOf);
        xVar.s(i6);
        xVar.s(4);
        xVar.q();
        xVar.r(8);
        if (xVar.g()) {
            xVar.r(4);
            xVar.r(3);
        }
        int iH = xVar.h(4);
        float f6 = 1.0f;
        if (iH == 15) {
            int iH2 = xVar.h(8);
            int iH3 = xVar.h(8);
            if (iH3 == 0) {
                com.google.android.exoplayer2.util.n.h("H263Reader", "Invalid aspect ratio");
            } else {
                f6 = iH2 / iH3;
            }
        } else {
            float[] fArr = f11815l;
            if (iH < fArr.length) {
                f6 = fArr[iH];
            }
        }
        if (xVar.g()) {
            xVar.r(2);
            xVar.r(1);
            if (xVar.g()) {
                xVar.r(15);
                xVar.q();
                xVar.r(15);
                xVar.q();
                xVar.r(15);
                xVar.q();
                xVar.r(3);
                xVar.r(11);
                xVar.q();
                xVar.r(15);
                xVar.q();
            }
        }
        if (xVar.h(2) != 0) {
            com.google.android.exoplayer2.util.n.h("H263Reader", "Unhandled video object layer shape");
        }
        xVar.q();
        int iH4 = xVar.h(16);
        xVar.q();
        if (xVar.g()) {
            if (iH4 == 0) {
                com.google.android.exoplayer2.util.n.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i7 = 0;
                for (int i8 = iH4 - 1; i8 > 0; i8 >>= 1) {
                    i7++;
                }
                xVar.r(i7);
            }
        }
        xVar.q();
        int iH5 = xVar.h(13);
        xVar.q();
        int iH6 = xVar.h(13);
        xVar.q();
        xVar.q();
        return new s0.b().S(str).e0("video/mp4v-es").j0(iH5).Q(iH6).a0(f6).T(Collections.singletonList(bArrCopyOf)).E();
    }

    @Override // l1.m
    public void a() {
        com.google.android.exoplayer2.util.r.a(this.f11818c);
        this.f11819d.c();
        b bVar = this.f11821f;
        if (bVar != null) {
            bVar.d();
        }
        u uVar = this.f11820e;
        if (uVar != null) {
            uVar.d();
        }
        this.f11822g = 0L;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11821f);
        com.google.android.exoplayer2.util.a.i(this.f11824i);
        int iD = yVar.d();
        int iE = yVar.e();
        byte[] bArrC = yVar.c();
        this.f11822g += (long) yVar.a();
        this.f11824i.a(yVar, yVar.a());
        while (true) {
            int iC = com.google.android.exoplayer2.util.r.c(bArrC, iD, iE, this.f11818c);
            if (iC == iE) {
                break;
            }
            int i6 = iC + 3;
            int i7 = yVar.c()[i6] & 255;
            int i8 = iC - iD;
            int i9 = 0;
            if (!this.f11825j) {
                if (i8 > 0) {
                    this.f11819d.a(bArrC, iD, iC);
                }
                if (this.f11819d.b(i7, i8 < 0 ? -i8 : 0)) {
                    c1.a0 a0Var = this.f11824i;
                    a aVar = this.f11819d;
                    a0Var.e(b(aVar, aVar.f11831d, (String) com.google.android.exoplayer2.util.a.e(this.f11823h)));
                    this.f11825j = true;
                }
            }
            this.f11821f.a(bArrC, iD, iC);
            u uVar = this.f11820e;
            if (uVar != null) {
                if (i8 > 0) {
                    uVar.a(bArrC, iD, iC);
                } else {
                    i9 = -i8;
                }
                if (this.f11820e.b(i9)) {
                    u uVar2 = this.f11820e;
                    ((com.google.android.exoplayer2.util.y) com.google.android.exoplayer2.util.s0.j(this.f11817b)).K(this.f11820e.f11959d, com.google.android.exoplayer2.util.r.k(uVar2.f11959d, uVar2.f11960e));
                    ((k0) com.google.android.exoplayer2.util.s0.j(this.f11816a)).a(this.f11826k, this.f11817b);
                }
                if (i7 == 178 && yVar.c()[iC + 2] == 1) {
                    this.f11820e.e(i7);
                }
            }
            int i10 = iE - iC;
            this.f11821f.b(this.f11822g - ((long) i10), i10, this.f11825j);
            this.f11821f.c(i7, this.f11826k);
            iD = i6;
        }
        if (!this.f11825j) {
            this.f11819d.a(bArrC, iD, iE);
        }
        this.f11821f.a(bArrC, iD, iE);
        u uVar3 = this.f11820e;
        if (uVar3 != null) {
            uVar3.a(bArrC, iD, iE);
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11826k = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11823h = dVar.b();
        c1.a0 a0VarE = kVar.e(dVar.c(), 2);
        this.f11824i = a0VarE;
        this.f11821f = new b(a0VarE);
        k0 k0Var = this.f11816a;
        if (k0Var != null) {
            k0Var.b(kVar, dVar);
        }
    }
}
