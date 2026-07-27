package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.v0;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.bs0;
import defpackage.g22;
import defpackage.h22;
import defpackage.mf;
import defpackage.n10;
import defpackage.nb3;
import defpackage.qw;
import defpackage.td3;
import defpackage.w11;
import defpackage.xy3;
import defpackage.zy3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class q implements n, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n[] f9850a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n10 f9852c;

    @Nullable
    private n.a f;

    @Nullable
    private zy3 g;
    private b0 i;
    private final ArrayList<n> d = new ArrayList<>();
    private final HashMap<xy3, xy3> e = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<nb3, Integer> f9851b = new IdentityHashMap<>();
    private n[] h = new n[0];

    private static final class a implements bs0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final bs0 f9853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final xy3 f9854b;

        public a(bs0 bs0Var, xy3 xy3Var) {
            this.f9853a = bs0Var;
            this.f9854b = xy3Var;
        }

        @Override // defpackage.ez3
        public v0 a(int i) {
            return this.f9853a.a(i);
        }

        @Override // defpackage.ez3
        public int b(int i) {
            return this.f9853a.b(i);
        }

        @Override // defpackage.ez3
        public int c(int i) {
            return this.f9853a.c(i);
        }

        @Override // defpackage.ez3
        public xy3 d() {
            return this.f9854b;
        }

        @Override // defpackage.bs0
        public void e() {
            this.f9853a.e();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9853a.equals(aVar.f9853a) && this.f9854b.equals(aVar.f9854b);
        }

        @Override // defpackage.bs0
        public int f() {
            return this.f9853a.f();
        }

        @Override // defpackage.bs0
        public boolean g(long j, qw qwVar, List<? extends g22> list) {
            return this.f9853a.g(j, qwVar, list);
        }

        @Override // defpackage.bs0, defpackage.ez3
        public int getType() {
            return this.f9853a.getType();
        }

        @Override // defpackage.bs0
        public boolean h(int i, long j) {
            return this.f9853a.h(i, j);
        }

        public int hashCode() {
            return ((527 + this.f9854b.hashCode()) * 31) + this.f9853a.hashCode();
        }

        @Override // defpackage.bs0
        public boolean i(int i, long j) {
            return this.f9853a.i(i, j);
        }

        @Override // defpackage.bs0
        public void j(float f) {
            this.f9853a.j(f);
        }

        @Override // defpackage.bs0
        @Nullable
        public Object k() {
            return this.f9853a.k();
        }

        @Override // defpackage.bs0
        public void l() {
            this.f9853a.l();
        }

        @Override // defpackage.ez3
        public int length() {
            return this.f9853a.length();
        }

        @Override // defpackage.bs0
        public void m(long j, long j2, long j3, List<? extends g22> list, h22[] h22VarArr) {
            this.f9853a.m(j, j2, j3, list, h22VarArr);
        }

        @Override // defpackage.bs0
        public void n(boolean z) {
            this.f9853a.n(z);
        }

        @Override // defpackage.bs0
        public void o() {
            this.f9853a.o();
        }

        @Override // defpackage.bs0
        public int p(long j, List<? extends g22> list) {
            return this.f9853a.p(j, list);
        }

        @Override // defpackage.ez3
        public int q(v0 v0Var) {
            return this.f9853a.q(v0Var);
        }

        @Override // defpackage.bs0
        public int r() {
            return this.f9853a.r();
        }

        @Override // defpackage.bs0
        public v0 s() {
            return this.f9853a.s();
        }

        @Override // defpackage.bs0
        public int t() {
            return this.f9853a.t();
        }

        @Override // defpackage.bs0
        public void u() {
            this.f9853a.u();
        }
    }

    private static final class b implements n, n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f9855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f9856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n.a f9857c;

        public b(n nVar, long j) {
            this.f9855a = nVar;
            this.f9856b = j;
        }

        @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
        public boolean b() {
            return this.f9855a.b();
        }

        @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
        public long c() {
            long jC = this.f9855a.c();
            if (jC == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f9856b + jC;
        }

        @Override // com.google.android.exoplayer2.source.n
        public long d(long j, td3 td3Var) {
            return this.f9855a.d(j - this.f9856b, td3Var) + this.f9856b;
        }

        @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
        public boolean e(long j) {
            return this.f9855a.e(j - this.f9856b);
        }

        @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
        public long g() {
            long jG = this.f9855a.g();
            if (jG == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f9856b + jG;
        }

        @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
        public void h(long j) {
            this.f9855a.h(j - this.f9856b);
        }

        @Override // com.google.android.exoplayer2.source.n
        public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
            nb3[] nb3VarArr2 = new nb3[nb3VarArr.length];
            int i = 0;
            while (true) {
                nb3 nb3VarB = null;
                if (i >= nb3VarArr.length) {
                    break;
                }
                c cVar = (c) nb3VarArr[i];
                if (cVar != null) {
                    nb3VarB = cVar.b();
                }
                nb3VarArr2[i] = nb3VarB;
                i++;
            }
            long j2 = this.f9855a.j(bs0VarArr, zArr, nb3VarArr2, zArr2, j - this.f9856b);
            for (int i2 = 0; i2 < nb3VarArr.length; i2++) {
                nb3 nb3Var = nb3VarArr2[i2];
                if (nb3Var == null) {
                    nb3VarArr[i2] = null;
                } else {
                    nb3 nb3Var2 = nb3VarArr[i2];
                    if (nb3Var2 == null || ((c) nb3Var2).b() != nb3Var) {
                        nb3VarArr[i2] = new c(nb3Var, this.f9856b);
                    }
                }
            }
            return j2 + this.f9856b;
        }

        @Override // com.google.android.exoplayer2.source.n.a
        public void k(n nVar) {
            ((n.a) mf.e(this.f9857c)).k(this);
        }

        @Override // com.google.android.exoplayer2.source.n
        public long l(long j) {
            return this.f9855a.l(j - this.f9856b) + this.f9856b;
        }

        @Override // com.google.android.exoplayer2.source.n
        public long m() {
            long jM = this.f9855a.m();
            if (jM == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f9856b + jM;
        }

        @Override // com.google.android.exoplayer2.source.n
        public void n(n.a aVar, long j) {
            this.f9857c = aVar;
            this.f9855a.n(this, j - this.f9856b);
        }

        @Override // com.google.android.exoplayer2.source.b0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void f(n nVar) {
            ((n.a) mf.e(this.f9857c)).f(this);
        }

        @Override // com.google.android.exoplayer2.source.n
        public void r() throws IOException {
            this.f9855a.r();
        }

        @Override // com.google.android.exoplayer2.source.n
        public zy3 t() {
            return this.f9855a.t();
        }

        @Override // com.google.android.exoplayer2.source.n
        public void u(long j, boolean z) {
            this.f9855a.u(j - this.f9856b, z);
        }
    }

    private static final class c implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final nb3 f9858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f9859b;

        public c(nb3 nb3Var, long j) {
            this.f9858a = nb3Var;
            this.f9859b = j;
        }

        @Override // defpackage.nb3
        public void a() throws IOException {
            this.f9858a.a();
        }

        public nb3 b() {
            return this.f9858a;
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            int iF = this.f9858a.f(w11Var, decoderInputBuffer, i);
            if (iF == -4) {
                decoderInputBuffer.e = Math.max(0L, decoderInputBuffer.e + this.f9859b);
            }
            return iF;
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return this.f9858a.isReady();
        }

        @Override // defpackage.nb3
        public int p(long j) {
            return this.f9858a.p(j - this.f9859b);
        }
    }

    public q(n10 n10Var, long[] jArr, n... nVarArr) {
        this.f9852c = n10Var;
        this.f9850a = nVarArr;
        this.i = n10Var.a(new b0[0]);
        for (int i = 0; i < nVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.f9850a[i] = new b(nVarArr[i], j);
            }
        }
    }

    public n a(int i) {
        n nVar = this.f9850a[i];
        return nVar instanceof b ? ((b) nVar).f9855a : nVar;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.i.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return this.i.c();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        n[] nVarArr = this.h;
        return (nVarArr.length > 0 ? nVarArr[0] : this.f9850a[0]).d(j, td3Var);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        if (this.d.isEmpty()) {
            return this.i.e(j);
        }
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            this.d.get(i).e(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return this.i.g();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        this.i.h(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        Integer num;
        int[] iArr = new int[bs0VarArr.length];
        int[] iArr2 = new int[bs0VarArr.length];
        int i = 0;
        while (true) {
            if (i >= bs0VarArr.length) {
                break;
            }
            nb3 nb3Var = nb3VarArr[i];
            num = nb3Var != null ? this.f9851b.get(nb3Var) : null;
            iArr[i] = num == null ? -1 : num.intValue();
            bs0 bs0Var = bs0VarArr[i];
            if (bs0Var != null) {
                String str = bs0Var.d().f27905b;
                iArr2[i] = Integer.parseInt(str.substring(0, str.indexOf(Constants.COLON_SEPARATOR)));
            } else {
                iArr2[i] = -1;
            }
            i++;
        }
        this.f9851b.clear();
        int length = bs0VarArr.length;
        nb3[] nb3VarArr2 = new nb3[length];
        nb3[] nb3VarArr3 = new nb3[bs0VarArr.length];
        Object[] objArr = new bs0[bs0VarArr.length];
        ArrayList arrayList = new ArrayList(this.f9850a.length);
        long j2 = j;
        int i2 = 0;
        while (i2 < this.f9850a.length) {
            for (int i3 = 0; i3 < bs0VarArr.length; i3++) {
                nb3VarArr3[i3] = iArr[i3] == i2 ? nb3VarArr[i3] : num;
                if (iArr2[i3] == i2) {
                    bs0 bs0Var2 = (bs0) mf.e(bs0VarArr[i3]);
                    objArr[i3] = new a(bs0Var2, (xy3) mf.e(this.e.get(bs0Var2.d())));
                } else {
                    objArr[i3] = num;
                }
            }
            int i4 = i2;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long j3 = this.f9850a[i2].j(objArr, zArr, nb3VarArr3, zArr2, j2);
            if (i4 == 0) {
                j2 = j3;
            } else if (j3 != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i5 = 0; i5 < bs0VarArr.length; i5++) {
                if (iArr2[i5] == i4) {
                    nb3 nb3Var2 = (nb3) mf.e(nb3VarArr3[i5]);
                    nb3VarArr2[i5] = nb3VarArr3[i5];
                    this.f9851b.put(nb3Var2, Integer.valueOf(i4));
                    z = true;
                } else if (iArr[i5] == i4) {
                    mf.g(nb3VarArr3[i5] == 0);
                }
            }
            if (z) {
                arrayList2.add(this.f9850a[i4]);
            }
            i2 = i4 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            num = null;
        }
        System.arraycopy(nb3VarArr2, 0, nb3VarArr, 0, length);
        n[] nVarArr = (n[]) arrayList.toArray(new n[0]);
        this.h = nVarArr;
        this.i = this.f9852c.a(nVarArr);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.n.a
    public void k(n nVar) {
        this.d.remove(nVar);
        if (!this.d.isEmpty()) {
            return;
        }
        int i = 0;
        for (n nVar2 : this.f9850a) {
            i += nVar2.t().f28813a;
        }
        xy3[] xy3VarArr = new xy3[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            n[] nVarArr = this.f9850a;
            if (i2 >= nVarArr.length) {
                this.g = new zy3(xy3VarArr);
                ((n.a) mf.e(this.f)).k(this);
                return;
            }
            zy3 zy3VarT = nVarArr[i2].t();
            int i4 = zy3VarT.f28813a;
            int i5 = 0;
            while (i5 < i4) {
                xy3 xy3VarB = zy3VarT.b(i5);
                xy3 xy3VarB2 = xy3VarB.b(i2 + Constants.COLON_SEPARATOR + xy3VarB.f27905b);
                this.e.put(xy3VarB2, xy3VarB);
                xy3VarArr[i3] = xy3VarB2;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        long jL = this.h[0].l(j);
        int i = 1;
        while (true) {
            n[] nVarArr = this.h;
            if (i >= nVarArr.length) {
                return jL;
            }
            if (nVarArr[i].l(jL) != jL) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        long j = -9223372036854775807L;
        for (n nVar : this.h) {
            long jM = nVar.m();
            if (jM == -9223372036854775807L) {
                if (j != -9223372036854775807L && nVar.l(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (n nVar2 : this.h) {
                    if (nVar2 == nVar) {
                        break;
                    }
                    if (nVar2.l(jM) != jM) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jM;
            } else if (jM != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.f = aVar;
        Collections.addAll(this.d, this.f9850a);
        for (n nVar : this.f9850a) {
            nVar.n(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void f(n nVar) {
        ((n.a) mf.e(this.f)).f(this);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        for (n nVar : this.f9850a) {
            nVar.r();
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return (zy3) mf.e(this.g);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        for (n nVar : this.h) {
            nVar.u(j, z);
        }
    }
}
