package d2;

import android.net.Uri;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.m0;
import i1.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import u1.c;
import u1.e;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0153a f9346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b[] f9347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9349h;

    /* JADX INFO: renamed from: d2.a$a, reason: collision with other inner class name */
    public static class C0153a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f9350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f9351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p[] f9352c;

        public C0153a(UUID uuid, byte[] bArr, p[] pVarArr) {
            this.f9350a = uuid;
            this.f9351b = bArr;
            this.f9352c = pVarArr;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f9356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f9357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f9358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f9359g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f9360h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f9361i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final s0[] f9362j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f9363k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f9364l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f9365m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final List f9366n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final long[] f9367o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f9368p;

        public b(String str, String str2, int i6, String str3, long j6, String str4, int i7, int i8, int i9, int i10, String str5, s0[] s0VarArr, List list, long j7) {
            this(str, str2, i6, str3, j6, str4, i7, i8, i9, i10, str5, s0VarArr, list, com.google.android.exoplayer2.util.s0.G0(list, 1000000L, j6), com.google.android.exoplayer2.util.s0.F0(j7, 1000000L, j6));
        }

        public Uri a(int i6, int i7) {
            com.google.android.exoplayer2.util.a.g(this.f9362j != null);
            com.google.android.exoplayer2.util.a.g(this.f9366n != null);
            com.google.android.exoplayer2.util.a.g(i7 < this.f9366n.size());
            String string = Integer.toString(this.f9362j[i6].f4180h);
            String string2 = ((Long) this.f9366n.get(i7)).toString();
            return m0.d(this.f9364l, this.f9365m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(s0[] s0VarArr) {
            return new b(this.f9364l, this.f9365m, this.f9353a, this.f9354b, this.f9355c, this.f9356d, this.f9357e, this.f9358f, this.f9359g, this.f9360h, this.f9361i, s0VarArr, this.f9366n, this.f9367o, this.f9368p);
        }

        public long c(int i6) {
            if (i6 == this.f9363k - 1) {
                return this.f9368p;
            }
            long[] jArr = this.f9367o;
            return jArr[i6 + 1] - jArr[i6];
        }

        public int d(long j6) {
            return com.google.android.exoplayer2.util.s0.i(this.f9367o, j6, true, true);
        }

        public long e(int i6) {
            return this.f9367o[i6];
        }

        private b(String str, String str2, int i6, String str3, long j6, String str4, int i7, int i8, int i9, int i10, String str5, s0[] s0VarArr, List list, long[] jArr, long j7) {
            this.f9364l = str;
            this.f9365m = str2;
            this.f9353a = i6;
            this.f9354b = str3;
            this.f9355c = j6;
            this.f9356d = str4;
            this.f9357e = i7;
            this.f9358f = i8;
            this.f9359g = i9;
            this.f9360h = i10;
            this.f9361i = str5;
            this.f9362j = s0VarArr;
            this.f9366n = list;
            this.f9367o = jArr;
            this.f9368p = j7;
            this.f9363k = list.size();
        }
    }

    private a(int i6, int i7, long j6, long j7, int i8, boolean z5, C0153a c0153a, b[] bVarArr) {
        this.f9342a = i6;
        this.f9343b = i7;
        this.f9348g = j6;
        this.f9349h = j7;
        this.f9344c = i8;
        this.f9345d = z5;
        this.f9346e = c0153a;
        this.f9347f = bVarArr;
    }

    @Override // u1.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            e eVar = (e) arrayList.get(i6);
            b bVar2 = this.f9347f[eVar.f13696b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((s0[]) arrayList3.toArray(new s0[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f9362j[eVar.f13697c]);
            i6++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((s0[]) arrayList3.toArray(new s0[0])));
        }
        return new a(this.f9342a, this.f9343b, this.f9348g, this.f9349h, this.f9344c, this.f9345d, this.f9346e, (b[]) arrayList2.toArray(new b[0]));
    }

    public a(int i6, int i7, long j6, long j7, long j8, int i8, boolean z5, C0153a c0153a, b[] bVarArr) {
        this(i6, i7, j7 == 0 ? -9223372036854775807L : com.google.android.exoplayer2.util.s0.F0(j7, 1000000L, j6), j8 != 0 ? com.google.android.exoplayer2.util.s0.F0(j8, 1000000L, j6) : -9223372036854775807L, i8, z5, c0153a, bVarArr);
    }
}
