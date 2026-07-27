package defpackage;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.facebook.stetho.dumpapp.Framer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.umeng.analytics.pro.ei;
import defpackage.cz3;
import defpackage.n;
import defpackage.sd3;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class u12 implements ns0 {
    public static final ts0 c0 = new ts0() { // from class: t12
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return u12.A();
        }
    };
    private static final byte[] d0 = {Framer.STDOUT_FRAME_PREFIX, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] e0 = p54.n0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] f0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] g0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID h0 = new UUID(72057594037932032L, -9223371306706625679L);
    private static final Map<String, Integer> i0;
    private long A;
    private long B;

    @Nullable
    private xz1 C;

    @Nullable
    private xz1 D;
    private boolean E;
    private boolean F;
    private int G;
    private long H;
    private long I;
    private int J;
    private int K;
    private int[] L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private long R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private int Y;
    private byte Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final in0 f26659a;
    private boolean a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i64 f26660b;
    private ps0 b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f26661c;
    private final boolean d;
    private final cq2 e;
    private final cq2 f;
    private final cq2 g;
    private final cq2 h;
    private final cq2 i;
    private final cq2 j;
    private final cq2 k;
    private final cq2 l;
    private final cq2 m;
    private final cq2 n;
    private ByteBuffer o;
    private long p;
    private long q;
    private long r;
    private long s;
    private long t;

    @Nullable
    private c u;
    private boolean v;
    private int w;
    private long x;
    private boolean y;
    private long z;

    private final class b implements hn0 {
        private b() {
        }

        @Override // defpackage.hn0
        public void a(int i) throws ParserException {
            u12.this.o(i);
        }

        @Override // defpackage.hn0
        public void b(int i, double d) throws ParserException {
            u12.this.r(i, d);
        }

        @Override // defpackage.hn0
        public void c(int i, int i2, os0 os0Var) throws IOException {
            u12.this.l(i, i2, os0Var);
        }

        @Override // defpackage.hn0
        public void d(int i, long j) throws ParserException {
            u12.this.x(i, j);
        }

        @Override // defpackage.hn0
        public int e(int i) {
            return u12.this.u(i);
        }

        @Override // defpackage.hn0
        public boolean f(int i) {
            return u12.this.z(i);
        }

        @Override // defpackage.hn0
        public void g(int i, String str) throws ParserException {
            u12.this.H(i, str);
        }

        @Override // defpackage.hn0
        public void h(int i, long j, long j2) throws ParserException {
            u12.this.G(i, j, j2);
        }
    }

    protected static final class c {
        public byte[] N;
        public w04 T;
        public boolean U;
        public cz3 X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f26663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f26664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26665c;
        public int d;
        public int e;
        public int f;
        private int g;
        public boolean h;
        public byte[] i;
        public cz3.a j;
        public byte[] k;
        public DrmInitData l;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = 0;
        public int r = -1;
        public float s = 0.0f;
        public float t = 0.0f;
        public float u = 0.0f;
        public byte[] v = null;
        public int w = -1;
        public boolean x = false;
        public int y = -1;
        public int z = -1;
        public int A = -1;
        public int B = 1000;
        public int C = 200;
        public float D = -1.0f;
        public float E = -1.0f;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public int O = 1;
        public int P = -1;
        public int Q = 8000;
        public long R = 0;
        public long S = 0;
        public boolean V = true;
        private String W = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull({"output"})
        public void f() {
            mf.e(this.X);
        }

        @EnsuresNonNull({"codecPrivate"})
        private byte[] g(String str) throws ParserException {
            byte[] bArr = this.k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        @Nullable
        private byte[] h() {
            if (this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.L + 0.5f));
            byteBufferOrder.putShort((short) (this.M + 0.5f));
            byteBufferOrder.putShort((short) this.B);
            byteBufferOrder.putShort((short) this.C);
            return bArr;
        }

        private static Pair<String, List<byte[]>> k(cq2 cq2Var) throws ParserException {
            try {
                cq2Var.T(16);
                long jV = cq2Var.v();
                if (jV == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jV == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jV != 826496599) {
                    yy1.i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrE = cq2Var.e();
                for (int iF = cq2Var.f() + 20; iF < bArrE.length - 4; iF++) {
                    if (bArrE[iF] == 0 && bArrE[iF + 1] == 0 && bArrE[iF + 2] == 1 && bArrE[iF + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrE, iF, bArrE.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(cq2 cq2Var) throws ParserException {
            try {
                int iX = cq2Var.x();
                if (iX == 1) {
                    return true;
                }
                if (iX != 65534) {
                    return false;
                }
                cq2Var.S(24);
                if (cq2Var.y() == u12.h0.getMostSignificantBits()) {
                    if (cq2Var.y() == u12.h0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> m(byte[] bArr) throws ParserException {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i3 = 1;
                int i4 = 0;
                while (true) {
                    i = bArr[i3];
                    if ((i & 255) != 255) {
                        break;
                    }
                    i4 += 255;
                    i3++;
                }
                int i5 = i3 + 1;
                int i6 = i4 + (i & 255);
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + (i2 & 255);
                if (bArr[i8] != 1) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i10 = i8 + i6;
                if (bArr[i10] != 3) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i11 = i10 + i9;
                if (bArr[i11] != 5) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i11];
                System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z) {
            return "A_OPUS".equals(this.f26664b) ? z : this.f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:200:0x0427  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x0442  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0444  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0451  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x0463  */
        /* JADX WARN: Removed duplicated region for block: B:276:0x056f  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
        @EnsuresNonNull({"this.output"})
        @RequiresNonNull({"codecId"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void i(ps0 ps0Var, int i) throws ParserException {
            byte b2;
            List<byte[]> listSingletonList;
            int iC0;
            String str;
            int i2;
            int i3;
            List<byte[]> list;
            String str2;
            String str3;
            v0.b bVar;
            int i4;
            int iIntValue;
            int i5;
            lk0 lk0VarA;
            String str4 = this.f26664b;
            str4.hashCode();
            switch (str4.hashCode()) {
                case -2095576542:
                    b2 = !str4.equals("V_MPEG4/ISO/AP") ? (byte) -1 : (byte) 0;
                    break;
                case -2095575984:
                    if (str4.equals("V_MPEG4/ISO/SP")) {
                        b2 = 1;
                        break;
                    }
                    break;
                case -1985379776:
                    if (str4.equals("A_MS/ACM")) {
                        b2 = 2;
                        break;
                    }
                    break;
                case -1784763192:
                    if (str4.equals("A_TRUEHD")) {
                        b2 = 3;
                        break;
                    }
                    break;
                case -1730367663:
                    if (str4.equals("A_VORBIS")) {
                        b2 = 4;
                        break;
                    }
                    break;
                case -1482641358:
                    if (str4.equals("A_MPEG/L2")) {
                        b2 = 5;
                        break;
                    }
                    break;
                case -1482641357:
                    if (str4.equals("A_MPEG/L3")) {
                        b2 = 6;
                        break;
                    }
                    break;
                case -1373388978:
                    if (str4.equals("V_MS/VFW/FOURCC")) {
                        b2 = 7;
                        break;
                    }
                    break;
                case -933872740:
                    if (str4.equals("S_DVBSUB")) {
                        b2 = 8;
                        break;
                    }
                    break;
                case -538363189:
                    if (str4.equals("V_MPEG4/ISO/ASP")) {
                        b2 = 9;
                        break;
                    }
                    break;
                case -538363109:
                    if (str4.equals("V_MPEG4/ISO/AVC")) {
                        b2 = 10;
                        break;
                    }
                    break;
                case -425012669:
                    if (str4.equals("S_VOBSUB")) {
                        b2 = 11;
                        break;
                    }
                    break;
                case -356037306:
                    if (str4.equals("A_DTS/LOSSLESS")) {
                        b2 = 12;
                        break;
                    }
                    break;
                case 62923557:
                    if (str4.equals("A_AAC")) {
                        b2 = ei.k;
                        break;
                    }
                    break;
                case 62923603:
                    if (str4.equals("A_AC3")) {
                        b2 = ei.l;
                        break;
                    }
                    break;
                case 62927045:
                    if (str4.equals("A_DTS")) {
                        b2 = ei.m;
                        break;
                    }
                    break;
                case 82318131:
                    if (str4.equals("V_AV1")) {
                        b2 = 16;
                        break;
                    }
                    break;
                case 82338133:
                    if (str4.equals("V_VP8")) {
                        b2 = 17;
                        break;
                    }
                    break;
                case 82338134:
                    if (str4.equals("V_VP9")) {
                        b2 = 18;
                        break;
                    }
                    break;
                case 99146302:
                    if (str4.equals("S_HDMV/PGS")) {
                        b2 = 19;
                        break;
                    }
                    break;
                case 444813526:
                    if (str4.equals("V_THEORA")) {
                        b2 = 20;
                        break;
                    }
                    break;
                case 542569478:
                    if (str4.equals("A_DTS/EXPRESS")) {
                        b2 = 21;
                        break;
                    }
                    break;
                case 635596514:
                    if (str4.equals("A_PCM/FLOAT/IEEE")) {
                        b2 = 22;
                        break;
                    }
                    break;
                case 725948237:
                    if (str4.equals("A_PCM/INT/BIG")) {
                        b2 = 23;
                        break;
                    }
                    break;
                case 725957860:
                    if (str4.equals("A_PCM/INT/LIT")) {
                        b2 = 24;
                        break;
                    }
                    break;
                case 738597099:
                    if (str4.equals("S_TEXT/ASS")) {
                        b2 = 25;
                        break;
                    }
                    break;
                case 855502857:
                    if (str4.equals("V_MPEGH/ISO/HEVC")) {
                        b2 = 26;
                        break;
                    }
                    break;
                case 1045209816:
                    if (str4.equals("S_TEXT/WEBVTT")) {
                        b2 = 27;
                        break;
                    }
                    break;
                case 1422270023:
                    if (str4.equals("S_TEXT/UTF8")) {
                        b2 = 28;
                        break;
                    }
                    break;
                case 1809237540:
                    if (str4.equals("V_MPEG2")) {
                        b2 = 29;
                        break;
                    }
                    break;
                case 1950749482:
                    if (str4.equals("A_EAC3")) {
                        b2 = 30;
                        break;
                    }
                    break;
                case 1950789798:
                    if (str4.equals("A_FLAC")) {
                        b2 = 31;
                        break;
                    }
                    break;
                case 1951062397:
                    if (str4.equals("A_OPUS")) {
                        b2 = 32;
                        break;
                    }
                    break;
            }
            String str5 = "audio/raw";
            switch (b2) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null && (lk0VarA = lk0.a(new cq2(this.N))) != null) {
                        str = lk0VarA.f23938c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    int i6 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                        bVar.J(this.O).h0(this.Q).a0(i2);
                        i4 = 1;
                    } else if (eb2.s(str3)) {
                        if (this.q == 0) {
                            int i7 = this.o;
                            iIntValue = -1;
                            if (i7 == -1) {
                                i7 = this.m;
                            }
                            this.o = i7;
                            int i8 = this.p;
                            if (i8 == -1) {
                                i8 = this.n;
                            }
                            this.p = i8;
                        } else {
                            iIntValue = -1;
                        }
                        float f = (this.o == iIntValue || (i5 = this.p) == iIntValue) ? -1.0f : (this.n * r2) / (this.m * i5);
                        ry ryVar = this.x ? new ry(this.y, this.A, this.z, h()) : null;
                        if (this.f26663a != null && u12.i0.containsKey(this.f26663a)) {
                            iIntValue = ((Integer) u12.i0.get(this.f26663a)).intValue();
                        }
                        if (this.r == 0 && Float.compare(this.s, 0.0f) == 0 && Float.compare(this.t, 0.0f) == 0) {
                            if (Float.compare(this.u, 0.0f) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.t, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.t, -180.0f) == 0 || Float.compare(this.t, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.t, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        bVar.n0(this.m).S(this.n).c0(f).f0(iIntValue).d0(this.v).j0(this.w).L(ryVar);
                        i4 = 2;
                    } else {
                        if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                        }
                        i4 = 3;
                    }
                    if (this.f26663a != null && !u12.i0.containsKey(this.f26663a)) {
                        bVar.W(this.f26663a);
                    }
                    v0 v0VarG = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF;
                    cz3VarF.d(v0VarG);
                    return;
                case 2:
                    if (l(new cq2(g(this.f26664b)))) {
                        iC0 = p54.c0(this.P);
                        if (iC0 == 0) {
                            yy1.i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.P + ". Setting mimeType to audio/x-unknown");
                        }
                        i2 = iC0;
                        listSingletonList = null;
                        str = null;
                        i3 = -1;
                        if (this.N != null) {
                            str = lk0VarA.f23938c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        int i62 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                        bVar = new v0.b();
                        if (eb2.o(str3)) {
                        }
                        if (this.f26663a != null) {
                            bVar.W(this.f26663a);
                        }
                        v0 v0VarG2 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62).V(listSingletonList).K(str).O(this.l).G();
                        cz3 cz3VarF2 = ps0Var.f(this.f26665c, i4);
                        this.X = cz3VarF2;
                        cz3VarF2.d(v0VarG2);
                        return;
                    }
                    yy1.i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22;
                    cz3VarF22.d(v0VarG22);
                    return;
                case 3:
                    this.T = new w04();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222;
                    cz3VarF222.d(v0VarG222);
                    return;
                case 4:
                    listSingletonList = m(g(this.f26664b));
                    str5 = "audio/vorbis";
                    str = null;
                    i2 = -1;
                    i3 = 8192;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222;
                    cz3VarF2222.d(v0VarG2222);
                    return;
                case 5:
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = 4096;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222;
                    cz3VarF22222.d(v0VarG22222);
                    return;
                case 6:
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = 4096;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222;
                    cz3VarF222222.d(v0VarG222222);
                    return;
                case 7:
                    Pair<String, List<byte[]>> pairK = k(new cq2(g(this.f26664b)));
                    str5 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222;
                    cz3VarF2222222.d(v0VarG2222222);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(g(this.f26664b), 0, bArr2, 0, 4);
                    listSingletonList = ImmutableList.of(bArr2);
                    str5 = "application/dvbsubs";
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222;
                    cz3VarF22222222.d(v0VarG22222222);
                    return;
                case 10:
                    hj hjVarB = hj.b(new cq2(g(this.f26664b)));
                    list = hjVarB.f21907a;
                    this.Y = hjVarB.f21908b;
                    str2 = hjVarB.f;
                    str5 = "video/avc";
                    i2 = -1;
                    i3 = -1;
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222;
                    cz3VarF222222222.d(v0VarG222222222);
                    return;
                case 11:
                    listSingletonList = ImmutableList.of(g(this.f26664b));
                    str = null;
                    str5 = "application/vobsub";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222;
                    cz3VarF2222222222.d(v0VarG2222222222);
                    return;
                case 12:
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222;
                    cz3VarF22222222222.d(v0VarG22222222222);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(g(this.f26664b));
                    n.b bVarF = n.f(this.k);
                    this.Q = bVarF.f24449a;
                    this.O = bVarF.f24450b;
                    str = bVarF.f24451c;
                    str5 = "audio/mp4a-latm";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222;
                    cz3VarF222222222222.d(v0VarG222222222222);
                    return;
                case 14:
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222;
                    cz3VarF2222222222222.d(v0VarG2222222222222);
                    return;
                case 15:
                case 21:
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222222;
                    cz3VarF22222222222222.d(v0VarG22222222222222);
                    return;
                case 16:
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222;
                    cz3VarF222222222222222.d(v0VarG222222222222222);
                    return;
                case 17:
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222;
                    cz3VarF2222222222222222.d(v0VarG2222222222222222);
                    return;
                case 18:
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222222222;
                    cz3VarF22222222222222222.d(v0VarG22222222222222222);
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str5 = "application/pgs";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222222;
                    cz3VarF222222222222222222.d(v0VarG222222222222222222);
                    return;
                case 20:
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222222;
                    cz3VarF2222222222222222222.d(v0VarG2222222222222222222);
                    return;
                case 22:
                    if (this.P == 32) {
                        listSingletonList = null;
                        str = null;
                        i2 = 4;
                        i3 = -1;
                        if (this.N != null) {
                        }
                        str3 = str5;
                        int i622222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                        bVar = new v0.b();
                        if (eb2.o(str3)) {
                        }
                        if (this.f26663a != null) {
                        }
                        v0 v0VarG22222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                        cz3 cz3VarF22222222222222222222 = ps0Var.f(this.f26665c, i4);
                        this.X = cz3VarF22222222222222222222;
                        cz3VarF22222222222222222222.d(v0VarG22222222222222222222);
                        return;
                    }
                    yy1.i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.P + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222222222;
                    cz3VarF222222222222222222222.d(v0VarG222222222222222222222);
                    return;
                case 23:
                    int i9 = this.P;
                    if (i9 == 8) {
                        listSingletonList = null;
                        str = null;
                        i2 = 3;
                    } else if (i9 == 16) {
                        listSingletonList = null;
                        str = null;
                        i2 = 268435456;
                    } else {
                        yy1.i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.P + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i2 = -1;
                    }
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222222222;
                    cz3VarF2222222222222222222222.d(v0VarG2222222222222222222222);
                    return;
                case 24:
                    iC0 = p54.c0(this.P);
                    if (iC0 == 0) {
                        yy1.i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.P + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i2 = -1;
                        i3 = -1;
                        if (this.N != null) {
                        }
                        str3 = str5;
                        int i622222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                        bVar = new v0.b();
                        if (eb2.o(str3)) {
                        }
                        if (this.f26663a != null) {
                        }
                        v0 v0VarG22222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                        cz3 cz3VarF22222222222222222222222 = ps0Var.f(this.f26665c, i4);
                        this.X = cz3VarF22222222222222222222222;
                        cz3VarF22222222222222222222222.d(v0VarG22222222222222222222222);
                        return;
                    }
                    i2 = iC0;
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222222222222;
                    cz3VarF222222222222222222222222.d(v0VarG222222222222222222222222);
                    return;
                case 25:
                    listSingletonList = ImmutableList.of(u12.e0, g(this.f26664b));
                    str = null;
                    str5 = "text/x-ssa";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222222222222;
                    cz3VarF2222222222222222222222222.d(v0VarG2222222222222222222222222);
                    return;
                case 26:
                    hd1 hd1VarA = hd1.a(new cq2(g(this.f26664b)));
                    list = hd1VarA.f21826a;
                    this.Y = hd1VarA.f21827b;
                    str2 = hd1VarA.f;
                    str5 = "video/hevc";
                    i2 = -1;
                    i3 = -1;
                    List<byte[]> list22 = list;
                    str = str2;
                    listSingletonList = list22;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222222222222222222;
                    cz3VarF22222222222222222222222222.d(v0VarG22222222222222222222222222);
                    return;
                case 27:
                    listSingletonList = null;
                    str = null;
                    str5 = "text/vtt";
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222222222222222;
                    cz3VarF222222222222222222222222222.d(v0VarG222222222222222222222222222);
                    return;
                case 28:
                    str5 = "application/x-subrip";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222222222222222;
                    cz3VarF2222222222222222222222222222.d(v0VarG2222222222222222222222222222);
                    return;
                case 29:
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222222222222222222222;
                    cz3VarF22222222222222222222222222222.d(v0VarG22222222222222222222222222222);
                    return;
                case 30:
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i6222222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG222222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i6222222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF222222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF222222222222222222222222222222;
                    cz3VarF222222222222222222222222222222.d(v0VarG222222222222222222222222222222);
                    return;
                case 31:
                    listSingletonList = Collections.singletonList(g(this.f26664b));
                    str5 = "audio/flac";
                    str = null;
                    i2 = -1;
                    i3 = -1;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i62222222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG2222222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i62222222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF2222222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF2222222222222222222222222222222;
                    cz3VarF2222222222222222222222222222222.d(v0VarG2222222222222222222222222222222);
                    return;
                case 32:
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(g(this.f26664b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.R).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.S).array());
                    str5 = "audio/opus";
                    str = null;
                    i2 = -1;
                    i3 = 5760;
                    if (this.N != null) {
                    }
                    str3 = str5;
                    int i622222222222222222222222222222222 = (this.U ? 2 : 0) | (this.V ? 1 : 0) | 0;
                    bVar = new v0.b();
                    if (eb2.o(str3)) {
                    }
                    if (this.f26663a != null) {
                    }
                    v0 v0VarG22222222222222222222222222222222 = bVar.T(i).g0(str3).Y(i3).X(this.W).i0(i622222222222222222222222222222222).V(listSingletonList).K(str).O(this.l).G();
                    cz3 cz3VarF22222222222222222222222222222222 = ps0Var.f(this.f26665c, i4);
                    this.X = cz3VarF22222222222222222222222222222222;
                    cz3VarF22222222222222222222222222222222.d(v0VarG22222222222222222222222222222222);
                    return;
                default:
                    throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
            }
        }

        @RequiresNonNull({"output"})
        public void j() {
            w04 w04Var = this.T;
            if (w04Var != null) {
                w04Var.a(this.X, this.j);
            }
        }

        public void n() {
            w04 w04Var = this.T;
            if (w04Var != null) {
                w04Var.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        i0 = Collections.unmodifiableMap(map);
    }

    public u12() {
        this(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] A() {
        return new ns0[]{new u12()};
    }

    private boolean B(my2 my2Var, long j) {
        if (this.y) {
            this.A = j;
            my2Var.f24436a = this.z;
            this.y = false;
            return true;
        }
        if (this.v) {
            long j2 = this.A;
            if (j2 != -1) {
                my2Var.f24436a = j2;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    private void C(os0 os0Var, int i) throws IOException {
        if (this.g.g() >= i) {
            return;
        }
        if (this.g.b() < i) {
            cq2 cq2Var = this.g;
            cq2Var.c(Math.max(cq2Var.b() * 2, i));
        }
        os0Var.readFully(this.g.e(), this.g.g(), i - this.g.g());
        this.g.R(i);
    }

    private void D() {
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = 0;
        this.Z = (byte) 0;
        this.a0 = false;
        this.j.O(0);
    }

    private long E(long j) throws ParserException {
        long j2 = this.r;
        if (j2 != -9223372036854775807L) {
            return p54.R0(j, j2, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void F(String str, long j, byte[] bArr) {
        byte[] bArrS;
        int i;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrS = s(j, "%01d:%02d:%02d:%02d", ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrS = s(j, "%02d:%02d:%02d.%03d", 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                bArrS = s(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrS, 0, bArr, i, bArrS.length);
    }

    @RequiresNonNull({"#2.output"})
    private int I(os0 os0Var, c cVar, int i, boolean z) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(cVar.f26664b)) {
            J(os0Var, d0, i);
            return q();
        }
        if ("S_TEXT/ASS".equals(cVar.f26664b)) {
            J(os0Var, f0, i);
            return q();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f26664b)) {
            J(os0Var, g0, i);
            return q();
        }
        cz3 cz3Var = cVar.X;
        if (!this.V) {
            if (cVar.h) {
                this.O &= -1073741825;
                if (!this.W) {
                    os0Var.readFully(this.g.e(), 0, 1);
                    this.S++;
                    if ((this.g.e()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.Z = this.g.e()[0];
                    this.W = true;
                }
                byte b2 = this.Z;
                if ((b2 & 1) == 1) {
                    boolean z2 = (b2 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.a0) {
                        os0Var.readFully(this.l.e(), 0, 8);
                        this.S += 8;
                        this.a0 = true;
                        this.g.e()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.g.S(0);
                        cz3Var.c(this.g, 1, 1);
                        this.T++;
                        this.l.S(0);
                        cz3Var.c(this.l, 8, 1);
                        this.T += 8;
                    }
                    if (z2) {
                        if (!this.X) {
                            os0Var.readFully(this.g.e(), 0, 1);
                            this.S++;
                            this.g.S(0);
                            this.Y = this.g.F();
                            this.X = true;
                        }
                        int i3 = this.Y * 4;
                        this.g.O(i3);
                        os0Var.readFully(this.g.e(), 0, i3);
                        this.S += i3;
                        short s = (short) ((this.Y / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.o;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.o = ByteBuffer.allocate(i4);
                        }
                        this.o.position(0);
                        this.o.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.Y;
                            if (i5 >= i2) {
                                break;
                            }
                            int iJ = this.g.J();
                            if (i5 % 2 == 0) {
                                this.o.putShort((short) (iJ - i6));
                            } else {
                                this.o.putInt(iJ - i6);
                            }
                            i5++;
                            i6 = iJ;
                        }
                        int i7 = (i - this.S) - i6;
                        if (i2 % 2 == 1) {
                            this.o.putInt(i7);
                        } else {
                            this.o.putShort((short) i7);
                            this.o.putInt(0);
                        }
                        this.m.Q(this.o.array(), i4);
                        cz3Var.c(this.m, i4, 1);
                        this.T += i4;
                    }
                }
            } else {
                byte[] bArr = cVar.i;
                if (bArr != null) {
                    this.j.Q(bArr, bArr.length);
                }
            }
            if (cVar.o(z)) {
                this.O |= 268435456;
                this.n.O(0);
                int iG = (this.j.g() + i) - this.S;
                this.g.O(4);
                this.g.e()[0] = (byte) ((iG >> 24) & 255);
                this.g.e()[1] = (byte) ((iG >> 16) & 255);
                this.g.e()[2] = (byte) ((iG >> 8) & 255);
                this.g.e()[3] = (byte) (iG & 255);
                cz3Var.c(this.g, 4, 2);
                this.T += 4;
            }
            this.V = true;
        }
        int iG2 = i + this.j.g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f26664b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f26664b)) {
            if (cVar.T != null) {
                mf.g(this.j.g() == 0);
                cVar.T.d(os0Var);
            }
            while (true) {
                int i8 = this.S;
                if (i8 >= iG2) {
                    break;
                }
                int iK = K(os0Var, cz3Var, iG2 - i8);
                this.S += iK;
                this.T += iK;
            }
        } else {
            byte[] bArrE = this.f.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i9 = cVar.Y;
            int i10 = 4 - i9;
            while (this.S < iG2) {
                int i11 = this.U;
                if (i11 == 0) {
                    L(os0Var, bArrE, i10, i9);
                    this.S += i9;
                    this.f.S(0);
                    this.U = this.f.J();
                    this.e.S(0);
                    cz3Var.a(this.e, 4);
                    this.T += 4;
                } else {
                    int iK2 = K(os0Var, cz3Var, i11);
                    this.S += iK2;
                    this.T += iK2;
                    this.U -= iK2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f26664b)) {
            this.h.S(0);
            cz3Var.a(this.h, 4);
            this.T += 4;
        }
        return q();
    }

    private void J(os0 os0Var, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.k.b() < length) {
            this.k.P(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.k.e(), 0, bArr.length);
        }
        os0Var.readFully(this.k.e(), bArr.length, i);
        this.k.S(0);
        this.k.R(length);
    }

    private int K(os0 os0Var, cz3 cz3Var, int i) throws IOException {
        int iA = this.j.a();
        if (iA <= 0) {
            return cz3Var.e(os0Var, i, false);
        }
        int iMin = Math.min(i, iA);
        cz3Var.a(this.j, iMin);
        return iMin;
    }

    private void L(os0 os0Var, byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.j.a());
        os0Var.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.j.j(bArr, i, iMin);
        }
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private void i(int i) throws ParserException {
        if (this.C == null || this.D == null) {
            throw ParserException.createForMalformedContainer("Element " + i + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private void j(int i) throws ParserException {
        if (this.u != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i + " must be in a TrackEntry", null);
    }

    @EnsuresNonNull({"extractorOutput"})
    private void k() {
        mf.i(this.b0);
    }

    private sd3 m(@Nullable xz1 xz1Var, @Nullable xz1 xz1Var2) {
        int i;
        if (this.q == -1 || this.t == -9223372036854775807L || xz1Var == null || xz1Var.c() == 0 || xz1Var2 == null || xz1Var2.c() != xz1Var.c()) {
            return new sd3.b(this.t);
        }
        int iC = xz1Var.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i2 = 0;
        for (int i3 = 0; i3 < iC; i3++) {
            jArrCopyOf3[i3] = xz1Var.b(i3);
            jArrCopyOf[i3] = this.q + xz1Var2.b(i3);
        }
        while (true) {
            i = iC - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArrCopyOf[i2] = (int) (jArrCopyOf[i4] - jArrCopyOf[i2]);
            jArrCopyOf2[i2] = jArrCopyOf3[i4] - jArrCopyOf3[i2];
            i2 = i4;
        }
        iArrCopyOf[i] = (int) ((this.q + this.p) - jArrCopyOf[i]);
        long j = this.t - jArrCopyOf3[i];
        jArrCopyOf2[i] = j;
        if (j <= 0) {
            yy1.i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i);
        }
        return new tw(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @RequiresNonNull({"#1.output"})
    private void n(c cVar, long j, int i, int i2, int i3) {
        w04 w04Var = cVar.T;
        if (w04Var != null) {
            w04Var.c(cVar.X, j, i, i2, i3, cVar.j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f26664b) || "S_TEXT/ASS".equals(cVar.f26664b) || "S_TEXT/WEBVTT".equals(cVar.f26664b)) {
                if (this.K > 1) {
                    yy1.i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.I;
                    if (j2 == -9223372036854775807L) {
                        yy1.i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        F(cVar.f26664b, j2, this.k.e());
                        int iF = this.k.f();
                        while (true) {
                            if (iF >= this.k.g()) {
                                break;
                            }
                            if (this.k.e()[iF] == 0) {
                                this.k.R(iF);
                                break;
                            }
                            iF++;
                        }
                        cz3 cz3Var = cVar.X;
                        cq2 cq2Var = this.k;
                        cz3Var.a(cq2Var, cq2Var.g());
                        i2 += this.k.g();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.K > 1) {
                    this.n.O(0);
                } else {
                    int iG = this.n.g();
                    cVar.X.c(this.n, iG, 2);
                    i2 += iG;
                }
            }
            cVar.X.b(j, i, i2, i3, cVar.j);
        }
        this.F = true;
    }

    private static int[] p(@Nullable int[] iArr, int i) {
        return iArr == null ? new int[i] : iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private int q() {
        int i = this.T;
        D();
        return i;
    }

    private static byte[] s(long j, String str, long j2) {
        mf.a(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((((long) i) * 3600) * C.MICROS_PER_SECOND);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((((long) i2) * 60) * C.MICROS_PER_SECOND);
        int i3 = (int) (j4 / C.MICROS_PER_SECOND);
        return p54.n0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * C.MICROS_PER_SECOND)) / j2))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean y(String str) {
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b2 = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b2 = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b2 = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b2 = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b2 = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b2 = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b2 = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b2 = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b2 = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b2 = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b2 = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b2 = 11;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b2 = 12;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b2 = ei.k;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b2 = ei.l;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b2 = ei.m;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b2 = 16;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b2 = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b2 = 18;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b2 = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b2 = 20;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b2 = 21;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b2 = 22;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b2 = 23;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b2 = 24;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b2 = 25;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b2 = 26;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b2 = 27;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b2 = 28;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b2 = 29;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b2 = 30;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b2 = 31;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b2 = 32;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
                return true;
            default:
                return false;
        }
    }

    @CallSuper
    protected void G(int i, long j, long j2) throws ParserException {
        k();
        if (i == 160) {
            this.Q = false;
            this.R = 0L;
            return;
        }
        if (i == 174) {
            this.u = new c();
            return;
        }
        if (i == 187) {
            this.E = false;
            return;
        }
        if (i == 19899) {
            this.w = -1;
            this.x = -1L;
            return;
        }
        if (i == 20533) {
            t(i).h = true;
            return;
        }
        if (i == 21968) {
            t(i).x = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.q;
            if (j3 != -1 && j3 != j) {
                throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.q = j;
            this.p = j2;
            return;
        }
        if (i == 475249515) {
            this.C = new xz1();
            this.D = new xz1();
        } else if (i == 524531317 && !this.v) {
            if (this.d && this.z != -1) {
                this.y = true;
            } else {
                this.b0.p(new sd3.b(this.t));
                this.v = true;
            }
        }
    }

    @CallSuper
    protected void H(int i, String str) throws ParserException {
        if (i == 134) {
            t(i).f26664b = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                t(i).f26663a = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                t(i).W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    @Override // defpackage.ns0
    @CallSuper
    public void a(long j, long j2) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f26659a.reset();
        this.f26660b.e();
        D();
        for (int i = 0; i < this.f26661c.size(); i++) {
            this.f26661c.valueAt(i).n();
        }
    }

    @Override // defpackage.ns0
    public final void c(ps0 ps0Var) {
        this.b0 = ps0Var;
    }

    @Override // defpackage.ns0
    public final int d(os0 os0Var, my2 my2Var) throws IOException {
        this.F = false;
        boolean zA = true;
        while (zA && !this.F) {
            zA = this.f26659a.a(os0Var);
            if (zA && B(my2Var, os0Var.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i = 0; i < this.f26661c.size(); i++) {
            c cVarValueAt = this.f26661c.valueAt(i);
            cVarValueAt.f();
            cVarValueAt.j();
        }
        return -1;
    }

    @Override // defpackage.ns0
    public final boolean e(os0 os0Var) throws IOException {
        return new wm3().b(os0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0237, code lost:
    
        throw com.google.android.exoplayer2.ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    @CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void l(int i, int i2, os0 os0Var) throws IOException {
        c cVar;
        c cVar2;
        c cVar3;
        long j;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.G != 2) {
                    return;
                }
                w(this.f26661c.get(this.M), this.P, os0Var, i2);
                return;
            }
            if (i == 16877) {
                v(t(i), os0Var, i2);
                return;
            }
            if (i == 16981) {
                j(i);
                byte[] bArr = new byte[i2];
                this.u.i = bArr;
                os0Var.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                os0Var.readFully(bArr2, 0, i2);
                t(i).j = new cz3.a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.i.e(), (byte) 0);
                os0Var.readFully(this.i.e(), 4 - i2, i2);
                this.i.S(0);
                this.w = (int) this.i.H();
                return;
            }
            if (i == 25506) {
                j(i);
                byte[] bArr3 = new byte[i2];
                this.u.k = bArr3;
                os0Var.readFully(bArr3, 0, i2);
                return;
            }
            if (i != 30322) {
                throw ParserException.createForMalformedContainer("Unexpected id: " + i, null);
            }
            j(i);
            byte[] bArr4 = new byte[i2];
            this.u.v = bArr4;
            os0Var.readFully(bArr4, 0, i2);
            return;
        }
        if (this.G == 0) {
            this.M = (int) this.f26660b.d(os0Var, false, true, 8);
            this.N = this.f26660b.b();
            this.I = -9223372036854775807L;
            this.G = 1;
            this.g.O(0);
        }
        c cVar4 = this.f26661c.get(this.M);
        if (cVar4 == null) {
            os0Var.m(i2 - this.N);
            this.G = 0;
            return;
        }
        cVar4.f();
        if (this.G == 1) {
            C(os0Var, 3);
            int i8 = (this.g.e()[2] & 6) >> 1;
            byte b2 = 255;
            if (i8 == 0) {
                this.K = 1;
                int[] iArrP = p(this.L, 1);
                this.L = iArrP;
                iArrP[0] = (i2 - this.N) - 3;
            } else {
                int i9 = 4;
                C(os0Var, 4);
                int i10 = (this.g.e()[3] & 255) + 1;
                this.K = i10;
                int[] iArrP2 = p(this.L, i10);
                this.L = iArrP2;
                if (i8 == 2) {
                    int i11 = (i2 - this.N) - 4;
                    int i12 = this.K;
                    Arrays.fill(iArrP2, 0, i12, i11 / i12);
                } else if (i8 == 1) {
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        i3 = this.K;
                        if (i13 >= i3 - 1) {
                            break;
                        }
                        this.L[i13] = 0;
                        do {
                            i9++;
                            C(os0Var, i9);
                            i4 = this.g.e()[i9 - 1] & 255;
                            int[] iArr = this.L;
                            i5 = iArr[i13] + i4;
                            iArr[i13] = i5;
                        } while (i4 == 255);
                        i14 += i5;
                        i13++;
                    }
                    this.L[i3 - 1] = ((i2 - this.N) - i9) - i14;
                } else {
                    if (i8 != 3) {
                        throw ParserException.createForMalformedContainer("Unexpected lacing value: " + i8, null);
                    }
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        int i17 = this.K;
                        if (i15 >= i17 - 1) {
                            cVar2 = cVar4;
                            this.L[i17 - 1] = ((i2 - this.N) - i9) - i16;
                            break;
                        }
                        this.L[i15] = i6;
                        i9++;
                        C(os0Var, i9);
                        int i18 = i9 - 1;
                        if (this.g.e()[i18] == 0) {
                            throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                        }
                        int i19 = 0;
                        while (true) {
                            if (i19 >= 8) {
                                cVar3 = cVar4;
                                j = 0;
                                break;
                            }
                            int i20 = i7 << (7 - i19);
                            if ((this.g.e()[i18] & i20) != 0) {
                                int i21 = i9 + i19;
                                C(os0Var, i21);
                                cVar3 = cVar4;
                                j = (~i20) & this.g.e()[i18] & b2;
                                int i22 = i18 + 1;
                                while (i22 < i21) {
                                    j = (j << 8) | ((long) (this.g.e()[i22] & b2));
                                    i22++;
                                    i21 = i21;
                                    b2 = 255;
                                }
                                int i23 = i21;
                                if (i15 > 0) {
                                    j -= (1 << ((i19 * 7) + 6)) - 1;
                                }
                                i9 = i23;
                            } else {
                                i19++;
                                i7 = 1;
                                b2 = 255;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i24 = (int) j;
                        int[] iArr2 = this.L;
                        if (i15 != 0) {
                            i24 += iArr2[i15 - 1];
                        }
                        iArr2[i15] = i24;
                        i16 += i24;
                        i15++;
                        cVar4 = cVar3;
                        i6 = 0;
                        i7 = 1;
                        b2 = 255;
                    }
                }
            }
            cVar2 = cVar4;
            this.H = this.B + E((this.g.e()[0] << 8) | (this.g.e()[1] & 255));
            cVar = cVar2;
            this.O = (cVar.d == 2 || (i == 163 && (this.g.e()[2] & 128) == 128)) ? 1 : 0;
            this.G = 2;
            this.J = 0;
        } else {
            cVar = cVar4;
        }
        if (i == 163) {
            while (true) {
                int i25 = this.J;
                if (i25 >= this.K) {
                    this.G = 0;
                    return;
                } else {
                    n(cVar, ((long) ((this.J * cVar.e) / 1000)) + this.H, this.O, I(os0Var, cVar, this.L[i25], false), 0);
                    this.J++;
                }
            }
        } else {
            while (true) {
                int i26 = this.J;
                if (i26 >= this.K) {
                    return;
                }
                int[] iArr3 = this.L;
                iArr3[i26] = I(os0Var, cVar, iArr3[i26], true);
                this.J++;
            }
        }
    }

    @CallSuper
    protected void o(int i) throws ParserException {
        k();
        if (i == 160) {
            if (this.G != 2) {
                return;
            }
            c cVar = this.f26661c.get(this.M);
            cVar.f();
            if (this.R > 0 && "A_OPUS".equals(cVar.f26664b)) {
                this.n.P(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.R).array());
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.K; i3++) {
                i2 += this.L[i3];
            }
            int i4 = 0;
            while (i4 < this.K) {
                long j = this.H + ((long) ((cVar.e * i4) / 1000));
                int i5 = this.O;
                if (i4 == 0 && !this.Q) {
                    i5 |= 1;
                }
                int i6 = this.L[i4];
                int i7 = i2 - i6;
                n(cVar, j, i5, i6, i7);
                i4++;
                i2 = i7;
            }
            this.G = 0;
            return;
        }
        if (i == 174) {
            c cVar2 = (c) mf.i(this.u);
            String str = cVar2.f26664b;
            if (str == null) {
                throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (y(str)) {
                cVar2.i(this.b0, cVar2.f26665c);
                this.f26661c.put(cVar2.f26665c, cVar2);
            }
            this.u = null;
            return;
        }
        if (i == 19899) {
            int i8 = this.w;
            if (i8 != -1) {
                long j2 = this.x;
                if (j2 != -1) {
                    if (i8 == 475249515) {
                        this.z = j2;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            j(i);
            c cVar3 = this.u;
            if (cVar3.h) {
                if (cVar3.j == null) {
                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.l = new DrmInitData(new DrmInitData.SchemeData(or.f24912a, "video/webm", this.u.j.f19978b));
                return;
            }
            return;
        }
        if (i == 28032) {
            j(i);
            c cVar4 = this.u;
            if (cVar4.h && cVar4.i != null) {
                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.r == -9223372036854775807L) {
                this.r = C.MICROS_PER_SECOND;
            }
            long j3 = this.s;
            if (j3 != -9223372036854775807L) {
                this.t = E(j3);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.f26661c.size() == 0) {
                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
            }
            this.b0.s();
        } else {
            if (i != 475249515) {
                return;
            }
            if (!this.v) {
                this.b0.p(m(this.C, this.D));
                this.v = true;
            }
            this.C = null;
            this.D = null;
        }
    }

    @CallSuper
    protected void r(int i, double d) throws ParserException {
        if (i == 181) {
            t(i).Q = (int) d;
        }
        if (i == 17545) {
            this.s = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                t(i).D = (float) d;
                break;
            case 21970:
                t(i).E = (float) d;
                break;
            case 21971:
                t(i).F = (float) d;
                break;
            case 21972:
                t(i).G = (float) d;
                break;
            case 21973:
                t(i).H = (float) d;
                break;
            case 21974:
                t(i).I = (float) d;
                break;
            case 21975:
                t(i).J = (float) d;
                break;
            case 21976:
                t(i).K = (float) d;
                break;
            case 21977:
                t(i).L = (float) d;
                break;
            case 21978:
                t(i).M = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        t(i).s = (float) d;
                        break;
                    case 30324:
                        t(i).t = (float) d;
                        break;
                    case 30325:
                        t(i).u = (float) d;
                        break;
                }
                break;
        }
    }

    @Override // defpackage.ns0
    public final void release() {
    }

    protected c t(int i) throws ParserException {
        j(i);
        return this.u;
    }

    @CallSuper
    protected int u(int i) {
        switch (i) {
            case 131:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
            case 155:
            case 159:
            case 176:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT /* 179 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY /* 215 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
            case 238:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE /* 241 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE /* 174 */:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void v(c cVar, os0 os0Var, int i) throws IOException {
        if (cVar.g != 1685485123 && cVar.g != 1685480259) {
            os0Var.m(i);
            return;
        }
        byte[] bArr = new byte[i];
        cVar.N = bArr;
        os0Var.readFully(bArr, 0, i);
    }

    protected void w(c cVar, int i, os0 os0Var, int i2) throws IOException {
        if (i != 4 || !"V_VP9".equals(cVar.f26664b)) {
            os0Var.m(i2);
        } else {
            this.n.O(i2);
            os0Var.readFully(this.n.e(), 0, i2);
        }
    }

    @CallSuper
    protected void x(int i, long j) throws ParserException {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case 131:
                t(i).d = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                t(i).V = j == 1;
                return;
            case 155:
                this.I = E(j);
                return;
            case 159:
                t(i).O = (int) j;
                return;
            case 176:
                t(i).m = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT /* 179 */:
                i(i);
                this.C.a(E(j));
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                t(i).n = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY /* 215 */:
                t(i).f26665c = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
                this.B = E(j);
                return;
            case 238:
                this.P = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE /* 241 */:
                if (this.E) {
                    return;
                }
                i(i);
                this.D.a(j);
                this.E = true;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
                this.Q = true;
                return;
            case 16871:
                t(i).g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                this.x = j + this.q;
                return;
            case 21432:
                int i2 = (int) j;
                j(i);
                if (i2 == 0) {
                    this.u.w = 0;
                    return;
                }
                if (i2 == 1) {
                    this.u.w = 2;
                    return;
                } else if (i2 == 3) {
                    this.u.w = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.u.w = 3;
                    return;
                }
            case 21680:
                t(i).o = (int) j;
                return;
            case 21682:
                t(i).q = (int) j;
                return;
            case 21690:
                t(i).p = (int) j;
                return;
            case 21930:
                t(i).U = j == 1;
                return;
            case 21998:
                t(i).f = (int) j;
                return;
            case 22186:
                t(i).R = j;
                return;
            case 22203:
                t(i).S = j;
                return;
            case 25188:
                t(i).P = (int) j;
                return;
            case 30114:
                this.R = j;
                return;
            case 30321:
                j(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    this.u.r = 0;
                    return;
                }
                if (i3 == 1) {
                    this.u.r = 1;
                    return;
                } else if (i3 == 2) {
                    this.u.r = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.u.r = 3;
                    return;
                }
            case 2352003:
                t(i).e = (int) j;
                return;
            case 2807729:
                this.r = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        j(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            this.u.A = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.u.A = 1;
                            return;
                        }
                    case 21946:
                        j(i);
                        int iC = ry.c((int) j);
                        if (iC != -1) {
                            this.u.z = iC;
                            return;
                        }
                        return;
                    case 21947:
                        j(i);
                        this.u.x = true;
                        int iB = ry.b((int) j);
                        if (iB != -1) {
                            this.u.y = iB;
                            return;
                        }
                        return;
                    case 21948:
                        t(i).B = (int) j;
                        return;
                    case 21949:
                        t(i).C = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    protected boolean z(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    public u12(int i) {
        this(new pe0(), i);
    }

    u12(in0 in0Var, int i) {
        this.q = -1L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f26659a = in0Var;
        in0Var.b(new b());
        this.d = (i & 1) == 0;
        this.f26660b = new i64();
        this.f26661c = new SparseArray<>();
        this.g = new cq2(4);
        this.h = new cq2(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new cq2(4);
        this.e = new cq2(jd2.f23021a);
        this.f = new cq2(4);
        this.j = new cq2();
        this.k = new cq2();
        this.l = new cq2(8);
        this.m = new cq2();
        this.n = new cq2();
        this.L = new int[1];
    }
}
