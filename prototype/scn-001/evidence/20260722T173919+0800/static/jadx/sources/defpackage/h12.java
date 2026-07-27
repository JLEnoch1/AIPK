package defpackage;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h12 extends kz3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private a f21717c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f21719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f21720c;
        private final zy3[] d;
        private final int[] e;
        private final int[][][] f;
        private final zy3 g;

        @VisibleForTesting
        a(String[] strArr, int[] iArr, zy3[] zy3VarArr, int[] iArr2, int[][][] iArr3, zy3 zy3Var) {
            this.f21719b = strArr;
            this.f21720c = iArr;
            this.d = zy3VarArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = zy3Var;
            this.f21718a = iArr.length;
        }

        public int a(int i, int i2, boolean z) {
            int i3 = this.d[i].b(i2).f27904a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int iG = g(i, i2, i5);
                if (iG == 4 || (z && iG == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return b(i, i2, Arrays.copyOf(iArr, i4));
        }

        public int b(int i, int i2, int[] iArr) {
            int i3 = 0;
            String str = null;
            boolean z = false;
            int i4 = 0;
            int iMin = 16;
            while (i3 < iArr.length) {
                String str2 = this.d[i].b(i2).c(iArr[i3]).l;
                int i5 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !p54.c(str, str2);
                }
                iMin = Math.min(iMin, w53.d(this.f[i][i2][i3]));
                i3++;
                i4 = i5;
            }
            return z ? Math.min(iMin, this.e[i]) : iMin;
        }

        public int c(int i, int i2, int i3) {
            return this.f[i][i2][i3];
        }

        public int d() {
            return this.f21718a;
        }

        public int e(int i) {
            return this.f21720c[i];
        }

        public zy3 f(int i) {
            return this.d[i];
        }

        public int g(int i, int i2, int i3) {
            return w53.f(c(i, i2, i3));
        }

        public zy3 h() {
            return this.g;
        }
    }

    private static int i(x53[] x53VarArr, xy3 xy3Var, int[] iArr, boolean z) throws ExoPlaybackException {
        int length = x53VarArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < x53VarArr.length; i2++) {
            x53 x53Var = x53VarArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < xy3Var.f27904a; i3++) {
                iMax = Math.max(iMax, w53.f(x53Var.a(xy3Var.c(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    private static int[] j(x53 x53Var, xy3 xy3Var) throws ExoPlaybackException {
        int[] iArr = new int[xy3Var.f27904a];
        for (int i = 0; i < xy3Var.f27904a; i++) {
            iArr[i] = x53Var.a(xy3Var.c(i));
        }
        return iArr;
    }

    private static int[] k(x53[] x53VarArr) throws ExoPlaybackException {
        int length = x53VarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = x53VarArr[i].r();
        }
        return iArr;
    }

    @Override // defpackage.kz3
    public final void e(@Nullable Object obj) {
        this.f21717c = (a) obj;
    }

    @Override // defpackage.kz3
    public final lz3 g(x53[] x53VarArr, zy3 zy3Var, o.b bVar, h2 h2Var) throws ExoPlaybackException {
        int[] iArr = new int[x53VarArr.length + 1];
        int length = x53VarArr.length + 1;
        xy3[][] xy3VarArr = new xy3[length][];
        int[][][] iArr2 = new int[x53VarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = zy3Var.f28813a;
            xy3VarArr[i] = new xy3[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrK = k(x53VarArr);
        for (int i3 = 0; i3 < zy3Var.f28813a; i3++) {
            xy3 xy3VarB = zy3Var.b(i3);
            int i4 = i(x53VarArr, xy3VarB, iArr, xy3VarB.f27906c == 5);
            int[] iArrJ = i4 == x53VarArr.length ? new int[xy3VarB.f27904a] : j(x53VarArr[i4], xy3VarB);
            int i5 = iArr[i4];
            xy3VarArr[i4][i5] = xy3VarB;
            iArr2[i4][i5] = iArrJ;
            iArr[i4] = i5 + 1;
        }
        zy3[] zy3VarArr = new zy3[x53VarArr.length];
        String[] strArr = new String[x53VarArr.length];
        int[] iArr3 = new int[x53VarArr.length];
        for (int i6 = 0; i6 < x53VarArr.length; i6++) {
            int i7 = iArr[i6];
            zy3VarArr[i6] = new zy3((xy3[]) p54.J0(xy3VarArr[i6], i7));
            iArr2[i6] = (int[][]) p54.J0(iArr2[i6], i7);
            strArr[i6] = x53VarArr[i6].getName();
            iArr3[i6] = x53VarArr[i6].f();
        }
        a aVar = new a(strArr, iArr3, zy3VarArr, iArrK, iArr2, new zy3((xy3[]) p54.J0(xy3VarArr[x53VarArr.length], iArr[x53VarArr.length])));
        Pair<y53[], bs0[]> pairL = l(aVar, iArr2, iArrK, bVar, h2Var);
        return new lz3((y53[]) pairL.first, (bs0[]) pairL.second, jz3.a(aVar, (ez3[]) pairL.second), aVar);
    }

    protected abstract Pair<y53[], bs0[]> l(a aVar, int[][][] iArr, int[] iArr2, o.b bVar, h2 h2Var) throws ExoPlaybackException;
}
