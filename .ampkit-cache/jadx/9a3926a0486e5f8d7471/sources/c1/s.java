package c1;

import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f3363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n1.a f3364l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f3365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f3366b;

        public a(long[] jArr, long[] jArr2) {
            this.f3365a = jArr;
            this.f3366b = jArr2;
        }
    }

    private s(int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j6, a aVar, n1.a aVar2) {
        this.f3353a = i6;
        this.f3354b = i7;
        this.f3355c = i8;
        this.f3356d = i9;
        this.f3357e = i10;
        this.f3358f = k(i10);
        this.f3359g = i11;
        this.f3360h = i12;
        this.f3361i = f(i12);
        this.f3362j = j6;
        this.f3363k = aVar;
        this.f3364l = aVar2;
    }

    private static n1.a a(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            String str = (String) list.get(i6);
            String[] strArrL0 = s0.L0(str, "=");
            if (strArrL0.length != 2) {
                String strValueOf = String.valueOf(str);
                com.google.android.exoplayer2.util.n.h("FlacStreamMetadata", strValueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(strValueOf) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new q1.b(strArrL0[0], strArrL0[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new n1.a(arrayList);
    }

    private static int f(int i6) {
        if (i6 == 8) {
            return 1;
        }
        if (i6 == 12) {
            return 2;
        }
        if (i6 == 16) {
            return 4;
        }
        if (i6 != 20) {
            return i6 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int k(int i6) {
        switch (i6) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public s b(List list) {
        return new s(this.f3353a, this.f3354b, this.f3355c, this.f3356d, this.f3357e, this.f3359g, this.f3360h, this.f3362j, this.f3363k, i(a(Collections.emptyList(), list)));
    }

    public s c(a aVar) {
        return new s(this.f3353a, this.f3354b, this.f3355c, this.f3356d, this.f3357e, this.f3359g, this.f3360h, this.f3362j, aVar, this.f3364l);
    }

    public s d(List list) {
        return new s(this.f3353a, this.f3354b, this.f3355c, this.f3356d, this.f3357e, this.f3359g, this.f3360h, this.f3362j, this.f3363k, i(a(list, Collections.emptyList())));
    }

    public long e() {
        long j6;
        long j7;
        int i6 = this.f3356d;
        if (i6 > 0) {
            j6 = (((long) i6) + ((long) this.f3355c)) / 2;
            j7 = 1;
        } else {
            int i7 = this.f3353a;
            j6 = ((((i7 != this.f3354b || i7 <= 0) ? 4096L : i7) * ((long) this.f3359g)) * ((long) this.f3360h)) / 8;
            j7 = 64;
        }
        return j6 + j7;
    }

    public long g() {
        long j6 = this.f3362j;
        if (j6 == 0) {
            return -9223372036854775807L;
        }
        return (j6 * 1000000) / ((long) this.f3357e);
    }

    public com.google.android.exoplayer2.s0 h(byte[] bArr, n1.a aVar) {
        bArr[4] = -128;
        int i6 = this.f3356d;
        if (i6 <= 0) {
            i6 = -1;
        }
        return new s0.b().e0("audio/flac").W(i6).H(this.f3359g).f0(this.f3357e).T(Collections.singletonList(bArr)).X(i(aVar)).E();
    }

    public n1.a i(n1.a aVar) {
        n1.a aVar2 = this.f3364l;
        return aVar2 == null ? aVar : aVar2.f(aVar);
    }

    public long j(long j6) {
        return com.google.android.exoplayer2.util.s0.s((j6 * ((long) this.f3357e)) / 1000000, 0L, this.f3362j - 1);
    }

    public s(byte[] bArr, int i6) {
        com.google.android.exoplayer2.util.x xVar = new com.google.android.exoplayer2.util.x(bArr);
        xVar.p(i6 * 8);
        this.f3353a = xVar.h(16);
        this.f3354b = xVar.h(16);
        this.f3355c = xVar.h(24);
        this.f3356d = xVar.h(24);
        int iH = xVar.h(20);
        this.f3357e = iH;
        this.f3358f = k(iH);
        this.f3359g = xVar.h(3) + 1;
        int iH2 = xVar.h(5) + 1;
        this.f3360h = iH2;
        this.f3361i = f(iH2);
        this.f3362j = xVar.j(36);
        this.f3363k = null;
        this.f3364l = null;
    }
}
