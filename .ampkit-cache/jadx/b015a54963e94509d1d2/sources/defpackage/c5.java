package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import defpackage.c5;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c5 implements g {
    public static final c5 g = new c5(null, new a[0], 0, -9223372036854775807L, 0);
    private static final a h = new a(0).i(0);
    private static final String i = p54.t0(1);
    private static final String j = p54.t0(2);
    private static final String k = p54.t0(3);
    private static final String l = p54.t0(4);
    public static final g.a<c5> m = new g.a() { // from class: a5
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return c5.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f2402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2404c;
    public final long d;
    public final int e;
    private final a[] f;

    public static final class a implements g {
        private static final String i = p54.t0(0);
        private static final String j = p54.t0(1);
        private static final String k = p54.t0(2);
        private static final String l = p54.t0(3);
        private static final String m = p54.t0(4);
        private static final String n = p54.t0(5);
        private static final String o = p54.t0(6);
        private static final String p = p54.t0(7);
        public static final g.a<a> q = new g.a() { // from class: b5
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return c5.a.d(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2407c;
        public final Uri[] d;
        public final int[] e;
        public final long[] f;
        public final long g;
        public final boolean h;

        public a(long j2) {
            this(j2, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        @CheckResult
        private static long[] b(long[] jArr, int i2) {
            int length = jArr.length;
            int iMax = Math.max(i2, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        @CheckResult
        private static int[] c(int[] iArr, int i2) {
            int length = iArr.length;
            int iMax = Math.max(i2, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a d(Bundle bundle) {
            long j2 = bundle.getLong(i);
            int i2 = bundle.getInt(j);
            int i3 = bundle.getInt(p);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(k);
            int[] intArray = bundle.getIntArray(l);
            long[] longArray = bundle.getLongArray(m);
            long j3 = bundle.getLong(n);
            boolean z = bundle.getBoolean(o);
            if (intArray == null) {
                intArray = new int[0];
            }
            return new a(j2, i2, i3, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j3, z);
        }

        public int e() {
            return f(-1);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2405a == aVar.f2405a && this.f2406b == aVar.f2406b && this.f2407c == aVar.f2407c && Arrays.equals(this.d, aVar.d) && Arrays.equals(this.e, aVar.e) && Arrays.equals(this.f, aVar.f) && this.g == aVar.g && this.h == aVar.h;
        }

        public int f(@IntRange(from = -1) int i2) {
            int i3;
            int i4 = i2 + 1;
            while (true) {
                int[] iArr = this.e;
                if (i4 >= iArr.length || this.h || (i3 = iArr[i4]) == 0 || i3 == 1) {
                    break;
                }
                i4++;
            }
            return i4;
        }

        public boolean g() {
            if (this.f2406b == -1) {
                return true;
            }
            for (int i2 = 0; i2 < this.f2406b; i2++) {
                int i3 = this.e[i2];
                if (i3 == 0 || i3 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean h() {
            return this.f2406b == -1 || e() < this.f2406b;
        }

        public int hashCode() {
            int i2 = ((this.f2406b * 31) + this.f2407c) * 31;
            long j2 = this.f2405a;
            int iHashCode = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f)) * 31;
            long j3 = this.g;
            return ((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0);
        }

        @CheckResult
        public a i(int i2) {
            int[] iArrC = c(this.e, i2);
            long[] jArrB = b(this.f, i2);
            return new a(this.f2405a, i2, this.f2407c, iArrC, (Uri[]) Arrays.copyOf(this.d, i2), jArrB, this.g, this.h);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(i, this.f2405a);
            bundle.putInt(j, this.f2406b);
            bundle.putInt(p, this.f2407c);
            bundle.putParcelableArrayList(k, new ArrayList<>(Arrays.asList(this.d)));
            bundle.putIntArray(l, this.e);
            bundle.putLongArray(m, this.f);
            bundle.putLong(n, this.g);
            bundle.putBoolean(o, this.h);
            return bundle;
        }

        private a(long j2, int i2, int i3, int[] iArr, Uri[] uriArr, long[] jArr, long j3, boolean z) {
            mf.a(iArr.length == uriArr.length);
            this.f2405a = j2;
            this.f2406b = i2;
            this.f2407c = i3;
            this.e = iArr;
            this.d = uriArr;
            this.f = jArr;
            this.g = j3;
            this.h = z;
        }
    }

    private c5(@Nullable Object obj, a[] aVarArr, long j2, long j3, int i2) {
        this.f2402a = obj;
        this.f2404c = j2;
        this.d = j3;
        this.f2403b = aVarArr.length + i2;
        this.f = aVarArr;
        this.e = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c5 b(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(i);
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                aVarArr2[i2] = (a) a.q.a((Bundle) parcelableArrayList.get(i2));
            }
            aVarArr = aVarArr2;
        }
        String str = j;
        c5 c5Var = g;
        return new c5(null, aVarArr, bundle.getLong(str, c5Var.f2404c), bundle.getLong(k, c5Var.d), bundle.getInt(l, c5Var.e));
    }

    private boolean f(long j2, long j3, int i2) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        long j4 = c(i2).f2405a;
        return j4 == Long.MIN_VALUE ? j3 == -9223372036854775807L || j2 < j3 : j2 < j4;
    }

    public a c(@IntRange(from = 0) int i2) {
        int i3 = this.e;
        return i2 < i3 ? h : this.f[i2 - i3];
    }

    public int d(long j2, long j3) {
        if (j2 == Long.MIN_VALUE) {
            return -1;
        }
        if (j3 != -9223372036854775807L && j2 >= j3) {
            return -1;
        }
        int i2 = this.e;
        while (i2 < this.f2403b && ((c(i2).f2405a != Long.MIN_VALUE && c(i2).f2405a <= j2) || !c(i2).h())) {
            i2++;
        }
        if (i2 < this.f2403b) {
            return i2;
        }
        return -1;
    }

    public int e(long j2, long j3) {
        int i2 = this.f2403b - 1;
        while (i2 >= 0 && f(j2, j3, i2)) {
            i2--;
        }
        if (i2 < 0 || !c(i2).g()) {
            return -1;
        }
        return i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c5.class != obj.getClass()) {
            return false;
        }
        c5 c5Var = (c5) obj;
        return p54.c(this.f2402a, c5Var.f2402a) && this.f2403b == c5Var.f2403b && this.f2404c == c5Var.f2404c && this.d == c5Var.d && this.e == c5Var.e && Arrays.equals(this.f, c5Var.f);
    }

    public int hashCode() {
        int i2 = this.f2403b * 31;
        Object obj = this.f2402a;
        return ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f2404c)) * 31) + ((int) this.d)) * 31) + this.e) * 31) + Arrays.hashCode(this.f);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (a aVar : this.f) {
            arrayList.add(aVar.toBundle());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(i, arrayList);
        }
        long j2 = this.f2404c;
        c5 c5Var = g;
        if (j2 != c5Var.f2404c) {
            bundle.putLong(j, j2);
        }
        long j3 = this.d;
        if (j3 != c5Var.d) {
            bundle.putLong(k, j3);
        }
        int i2 = this.e;
        if (i2 != c5Var.e) {
            bundle.putInt(l, i2);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f2402a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f2404c);
        sb.append(", adGroups=[");
        for (int i2 = 0; i2 < this.f.length; i2++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f[i2].f2405a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < this.f[i2].e.length; i3++) {
                sb.append("ad(state=");
                int i4 = this.f[i2].e[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f[i2].f[i3]);
                sb.append(')');
                if (i3 < this.f[i2].e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < this.f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
