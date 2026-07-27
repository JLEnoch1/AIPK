package o2;

import com.google.android.exoplayer2.s0;
import com.google.common.collect.m0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import o2.j;
import w1.x0;

/* JADX INFO: loaded from: classes.dex */
public class a extends o2.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f12554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f12555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f12556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f12557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f12558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f12559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f12560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f12563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private y1.m f12564q;

    private interface b {
        long a();
    }

    private static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q2.e f12565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f12566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f12567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long[][] f12568d;

        c(q2.e eVar, float f6, long j6) {
            this.f12565a = eVar;
            this.f12566b = f6;
            this.f12567c = j6;
        }

        @Override // o2.a.b
        public long a() {
            long[][] jArr;
            long jMax = Math.max(0L, ((long) (this.f12565a.e() * this.f12566b)) - this.f12567c);
            if (this.f12568d == null) {
                return jMax;
            }
            int i6 = 1;
            while (true) {
                jArr = this.f12568d;
                if (i6 >= jArr.length - 1 || jArr[i6][0] >= jMax) {
                    break;
                }
                i6++;
            }
            long[] jArr2 = jArr[i6 - 1];
            long[] jArr3 = jArr[i6];
            long j6 = jArr2[0];
            float f6 = (jMax - j6) / (jArr3[0] - j6);
            return jArr2[1] + ((long) (f6 * (jArr3[1] - r4)));
        }

        void b(long[][] jArr) {
            com.google.android.exoplayer2.util.a.a(jArr.length >= 2);
            this.f12568d = jArr;
        }
    }

    public static class d implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f12572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f12573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c f12574f;

        public d() {
            this(10000, 25000, 25000, 0.7f, 0.75f, com.google.android.exoplayer2.util.c.f4717a);
        }

        @Override // o2.j.b
        public final j[] a(j.a[] aVarArr, q2.e eVar) {
            j[] jVarArr = new j[aVarArr.length];
            int i6 = 0;
            for (int i7 = 0; i7 < aVarArr.length; i7++) {
                j.a aVar = aVarArr[i7];
                if (aVar != null) {
                    int[] iArr = aVar.f12669b;
                    if (iArr.length == 1) {
                        jVarArr[i7] = new g(aVar.f12668a, iArr[0], aVar.f12670c, aVar.f12671d);
                        int i8 = aVar.f12668a.e(aVar.f12669b[0]).f4180h;
                        if (i8 != -1) {
                            i6 += i8;
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < aVarArr.length; i9++) {
                j.a aVar2 = aVarArr[i9];
                if (aVar2 != null) {
                    int[] iArr2 = aVar2.f12669b;
                    if (iArr2.length > 1) {
                        a aVarB = b(aVar2.f12668a, eVar, iArr2, i6);
                        arrayList.add(aVarB);
                        jVarArr[i9] = aVarB;
                    }
                }
            }
            if (arrayList.size() > 1) {
                long[][] jArr = new long[arrayList.size()][];
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    a aVar3 = (a) arrayList.get(i10);
                    jArr[i10] = new long[aVar3.length()];
                    for (int i11 = 0; i11 < aVar3.length(); i11++) {
                        jArr[i10][i11] = aVar3.c((aVar3.length() - i11) - 1).f4180h;
                    }
                }
                long[][][] jArrA = a.A(jArr);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((a) arrayList.get(i12)).z(jArrA[i12]);
                }
            }
            return jVarArr;
        }

        protected a b(x0 x0Var, q2.e eVar, int[] iArr, int i6) {
            return new a(x0Var, iArr, new c(eVar, this.f12572d, i6), this.f12569a, this.f12570b, this.f12571c, this.f12573e, this.f12574f);
        }

        public d(int i6, int i7, int i8, float f6, float f7, com.google.android.exoplayer2.util.c cVar) {
            this.f12569a = i6;
            this.f12570b = i7;
            this.f12571c = i8;
            this.f12572d = f6;
            this.f12573e = f7;
            this.f12574f = cVar;
        }
    }

    private a(x0 x0Var, int[] iArr, b bVar, long j6, long j7, long j8, float f6, com.google.android.exoplayer2.util.c cVar) {
        super(x0Var, iArr);
        this.f12554g = bVar;
        this.f12555h = j6 * 1000;
        this.f12556i = j7 * 1000;
        this.f12557j = j8 * 1000;
        this.f12558k = f6;
        this.f12559l = cVar;
        this.f12560m = 1.0f;
        this.f12562o = 0;
        this.f12563p = -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long[][][] A(long[][] jArr) {
        int i6;
        double[][] dArrB = B(jArr);
        double[][] dArrD = D(dArrB);
        int iX = x(dArrD) + 3;
        long[][][] jArr2 = (long[][][]) Array.newInstance((Class<?>) Long.TYPE, dArrB.length, iX, 2);
        int[] iArr = new int[dArrB.length];
        F(jArr2, 1, jArr, iArr);
        int i7 = 2;
        while (true) {
            i6 = iX - 1;
            if (i7 >= i6) {
                break;
            }
            double d6 = Double.MAX_VALUE;
            int i8 = 0;
            for (int i9 = 0; i9 < dArrB.length; i9++) {
                int i10 = iArr[i9];
                if (i10 + 1 != dArrB[i9].length) {
                    double d7 = dArrD[i9][i10];
                    if (d7 < d6) {
                        i8 = i9;
                        d6 = d7;
                    }
                }
            }
            iArr[i8] = iArr[i8] + 1;
            F(jArr2, i7, jArr, iArr);
            i7++;
        }
        for (long[][] jArr3 : jArr2) {
            long[] jArr4 = jArr3[i6];
            long[] jArr5 = jArr3[iX - 2];
            jArr4[0] = jArr5[0] * 2;
            jArr4[1] = jArr5[1] * 2;
        }
        return jArr2;
    }

    private static double[][] B(long[][] jArr) {
        double[][] dArr = new double[jArr.length][];
        for (int i6 = 0; i6 < jArr.length; i6++) {
            dArr[i6] = new double[jArr[i6].length];
            int i7 = 0;
            while (true) {
                long[] jArr2 = jArr[i6];
                if (i7 < jArr2.length) {
                    double[] dArr2 = dArr[i6];
                    long j6 = jArr2[i7];
                    dArr2[i7] = j6 == -1 ? 0.0d : Math.log(j6);
                    i7++;
                }
            }
        }
        return dArr;
    }

    private static double[][] D(double[][] dArr) {
        double[][] dArr2 = new double[dArr.length][];
        for (int i6 = 0; i6 < dArr.length; i6++) {
            double[] dArr3 = new double[dArr[i6].length - 1];
            dArr2[i6] = dArr3;
            if (dArr3.length != 0) {
                double[] dArr4 = dArr[i6];
                double d6 = dArr4[dArr4.length - 1] - dArr4[0];
                int i7 = 0;
                while (true) {
                    double[] dArr5 = dArr[i6];
                    if (i7 < dArr5.length - 1) {
                        int i8 = i7 + 1;
                        dArr2[i6][i7] = d6 == 0.0d ? 1.0d : (((dArr5[i7] + dArr5[i8]) * 0.5d) - dArr5[0]) / d6;
                        i7 = i8;
                    }
                }
            }
        }
        return dArr2;
    }

    private long E(long j6) {
        return (j6 > (-9223372036854775807L) ? 1 : (j6 == (-9223372036854775807L) ? 0 : -1)) != 0 && (j6 > this.f12555h ? 1 : (j6 == this.f12555h ? 0 : -1)) <= 0 ? (long) (j6 * this.f12558k) : this.f12555h;
    }

    private static void F(long[][][] jArr, int i6, long[][] jArr2, int[] iArr) {
        long j6 = 0;
        for (int i7 = 0; i7 < jArr.length; i7++) {
            long[] jArr3 = jArr[i7][i6];
            long j7 = jArr2[i7][iArr[i7]];
            jArr3[1] = j7;
            j6 += j7;
        }
        for (long[][] jArr4 : jArr) {
            jArr4[i6][0] = j6;
        }
    }

    private static int x(double[][] dArr) {
        int length = 0;
        for (double[] dArr2 : dArr) {
            length += dArr2.length;
        }
        return length;
    }

    private int y(long j6) {
        long jA = this.f12554g.a();
        int i6 = 0;
        for (int i7 = 0; i7 < this.f12576b; i7++) {
            if (j6 == Long.MIN_VALUE || !t(i7, j6)) {
                s0 s0VarC = c(i7);
                if (w(s0VarC, s0VarC.f4180h, this.f12560m, jA)) {
                    return i7;
                }
                i6 = i7;
            }
        }
        return i6;
    }

    protected long C() {
        return this.f12557j;
    }

    protected boolean G(long j6, List list) {
        long j7 = this.f12563p;
        return j7 == -9223372036854775807L || j6 - j7 >= 1000 || !(list.isEmpty() || ((y1.m) m0.c(list)).equals(this.f12564q));
    }

    @Override // o2.j
    public void b(long j6, long j7, long j8, List list, y1.n[] nVarArr) {
        long jC = this.f12559l.c();
        int i6 = this.f12562o;
        if (i6 == 0) {
            this.f12562o = 1;
            this.f12561n = y(jC);
            return;
        }
        int i7 = this.f12561n;
        int iH = list.isEmpty() ? -1 : h(((y1.m) m0.c(list)).f14696d);
        if (iH != -1) {
            i6 = ((y1.m) m0.c(list)).f14697e;
            i7 = iH;
        }
        int iY = y(jC);
        if (!t(i7, jC)) {
            s0 s0VarC = c(i7);
            s0 s0VarC2 = c(iY);
            if ((s0VarC2.f4180h > s0VarC.f4180h && j7 < E(j8)) || (s0VarC2.f4180h < s0VarC.f4180h && j7 >= this.f12556i)) {
                iY = i7;
            }
        }
        if (iY != i7) {
            i6 = 3;
        }
        this.f12562o = i6;
        this.f12561n = iY;
    }

    @Override // o2.c, o2.j
    public void d() {
        this.f12563p = -9223372036854775807L;
        this.f12564q = null;
    }

    @Override // o2.c, o2.j
    public void e() {
        this.f12564q = null;
    }

    @Override // o2.c, o2.j
    public int g(long j6, List list) {
        int i6;
        int i7;
        long jC = this.f12559l.c();
        if (!G(jC, list)) {
            return list.size();
        }
        this.f12563p = jC;
        this.f12564q = list.isEmpty() ? null : (y1.m) m0.c(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jB0 = com.google.android.exoplayer2.util.s0.b0(((y1.m) list.get(size - 1)).f14699g - j6, this.f12560m);
        long jC2 = C();
        if (jB0 < jC2) {
            return size;
        }
        s0 s0VarC = c(y(jC));
        for (int i8 = 0; i8 < size; i8++) {
            y1.m mVar = (y1.m) list.get(i8);
            s0 s0Var = mVar.f14696d;
            if (com.google.android.exoplayer2.util.s0.b0(mVar.f14699g - j6, this.f12560m) >= jC2 && s0Var.f4180h < s0VarC.f4180h && (i6 = s0Var.f4190t) != -1 && i6 < 720 && (i7 = s0Var.f4189s) != -1 && i7 < 1280 && i6 < s0VarC.f4190t) {
                return i8;
            }
        }
        return size;
    }

    @Override // o2.j
    public int m() {
        return this.f12562o;
    }

    @Override // o2.j
    public int n() {
        return this.f12561n;
    }

    @Override // o2.c, o2.j
    public void o(float f6) {
        this.f12560m = f6;
    }

    @Override // o2.j
    public Object p() {
        return null;
    }

    protected boolean w(s0 s0Var, int i6, float f6, long j6) {
        return ((long) Math.round(((float) i6) * f6)) <= j6;
    }

    public void z(long[][] jArr) {
        ((c) this.f12554g).b(jArr);
    }
}
