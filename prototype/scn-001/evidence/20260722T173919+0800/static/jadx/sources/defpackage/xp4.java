package defpackage;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes4.dex */
public class xp4 implements up4 {
    public static final long[] o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27835c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f27833a = new byte[8];
    public long[] m = new long[80];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27834b = 0;

    public xp4() {
        l();
    }

    public int a(byte[] bArr, int i) {
        d();
        long j = this.f27835c << 3;
        long j2 = this.d;
        e((byte) -128);
        while (this.f27834b != 0) {
            e((byte) 0);
        }
        if (this.n > 14) {
            i();
        }
        long[] jArr = this.m;
        jArr[14] = j2;
        jArr[15] = j;
        i();
        zw4.c(this.e, bArr, i);
        zw4.c(this.f, bArr, i + 8);
        zw4.c(this.g, bArr, i + 16);
        zw4.c(this.h, bArr, i + 24);
        zw4.c(this.i, bArr, i + 32);
        zw4.c(this.j, bArr, i + 40);
        zw4.c(this.k, bArr, i + 48);
        zw4.c(this.l, bArr, i + 56);
        l();
        return 64;
    }

    public final long b(long j) {
        return (j >>> 7) ^ (((j << 63) | (j >>> 1)) ^ ((j << 56) | (j >>> 8)));
    }

    public final long c(long j, long j2, long j3) {
        return ((~j) & j3) ^ (j2 & j);
    }

    public final void d() {
        long j = this.f27835c;
        if (j > 2305843009213693951L) {
            this.d += j >>> 61;
            this.f27835c = j & 2305843009213693951L;
        }
    }

    public void e(byte b2) {
        byte[] bArr = this.f27833a;
        int i = this.f27834b;
        int i2 = i + 1;
        this.f27834b = i2;
        bArr[i] = b2;
        if (i2 == bArr.length) {
            j(bArr, 0);
            this.f27834b = 0;
        }
        this.f27835c++;
    }

    public void f(byte[] bArr, int i, int i2) {
        while (this.f27834b != 0 && i2 > 0) {
            e(bArr[i]);
            i++;
            i2--;
        }
        while (i2 > this.f27833a.length) {
            j(bArr, i);
            byte[] bArr2 = this.f27833a;
            i += bArr2.length;
            i2 -= bArr2.length;
            this.f27835c += (long) bArr2.length;
        }
        while (i2 > 0) {
            e(bArr[i]);
            i++;
            i2--;
        }
    }

    public final long g(long j) {
        return (j >>> 6) ^ (((j << 45) | (j >>> 19)) ^ ((j << 3) | (j >>> 61)));
    }

    public final long h(long j, long j2, long j3) {
        return ((j & j3) ^ (j & j2)) ^ (j2 & j3);
    }

