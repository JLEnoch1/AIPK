package p;

import java.util.ArrayList;
import okhttp3.HttpUrl;
import p.d;
import q.l;
import q.m;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static float f12753v0 = 0.5f;
    d I;
    public d[] J;
    protected ArrayList K;
    private boolean[] L;
    public b[] M;
    public e N;
    int O;
    int P;
    public float Q;
    protected int R;
    protected int S;
    protected int T;
    int U;
    int V;
    protected int W;
    protected int X;
    int Y;
    protected int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    protected int f12755a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    float f12757b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q.c f12758c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    float f12759c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q.c f12760d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Object f12761d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f12763e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f12765f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f12767g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f12769h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    boolean f12771i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f12773j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f12775k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    boolean f12777l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    int f12779m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f12781n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f12783o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    boolean f12785p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float[] f12787q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected e[] f12789r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected e[] f12791s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    e f12793t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    e f12795u0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12800z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12754a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m[] f12756b = new m[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.j f12762e = new q.j(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f12764f = new l(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f12766g = {true, true};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f12768h = {0, 0, 0, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f12770i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12772j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12774k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12776l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12778m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f12780n = new int[2];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12782o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12784p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12786q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12788r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12790s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f12792t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f12794u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float f12796v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f12797w = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f12798x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12799y = false;
    private boolean A = false;
    public d B = new d(this, d.b.LEFT);
    public d C = new d(this, d.b.TOP);
    public d D = new d(this, d.b.RIGHT);
    public d E = new d(this, d.b.BOTTOM);
    d F = new d(this, d.b.BASELINE);
    d G = new d(this, d.b.CENTER_X);
    d H = new d(this, d.b.CENTER_Y);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12802b;

        static {
            int[] iArr = new int[b.values().length];
            f12802b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12802b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12802b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12802b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f12801a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12801a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12801a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12801a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12801a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12801a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12801a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12801a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12801a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.I = dVar;
        this.J = new d[]{this.B, this.D, this.C, this.E, this.F, dVar};
        this.K = new ArrayList();
        this.L = new boolean[2];
        b bVar = b.FIXED;
        this.M = new b[]{bVar, bVar};
        this.N = null;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        float f6 = f12753v0;
        this.f12757b0 = f6;
        this.f12759c0 = f6;
        this.f12763e0 = 0;
        this.f12765f0 = 0;
        this.f12767g0 = null;
        this.f12769h0 = null;
        this.f12775k0 = false;
        this.f12777l0 = false;
        this.f12779m0 = 0;
        this.f12781n0 = 0;
        this.f12787q0 = new float[]{-1.0f, -1.0f};
        this.f12789r0 = new e[]{null, null};
        this.f12791s0 = new e[]{null, null};
        this.f12793t0 = null;
        this.f12795u0 = null;
        d();
    }

    private boolean S(int i6) {
        d dVar;
        d dVar2;
        int i7 = i6 * 2;
        d[] dVarArr = this.J;
        d dVar3 = dVarArr[i7];
        d dVar4 = dVar3.f12748d;
        return (dVar4 == null || dVar4.f12748d == dVar3 || (dVar2 = (dVar = dVarArr[i7 + 1]).f12748d) == null || dVar2.f12748d != dVar) ? false : true;
    }

    private void d() {
        this.K.add(this.B);
        this.K.add(this.C);
        this.K.add(this.D);
        this.K.add(this.E);
        this.K.add(this.G);
        this.K.add(this.H);
        this.K.add(this.I);
        this.K.add(this.F);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0313 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0403 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(o.d dVar, boolean z5, boolean z6, boolean z7, boolean z8, o.i iVar, o.i iVar2, b bVar, boolean z9, d dVar2, d dVar3, int i6, int i7, int i8, int i9, float f6, boolean z10, boolean z11, boolean z12, boolean z13, int i10, int i11, int i12, int i13, float f7, boolean z14) {
        int i14;
        boolean z15;
        int iMin;
        o.i iVar3;
        int i15;
        int i16;
        int i17;
        o.i iVar4;
        o.i iVar5;
        o.i iVar6;
        int i18;
        int i19;
        boolean z16;
        boolean z17;
        o.i iVarQ;
        e eVar;
        d.b bVar2;
        o.i iVar7;
        o.i iVar8;
        o.i iVar9;
        o.i iVar10;
        int i20;
        char c6;
        char c7;
        int i21;
        d dVar4;
        int i22;
        boolean z18;
        int i23;
        boolean z19;
        boolean z20;
        int i24;
        boolean z21;
        boolean z22;
        o.i iVar11;
        e eVar2;
        e eVar3;
        o.i iVar12;
        int i25;
        int i26;
        e eVar4;
        o.i iVar13;
        e eVar5;
        o.i iVar14;
        int i27;
        int i28;
        boolean z23;
        int i29;
        int i30;
        int iMin2;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        boolean z24;
        o.i iVar15;
        int iB;
        o.i iVarQ2 = dVar.q(dVar2);
        o.i iVarQ3 = dVar.q(dVar3);
        o.i iVarQ4 = dVar.q(dVar2.f());
        o.i iVarQ5 = dVar.q(dVar3.f());
        o.d.w();
        boolean zI = dVar2.i();
        boolean zI2 = dVar3.i();
        boolean zI3 = this.I.i();
        int i36 = zI2 ? (zI ? 1 : 0) + 1 : zI ? 1 : 0;
        if (zI3) {
            i36++;
        }
        int i37 = z10 ? 3 : i10;
        int i38 = a.f12802b[bVar.ordinal()];
        if (i38 == 1 || i38 == 2 || i38 == 3 || i38 != 4) {
            i14 = i37;
        } else {
            i14 = i37;
            if (i14 != 4) {
                z15 = true;
            }
            if (this.f12765f0 != 8) {
                iMin = 0;
                z15 = false;
            } else {
                iMin = i7;
            }
            if (z14) {
                if (!zI && !zI2 && !zI3) {
                    dVar.f(iVarQ2, i6);
                } else if (zI && !zI2) {
                    iVar3 = iVarQ5;
                    i15 = 8;
                    dVar.e(iVarQ2, iVarQ4, dVar2.b(), 8);
                }
                iVar3 = iVarQ5;
                i15 = 8;
            } else {
                iVar3 = iVarQ5;
                i15 = 8;
            }
            if (z15) {
                if (z9) {
                    dVar.e(iVarQ3, iVarQ2, 0, 3);
                    if (i8 > 0) {
                        dVar.h(iVarQ3, iVarQ2, i8, 8);
                    }
                    if (i9 < Integer.MAX_VALUE) {
                        dVar.j(iVarQ3, iVarQ2, i9, 8);
                    }
                } else {
                    dVar.e(iVarQ3, iVarQ2, iMin, i15);
                }
                i19 = i12;
                i16 = i13;
                iVar4 = iVarQ4;
                iVar5 = iVarQ3;
            } else {
                if (i36 != 2 && !z10 && (i14 == 1 || i14 == 0)) {
                    int iMax = Math.max(i12, iMin);
                    if (i13 > 0) {
                        iMax = Math.min(i13, iMax);
                    }
                    dVar.e(iVarQ3, iVarQ2, iMax, 8);
                    z17 = z8;
                    i19 = i12;
                    i16 = i13;
                    iVar4 = iVarQ4;
                    iVar5 = iVarQ3;
                    iVar6 = iVar3;
                    z16 = false;
                    i18 = i36;
                    if (z14) {
                    }
                    if (i21 >= c6) {
                        return;
                    } else {
                        return;
                    }
                }
                int i39 = i12 == -2 ? iMin : i12;
                i16 = i13 == -2 ? iMin : i13;
                if (iMin > 0 && i14 != 1) {
                    iMin = 0;
                }
                if (i39 > 0) {
                    dVar.h(iVarQ3, iVarQ2, i39, 8);
                    iMin = Math.max(iMin, i39);
                }
                if (i16 > 0) {
                    if ((z6 && i14 == 1) ? false : true) {
                        i17 = 8;
                        dVar.j(iVarQ3, iVarQ2, i16, 8);
                    } else {
                        i17 = 8;
                    }
                    iMin = Math.min(iMin, i16);
                } else {
                    i17 = 8;
                }
                if (i14 != 1) {
                    if (i14 == 2) {
                        d.b bVarG = dVar2.g();
                        d.b bVar3 = d.b.TOP;
                        if (bVarG == bVar3 || dVar2.g() == d.b.BOTTOM) {
                            iVarQ = dVar.q(this.N.k(bVar3));
                            eVar = this.N;
                            bVar2 = d.b.BOTTOM;
                        } else {
                            iVarQ = dVar.q(this.N.k(d.b.LEFT));
                            eVar = this.N;
                            bVar2 = d.b.RIGHT;
                        }
                        o.i iVarQ6 = dVar.q(eVar.k(bVar2));
                        o.i iVar16 = iVarQ;
                        o.b bVarR = dVar.r();
                        int i40 = i39;
                        iVar6 = iVar3;
                        iVar4 = iVarQ4;
                        i18 = i36 == true ? 1 : 0;
                        iVar5 = iVarQ3;
                        dVar.d(bVarR.k(iVarQ3, iVarQ2, iVarQ6, iVar16, f7));
                        z17 = z8;
                        i19 = i40;
                        z16 = false;
                    } else {
                        iVar4 = iVarQ4;
                        iVar5 = iVarQ3;
                        int i41 = i39;
                        iVar6 = iVar3;
                        i18 = i36;
                        i19 = i41;
                        z16 = z15;
                        z17 = true;
                    }
                    if (z14) {
                        iVar7 = iVar2;
                        iVar8 = iVar5;
                        iVar9 = iVarQ2;
                        iVar10 = iVar;
                        i20 = 8;
                        c6 = 2;
                        c7 = 1;
                        i21 = i18;
                    } else {
                        if (!z11) {
                            if ((zI || zI2 || zI3) && (!zI || zI2)) {
                                if (!zI && zI2) {
                                    dVar.e(iVar5, iVar6, -dVar3.b(), 8);
                                    if (z6) {
                                        dVar.h(iVarQ2, iVar, 0, 5);
                                    }
                                } else if (zI && zI2) {
                                    e eVar6 = dVar2.f12748d.f12746b;
                                    e eVar7 = dVar3.f12748d.f12746b;
                                    e eVarE = E();
                                    int i42 = 6;
                                    if (z16) {
                                        if (i14 == 0) {
                                            if (i16 == 0 && i19 == 0) {
                                                i34 = 8;
                                                i35 = 8;
                                                z24 = false;
                                                z19 = true;
                                            } else {
                                                i34 = 5;
                                                i35 = 5;
                                                z24 = true;
                                                z19 = false;
                                            }
                                            if ((eVar6 instanceof p.a) || (eVar7 instanceof p.a)) {
                                                i24 = i34;
                                                z20 = z24;
                                                i22 = 6;
                                                z18 = false;
                                                i23 = 4;
                                            } else {
                                                i24 = i34;
                                                z20 = z24;
                                                i22 = 6;
                                                z18 = false;
                                                i23 = i35;
                                            }
                                        } else {
                                            if (i14 == 1) {
                                                i22 = 6;
                                                z18 = true;
                                                i23 = 4;
                                                z19 = false;
                                            } else if (i14 != 3) {
                                                i22 = 6;
                                                z18 = false;
                                                i23 = 4;
                                                z19 = false;
                                                z20 = false;
                                                i24 = 5;
                                            } else if (this.f12794u == -1) {
                                                i22 = z12 ? z6 ? 5 : 4 : 8;
                                                z18 = true;
                                                i23 = 5;
                                                z19 = true;
                                            } else {
                                                if (z10) {
                                                    if (i11 == 2 || i11 == 1) {
                                                        i32 = 5;
                                                        i33 = 4;
                                                    } else {
                                                        i32 = 8;
                                                        i33 = 5;
                                                    }
                                                    i24 = i32;
                                                    i23 = i33;
                                                    i22 = 6;
                                                    z18 = true;
                                                } else {
                                                    if (i16 > 0) {
                                                        i22 = 6;
                                                        z18 = true;
                                                        i23 = 5;
                                                    } else if (i16 != 0 || i19 != 0) {
                                                        i22 = 6;
                                                        z18 = true;
                                                        i23 = 4;
                                                    } else if (z12) {
                                                        i24 = (eVar6 == eVarE || eVar7 == eVarE) ? 5 : 4;
                                                        i22 = 6;
                                                        z18 = true;
                                                        i23 = 4;
                                                    } else {
                                                        i22 = 6;
                                                        z18 = true;
                                                        i23 = 8;
                                                    }
                                                    z19 = true;
                                                }
                                                z19 = true;
                                                z20 = true;
                                            }
                                            z20 = true;
                                            i24 = 8;
                                        }
                                        if (z18 || iVar4 != iVar6 || eVar6 == eVarE) {
                                            z21 = z18;
                                            z22 = true;
                                        } else {
                                            z21 = false;
                                            z22 = false;
                                        }
                                        if (z20) {
                                            iVar11 = iVar5;
                                            eVar2 = eVarE;
                                            eVar3 = eVar6;
                                            iVar12 = iVarQ2;
                                            i25 = i14;
                                            i26 = 8;
                                            eVar4 = eVar7;
                                        } else {
                                            iVar11 = iVar5;
                                            eVar2 = eVarE;
                                            i25 = i14;
                                            eVar4 = eVar7;
                                            i26 = 8;
                                            eVar3 = eVar6;
                                            iVar12 = iVarQ2;
                                            dVar.c(iVarQ2, iVar4, dVar2.b(), f6, iVar6, iVar11, dVar3.b(), this.f12765f0 == 8 ? 4 : i22);
                                        }
                                        if (this.f12765f0 != i26) {
                                            return;
                                        }
                                        if (z21) {
                                            if (!z6 || iVar4 == iVar6 || z16) {
                                                eVar5 = eVar3;
                                            } else {
                                                eVar5 = eVar3;
                                                if ((eVar5 instanceof p.a) || (eVar4 instanceof p.a)) {
                                                    i31 = 6;
                                                }
                                                iVar14 = iVar12;
                                                dVar.h(iVar14, iVar4, dVar2.b(), i31);
                                                iVar13 = iVar11;
                                                dVar.j(iVar13, iVar6, -dVar3.b(), i31);
                                                i24 = i31;
                                            }
                                            i31 = i24;
                                            iVar14 = iVar12;
                                            dVar.h(iVar14, iVar4, dVar2.b(), i31);
                                            iVar13 = iVar11;
                                            dVar.j(iVar13, iVar6, -dVar3.b(), i31);
                                            i24 = i31;
                                        } else {
                                            iVar13 = iVar11;
                                            eVar5 = eVar3;
                                            iVar14 = iVar12;
                                        }
                                        if (!z6 || !z13 || (eVar5 instanceof p.a) || (eVar4 instanceof p.a)) {
                                            i27 = i23;
                                            i28 = i24;
                                            z23 = z22;
                                        } else {
                                            z23 = true;
                                            i27 = 6;
                                            i28 = 6;
                                        }
                                        if (z23) {
                                            if (!z19 || (z12 && !z7)) {
                                                iMin2 = i27;
                                            } else {
                                                if (eVar5 != eVar2 && eVar4 != eVar2) {
                                                    i42 = i27;
                                                }
                                                if ((eVar5 instanceof g) || (eVar4 instanceof g)) {
                                                    i42 = 5;
                                                }
                                                if ((eVar5 instanceof p.a) || (eVar4 instanceof p.a)) {
                                                    i42 = 5;
                                                }
                                                iMin2 = Math.max(z12 ? 5 : i42, i27);
                                            }
                                            if (z6) {
                                                iMin2 = Math.min(i28, iMin2);
                                                if (z10 && !z12 && (eVar5 == eVar2 || eVar4 == eVar2)) {
                                                    iMin2 = 4;
                                                }
                                            }
                                            dVar.e(iVar14, iVar4, dVar2.b(), iMin2);
                                            dVar.e(iVar13, iVar6, -dVar3.b(), iMin2);
                                        }
                                        if (z6) {
                                            i29 = 8;
                                            int iB2 = iVar == iVar4 ? dVar2.b() : 0;
                                            if (iVar4 != iVar) {
                                                dVar.h(iVar14, iVar, iB2, 5);
                                            }
                                        } else {
                                            i29 = 8;
                                        }
                                        if (z6 && z16 && i8 == 0 && i19 == 0) {
                                            if (z16 && i25 == 3) {
                                                i30 = 0;
                                            } else {
                                                i30 = 0;
                                                i29 = 5;
                                            }
                                            dVar.h(iVar13, iVar14, i30, i29);
                                        }
                                    } else {
                                        i22 = 6;
                                        z18 = true;
                                        i23 = 4;
                                        z19 = false;
                                    }
                                    z20 = true;
                                    i24 = 5;
                                    if (z18) {
                                        z21 = z18;
                                        z22 = true;
                                        if (z20) {
                                        }
                                        if (this.f12765f0 != i26) {
                                        }
                                    }
                                }
                                iVar13 = iVar5;
                            } else {
                                iVar13 = iVar5;
                            }
                            if (z6 && z17) {
                                if (dVar3.f12748d != null) {
                                    iB = dVar3.b();
                                    iVar15 = iVar2;
                                } else {
                                    iVar15 = iVar2;
                                    iB = 0;
                                }
                                if (iVar6 != iVar15) {
                                    dVar.h(iVar15, iVar13, iB, 5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        iVar7 = iVar2;
                        iVar8 = iVar5;
                        iVar9 = iVarQ2;
                        iVar10 = iVar;
                        i21 = i18;
                        i20 = 8;
                        c6 = 2;
                        c7 = 1;
                    }
                    if (i21 >= c6 && z6 && z17) {
                        dVar.h(iVar9, iVar10, 0, i20);
                        char c8 = (z5 || this.F.f12748d == null) ? (char) 1 : (char) 0;
                        if (z5 || (dVar4 = this.F.f12748d) == null) {
                            c7 = c8;
                        } else {
                            e eVar8 = dVar4.f12746b;
                            if (eVar8.Q != 0.0f) {
                                b[] bVarArr = eVar8.M;
                                b bVar4 = bVarArr[0];
                                b bVar5 = b.MATCH_CONSTRAINT;
                                if (bVar4 != bVar5 || bVarArr[c7] != bVar5) {
                                    c7 = 0;
                                }
                            }
                        }
                        if (c7 != 0) {
                            dVar.h(iVar7, iVar8, 0, i20);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (z6) {
                    dVar.e(iVarQ3, iVarQ2, iMin, i17);
                } else {
                    dVar.e(iVarQ3, iVarQ2, iMin, 5);
                    dVar.j(iVarQ3, iVarQ2, iMin, i17);
                }
                iVar4 = iVarQ4;
                iVar5 = iVarQ3;
                i19 = i39;
            }
            z16 = z15;
            iVar6 = iVar3;
            z17 = z8;
            i18 = i36;
            if (z14) {
            }
            if (i21 >= c6) {
            }
        }
        z15 = false;
        if (this.f12765f0 != 8) {
        }
        if (z14) {
        }
        if (z15) {
        }
        z16 = z15;
        iVar6 = iVar3;
        z17 = z8;
        i18 = i36;
        if (z14) {
        }
        if (i21 >= c6) {
        }
    }

    public int A() {
        return this.f12797w[0];
    }

    public void A0(int i6) {
        this.O = i6;
        int i7 = this.Z;
        if (i6 < i7) {
            this.O = i7;
        }
    }

    public int B() {
        return this.f12755a0;
    }

    public void B0(int i6) {
        this.S = i6;
    }

    public int C() {
        return this.Z;
    }

    public void C0(int i6) {
        this.T = i6;
    }

    public e D(int i6) {
        d dVar;
        d dVar2;
        if (i6 != 0) {
            if (i6 == 1 && (dVar2 = (dVar = this.E).f12748d) != null && dVar2.f12748d == dVar) {
                return dVar2.f12746b;
            }
            return null;
        }
        d dVar3 = this.D;
        d dVar4 = dVar3.f12748d;
        if (dVar4 == null || dVar4.f12748d != dVar3) {
            return null;
        }
        return dVar4.f12746b;
    }

    public void D0(boolean z5, boolean z6, boolean z7, boolean z8) {
        if (this.f12794u == -1) {
            if (z7 && !z8) {
                this.f12794u = 0;
            } else if (!z7 && z8) {
                this.f12794u = 1;
                if (this.R == -1) {
                    this.f12796v = 1.0f / this.f12796v;
                }
            }
        }
        if (this.f12794u == 0 && (!this.C.i() || !this.E.i())) {
            this.f12794u = 1;
        } else if (this.f12794u == 1 && (!this.B.i() || !this.D.i())) {
            this.f12794u = 0;
        }
        if (this.f12794u == -1 && (!this.C.i() || !this.E.i() || !this.B.i() || !this.D.i())) {
            if (this.C.i() && this.E.i()) {
                this.f12794u = 0;
            } else if (this.B.i() && this.D.i()) {
                this.f12796v = 1.0f / this.f12796v;
                this.f12794u = 1;
            }
        }
        if (this.f12794u == -1) {
            int i6 = this.f12782o;
            if (i6 > 0 && this.f12788r == 0) {
                this.f12794u = 0;
            } else {
                if (i6 != 0 || this.f12788r <= 0) {
                    return;
                }
                this.f12796v = 1.0f / this.f12796v;
                this.f12794u = 1;
            }
        }
    }

    public e E() {
        return this.N;
    }

    public void E0(boolean z5, boolean z6) {
        int i6;
        int i7;
        boolean zK = z5 & this.f12762e.k();
        boolean zK2 = z6 & this.f12764f.k();
        q.j jVar = this.f12762e;
        int i8 = jVar.f12921h.f12894g;
        l lVar = this.f12764f;
        int i9 = lVar.f12921h.f12894g;
        int i10 = jVar.f12922i.f12894g;
        int i11 = lVar.f12922i.f12894g;
        int i12 = i11 - i9;
        if (i10 - i8 < 0 || i12 < 0 || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE) {
            i10 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
        }
        int i13 = i10 - i8;
        int i14 = i11 - i9;
        if (zK) {
            this.S = i8;
        }
        if (zK2) {
            this.T = i9;
        }
        if (this.f12765f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        if (zK) {
            if (this.M[0] == b.FIXED && i13 < (i7 = this.O)) {
                i13 = i7;
            }
            this.O = i13;
            int i15 = this.Z;
            if (i13 < i15) {
                this.O = i15;
            }
        }
        if (zK2) {
            if (this.M[1] == b.FIXED && i14 < (i6 = this.P)) {
                i14 = i6;
            }
            this.P = i14;
            int i16 = this.f12755a0;
            if (i14 < i16) {
                this.P = i16;
            }
        }
    }

    public e F(int i6) {
        d dVar;
        d dVar2;
        if (i6 != 0) {
            if (i6 == 1 && (dVar2 = (dVar = this.C).f12748d) != null && dVar2.f12748d == dVar) {
                return dVar2.f12746b;
            }
            return null;
        }
        d dVar3 = this.B;
        d dVar4 = dVar3.f12748d;
        if (dVar4 == null || dVar4.f12748d != dVar3) {
            return null;
        }
        return dVar4.f12746b;
    }

    public void F0(o.d dVar) {
        int iX = dVar.x(this.B);
        int iX2 = dVar.x(this.C);
        int iX3 = dVar.x(this.D);
        int iX4 = dVar.x(this.E);
        q.j jVar = this.f12762e;
        q.f fVar = jVar.f12921h;
        if (fVar.f12897j) {
            q.f fVar2 = jVar.f12922i;
            if (fVar2.f12897j) {
                iX = fVar.f12894g;
                iX3 = fVar2.f12894g;
            }
        }
        l lVar = this.f12764f;
        q.f fVar3 = lVar.f12921h;
        if (fVar3.f12897j) {
            q.f fVar4 = lVar.f12922i;
            if (fVar4.f12897j) {
                iX2 = fVar3.f12894g;
                iX4 = fVar4.f12894g;
            }
        }
        int i6 = iX4 - iX2;
        if (iX3 - iX < 0 || i6 < 0 || iX == Integer.MIN_VALUE || iX == Integer.MAX_VALUE || iX2 == Integer.MIN_VALUE || iX2 == Integer.MAX_VALUE || iX3 == Integer.MIN_VALUE || iX3 == Integer.MAX_VALUE || iX4 == Integer.MIN_VALUE || iX4 == Integer.MAX_VALUE) {
            iX = 0;
            iX4 = 0;
            iX2 = 0;
            iX3 = 0;
        }
        c0(iX, iX2, iX3, iX4);
    }

    public int G() {
        return O() + this.O;
    }

    public m H(int i6) {
        if (i6 == 0) {
            return this.f12762e;
        }
        if (i6 == 1) {
            return this.f12764f;
        }
        return null;
    }

    public float I() {
        return this.f12759c0;
    }

    public int J() {
        return this.f12781n0;
    }

    public b K() {
        return this.M[1];
    }

    public int L() {
        int i6 = this.B != null ? 0 + this.C.f12749e : 0;
        return this.D != null ? i6 + this.E.f12749e : i6;
    }

    public int M() {
        return this.f12765f0;
    }

    public int N() {
        if (this.f12765f0 == 8) {
            return 0;
        }
        return this.O;
    }

    public int O() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.S : ((f) eVar).C0 + this.S;
    }

    public int P() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.T : ((f) eVar).D0 + this.T;
    }

    public boolean Q() {
        return this.f12799y;
    }

    public void R(d.b bVar, e eVar, d.b bVar2, int i6, int i7) {
        k(bVar).a(eVar.k(bVar2), i6, i7, true);
    }

    public boolean T() {
        d dVar = this.B;
        d dVar2 = dVar.f12748d;
        if (dVar2 != null && dVar2.f12748d == dVar) {
            return true;
        }
        d dVar3 = this.D;
        d dVar4 = dVar3.f12748d;
        return dVar4 != null && dVar4.f12748d == dVar3;
    }

    public boolean U() {
        return this.f12800z;
    }

    public boolean V() {
        d dVar = this.C;
        d dVar2 = dVar.f12748d;
        if (dVar2 != null && dVar2.f12748d == dVar) {
            return true;
        }
        d dVar3 = this.E;
        d dVar4 = dVar3.f12748d;
        return dVar4 != null && dVar4.f12748d == dVar3;
    }

    public void W() {
        this.B.k();
        this.C.k();
        this.D.k();
        this.E.k();
        this.F.k();
        this.G.k();
        this.H.k();
        this.I.k();
        this.N = null;
        this.f12798x = 0.0f;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f12755a0 = 0;
        float f6 = f12753v0;
        this.f12757b0 = f6;
        this.f12759c0 = f6;
        b[] bVarArr = this.M;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f12761d0 = null;
        this.f12763e0 = 0;
        this.f12765f0 = 0;
        this.f12769h0 = null;
        this.f12771i0 = false;
        this.f12773j0 = false;
        this.f12779m0 = 0;
        this.f12781n0 = 0;
        this.f12783o0 = false;
        this.f12785p0 = false;
        float[] fArr = this.f12787q0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f12772j = -1;
        this.f12774k = -1;
        int[] iArr = this.f12797w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f12776l = 0;
        this.f12778m = 0;
        this.f12786q = 1.0f;
        this.f12792t = 1.0f;
        this.f12784p = Integer.MAX_VALUE;
        this.f12790s = Integer.MAX_VALUE;
        this.f12782o = 0;
        this.f12788r = 0;
        this.f12770i = false;
        this.f12794u = -1;
        this.f12796v = 1.0f;
        this.f12775k0 = false;
        this.f12777l0 = false;
        boolean[] zArr = this.f12766g;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.L;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void X(o.c cVar) {
        this.B.l(cVar);
        this.C.l(cVar);
        this.D.l(cVar);
        this.E.l(cVar);
        this.F.l(cVar);
        this.I.l(cVar);
        this.G.l(cVar);
        this.H.l(cVar);
    }

    public void Y(int i6) {
        this.Y = i6;
        this.f12799y = i6 > 0;
    }

    public void Z(Object obj) {
        this.f12761d0 = obj;
    }

    public void a0(String str) {
        this.f12767g0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087 A[PHI: r0
      0x0087: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:39:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0087 -> B:41:0x0088). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b0(String str) {
        float fAbs;
        int i6 = 0;
        if (str == null || str.length() == 0) {
            this.Q = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i7 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            i7 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            i = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
            String strSubstring2 = str.substring(i);
            fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : 0.0f;
        } else {
            String strSubstring3 = str.substring(i, iIndexOf2);
            String strSubstring4 = str.substring(iIndexOf2 + 1);
            if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                float f6 = Float.parseFloat(strSubstring3);
                float f7 = Float.parseFloat(strSubstring4);
                if (f6 > 0.0f && f7 > 0.0f) {
                    fAbs = i7 == 1 ? Math.abs(f7 / f6) : Math.abs(f6 / f7);
                }
            }
        }
        i6 = (fAbs > i6 ? 1 : (fAbs == i6 ? 0 : -1));
        if (i6 > 0) {
            this.Q = fAbs;
            this.R = i7;
        }
    }

    public void c0(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        this.S = i6;
        this.T = i7;
        if (this.f12765f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        b[] bVarArr = this.M;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i12 < (i11 = this.O)) {
            i12 = i11;
        }
        if (bVarArr[1] == bVar2 && i13 < (i10 = this.P)) {
            i13 = i10;
        }
        this.O = i12;
        this.P = i13;
        int i14 = this.f12755a0;
        if (i13 < i14) {
            this.P = i14;
        }
        int i15 = this.Z;
        if (i12 < i15) {
            this.O = i15;
        }
    }

    public void d0(boolean z5) {
        this.f12799y = z5;
    }

    boolean e() {
        return this instanceof g;
    }

    public void e0(int i6) {
        this.P = i6;
        int i7 = this.f12755a0;
        if (i6 < i7) {
            this.P = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(o.d dVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z9;
        boolean z10;
        b bVar;
        boolean z11;
        o.i iVar;
        o.i iVar2;
        o.i iVar3;
        o.i iVar4;
        o.i iVar5;
        boolean z12;
        q.f fVar;
        o.d dVar2;
        o.i iVar6;
        o.i iVar7;
        o.i iVar8;
        int i10;
        int i11;
        int i12;
        boolean z13;
        o.i iVar9;
        o.i iVar10;
        e eVar;
        o.d dVar3;
        o.i iVar11;
        o.i iVar12;
        o.i iVar13;
        o.i iVar14;
        boolean z14;
        int i13;
        int i14;
        boolean zT;
        boolean zV;
        e eVar2 = this;
        o.i iVarQ = dVar.q(eVar2.B);
        o.i iVarQ2 = dVar.q(eVar2.D);
        o.i iVarQ3 = dVar.q(eVar2.C);
        o.i iVarQ4 = dVar.q(eVar2.E);
        o.i iVarQ5 = dVar.q(eVar2.F);
        boolean z15 = o.d.f12491r;
        q.j jVar = eVar2.f12762e;
        q.f fVar2 = jVar.f12921h;
        if (fVar2.f12897j && jVar.f12922i.f12897j) {
            l lVar = eVar2.f12764f;
            if (lVar.f12921h.f12897j && lVar.f12922i.f12897j) {
                dVar.f(iVarQ, fVar2.f12894g);
                dVar.f(iVarQ2, eVar2.f12762e.f12922i.f12894g);
                dVar.f(iVarQ3, eVar2.f12764f.f12921h.f12894g);
                dVar.f(iVarQ4, eVar2.f12764f.f12922i.f12894g);
                dVar.f(iVarQ5, eVar2.f12764f.f12911k.f12894g);
                e eVar3 = eVar2.N;
                if (eVar3 != null) {
                    boolean z16 = eVar3 != null && eVar3.M[0] == b.WRAP_CONTENT;
                    boolean z17 = eVar3 != null && eVar3.M[1] == b.WRAP_CONTENT;
                    if (z16 && eVar2.f12766g[0] && !T()) {
                        dVar.h(dVar.q(eVar2.N.D), iVarQ2, 0, 8);
                    }
                    if (z17 && eVar2.f12766g[1] && !V()) {
                        dVar.h(dVar.q(eVar2.N.E), iVarQ4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e eVar4 = eVar2.N;
        if (eVar4 != null) {
            boolean z18 = eVar4 != null && eVar4.M[0] == b.WRAP_CONTENT;
            z5 = eVar4 != null && eVar4.M[1] == b.WRAP_CONTENT;
            if (eVar2.S(0)) {
                ((f) eVar2.N).J0(eVar2, 0);
                zT = true;
            } else {
                zT = T();
            }
            if (eVar2.S(1)) {
                ((f) eVar2.N).J0(eVar2, 1);
                zV = true;
            } else {
                zV = V();
            }
            if (!zT && z18 && eVar2.f12765f0 != 8 && eVar2.B.f12748d == null && eVar2.D.f12748d == null) {
                dVar.h(dVar.q(eVar2.N.D), iVarQ2, 0, 1);
            }
            if (!zV && z5 && eVar2.f12765f0 != 8 && eVar2.C.f12748d == null && eVar2.E.f12748d == null && eVar2.F == null) {
                dVar.h(dVar.q(eVar2.N.E), iVarQ4, 0, 1);
            }
            z6 = z18;
            z8 = zT;
            z7 = zV;
        } else {
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
        }
        int i15 = eVar2.O;
        int i16 = eVar2.Z;
        if (i15 >= i16) {
            i16 = i15;
        }
        int i17 = eVar2.P;
        int i18 = eVar2.f12755a0;
        if (i17 >= i18) {
            i18 = i17;
        }
        b[] bVarArr = eVar2.M;
        b bVar2 = bVarArr[0];
        b bVar3 = b.MATCH_CONSTRAINT;
        boolean z19 = bVar2 != bVar3;
        b bVar4 = bVarArr[1];
        boolean z20 = bVar4 != bVar3;
        int i19 = eVar2.R;
        eVar2.f12794u = i19;
        int i20 = i16;
        float f6 = eVar2.Q;
        eVar2.f12796v = f6;
        int i21 = i18;
        int i22 = eVar2.f12776l;
        int i23 = eVar2.f12778m;
        if (f6 <= 0.0f || eVar2.f12765f0 == 8) {
            i6 = i23;
            i7 = i22;
            i8 = i20;
            i9 = i21;
            z9 = false;
        } else {
            if (bVar2 == bVar3 && i22 == 0) {
                i22 = 3;
            }
            if (bVar4 == bVar3 && i23 == 0) {
                i23 = 3;
            }
            if (bVar2 == bVar3 && bVar4 == bVar3 && i22 == 3 && i23 == 3) {
                eVar2.D0(z6, z5, z19, z20);
            } else if (bVar2 == bVar3 && i22 == 3) {
                eVar2.f12794u = 0;
                i8 = (int) (f6 * i17);
                i6 = i23;
                if (bVar4 != bVar3) {
                    i9 = i21;
                    z9 = false;
                    i7 = 4;
                } else {
                    i7 = i22;
                    i9 = i21;
                    z9 = true;
                }
            } else if (bVar4 == bVar3 && i23 == 3) {
                eVar2.f12794u = 1;
                if (i19 == -1) {
                    eVar2.f12796v = 1.0f / f6;
                }
                i9 = (int) (eVar2.f12796v * i15);
                if (bVar2 != bVar3) {
                    i7 = i22;
                    i8 = i20;
                    z9 = false;
                    i6 = 4;
                } else {
                    i6 = i23;
                    i7 = i22;
                    i8 = i20;
                    z9 = true;
                }
            }
            i6 = i23;
            i7 = i22;
            i8 = i20;
            i9 = i21;
            z9 = true;
        }
        int[] iArr = eVar2.f12780n;
        iArr[0] = i7;
        iArr[1] = i6;
        eVar2.f12770i = z9;
        boolean z21 = z9 && ((i14 = eVar2.f12794u) == 0 || i14 == -1);
        b bVar5 = eVar2.M[0];
        b bVar6 = b.WRAP_CONTENT;
        boolean z22 = bVar5 == bVar6 && (eVar2 instanceof f);
        int i24 = z22 ? 0 : i8;
        boolean z23 = !eVar2.I.i();
        boolean[] zArr = eVar2.L;
        boolean z24 = zArr[0];
        boolean z25 = zArr[1];
        if (eVar2.f12772j != 2) {
            q.j jVar2 = eVar2.f12762e;
            q.f fVar3 = jVar2.f12921h;
            if (fVar3.f12897j && jVar2.f12922i.f12897j) {
                dVar.f(iVarQ, fVar3.f12894g);
                dVar.f(iVarQ2, eVar2.f12762e.f12922i.f12894g);
                if (eVar2.N != null && z6 && eVar2.f12766g[0] && !T()) {
                    dVar.h(dVar.q(eVar2.N.D), iVarQ2, 0, 8);
                }
                z10 = z5;
                bVar = bVar6;
                z11 = z9;
                z12 = z6;
                iVar4 = iVarQ2;
                iVar5 = iVarQ;
                iVar = iVarQ5;
                iVar2 = iVarQ4;
                iVar3 = iVarQ3;
                l lVar2 = eVar2.f12764f;
                fVar = lVar2.f12921h;
                if (fVar.f12897j || !lVar2.f12922i.f12897j) {
                    dVar2 = dVar;
                    iVar6 = iVar;
                    iVar7 = iVar2;
                    iVar8 = iVar3;
                    i10 = 8;
                    i11 = 0;
                    i12 = 1;
                    z13 = true;
                } else {
                    dVar2 = dVar;
                    iVar8 = iVar3;
                    dVar2.f(iVar8, fVar.f12894g);
                    iVar7 = iVar2;
                    dVar2.f(iVar7, eVar2.f12764f.f12922i.f12894g);
                    iVar6 = iVar;
                    dVar2.f(iVar6, eVar2.f12764f.f12911k.f12894g);
                    e eVar5 = eVar2.N;
                    if (eVar5 == null || z7 || !z10) {
                        i10 = 8;
                        i11 = 0;
                        i12 = 1;
                    } else {
                        i12 = 1;
                        if (eVar2.f12766g[1]) {
                            i10 = 8;
                            i11 = 0;
                            dVar2.h(dVar2.q(eVar5.E), iVar7, 0, 8);
                        } else {
                            i10 = 8;
                            i11 = 0;
                        }
                    }
                    z13 = false;
                }
                if (eVar2.f12774k != 2 ? false : z13) {
                    iVar9 = iVar7;
                    iVar10 = iVar8;
                } else {
                    boolean z26 = eVar2.M[i12] == bVar && (eVar2 instanceof f);
                    if (z26) {
                        i9 = 0;
                    }
                    boolean z27 = z11 && ((i13 = eVar2.f12794u) == i12 || i13 == -1);
                    e eVar6 = eVar2.N;
                    o.i iVarQ6 = eVar6 != null ? dVar2.q(eVar6.E) : null;
                    e eVar7 = eVar2.N;
                    o.i iVarQ7 = eVar7 != null ? dVar2.q(eVar7.C) : null;
                    if (eVar2.Y > 0 || eVar2.f12765f0 == i10) {
                        dVar2.e(iVar6, iVar8, l(), i10);
                        d dVar4 = eVar2.F.f12748d;
                        if (dVar4 != null) {
                            dVar2.e(iVar6, dVar2.q(dVar4), i11, i10);
                            if (z10) {
                                dVar2.h(iVarQ6, dVar2.q(eVar2.E), i11, 5);
                            }
                            z14 = false;
                            boolean z28 = z12;
                            iVar9 = iVar7;
                            iVar10 = iVar8;
                            h(dVar, false, z10, z28, eVar2.f12766g[i12], iVarQ7, iVarQ6, eVar2.M[i12], z26, eVar2.C, eVar2.E, eVar2.T, i9, eVar2.f12755a0, eVar2.f12797w[i12], eVar2.f12759c0, z27, z7, z8, z25, i6, i7, eVar2.f12788r, eVar2.f12790s, eVar2.f12792t, z14);
                        } else {
                            if (eVar2.f12765f0 == i10) {
                                dVar2.e(iVar6, iVar8, i11, i10);
                            }
                            z14 = z23;
                            boolean z282 = z12;
                            iVar9 = iVar7;
                            iVar10 = iVar8;
                            h(dVar, false, z10, z282, eVar2.f12766g[i12], iVarQ7, iVarQ6, eVar2.M[i12], z26, eVar2.C, eVar2.E, eVar2.T, i9, eVar2.f12755a0, eVar2.f12797w[i12], eVar2.f12759c0, z27, z7, z8, z25, i6, i7, eVar2.f12788r, eVar2.f12790s, eVar2.f12792t, z14);
                        }
                    } else {
                        z14 = z23;
                        boolean z2822 = z12;
                        iVar9 = iVar7;
                        iVar10 = iVar8;
                        h(dVar, false, z10, z2822, eVar2.f12766g[i12], iVarQ7, iVarQ6, eVar2.M[i12], z26, eVar2.C, eVar2.E, eVar2.T, i9, eVar2.f12755a0, eVar2.f12797w[i12], eVar2.f12759c0, z27, z7, z8, z25, i6, i7, eVar2.f12788r, eVar2.f12790s, eVar2.f12792t, z14);
                    }
                }
                if (z11) {
                    eVar = this;
                } else {
                    int i25 = 8;
                    eVar = this;
                    int i26 = eVar.f12794u;
                    float f7 = eVar.f12796v;
                    if (i26 == 1) {
                        dVar3 = dVar;
                        iVar11 = iVar9;
                        iVar12 = iVar10;
                        iVar13 = iVar4;
                        iVar14 = iVar5;
                    } else {
                        i25 = 8;
                        dVar3 = dVar;
                        iVar11 = iVar4;
                        iVar12 = iVar5;
                        iVar13 = iVar9;
                        iVar14 = iVar10;
                    }
                    dVar3.k(iVar11, iVar12, iVar13, iVar14, f7, i25);
                }
                if (eVar.I.i()) {
                    return;
                }
                dVar.b(eVar, eVar.I.f().d(), (float) Math.toRadians(eVar.f12798x + 90.0f), eVar.I.b());
                return;
            }
            e eVar8 = eVar2.N;
            o.i iVarQ8 = eVar8 != null ? dVar.q(eVar8.D) : null;
            e eVar9 = eVar2.N;
            z12 = z6;
            iVar4 = iVarQ2;
            iVar5 = iVarQ;
            z10 = z5;
            iVar = iVarQ5;
            iVar2 = iVarQ4;
            iVar3 = iVarQ3;
            bVar = bVar6;
            z11 = z9;
            h(dVar, true, z12, z10, eVar2.f12766g[0], eVar9 != null ? dVar.q(eVar9.B) : null, iVarQ8, eVar2.M[0], z22, eVar2.B, eVar2.D, eVar2.S, i24, eVar2.Z, eVar2.f12797w[0], eVar2.f12757b0, z21, z8, z7, z24, i7, i6, eVar2.f12782o, eVar2.f12784p, eVar2.f12786q, z23);
        } else {
            z10 = z5;
            bVar = bVar6;
            z11 = z9;
            iVar = iVarQ5;
            iVar2 = iVarQ4;
            iVar3 = iVarQ3;
            iVar4 = iVarQ2;
            iVar5 = iVarQ;
            z12 = z6;
        }
        eVar2 = this;
        l lVar22 = eVar2.f12764f;
        fVar = lVar22.f12921h;
        if (fVar.f12897j) {
            dVar2 = dVar;
            iVar6 = iVar;
            iVar7 = iVar2;
            iVar8 = iVar3;
            i10 = 8;
            i11 = 0;
            i12 = 1;
            z13 = true;
        }
        if (eVar2.f12774k != 2 ? false : z13) {
        }
        if (z11) {
        }
        if (eVar.I.i()) {
        }
    }

    public void f0(float f6) {
        this.f12757b0 = f6;
    }

    public boolean g() {
        return this.f12765f0 != 8;
    }

    public void g0(int i6) {
        this.f12779m0 = i6;
    }

    public void h0(int i6, int i7) {
        this.S = i6;
        int i8 = i7 - i6;
        this.O = i8;
        int i9 = this.Z;
        if (i8 < i9) {
            this.O = i9;
        }
    }

    public void i(e eVar, float f6, int i6) {
        d.b bVar = d.b.CENTER;
        R(bVar, eVar, bVar, i6, 0);
        this.f12798x = f6;
    }

    public void i0(b bVar) {
        this.M[0] = bVar;
    }

    public void j(o.d dVar) {
        dVar.q(this.B);
        dVar.q(this.C);
        dVar.q(this.D);
        dVar.q(this.E);
        if (this.Y > 0) {
            dVar.q(this.F);
        }
    }

    public void j0(int i6, int i7, int i8, float f6) {
        this.f12776l = i6;
        this.f12782o = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.f12784p = i8;
        this.f12786q = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f12776l = 2;
    }

    public d k(d.b bVar) {
        switch (a.f12801a[bVar.ordinal()]) {
            case 1:
                return this.B;
            case 2:
                return this.C;
            case 3:
                return this.D;
            case 4:
                return this.E;
            case 5:
                return this.F;
            case 6:
                return this.I;
            case 7:
                return this.G;
            case 8:
                return this.H;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void k0(float f6) {
        this.f12787q0[0] = f6;
    }

    public int l() {
        return this.Y;
    }

    protected void l0(int i6, boolean z5) {
        this.L[i6] = z5;
    }

    public float m(int i6) {
        if (i6 == 0) {
            return this.f12757b0;
        }
        if (i6 == 1) {
            return this.f12759c0;
        }
        return -1.0f;
    }

    public void m0(boolean z5) {
        this.f12800z = z5;
    }

    public int n() {
        return P() + this.P;
    }

    public void n0(int i6) {
        this.f12797w[1] = i6;
    }

    public Object o() {
        return this.f12761d0;
    }

    public void o0(int i6) {
        this.f12797w[0] = i6;
    }

    public String p() {
        return this.f12767g0;
    }

    public void p0(int i6) {
        if (i6 < 0) {
            i6 = 0;
        }
        this.f12755a0 = i6;
    }

    public b q(int i6) {
        if (i6 == 0) {
            return w();
        }
        if (i6 == 1) {
            return K();
        }
        return null;
    }

    public void q0(int i6) {
        if (i6 < 0) {
            i6 = 0;
        }
        this.Z = i6;
    }

    public float r() {
        return this.Q;
    }

    public void r0(int i6, int i7) {
        this.S = i6;
        this.T = i7;
    }

    public int s() {
        return this.R;
    }

    public void s0(e eVar) {
        this.N = eVar;
    }

    public int t() {
        if (this.f12765f0 == 8) {
            return 0;
        }
        return this.P;
    }

    public void t0(float f6) {
        this.f12759c0 = f6;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.f12769h0;
        String str3 = HttpUrl.FRAGMENT_ENCODE_SET;
        if (str2 != null) {
            str = "type: " + this.f12769h0 + " ";
        } else {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        sb.append(str);
        if (this.f12767g0 != null) {
            str3 = "id: " + this.f12767g0 + " ";
        }
        sb.append(str3);
        sb.append("(");
        sb.append(this.S);
        sb.append(", ");
        sb.append(this.T);
        sb.append(") - (");
        sb.append(this.O);
        sb.append(" x ");
        sb.append(this.P);
        sb.append(")");
        return sb.toString();
    }

    public float u() {
        return this.f12757b0;
    }

    public void u0(int i6) {
        this.f12781n0 = i6;
    }

    public int v() {
        return this.f12779m0;
    }

    public void v0(int i6, int i7) {
        this.T = i6;
        int i8 = i7 - i6;
        this.P = i8;
        int i9 = this.f12755a0;
        if (i8 < i9) {
            this.P = i9;
        }
    }

    public b w() {
        return this.M[0];
    }

    public void w0(b bVar) {
        this.M[1] = bVar;
    }

    public int x() {
        d dVar = this.B;
        int i6 = dVar != null ? 0 + dVar.f12749e : 0;
        d dVar2 = this.D;
        return dVar2 != null ? i6 + dVar2.f12749e : i6;
    }

    public void x0(int i6, int i7, int i8, float f6) {
        this.f12778m = i6;
        this.f12788r = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.f12790s = i8;
        this.f12792t = f6;
        if (f6 <= 0.0f || f6 >= 1.0f || i6 != 0) {
            return;
        }
        this.f12778m = 2;
    }

    public int y(int i6) {
        if (i6 == 0) {
            return N();
        }
        if (i6 == 1) {
            return t();
        }
        return 0;
    }

    public void y0(float f6) {
        this.f12787q0[1] = f6;
    }

    public int z() {
        return this.f12797w[1];
    }

    public void z0(int i6) {
        this.f12765f0 = i6;
    }
}
