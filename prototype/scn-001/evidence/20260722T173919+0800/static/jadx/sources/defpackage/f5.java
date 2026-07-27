package defpackage;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.b0;
import defpackage.bs0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class f5 extends jl {
    private final xj h;
    private final long i;
    private final long j;
    private final long k;
    private final int l;
    private final int m;
    private final float n;
    private final float o;
    private final ImmutableList<a> p;
    private final px q;
    private float r;
    private int s;
    private int t;
    private long u;

    @Nullable
    private g22 v;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20700b;

        public a(long j, long j2) {
            this.f20699a = j;
            this.f20700b = j2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20699a == aVar.f20699a && this.f20700b == aVar.f20700b;
        }

        public int hashCode() {
            return (((int) this.f20699a) * 31) + ((int) this.f20700b);
        }
    }

    public static class b implements bs0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f20703c;
        private final int d;
        private final int e;
        private final float f;
        private final float g;
        private final px h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // bs0.b
        public final bs0[] a(bs0.a[] aVarArr, xj xjVar, o.b bVar, h2 h2Var) {
            ImmutableList immutableListB = f5.B(aVarArr);
            bs0[] bs0VarArr = new bs0[aVarArr.length];
            for (int i = 0; i < aVarArr.length; i++) {
                bs0.a aVar = aVarArr[i];
                if (aVar != null) {
                    int[] iArr = aVar.f2235b;
                    if (iArr.length != 0) {
                        bs0VarArr[i] = iArr.length == 1 ? new vx0(aVar.f2234a, iArr[0], aVar.f2236c) : b(aVar.f2234a, iArr, aVar.f2236c, xjVar, (ImmutableList) immutableListB.get(i));
                    }
                }
            }
            return bs0VarArr;
        }

        protected f5 b(xy3 xy3Var, int[] iArr, int i, xj xjVar, ImmutableList<a> immutableList) {
            return new f5(xy3Var, iArr, i, xjVar, this.f20701a, this.f20702b, this.f20703c, this.d, this.e, this.f, this.g, immutableList, this.h);
        }

        public b(int i, int i2, int i3, float f) {
            this(i, i2, i3, 1279, 719, f, 0.75f, px.f25364a);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f, float f2, px pxVar) {
            this.f20701a = i;
            this.f20702b = i2;
            this.f20703c = i3;
            this.d = i4;
            this.e = i5;
            this.f = f;
            this.g = f2;
            this.h = pxVar;
        }
    }

    protected f5(xy3 xy3Var, int[] iArr, int i, xj xjVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List<a> list, px pxVar) {
        xj xjVar2;
        long j4;
        super(xy3Var, iArr, i);
        if (j3 < j) {
            yy1.i("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            xjVar2 = xjVar;
            j4 = j;
        } else {
            xjVar2 = xjVar;
            j4 = j3;
        }
        this.h = xjVar2;
        this.i = j * 1000;
        this.j = j2 * 1000;
        this.k = j4 * 1000;
        this.l = i2;
        this.m = i3;
        this.n = f;
        this.o = f2;
        this.p = ImmutableList.copyOf((Collection) list);
        this.q = pxVar;
        this.r = 1.0f;
        this.t = 0;
        this.u = -9223372036854775807L;
    }

    private int A(long j, long j2) {
        long jC = C(j2);
        int i = 0;
        for (int i2 = 0; i2 < this.f23108b; i2++) {
            if (j == Long.MIN_VALUE || !i(i2, j)) {
                v0 v0VarA = a(i2);
                if (z(v0VarA, v0VarA.h, jC)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList<ImmutableList<a>> B(bs0.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (bs0.a aVar : aVarArr) {
            if (aVar == null || aVar.f2235b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                aVarBuilder.a(new a(0L, 0L));
                arrayList.add(aVarBuilder);
            }
        }
        long[][] jArrG = G(aVarArr);
        int[] iArr = new int[jArrG.length];
        long[] jArr = new long[jArrG.length];
        for (int i = 0; i < jArrG.length; i++) {
            long[] jArr2 = jArrG[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        y(arrayList, jArr);
        ImmutableList<Integer> immutableListH = H(jArrG);
        for (int i2 = 0; i2 < immutableListH.size(); i2++) {
            int iIntValue = immutableListH.get(i2).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = jArrG[iIntValue][i3];
            y(arrayList, jArr);
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        y(arrayList, jArr);
        ImmutableList.a aVarBuilder2 = ImmutableList.builder();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ImmutableList.a aVar2 = (ImmutableList.a) arrayList.get(i5);
            aVarBuilder2.a(aVar2 == null ? ImmutableList.of() : aVar2.l());
        }
        return aVarBuilder2.l();
    }

    private long C(long j) {
        long jI = I(j);
        if (this.p.isEmpty()) {
            return jI;
        }
        int i = 1;
        while (i < this.p.size() - 1 && this.p.get(i).f20699a < jI) {
            i++;
        }
        a aVar = this.p.get(i - 1);
        a aVar2 = this.p.get(i);
        long j2 = aVar.f20699a;
        float f = (jI - j2) / (aVar2.f20699a - j2);
        return aVar.f20700b + ((long) (f * (aVar2.f20700b - r2)));
    }

    private long D(List<? extends g22> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        g22 g22Var = (g22) b0.g(list);
        long j = g22Var.g;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = g22Var.h;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    private long F(h22[] h22VarArr, List<? extends g22> list) {
        int i = this.s;
        if (i < h22VarArr.length && h22VarArr[i].next()) {
            h22 h22Var = h22VarArr[this.s];
            return h22Var.b() - h22Var.a();
        }
        for (h22 h22Var2 : h22VarArr) {
            if (h22Var2.next()) {
                return h22Var2.b() - h22Var2.a();
            }
        }
        return D(list);
    }

    private static long[][] G(bs0.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i = 0; i < aVarArr.length; i++) {
            bs0.a aVar = aVarArr[i];
            if (aVar == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[aVar.f2235b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = aVar.f2235b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = aVar.f2234a.c(iArr[i2]).h;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    private static ImmutableList<Integer> H(long[][] jArr) {
        xc2 xc2VarE = MultimapBuilder.c().a().e();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    xc2VarE.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return ImmutableList.copyOf(xc2VarE.values());
    }

    private long I(long j) {
        long jD = (long) (this.h.d() * this.n);
        long jB = this.h.b();
        if (jB == -9223372036854775807L || j == -9223372036854775807L) {
            return (long) (jD / this.r);
        }
        float f = j;
        return (long) ((jD * Math.max((f / this.r) - jB, 0.0f)) / f);
    }

    private long J(long j, long j2) {
        if (j == -9223372036854775807L) {
            return this.i;
        }
        if (j2 != -9223372036854775807L) {
            j -= j2;
        }
        return Math.min((long) (j * this.o), this.i);
    }

    private static void y(List<ImmutableList.a<a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ImmutableList.a<a> aVar = list.get(i);
            if (aVar != null) {
                aVar.a(new a(j, jArr[i]));
            }
        }
    }

    protected long E() {
        return this.k;
    }

    protected boolean K(long j, List<? extends g22> list) {
        long j2 = this.u;
        return j2 == -9223372036854775807L || j - j2 >= 1000 || !(list.isEmpty() || ((g22) b0.g(list)).equals(this.v));
    }

    @Override // defpackage.jl, defpackage.bs0
    @CallSuper
    public void e() {
        this.v = null;
    }

    @Override // defpackage.bs0
    public int f() {
        return this.s;
    }

    @Override // defpackage.jl, defpackage.bs0
    public void j(float f) {
        this.r = f;
    }

    @Override // defpackage.bs0
    @Nullable
    public Object k() {
        return null;
    }

    @Override // defpackage.bs0
    public void m(long j, long j2, long j3, List<? extends g22> list, h22[] h22VarArr) {
        long jC = this.q.c();
        long jF = F(h22VarArr, list);
        int i = this.t;
        if (i == 0) {
            this.t = 1;
            this.s = A(jC, jF);
            return;
        }
        int i2 = this.s;
        int iQ = list.isEmpty() ? -1 : q(((g22) b0.g(list)).d);
        if (iQ != -1) {
            i = ((g22) b0.g(list)).e;
            i2 = iQ;
        }
        int iA = A(jC, jF);
        if (!i(i2, jC)) {
            v0 v0VarA = a(i2);
            v0 v0VarA2 = a(iA);
            long J = J(j3, jF);
            int i3 = v0VarA2.h;
            int i4 = v0VarA.h;
            if ((i3 > i4 && j2 < J) || (i3 < i4 && j2 >= this.j)) {
                iA = i2;
            }
        }
        if (iA != i2) {
            i = 3;
        }
        this.t = i;
        this.s = iA;
    }

    @Override // defpackage.jl, defpackage.bs0
    @CallSuper
    public void o() {
        this.u = -9223372036854775807L;
        this.v = null;
    }

    @Override // defpackage.jl, defpackage.bs0
    public int p(long j, List<? extends g22> list) {
        int i;
        int i2;
        long jC = this.q.c();
        if (!K(jC, list)) {
            return list.size();
        }
        this.u = jC;
        this.v = list.isEmpty() ? null : (g22) b0.g(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jF0 = p54.f0(list.get(size - 1).g - j, this.r);
        long jE = E();
        if (jF0 < jE) {
            return size;
        }
        v0 v0VarA = a(A(jC, D(list)));
        for (int i3 = 0; i3 < size; i3++) {
            g22 g22Var = list.get(i3);
            v0 v0Var = g22Var.d;
            if (p54.f0(g22Var.g - j, this.r) >= jE && v0Var.h < v0VarA.h && (i = v0Var.r) != -1 && i <= this.m && (i2 = v0Var.q) != -1 && i2 <= this.l && i < v0VarA.r) {
                return i3;
            }
        }
        return size;
    }

    @Override // defpackage.bs0
    public int t() {
        return this.t;
    }

    protected boolean z(v0 v0Var, int i, long j) {
        return ((long) i) <= j;
    }
}