    public void i() {
        d();
        for (int i = 16; i <= 79; i++) {
            long[] jArr = this.m;
            long jG = g(jArr[i - 2]);
            long[] jArr2 = this.m;
            jArr[i] = b(jArr2[i - 15]) + jG + jArr2[i - 7] + this.m[i - 16];
        }
        long j = this.e;
        long j2 = this.f;
        long j3 = this.g;
        long j4 = this.h;
        long j5 = this.i;
        long j6 = this.j;
        long j7 = this.k;
        long j8 = j6;
        long j9 = j4;
        int i2 = 0;
        long j10 = j2;
        long j11 = j3;
        long j12 = j5;
        int i3 = 0;
        long j13 = this.l;
        long j14 = j;
        long j15 = j7;
        while (i3 < 10) {
            long j16 = j12;
            long jM = m(j12) + c(j12, j8, j15);
            long[] jArr3 = o;
            int i4 = i2 + 1;
            long j17 = jM + jArr3[i2] + this.m[i2] + j13;
            long j18 = j9 + j17;
            long jK = k(j14) + h(j14, j10, j11) + j17;
            int i5 = i4 + 1;
            long jM2 = m(j18) + c(j18, j16, j8) + jArr3[i4] + this.m[i4] + j15;
            long j19 = j11 + jM2;
            long j20 = j14;
            long jK2 = k(jK) + h(jK, j14, j10) + jM2;
            int i6 = i5 + 1;
            long jM3 = m(j19) + c(j19, j18, j16) + jArr3[i5] + this.m[i5] + j8;
            long j21 = j10 + jM3;
            long jK3 = k(jK2) + h(jK2, jK, j20) + jM3;
            int i7 = i6 + 1;
            long jM4 = m(j21) + c(j21, j19, j18) + jArr3[i6] + this.m[i6] + j16;
            long j22 = j20 + jM4;
            long jK4 = k(jK3) + h(jK3, jK2, jK) + jM4;
            int i8 = i7 + 1;
            long jM5 = m(j22) + c(j22, j21, j19) + jArr3[i7] + this.m[i7] + j18;
            long j23 = jK + jM5;
            long jK5 = k(jK4) + h(jK4, jK3, jK2) + jM5;
            int i9 = i8 + 1;
            long jM6 = m(j23) + c(j23, j22, j21) + jArr3[i8] + this.m[i8] + j19;
            long j24 = jK2 + jM6;
            long jK6 = k(jK5) + h(jK5, jK4, jK3) + jM6;
            int i10 = i9 + 1;
            long jM7 = m(j24) + c(j24, j23, j22) + jArr3[i9] + this.m[i9] + j21;
            long j25 = jK3 + jM7;
            long jK7 = k(jK6) + h(jK6, jK5, jK4) + jM7;
            long jM8 = m(j25) + c(j25, j24, j23) + jArr3[i10] + this.m[i10] + j22;
            long j26 = jK4 + jM8;
            long jK8 = k(jK7) + h(jK7, jK6, jK5) + jM8;
            i3++;
            j11 = jK6;
            i2 = i10 + 1;
            j12 = j26;
            j15 = j24;
            j8 = j25;
            j9 = jK5;
            j13 = j23;
            j10 = jK7;
            j14 = jK8;
        }
        this.e += j14;
        this.f += j10;
        this.g += j11;
        this.h += j9;
        this.i += j12;
        this.j += j8;
        this.k += j15;
        this.l += j13;
        this.n = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            this.m[i11] = 0;
        }
    }

    public void j(byte[] bArr, int i) {
        long[] jArr = this.m;
        int i2 = this.n;
        int iA = zw4.a(bArr, i);
        int iA2 = zw4.a(bArr, i + 4);
        jArr[i2] = (((long) iA2) & KeyboardMap.kValueMask) | ((((long) iA) & KeyboardMap.kValueMask) << 32);
        int i3 = this.n + 1;
        this.n = i3;
        if (i3 == 16) {
            i();
        }
    }

    public final long k(long j) {
        return ((j >>> 39) | (j << 25)) ^ (((j << 36) | (j >>> 28)) ^ ((j << 30) | (j >>> 34)));
    }

    public void l() {
        this.f27835c = 0L;
        this.d = 0L;
        int i = 0;
        this.f27834b = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f27833a;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = 0;
            i2++;
        }
        this.n = 0;
        while (true) {
            long[] jArr = this.m;
            if (i == jArr.length) {
                this.e = 7640891576956012808L;
                this.f = -4942790177534073029L;
                this.g = 4354685564936845355L;
                this.h = -6534734903238641935L;
                this.i = 5840696475078001361L;
                this.j = -7276294671716946913L;
                this.k = 2270897969802886507L;
                this.l = 6620516959819538809L;
                return;
            }
            jArr[i] = 0;
            i++;
        }
    }

    public final long m(long j) {
        return ((j >>> 41) | (j << 23)) ^ (((j << 50) | (j >>> 14)) ^ ((j << 46) | (j >>> 18)));
    }
}
