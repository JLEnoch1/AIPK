package x1;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f14594f = new a(new long[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f14596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0224a[] f14597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14599e;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    public static final class C0224a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri[] f14601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f14602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f14603d;

        public C0224a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public int a() {
            return b(-1);
        }

        public int b(int i6) {
            int i7;
            int i8 = i6 + 1;
            while (true) {
                int[] iArr = this.f14602c;
                if (i8 >= iArr.length || (i7 = iArr[i8]) == 0 || i7 == 1) {
                    break;
                }
                i8++;
            }
            return i8;
        }

        public boolean c() {
            return this.f14600a == -1 || a() < this.f14600a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0224a.class != obj.getClass()) {
                return false;
            }
            C0224a c0224a = (C0224a) obj;
            return this.f14600a == c0224a.f14600a && Arrays.equals(this.f14601b, c0224a.f14601b) && Arrays.equals(this.f14602c, c0224a.f14602c) && Arrays.equals(this.f14603d, c0224a.f14603d);
        }

        public int hashCode() {
            return (((((this.f14600a * 31) + Arrays.hashCode(this.f14601b)) * 31) + Arrays.hashCode(this.f14602c)) * 31) + Arrays.hashCode(this.f14603d);
        }

        private C0224a(int i6, int[] iArr, Uri[] uriArr, long[] jArr) {
            com.google.android.exoplayer2.util.a.a(iArr.length == uriArr.length);
            this.f14600a = i6;
            this.f14602c = iArr;
            this.f14601b = uriArr;
            this.f14603d = jArr;
        }
    }

    public a(long... jArr) {
        int length = jArr.length;
        this.f14595a = length;
        this.f14596b = Arrays.copyOf(jArr, length);
        this.f14597c = new C0224a[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f14597c[i6] = new C0224a();
        }
        this.f14598d = 0L;
        this.f14599e = -9223372036854775807L;
    }

    private boolean c(long j6, long j7, int i6) {
        if (j6 == Long.MIN_VALUE) {
            return false;
        }
        long j8 = this.f14596b[i6];
        return j8 == Long.MIN_VALUE ? j7 == -9223372036854775807L || j6 < j7 : j6 < j8;
    }

    public int a(long j6, long j7) {
        if (j6 == Long.MIN_VALUE) {
            return -1;
        }
        if (j7 != -9223372036854775807L && j6 >= j7) {
            return -1;
        }
        int i6 = 0;
        while (true) {
            long[] jArr = this.f14596b;
            if (i6 >= jArr.length) {
                break;
            }
            long j8 = jArr[i6];
            if (j8 == Long.MIN_VALUE || (j6 < j8 && this.f14597c[i6].c())) {
                break;
            }
            i6++;
        }
        if (i6 < this.f14596b.length) {
            return i6;
        }
        return -1;
    }

    public int b(long j6, long j7) {
        int length = this.f14596b.length - 1;
        while (length >= 0 && c(j6, j7, length)) {
            length--;
        }
        if (length < 0 || !this.f14597c[length].c()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14595a == aVar.f14595a && this.f14598d == aVar.f14598d && this.f14599e == aVar.f14599e && Arrays.equals(this.f14596b, aVar.f14596b) && Arrays.equals(this.f14597c, aVar.f14597c);
    }

    public int hashCode() {
        return (((((((this.f14595a * 31) + ((int) this.f14598d)) * 31) + ((int) this.f14599e)) * 31) + Arrays.hashCode(this.f14596b)) * 31) + Arrays.hashCode(this.f14597c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adResumePositionUs=");
        sb.append(this.f14598d);
        sb.append(", adGroups=[");
        for (int i6 = 0; i6 < this.f14597c.length; i6++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f14596b[i6]);
            sb.append(", ads=[");
            for (int i7 = 0; i7 < this.f14597c[i6].f14602c.length; i7++) {
                sb.append("ad(state=");
                int i8 = this.f14597c[i6].f14602c[i7];
                sb.append(i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? '?' : '!' : 'P' : 'S' : 'R' : '_');
                sb.append(", durationUs=");
                sb.append(this.f14597c[i6].f14603d[i7]);
                sb.append(')');
                if (i7 < this.f14597c[i6].f14602c.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i6 < this.f14597c.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
