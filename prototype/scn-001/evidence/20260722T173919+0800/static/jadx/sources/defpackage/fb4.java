package defpackage;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class fb4 implements ns0 {
    public static final ts0 h = new ts0() { // from class: eb4
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return fb4.g();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ps0 f20752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cz3 f20753b;
    private b e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20754c = 0;
    private long d = -1;
    private int f = -1;
    private long g = -1;

    private static final class a implements b {
        private static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        private static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 157, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 209, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, 307, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, TTAdConstant.INTERACTION_TYPE_CODE, 449, 494, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 598, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ps0 f20755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final cz3 f20756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gb4 f20757c;
        private final int d;
        private final byte[] e;
        private final cq2 f;
        private final int g;
        private final v0 h;
        private int i;
        private long j;
        private int k;
        private long l;

        public a(ps0 ps0Var, cz3 cz3Var, gb4 gb4Var) throws ParserException {
            this.f20755a = ps0Var;
            this.f20756b = cz3Var;
            this.f20757c = gb4Var;
            int iMax = Math.max(1, gb4Var.f21518c / 10);
            this.g = iMax;
            cq2 cq2Var = new cq2(gb4Var.g);
            cq2Var.x();
            int iX = cq2Var.x();
            this.d = iX;
            int i = gb4Var.f21517b;
            int i2 = (((gb4Var.e - (i * 4)) * 8) / (gb4Var.f * i)) + 1;
            if (iX == i2) {
                int iL = p54.l(iMax, iX);
                this.e = new byte[gb4Var.e * iL];
                this.f = new cq2(iL * h(iX, i));
                int i3 = ((gb4Var.f21518c * gb4Var.e) * 8) / iX;
                this.h = new v0.b().g0("audio/raw").I(i3).b0(i3).Y(h(iMax, i)).J(gb4Var.f21517b).h0(gb4Var.f21518c).a0(2).G();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected frames per block: " + i2 + "; got: " + iX, null);
        }

        private void d(byte[] bArr, int i, cq2 cq2Var) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f20757c.f21517b; i3++) {
                    e(bArr, i2, i3, cq2Var.e());
                }
            }
            int iG = g(this.d * i);
            cq2Var.S(0);
            cq2Var.R(iG);
        }

        private void e(byte[] bArr, int i, int i2, byte[] bArr2) {
            gb4 gb4Var = this.f20757c;
            int i3 = gb4Var.e;
            int i4 = gb4Var.f21517b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int iQ = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int iMin = Math.min(bArr[i5 + 2] & 255, 88);
            int i8 = n[iMin];
            int i9 = ((i * this.d * i4) + i2) * 2;
            bArr2[i9] = (byte) (iQ & 255);
            bArr2[i9 + 1] = (byte) (iQ >> 8);
            for (int i10 = 0; i10 < i7 * 2; i10++) {
                int i11 = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)] & 255;
                int i12 = i10 % 2 == 0 ? i11 & 15 : i11 >> 4;
                int i13 = ((((i12 & 7) * 2) + 1) * i8) >> 3;
                if ((i12 & 8) != 0) {
                    i13 = -i13;
                }
                iQ = p54.q(iQ + i13, -32768, 32767);
                i9 += i4 * 2;
                bArr2[i9] = (byte) (iQ & 255);
                bArr2[i9 + 1] = (byte) (iQ >> 8);
                int i14 = iMin + m[i12];
                int[] iArr = n;
                iMin = p54.q(i14, 0, iArr.length - 1);
                i8 = iArr[iMin];
            }
        }

        private int f(int i) {
            return i / (this.f20757c.f21517b * 2);
        }

        private int g(int i) {
            return h(i, this.f20757c.f21517b);
        }

        private static int h(int i, int i2) {
            return i * 2 * i2;
        }

        private void i(int i) {
            long jR0 = this.j + p54.R0(this.l, C.MICROS_PER_SECOND, this.f20757c.f21518c);
            int iG = g(i);
            this.f20756b.b(jR0, 1, iG, this.k - iG, null);
            this.l += (long) i;
            this.k -= iG;
        }

        @Override // fb4.b
        public void a(int i, long j) {
            this.f20755a.p(new ib4(this.f20757c, this.d, i, j));
            this.f20756b.d(this.h);
        }

        @Override // fb4.b
        public void b(long j) {
            this.i = 0;
            this.j = j;
            this.k = 0;
            this.l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please report as a decompilation issue!!! */
        @Override // fb4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean c(defpackage.os0 r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.g
                int r1 = r6.k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.d
                int r0 = defpackage.p54.l(r0, r1)
                gb4 r1 = r6.f20757c
                int r1 = r1.e
                int r0 = r0 * r1
                r1 = 0
                r3 = 1
                int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                if (r1 != 0) goto L3f
                int r2 = r6.i
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.e
                int r5 = r6.i
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.i
                int r4 = r4 + r2
                r6.i = r4
                goto L1f
            L3f:
                int r7 = r6.i
                gb4 r8 = r6.f20757c
                int r8 = r8.e
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.e
                cq2 r9 = r6.f
                r6.d(r8, r7, r9)
                int r8 = r6.i
                gb4 r9 = r6.f20757c
                int r9 = r9.e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.i = r8
                cq2 r7 = r6.f
                int r7 = r7.g()
                cz3 r8 = r6.f20756b
                cq2 r9 = r6.f
                r8.a(r9, r7)
                int r8 = r6.k
                int r8 = r8 + r7
                r6.k = r8
                int r7 = r6.f(r8)
                int r8 = r6.g
                if (r7 < r8) goto L77
                r6.i(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L84
                r6.i(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: fb4.a.c(os0, long):boolean");
        }
    }

    private interface b {
        void a(int i, long j) throws ParserException;

        void b(long j);

        boolean c(os0 os0Var, long j) throws IOException;
    }

    private static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ps0 f20758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final cz3 f20759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gb4 f20760c;
        private final v0 d;
        private final int e;
        private long f;
        private int g;
        private long h;

        public c(ps0 ps0Var, cz3 cz3Var, gb4 gb4Var, String str, int i) throws ParserException {
            this.f20758a = ps0Var;
            this.f20759b = cz3Var;
            this.f20760c = gb4Var;
            int i2 = (gb4Var.f21517b * gb4Var.f) / 8;
            if (gb4Var.e == i2) {
                int i3 = gb4Var.f21518c;
                int i4 = i3 * i2 * 8;
                int iMax = Math.max(i2, (i3 * i2) / 10);
                this.e = iMax;
                this.d = new v0.b().g0(str).I(i4).b0(i4).Y(iMax).J(gb4Var.f21517b).h0(gb4Var.f21518c).a0(i).G();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected block size: " + i2 + "; got: " + gb4Var.e, null);
        }

        @Override // fb4.b
        public void a(int i, long j) {
            this.f20758a.p(new ib4(this.f20760c, 1, i, j));
            this.f20759b.d(this.d);
        }

        @Override // fb4.b
        public void b(long j) {
            this.f = j;
            this.g = 0;
            this.h = 0L;
        }

        @Override // fb4.b
        public boolean c(os0 os0Var, long j) throws IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
                int iE = this.f20759b.e(os0Var, (int) Math.min(i2 - i, j2), true);
                if (iE == -1) {
                    j2 = 0;
                } else {
                    this.g += iE;
                    j2 -= (long) iE;
                }
            }
            int i3 = this.f20760c.e;
            int i4 = this.g / i3;
            if (i4 > 0) {
                long jR0 = this.f + p54.R0(this.h, C.MICROS_PER_SECOND, r1.f21518c);
                int i5 = i4 * i3;
                int i6 = this.g - i5;
                this.f20759b.b(jR0, 1, i5, i6, null);
                this.h += (long) i4;
                this.g = i6;
            }
            return j2 <= 0;
        }
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void f() {
        mf.i(this.f20753b);
        p54.j(this.f20752a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] g() {
        return new ns0[]{new fb4()};
    }

    private void h(os0 os0Var) throws IOException {
        mf.g(os0Var.getPosition() == 0);
        int i = this.f;
        if (i != -1) {
            os0Var.m(i);
            this.f20754c = 4;
        } else {
            if (!hb4.a(os0Var)) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            os0Var.m((int) (os0Var.i() - os0Var.getPosition()));
            this.f20754c = 1;
        }
    }

    @RequiresNonNull({"extractorOutput", "trackOutput"})
    private void i(os0 os0Var) throws IOException {
        gb4 gb4VarB = hb4.b(os0Var);
        int i = gb4VarB.f21516a;
        if (i == 17) {
            this.e = new a(this.f20752a, this.f20753b, gb4VarB);
        } else if (i == 6) {
            this.e = new c(this.f20752a, this.f20753b, gb4VarB, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.e = new c(this.f20752a, this.f20753b, gb4VarB, "audio/g711-mlaw", -1);
        } else {
            int iA = jb4.a(i, gb4VarB.f);
            if (iA == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Unsupported WAV format type: " + gb4VarB.f21516a);
            }
            this.e = new c(this.f20752a, this.f20753b, gb4VarB, "audio/raw", iA);
        }
        this.f20754c = 3;
    }

    private void j(os0 os0Var) throws IOException {
        this.d = hb4.c(os0Var);
        this.f20754c = 2;
    }

    private int k(os0 os0Var) throws IOException {
        mf.g(this.g != -1);
        return ((b) mf.e(this.e)).c(os0Var, this.g - os0Var.getPosition()) ? -1 : 0;
    }

    private void l(os0 os0Var) throws IOException {
        Pair<Long, Long> pairE = hb4.e(os0Var);
        this.f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j = this.d;
        if (j != -1 && jLongValue == KeyboardMap.kValueMask) {
            jLongValue = j;
        }
        this.g = ((long) this.f) + jLongValue;
        long length = os0Var.getLength();
        if (length != -1 && this.g > length) {
            yy1.i("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
            this.g = length;
        }
        ((b) mf.e(this.e)).a(this.f, this.g);
        this.f20754c = 4;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.f20754c = j == 0 ? 0 : 4;
        b bVar = this.e;
        if (bVar != null) {
            bVar.b(j2);
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f20752a = ps0Var;
        this.f20753b = ps0Var.f(0, 1);
        ps0Var.s();
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        f();
        int i = this.f20754c;
        if (i == 0) {
            h(os0Var);
            return 0;
        }
        if (i == 1) {
            j(os0Var);
            return 0;
        }
        if (i == 2) {
            i(os0Var);
            return 0;
        }
        if (i == 3) {
            l(os0Var);
            return 0;
        }
        if (i == 4) {
            return k(os0Var);
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return hb4.a(os0Var);
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
