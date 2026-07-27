package o2;

import android.util.Pair;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.p1;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.y1;
import java.util.Arrays;
import w1.v;
import w1.x0;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f12659c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f12662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f12663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final y0[] f12664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f12665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[][][] f12666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final y0 f12667h;

        a(String[] strArr, int[] iArr, y0[] y0VarArr, int[] iArr2, int[][][] iArr3, y0 y0Var) {
            this.f12662c = strArr;
            this.f12663d = iArr;
            this.f12664e = y0VarArr;
            this.f12666g = iArr3;
            this.f12665f = iArr2;
            this.f12667h = y0Var;
            int length = iArr.length;
            this.f12661b = length;
            this.f12660a = length;
        }

        public int a(int i6, int i7, boolean z5) {
            int i8 = this.f12664e[i6].e(i7).f14506a;
            int[] iArr = new int[i8];
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                int iF = f(i6, i7, i10);
                if (iF == 4 || (z5 && iF == 3)) {
                    iArr[i9] = i10;
                    i9++;
                }
            }
            return b(i6, i7, Arrays.copyOf(iArr, i9));
        }

        public int b(int i6, int i7, int[] iArr) {
            int i8 = 0;
            String str = null;
            boolean z5 = false;
            int i9 = 0;
            int iMin = 16;
            while (i8 < iArr.length) {
                String str2 = this.f12664e[i6].e(i7).e(iArr[i8]).f4184n;
                int i10 = i9 + 1;
                if (i9 == 0) {
                    str = str2;
                } else {
                    z5 |= !s0.c(str, str2);
                }
                iMin = Math.min(iMin, o1.c(this.f12666g[i6][i7][i8]));
                i8++;
                i9 = i10;
            }
            return z5 ? Math.min(iMin, this.f12665f[i6]) : iMin;
        }

        public int c() {
            return this.f12661b;
        }

        public int d(int i6) {
            return this.f12663d[i6];
        }

        public y0 e(int i6) {
            return this.f12664e[i6];
        }

        public int f(int i6, int i7, int i8) {
            return o1.d(this.f12666g[i6][i7][i8]);
        }
    }

    private static int e(p1[] p1VarArr, x0 x0Var, int[] iArr, boolean z5) {
        int length = p1VarArr.length;
        int i6 = 0;
        boolean z6 = true;
        for (int i7 = 0; i7 < p1VarArr.length; i7++) {
            p1 p1Var = p1VarArr[i7];
            int iMax = 0;
            for (int i8 = 0; i8 < x0Var.f14506a; i8++) {
                iMax = Math.max(iMax, o1.d(p1Var.a(x0Var.e(i8))));
            }
            boolean z7 = iArr[i7] == 0;
            if (iMax > i6 || (iMax == i6 && z5 && !z6 && z7)) {
                length = i7;
                z6 = z7;
                i6 = iMax;
            }
        }
        return length;
    }

    private static int[] f(p1 p1Var, x0 x0Var) {
        int[] iArr = new int[x0Var.f14506a];
        for (int i6 = 0; i6 < x0Var.f14506a; i6++) {
            iArr[i6] = p1Var.a(x0Var.e(i6));
        }
        return iArr;
    }

    private static int[] g(p1[] p1VarArr) {
        int length = p1VarArr.length;
        int[] iArr = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6] = p1VarArr[i6].n();
        }
        return iArr;
    }

    @Override // o2.m
    public final void c(Object obj) {
        this.f12659c = (a) obj;
    }

    @Override // o2.m
    public final n d(p1[] p1VarArr, y0 y0Var, v.a aVar, y1 y1Var) {
        int[] iArr = new int[p1VarArr.length + 1];
        int length = p1VarArr.length + 1;
        x0[][] x0VarArr = new x0[length][];
        int[][][] iArr2 = new int[p1VarArr.length + 1][][];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = y0Var.f14514a;
            x0VarArr[i6] = new x0[i7];
            iArr2[i6] = new int[i7][];
        }
        int[] iArrG = g(p1VarArr);
        for (int i8 = 0; i8 < y0Var.f14514a; i8++) {
            x0 x0VarE = y0Var.e(i8);
            int iE = e(p1VarArr, x0VarE, iArr, q.j(x0VarE.e(0).f4184n) == 4);
            int[] iArrF = iE == p1VarArr.length ? new int[x0VarE.f14506a] : f(p1VarArr[iE], x0VarE);
            int i9 = iArr[iE];
            x0VarArr[iE][i9] = x0VarE;
            iArr2[iE][i9] = iArrF;
            iArr[iE] = i9 + 1;
        }
        y0[] y0VarArr = new y0[p1VarArr.length];
        String[] strArr = new String[p1VarArr.length];
        int[] iArr3 = new int[p1VarArr.length];
        for (int i10 = 0; i10 < p1VarArr.length; i10++) {
            int i11 = iArr[i10];
            y0VarArr[i10] = new y0((x0[]) s0.y0(x0VarArr[i10], i11));
            iArr2[i10] = (int[][]) s0.y0(iArr2[i10], i11);
            strArr[i10] = p1VarArr[i10].f();
            iArr3[i10] = p1VarArr[i10].i();
        }
        a aVar2 = new a(strArr, iArr3, y0VarArr, iArrG, iArr2, new y0((x0[]) s0.y0(x0VarArr[p1VarArr.length], iArr[p1VarArr.length])));
        Pair pairH = h(aVar2, iArr2, iArrG);
        return new n((q1[]) pairH.first, (j[]) pairH.second, aVar2);
    }

    protected abstract Pair h(a aVar, int[][][] iArr, int[] iArr2);
}
