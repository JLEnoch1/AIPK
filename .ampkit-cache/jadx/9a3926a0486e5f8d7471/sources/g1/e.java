package g1;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import c1.a0;
import c1.i;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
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
import okhttp3.dnsoverhttps.DnsRecordCodec;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class e implements i {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final o f10545b0 = new o() { // from class: g1.d
        @Override // c1.o
        public final i[] a() {
            return e.x();
        }

        @Override // c1.o
        public /* synthetic */ i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final byte[] f10546c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final byte[] f10547d0 = s0.h0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final byte[] f10548e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final UUID f10549f0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Map f10550g0;
    private long A;
    private long B;
    private com.google.android.exoplayer2.util.o C;
    private com.google.android.exoplayer2.util.o D;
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
    private int R;
    private int S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private byte Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1.c f10551a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private k f10552a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f10553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f10554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f10556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f10557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f10558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y f10559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y f10560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y f10561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y f10562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y f10563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y f10564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y f10565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ByteBuffer f10566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f10567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f10568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f10569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f10570s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f10571t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f10572u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10573v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10574w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f10575x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f10576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f10577z;

    private final class b implements g1.b {
        private b() {
        }

        @Override // g1.b
        public void a(int i6) throws f1 {
            e.this.m(i6);
        }

        @Override // g1.b
        public int b(int i6) {
            return e.this.r(i6);
        }

        @Override // g1.b
        public void c(int i6, double d6) {
            e.this.p(i6, d6);
        }

        @Override // g1.b
        public boolean d(int i6) {
            return e.this.w(i6);
        }

        @Override // g1.b
        public void e(int i6, int i7, j jVar) throws f1 {
            e.this.j(i6, i7, jVar);
        }

        @Override // g1.b
        public void f(int i6, String str) throws f1 {
            e.this.E(i6, str);
        }

        @Override // g1.b
        public void g(int i6, long j6, long j7) throws f1 {
            e.this.D(i6, j6, j7);
        }

        @Override // g1.b
        public void h(int i6, long j6) throws f1 {
            e.this.u(i6, j6);
        }
    }

    private static final class c {
        public int A;
        public int B;
        public int C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public float M;
        public byte[] N;
        public int O;
        public int P;
        public int Q;
        public long R;
        public long S;
        public d T;
        public boolean U;
        public boolean V;
        private String W;
        public a0 X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f10580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f10586h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f10587i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public a0.a f10588j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f10589k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public com.google.android.exoplayer2.drm.k f10590l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f10591m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f10592n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f10593o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f10594p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f10595q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f10596r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f10597s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f10598t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f10599u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f10600v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f10601w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f10602x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10603y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f10604z;

        private c() {
            this.f10591m = -1;
            this.f10592n = -1;
            this.f10593o = -1;
            this.f10594p = -1;
            this.f10595q = 0;
            this.f10596r = -1;
            this.f10597s = 0.0f;
            this.f10598t = 0.0f;
            this.f10599u = 0.0f;
            this.f10600v = null;
            this.f10601w = -1;
            this.f10602x = false;
            this.f10603y = -1;
            this.f10604z = -1;
            this.A = -1;
            this.B = 1000;
            this.C = 200;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = -1.0f;
            this.O = 1;
            this.P = -1;
            this.Q = 8000;
            this.R = 0L;
            this.S = 0L;
            this.V = true;
            this.W = "eng";
        }

        private byte[] d() {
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

        private static Pair g(y yVar) throws f1 {
            try {
                yVar.N(16);
                long jQ = yVar.q();
                if (jQ == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jQ == 859189832) {
                    return new Pair("video/3gpp", null);
                }
                if (jQ != 826496599) {
                    com.google.android.exoplayer2.util.n.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair("video/x-unknown", null);
                }
                byte[] bArrC = yVar.c();
                for (int iD = yVar.d() + 20; iD < bArrC.length - 4; iD++) {
                    if (bArrC[iD] == 0 && bArrC[iD + 1] == 0 && bArrC[iD + 2] == 1 && bArrC[iD + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrC, iD, bArrC.length)));
                    }
                }
                throw new f1("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new f1("Error parsing FourCC private data");
            }
        }

        private static boolean h(y yVar) throws f1 {
            try {
                int iS = yVar.s();
                if (iS == 1) {
                    return true;
                }
                if (iS != 65534) {
                    return false;
                }
                yVar.M(24);
                if (yVar.t() == e.f10549f0.getMostSignificantBits()) {
                    if (yVar.t() == e.f10549f0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new f1("Error parsing MS/ACM codec private");
            }
        }

        private static List i(byte[] bArr) throws f1 {
            int i6;
            int i7;
            try {
                if (bArr[0] != 2) {
                    throw new f1("Error parsing vorbis codec private");
                }
                int i8 = 1;
                int i9 = 0;
                while (true) {
                    i6 = bArr[i8];
                    if (i6 != -1) {
                        break;
                    }
                    i9 += 255;
                    i8++;
                }
                int i10 = i8 + 1;
                int i11 = i9 + i6;
                int i12 = 0;
                while (true) {
                    i7 = bArr[i10];
                    if (i7 != -1) {
                        break;
                    }
                    i12 += 255;
                    i10++;
                }
                int i13 = i10 + 1;
                int i14 = i12 + i7;
                if (bArr[i13] != 1) {
                    throw new f1("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i13, bArr2, 0, i11);
                int i15 = i13 + i11;
                if (bArr[i15] != 3) {
                    throw new f1("Error parsing vorbis codec private");
                }
                int i16 = i15 + i14;
                if (bArr[i16] != 5) {
                    throw new f1("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i16];
                System.arraycopy(bArr, i16, bArr3, 0, bArr.length - i16);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new f1("Error parsing vorbis codec private");
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0363  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x037b  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x037d  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x038a  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x039b  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0450  */
        /* JADX WARN: Removed duplicated region for block: B:256:0x04be  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void e(k kVar, int i6) throws f1 {
            byte b6;
            List listSingletonList;
            String strConcat;
            int iY;
            int i7;
            StringBuilder sb;
            List listI;
            String str;
            int i8;
            byte[] bArr;
            String str2;
            int iIntValue;
            int i9;
            s2.c cVarA;
            String str3 = this.f10580b;
            str3.hashCode();
            int i10 = 1;
            int i11 = 0;
            switch (str3.hashCode()) {
                case -2095576542:
                    b6 = !str3.equals("V_MPEG4/ISO/AP") ? (byte) -1 : (byte) 0;
                    break;
                case -2095575984:
                    if (str3.equals("V_MPEG4/ISO/SP")) {
                        b6 = 1;
                        break;
                    }
                    break;
                case -1985379776:
                    if (str3.equals("A_MS/ACM")) {
                        b6 = 2;
                        break;
                    }
                    break;
                case -1784763192:
                    if (str3.equals("A_TRUEHD")) {
                        b6 = 3;
                        break;
                    }
                    break;
                case -1730367663:
                    if (str3.equals("A_VORBIS")) {
                        b6 = 4;
                        break;
                    }
                    break;
                case -1482641358:
                    if (str3.equals("A_MPEG/L2")) {
                        b6 = 5;
                        break;
                    }
                    break;
                case -1482641357:
                    if (str3.equals("A_MPEG/L3")) {
                        b6 = 6;
                        break;
                    }
                    break;
                case -1373388978:
                    if (str3.equals("V_MS/VFW/FOURCC")) {
                        b6 = 7;
                        break;
                    }
                    break;
                case -933872740:
                    if (str3.equals("S_DVBSUB")) {
                        b6 = 8;
                        break;
                    }
                    break;
                case -538363189:
                    if (str3.equals("V_MPEG4/ISO/ASP")) {
                        b6 = 9;
                        break;
                    }
                    break;
                case -538363109:
                    if (str3.equals("V_MPEG4/ISO/AVC")) {
                        b6 = 10;
                        break;
                    }
                    break;
                case -425012669:
                    if (str3.equals("S_VOBSUB")) {
                        b6 = 11;
                        break;
                    }
                    break;
                case -356037306:
                    if (str3.equals("A_DTS/LOSSLESS")) {
                        b6 = 12;
                        break;
                    }
                    break;
                case 62923557:
                    if (str3.equals("A_AAC")) {
                        b6 = 13;
                        break;
                    }
                    break;
                case 62923603:
                    if (str3.equals("A_AC3")) {
                        b6 = 14;
                        break;
                    }
                    break;
                case 62927045:
                    if (str3.equals("A_DTS")) {
                        b6 = 15;
                        break;
                    }
                    break;
                case 82318131:
                    if (str3.equals("V_AV1")) {
                        b6 = 16;
                        break;
                    }
                    break;
                case 82338133:
                    if (str3.equals("V_VP8")) {
                        b6 = 17;
                        break;
                    }
                    break;
                case 82338134:
                    if (str3.equals("V_VP9")) {
                        b6 = 18;
                        break;
                    }
                    break;
                case 99146302:
                    if (str3.equals("S_HDMV/PGS")) {
                        b6 = 19;
                        break;
                    }
                    break;
                case 444813526:
                    if (str3.equals("V_THEORA")) {
                        b6 = 20;
                        break;
                    }
                    break;
                case 542569478:
                    if (str3.equals("A_DTS/EXPRESS")) {
                        b6 = 21;
                        break;
                    }
                    break;
                case 725957860:
                    if (str3.equals("A_PCM/INT/LIT")) {
                        b6 = 22;
                        break;
                    }
                    break;
                case 738597099:
                    if (str3.equals("S_TEXT/ASS")) {
                        b6 = 23;
                        break;
                    }
                    break;
                case 855502857:
                    if (str3.equals("V_MPEGH/ISO/HEVC")) {
                        b6 = 24;
                        break;
                    }
                    break;
                case 1422270023:
                    if (str3.equals("S_TEXT/UTF8")) {
                        b6 = 25;
                        break;
                    }
                    break;
                case 1809237540:
                    if (str3.equals("V_MPEG2")) {
                        b6 = 26;
                        break;
                    }
                    break;
                case 1950749482:
                    if (str3.equals("A_EAC3")) {
                        b6 = 27;
                        break;
                    }
                    break;
                case 1950789798:
                    if (str3.equals("A_FLAC")) {
                        b6 = 28;
                        break;
                    }
                    break;
                case 1951062397:
                    if (str3.equals("A_OPUS")) {
                        b6 = 29;
                        break;
                    }
                    break;
            }
            String str4 = "audio/raw";
            switch (b6) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr2 = this.f10589k;
                    listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str4 = "video/mp4v-es";
                    listI = listSingletonList;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null && (cVarA = s2.c.a(new y(bArr))) != null) {
                        str = cVarA.f13446c;
                        str4 = "video/dolby-vision";
                    }
                    str2 = str4;
                    int i12 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar = new s0.b();
                    if (!q.n(str2)) {
                        bVar.H(this.O).f0(this.Q).Y(iY);
                    } else if (q.q(str2)) {
                        if (this.f10595q == 0) {
                            int i13 = this.f10593o;
                            iIntValue = -1;
                            if (i13 == -1) {
                                i13 = this.f10591m;
                            }
                            this.f10593o = i13;
                            int i14 = this.f10594p;
                            if (i14 == -1) {
                                i14 = this.f10592n;
                            }
                            this.f10594p = i14;
                        } else {
                            iIntValue = -1;
                        }
                        float f6 = (this.f10593o == iIntValue || (i9 = this.f10594p) == iIntValue) ? -1.0f : (this.f10592n * r1) / (this.f10591m * i9);
                        s2.b bVar2 = this.f10602x ? new s2.b(this.f10603y, this.A, this.f10604z, d()) : null;
                        if (e.f10550g0.containsKey(this.f10579a)) {
                            iIntValue = ((Integer) e.f10550g0.get(this.f10579a)).intValue();
                        }
                        if (this.f10596r == 0 && Float.compare(this.f10597s, 0.0f) == 0 && Float.compare(this.f10598t, 0.0f) == 0) {
                            if (Float.compare(this.f10599u, 0.0f) != 0) {
                                if (Float.compare(this.f10598t, 90.0f) == 0) {
                                    i11 = 90;
                                } else if (Float.compare(this.f10598t, -180.0f) == 0 || Float.compare(this.f10598t, 180.0f) == 0) {
                                    i11 = 180;
                                } else if (Float.compare(this.f10598t, -90.0f) == 0) {
                                    i11 = 270;
                                }
                            }
                            bVar.j0(this.f10591m).Q(this.f10592n).a0(f6).d0(i11).b0(this.f10600v).h0(this.f10601w).J(bVar2);
                            i10 = 2;
                        } else {
                            i11 = iIntValue;
                            bVar.j0(this.f10591m).Q(this.f10592n).a0(f6).d0(i11).b0(this.f10600v).h0(this.f10601w).J(bVar2);
                            i10 = 2;
                        }
                    } else {
                        if (!"application/x-subrip".equals(str2)) {
                            if ("text/x-ssa".equals(str2)) {
                                listI = new ArrayList(2);
                                listI.add(e.f10547d0);
                                listI.add(this.f10589k);
                            } else if (!"application/vobsub".equals(str2) && !"application/pgs".equals(str2) && !"application/dvbsubs".equals(str2)) {
                                throw new f1("Unexpected MIME type.");
                            }
                        }
                        i10 = 3;
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                        bVar.U(this.f10579a);
                    }
                    com.google.android.exoplayer2.s0 s0VarE = bVar.R(i6).e0(str2).W(i8).V(this.W).g0(i12).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE = kVar.e(this.f10581c, i10);
                    this.X = a0VarE;
                    a0VarE.e(s0VarE);
                    return;
                case 2:
                    if (!h(new y(this.f10589k))) {
                        strConcat = "audio/x-unknown".length() != 0 ? "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown") : new String("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
                        com.google.android.exoplayer2.util.n.h("MatroskaExtractor", strConcat);
                        str4 = "audio/x-unknown";
                        listI = null;
                        str = null;
                        iY = -1;
                        i8 = -1;
                        bArr = this.N;
                        if (bArr != null) {
                        }
                        str2 = str4;
                        int i122 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                        s0.b bVar3 = new s0.b();
                        if (!q.n(str2)) {
                        }
                        if (!e.f10550g0.containsKey(this.f10579a)) {
                        }
                        com.google.android.exoplayer2.s0 s0VarE2 = bVar3.R(i6).e0(str2).W(i8).V(this.W).g0(i122).T(listI).I(str).L(this.f10590l).E();
                        a0 a0VarE2 = kVar.e(this.f10581c, i10);
                        this.X = a0VarE2;
                        a0VarE2.e(s0VarE2);
                        return;
                    }
                    iY = com.google.android.exoplayer2.util.s0.Y(this.P);
                    if (iY == 0) {
                        i7 = this.P;
                        sb = new StringBuilder("audio/x-unknown".length() + 60);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i7);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        strConcat = sb.toString();
                        com.google.android.exoplayer2.util.n.h("MatroskaExtractor", strConcat);
                        str4 = "audio/x-unknown";
                        listI = null;
                        str = null;
                        iY = -1;
                        i8 = -1;
                        bArr = this.N;
                        if (bArr != null) {
                            str = cVarA.f13446c;
                            str4 = "video/dolby-vision";
                        }
                        str2 = str4;
                        int i1222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                        s0.b bVar32 = new s0.b();
                        if (!q.n(str2)) {
                        }
                        if (!e.f10550g0.containsKey(this.f10579a)) {
                        }
                        com.google.android.exoplayer2.s0 s0VarE22 = bVar32.R(i6).e0(str2).W(i8).V(this.W).g0(i1222).T(listI).I(str).L(this.f10590l).E();
                        a0 a0VarE22 = kVar.e(this.f10581c, i10);
                        this.X = a0VarE22;
                        a0VarE22.e(s0VarE22);
                        return;
                    }
                    listI = null;
                    str = null;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222 = bVar322.R(i6).e0(str2).W(i8).V(this.W).g0(i12222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222;
                    a0VarE222.e(s0VarE222);
                    return;
                case 3:
                    this.T = new d();
                    str4 = "audio/true-hd";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222 = bVar3222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222;
                    a0VarE2222.e(s0VarE2222);
                    return;
                case 4:
                    str4 = "audio/vorbis";
                    listI = i(this.f10589k);
                    str = null;
                    iY = -1;
                    i8 = Segment.SIZE;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222 = bVar32222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222;
                    a0VarE22222.e(s0VarE22222);
                    return;
                case 5:
                    str4 = "audio/mpeg-L2";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = _BufferKt.SEGMENTING_THRESHOLD;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222 = bVar322222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222;
                    a0VarE222222.e(s0VarE222222);
                    return;
                case 6:
                    str4 = "audio/mpeg";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = _BufferKt.SEGMENTING_THRESHOLD;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222 = bVar3222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222;
                    a0VarE2222222.e(s0VarE2222222);
                    return;
                case 7:
                    Pair pairG = g(new y(this.f10589k));
                    str4 = (String) pairG.first;
                    listSingletonList = (List) pairG.second;
                    listI = listSingletonList;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222 = bVar32222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222;
                    a0VarE22222222.e(s0VarE22222222);
                    return;
                case 8:
                    byte[] bArr3 = this.f10589k;
                    listI = Collections.singletonList(new byte[]{bArr3[0], bArr3[1], bArr3[2], bArr3[3]});
                    str4 = "application/dvbsubs";
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222 = bVar322222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222;
                    a0VarE222222222.e(s0VarE222222222);
                    return;
                case 10:
                    s2.a aVarB = s2.a.b(new y(this.f10589k));
                    listI = aVarB.f13434a;
                    this.Y = aVarB.f13435b;
                    str4 = "video/avc";
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222 = bVar3222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222;
                    a0VarE2222222222.e(s0VarE2222222222);
                    return;
                case 11:
                    listI = Collections.singletonList(this.f10589k);
                    str4 = "application/vobsub";
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222 = bVar32222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222;
                    a0VarE22222222222.e(s0VarE22222222222);
                    return;
                case 12:
                    str4 = "audio/vnd.dts.hd";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222222 = bVar322222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222222;
                    a0VarE222222222222.e(s0VarE222222222222);
                    return;
                case 13:
                    List listSingletonList2 = Collections.singletonList(this.f10589k);
                    a.b bVarG = com.google.android.exoplayer2.audio.a.g(this.f10589k);
                    this.Q = bVarG.f3442a;
                    this.O = bVarG.f3443b;
                    str4 = "audio/mp4a-latm";
                    str = bVarG.f3444c;
                    i8 = -1;
                    listI = listSingletonList2;
                    iY = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222 = bVar3222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222;
                    a0VarE2222222222222.e(s0VarE2222222222222);
                    return;
                case 14:
                    str4 = "audio/ac3";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222 = bVar32222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222;
                    a0VarE22222222222222.e(s0VarE22222222222222);
                    return;
                case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                case 21:
                    str4 = "audio/vnd.dts";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222222222 = bVar322222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222222222;
                    a0VarE222222222222222.e(s0VarE222222222222222);
                    return;
                case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                    str4 = "video/av01";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222222 = bVar3222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222222;
                    a0VarE2222222222222222.e(s0VarE2222222222222222);
                    return;
                case 17:
                    str4 = "video/x-vnd.on2.vp8";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222222 = bVar32222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222222;
                    a0VarE22222222222222222.e(s0VarE22222222222222222);
                    return;
                case 18:
                    str4 = "video/x-vnd.on2.vp9";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222222222222 = bVar322222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222222222222;
                    a0VarE222222222222222222.e(s0VarE222222222222222222);
                    return;
                case 19:
                    str4 = "application/pgs";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222222222 = bVar3222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222222222;
                    a0VarE2222222222222222222.e(s0VarE2222222222222222222);
                    return;
                case 20:
                    str4 = "video/x-unknown";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222222222 = bVar32222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222222222;
                    a0VarE22222222222222222222.e(s0VarE22222222222222222222);
                    return;
                case 22:
                    iY = com.google.android.exoplayer2.util.s0.Y(this.P);
                    if (iY == 0) {
                        i7 = this.P;
                        sb = new StringBuilder("audio/x-unknown".length() + 60);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i7);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        strConcat = sb.toString();
                        com.google.android.exoplayer2.util.n.h("MatroskaExtractor", strConcat);
                        str4 = "audio/x-unknown";
                        listI = null;
                        str = null;
                        iY = -1;
                        i8 = -1;
                        bArr = this.N;
                        if (bArr != null) {
                        }
                        str2 = str4;
                        int i12222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                        s0.b bVar322222222222222222222 = new s0.b();
                        if (!q.n(str2)) {
                        }
                        if (!e.f10550g0.containsKey(this.f10579a)) {
                        }
                        com.google.android.exoplayer2.s0 s0VarE222222222222222222222 = bVar322222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                        a0 a0VarE222222222222222222222 = kVar.e(this.f10581c, i10);
                        this.X = a0VarE222222222222222222222;
                        a0VarE222222222222222222222.e(s0VarE222222222222222222222);
                        return;
                    }
                    listI = null;
                    str = null;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222222222222 = bVar3222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222222222222;
                    a0VarE2222222222222222222222.e(s0VarE2222222222222222222222);
                    return;
                case 23:
                    str4 = "text/x-ssa";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222222222222 = bVar32222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222222222222;
                    a0VarE22222222222222222222222.e(s0VarE22222222222222222222222);
                    return;
                case 24:
                    s2.e eVarA = s2.e.a(new y(this.f10589k));
                    listI = eVarA.f13457a;
                    this.Y = eVarA.f13458b;
                    str4 = "video/hevc";
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222222222222222222 = bVar322222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222222222222222222;
                    a0VarE222222222222222222222222.e(s0VarE222222222222222222222222);
                    return;
                case 25:
                    str4 = "application/x-subrip";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222222222222222 = bVar3222222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222222222222222;
                    a0VarE2222222222222222222222222.e(s0VarE2222222222222222222222222);
                    return;
                case 26:
                    str4 = "video/mpeg2";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222222222222222 = bVar32222222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222222222222222;
                    a0VarE22222222222222222222222222.e(s0VarE22222222222222222222222222);
                    return;
                case 27:
                    str4 = "audio/eac3";
                    listI = null;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i12222222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar322222222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE222222222222222222222222222 = bVar322222222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i12222222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE222222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE222222222222222222222222222;
                    a0VarE222222222222222222222222222.e(s0VarE222222222222222222222222222);
                    return;
                case DnsRecordCodec.TYPE_AAAA /* 28 */:
                    listSingletonList = Collections.singletonList(this.f10589k);
                    str4 = "audio/flac";
                    listI = listSingletonList;
                    str = null;
                    iY = -1;
                    i8 = -1;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i122222222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar3222222222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE2222222222222222222222222222 = bVar3222222222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i122222222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE2222222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE2222222222222222222222222222;
                    a0VarE2222222222222222222222222222.e(s0VarE2222222222222222222222222222);
                    return;
                case 29:
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(this.f10589k);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    arrayList.add(byteBufferAllocate.order(byteOrder).putLong(this.R).array());
                    arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.S).array());
                    str4 = "audio/opus";
                    listI = arrayList;
                    str = null;
                    iY = -1;
                    i8 = 5760;
                    bArr = this.N;
                    if (bArr != null) {
                    }
                    str2 = str4;
                    int i1222222222222222222222222222222 = (this.V ? 1 : 0) | 0 | (!this.U ? 2 : 0);
                    s0.b bVar32222222222222222222222222222 = new s0.b();
                    if (!q.n(str2)) {
                    }
                    if (!e.f10550g0.containsKey(this.f10579a)) {
                    }
                    com.google.android.exoplayer2.s0 s0VarE22222222222222222222222222222 = bVar32222222222222222222222222222.R(i6).e0(str2).W(i8).V(this.W).g0(i1222222222222222222222222222222).T(listI).I(str).L(this.f10590l).E();
                    a0 a0VarE22222222222222222222222222222 = kVar.e(this.f10581c, i10);
                    this.X = a0VarE22222222222222222222222222222;
                    a0VarE22222222222222222222222222222.e(s0VarE22222222222222222222222222222);
                    return;
                default:
                    throw new f1("Unrecognized codec identifier.");
            }
        }

        public void f() {
            d dVar = this.T;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        public void j() {
            d dVar = this.T;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f10605a = new byte[10];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f10608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f10609e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10610f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10611g;

        public void a(c cVar) {
            if (this.f10607c > 0) {
                cVar.X.d(this.f10608d, this.f10609e, this.f10610f, this.f10611g, cVar.f10588j);
                this.f10607c = 0;
            }
        }

        public void b() {
            this.f10606b = false;
            this.f10607c = 0;
        }

        public void c(c cVar, long j6, int i6, int i7, int i8) {
            if (this.f10606b) {
                int i9 = this.f10607c;
                int i10 = i9 + 1;
                this.f10607c = i10;
                if (i9 == 0) {
                    this.f10608d = j6;
                    this.f10609e = i6;
                    this.f10610f = 0;
                }
                this.f10610f += i7;
                this.f10611g = i8;
                if (i10 >= 16) {
                    a(cVar);
                }
            }
        }

        public void d(j jVar) {
            if (this.f10606b) {
                return;
            }
            jVar.n(this.f10605a, 0, 10);
            jVar.g();
            if (com.google.android.exoplayer2.audio.b.i(this.f10605a) == 0) {
                return;
            }
            this.f10606b = true;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f10550g0 = Collections.unmodifiableMap(map);
    }

    public e() {
        this(0);
    }

    private void A() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f10561j.I(0);
    }

    private long B(long j6) throws f1 {
        long j7 = this.f10569r;
        if (j7 != -9223372036854775807L) {
            return com.google.android.exoplayer2.util.s0.F0(j6, j7, 1000L);
        }
        throw new f1("Can't scale timecode prior to timecodeScale being set.");
    }

    private static void C(String str, long j6, byte[] bArr) {
        byte[] bArrQ;
        int i6;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            bArrQ = q(j6, "%01d:%02d:%02d:%02d", 10000L);
            i6 = 21;
        } else {
            if (!str.equals("S_TEXT/UTF8")) {
                throw new IllegalArgumentException();
            }
            bArrQ = q(j6, "%02d:%02d:%02d,%03d", 1000L);
            i6 = 19;
        }
        System.arraycopy(bArrQ, 0, bArr, i6, bArrQ.length);
    }

    private int F(j jVar, c cVar, int i6) throws f1 {
        int i7;
        if ("S_TEXT/UTF8".equals(cVar.f10580b)) {
            G(jVar, f10546c0, i6);
        } else {
            if (!"S_TEXT/ASS".equals(cVar.f10580b)) {
                a0 a0Var = cVar.X;
                if (!this.U) {
                    if (cVar.f10586h) {
                        this.O &= -1073741825;
                        if (!this.V) {
                            jVar.readFully(this.f10558g.c(), 0, 1);
                            this.R++;
                            if ((this.f10558g.c()[0] & 128) == 128) {
                                throw new f1("Extension bit is set in signal byte");
                            }
                            this.Y = this.f10558g.c()[0];
                            this.V = true;
                        }
                        byte b6 = this.Y;
                        if ((b6 & 1) == 1) {
                            boolean z5 = (b6 & 2) == 2;
                            this.O |= 1073741824;
                            if (!this.Z) {
                                jVar.readFully(this.f10563l.c(), 0, 8);
                                this.R += 8;
                                this.Z = true;
                                this.f10558g.c()[0] = (byte) ((z5 ? 128 : 0) | 8);
                                this.f10558g.M(0);
                                a0Var.f(this.f10558g, 1, 1);
                                this.S++;
                                this.f10563l.M(0);
                                a0Var.f(this.f10563l, 8, 1);
                                this.S += 8;
                            }
                            if (z5) {
                                if (!this.W) {
                                    jVar.readFully(this.f10558g.c(), 0, 1);
                                    this.R++;
                                    this.f10558g.M(0);
                                    this.X = this.f10558g.A();
                                    this.W = true;
                                }
                                int i8 = this.X * 4;
                                this.f10558g.I(i8);
                                jVar.readFully(this.f10558g.c(), 0, i8);
                                this.R += i8;
                                short s5 = (short) ((this.X / 2) + 1);
                                int i9 = (s5 * 6) + 2;
                                ByteBuffer byteBuffer = this.f10566o;
                                if (byteBuffer == null || byteBuffer.capacity() < i9) {
                                    this.f10566o = ByteBuffer.allocate(i9);
                                }
                                this.f10566o.position(0);
                                this.f10566o.putShort(s5);
                                int i10 = 0;
                                int i11 = 0;
                                while (true) {
                                    i7 = this.X;
                                    if (i10 >= i7) {
                                        break;
                                    }
                                    int iE = this.f10558g.E();
                                    if (i10 % 2 == 0) {
                                        this.f10566o.putShort((short) (iE - i11));
                                    } else {
                                        this.f10566o.putInt(iE - i11);
                                    }
                                    i10++;
                                    i11 = iE;
                                }
                                int i12 = (i6 - this.R) - i11;
                                int i13 = i7 % 2;
                                ByteBuffer byteBuffer2 = this.f10566o;
                                if (i13 == 1) {
                                    byteBuffer2.putInt(i12);
                                } else {
                                    byteBuffer2.putShort((short) i12);
                                    this.f10566o.putInt(0);
                                }
                                this.f10564m.K(this.f10566o.array(), i9);
                                a0Var.f(this.f10564m, i9, 1);
                                this.S += i9;
                            }
                        }
                    } else {
                        byte[] bArr = cVar.f10587i;
                        if (bArr != null) {
                            this.f10561j.K(bArr, bArr.length);
                        }
                    }
                    if (cVar.f10584f > 0) {
                        this.O |= 268435456;
                        this.f10565n.I(0);
                        this.f10558g.I(4);
                        this.f10558g.c()[0] = (byte) ((i6 >> 24) & 255);
                        this.f10558g.c()[1] = (byte) ((i6 >> 16) & 255);
                        this.f10558g.c()[2] = (byte) ((i6 >> 8) & 255);
                        this.f10558g.c()[3] = (byte) (i6 & 255);
                        a0Var.f(this.f10558g, 4, 2);
                        this.S += 4;
                    }
                    this.U = true;
                }
                int iE2 = i6 + this.f10561j.e();
                if (!"V_MPEG4/ISO/AVC".equals(cVar.f10580b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f10580b)) {
                    if (cVar.T != null) {
                        com.google.android.exoplayer2.util.a.g(this.f10561j.e() == 0);
                        cVar.T.d(jVar);
                    }
                    while (true) {
                        int i14 = this.R;
                        if (i14 >= iE2) {
                            break;
                        }
                        int iH = H(jVar, a0Var, iE2 - i14);
                        this.R += iH;
                        this.S += iH;
                    }
                } else {
                    byte[] bArrC = this.f10557f.c();
                    bArrC[0] = 0;
                    bArrC[1] = 0;
                    bArrC[2] = 0;
                    int i15 = cVar.Y;
                    int i16 = 4 - i15;
                    while (this.R < iE2) {
                        int i17 = this.T;
                        if (i17 == 0) {
                            I(jVar, bArrC, i16, i15);
                            this.R += i15;
                            this.f10557f.M(0);
                            this.T = this.f10557f.E();
                            this.f10556e.M(0);
                            a0Var.a(this.f10556e, 4);
                            this.S += 4;
                        } else {
                            int iH2 = H(jVar, a0Var, i17);
                            this.R += iH2;
                            this.S += iH2;
                            this.T -= iH2;
                        }
                    }
                }
                if ("A_VORBIS".equals(cVar.f10580b)) {
                    this.f10559h.M(0);
                    a0Var.a(this.f10559h, 4);
                    this.S += 4;
                }
                return o();
            }
            G(jVar, f10548e0, i6);
        }
        return o();
    }

    private void G(j jVar, byte[] bArr, int i6) {
        int length = bArr.length + i6;
        if (this.f10562k.b() < length) {
            this.f10562k.J(Arrays.copyOf(bArr, length + i6));
        } else {
            System.arraycopy(bArr, 0, this.f10562k.c(), 0, bArr.length);
        }
        jVar.readFully(this.f10562k.c(), bArr.length, i6);
        this.f10562k.I(length);
    }

    private int H(j jVar, a0 a0Var, int i6) {
        int iA = this.f10561j.a();
        if (iA <= 0) {
            return a0Var.b(jVar, i6, false);
        }
        int iMin = Math.min(i6, iA);
        a0Var.a(this.f10561j, iMin);
        return iMin;
    }

    private void I(j jVar, byte[] bArr, int i6, int i7) {
        int iMin = Math.min(i7, this.f10561j.a());
        jVar.readFully(bArr, i6 + iMin, i7 - iMin);
        if (iMin > 0) {
            this.f10561j.i(bArr, i6, iMin);
        }
    }

    private x k() {
        com.google.android.exoplayer2.util.o oVar;
        com.google.android.exoplayer2.util.o oVar2;
        int i6;
        if (this.f10568q == -1 || this.f10571t == -9223372036854775807L || (oVar = this.C) == null || oVar.c() == 0 || (oVar2 = this.D) == null || oVar2.c() != this.C.c()) {
            this.C = null;
            this.D = null;
            return new x.b(this.f10571t);
        }
        int iC = this.C.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i7 = 0;
        for (int i8 = 0; i8 < iC; i8++) {
            jArrCopyOf3[i8] = this.C.b(i8);
            jArrCopyOf[i8] = this.f10568q + this.D.b(i8);
        }
        while (true) {
            i6 = iC - 1;
            if (i7 >= i6) {
                break;
            }
            int i9 = i7 + 1;
            iArrCopyOf[i7] = (int) (jArrCopyOf[i9] - jArrCopyOf[i7]);
            jArrCopyOf2[i7] = jArrCopyOf3[i9] - jArrCopyOf3[i7];
            i7 = i9;
        }
        iArrCopyOf[i6] = (int) ((this.f10568q + this.f10567p) - jArrCopyOf[i6]);
        long j6 = this.f10571t - jArrCopyOf3[i6];
        jArrCopyOf2[i6] = j6;
        if (j6 <= 0) {
            StringBuilder sb = new StringBuilder(72);
            sb.append("Discarding last cue point with unexpected duration: ");
            sb.append(j6);
            com.google.android.exoplayer2.util.n.h("MatroskaExtractor", sb.toString());
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i6);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i6);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i6);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i6);
        }
        this.C = null;
        this.D = null;
        return new c1.d(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void l(c cVar, long j6, int i6, int i7, int i8) {
        String str;
        d dVar = cVar.T;
        if (dVar != null) {
            dVar.c(cVar, j6, i6, i7, i8);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f10580b) || "S_TEXT/ASS".equals(cVar.f10580b)) {
                if (this.K > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j7 = this.I;
                    if (j7 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        C(cVar.f10580b, j7, this.f10562k.c());
                        a0 a0Var = cVar.X;
                        y yVar = this.f10562k;
                        a0Var.a(yVar, yVar.e());
                        i7 += this.f10562k.e();
                    }
                }
                com.google.android.exoplayer2.util.n.h("MatroskaExtractor", str);
            }
            if ((268435456 & i6) != 0) {
                if (this.K > 1) {
                    i6 &= -268435457;
                } else {
                    int iE = this.f10565n.e();
                    cVar.X.f(this.f10565n, iE, 2);
                    i7 += iE;
                }
            }
            cVar.X.d(j6, i6, i7, i8, cVar.f10588j);
        }
        this.F = true;
    }

    private static int[] n(int[] iArr, int i6) {
        return iArr == null ? new int[i6] : iArr.length >= i6 ? iArr : new int[Math.max(iArr.length * 2, i6)];
    }

    private int o() {
        int i6 = this.S;
        A();
        return i6;
    }

    private static byte[] q(long j6, String str, long j7) {
        com.google.android.exoplayer2.util.a.a(j6 != -9223372036854775807L);
        int i6 = (int) (j6 / 3600000000L);
        long j8 = j6 - (((long) (i6 * 3600)) * 1000000);
        int i7 = (int) (j8 / 60000000);
        long j9 = j8 - (((long) (i7 * 60)) * 1000000);
        int i8 = (int) (j9 / 1000000);
        return com.google.android.exoplayer2.util.s0.h0(String.format(Locale.US, str, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf((int) ((j9 - (((long) i8) * 1000000)) / j7))));
    }

    private static boolean v(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_AV1".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i[] x() {
        return new i[]{new e()};
    }

    private boolean y(w wVar, long j6) {
        if (this.f10576y) {
            this.A = j6;
            wVar.f3375a = this.f10577z;
            this.f10576y = false;
            return true;
        }
        if (this.f10573v) {
            long j7 = this.A;
            if (j7 != -1) {
                wVar.f3375a = j7;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    private void z(j jVar, int i6) {
        if (this.f10558g.e() >= i6) {
            return;
        }
        if (this.f10558g.b() < i6) {
            y yVar = this.f10558g;
            yVar.K(Arrays.copyOf(yVar.c(), Math.max(this.f10558g.c().length * 2, i6)), this.f10558g.e());
        }
        jVar.readFully(this.f10558g.c(), this.f10558g.e(), i6 - this.f10558g.e());
        this.f10558g.L(i6);
    }

    protected void D(int i6, long j6, long j7) throws f1 {
        if (i6 == 160) {
            this.Q = false;
            return;
        }
        if (i6 == 174) {
            this.f10572u = new c();
            return;
        }
        if (i6 == 187) {
            this.E = false;
            return;
        }
        if (i6 == 19899) {
            this.f10574w = -1;
            this.f10575x = -1L;
            return;
        }
        if (i6 == 20533) {
            this.f10572u.f10586h = true;
            return;
        }
        if (i6 == 21968) {
            this.f10572u.f10602x = true;
            return;
        }
        if (i6 == 408125543) {
            long j8 = this.f10568q;
            if (j8 != -1 && j8 != j6) {
                throw new f1("Multiple Segment elements not supported");
            }
            this.f10568q = j6;
            this.f10567p = j7;
            return;
        }
        if (i6 == 475249515) {
            this.C = new com.google.android.exoplayer2.util.o();
            this.D = new com.google.android.exoplayer2.util.o();
        } else if (i6 == 524531317 && !this.f10573v) {
            if (this.f10555d && this.f10577z != -1) {
                this.f10576y = true;
            } else {
                this.f10552a0.r(new x.b(this.f10571t));
                this.f10573v = true;
            }
        }
    }

    protected void E(int i6, String str) throws f1 {
        if (i6 == 134) {
            this.f10572u.f10580b = str;
            return;
        }
        if (i6 != 17026) {
            if (i6 == 21358) {
                this.f10572u.f10579a = str;
                return;
            } else {
                if (i6 != 2274716) {
                    return;
                }
                this.f10572u.W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
        sb.append("DocType ");
        sb.append(str);
        sb.append(" not supported");
        throw new f1(sb.toString());
    }

    @Override // c1.i
    public final void a() {
    }

    @Override // c1.i
    public final void c(k kVar) {
        this.f10552a0 = kVar;
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f10551a.c();
        this.f10553b.e();
        A();
        for (int i6 = 0; i6 < this.f10554c.size(); i6++) {
            ((c) this.f10554c.valueAt(i6)).j();
        }
    }

    @Override // c1.i
    public final int g(j jVar, w wVar) {
        this.F = false;
        boolean zB = true;
        while (zB && !this.F) {
            zB = this.f10551a.b(jVar);
            if (zB && y(wVar, jVar.p())) {
                return 1;
            }
        }
        if (zB) {
            return 0;
        }
        for (int i6 = 0; i6 < this.f10554c.size(); i6++) {
            ((c) this.f10554c.valueAt(i6)).f();
        }
        return -1;
    }

    @Override // c1.i
    public final boolean h(j jVar) {
        return new f().b(jVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0228, code lost:
    
        throw new com.google.android.exoplayer2.f1("EBML lacing sample size out of range.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void j(int i6, int i7, j jVar) throws f1 {
        long j6;
        int i8;
        int i9;
        int i10;
        if (i6 != 161 && i6 != 163) {
            if (i6 == 165) {
                if (this.G != 2) {
                    return;
                }
                t((c) this.f10554c.get(this.M), this.P, jVar, i7);
                return;
            }
            if (i6 == 16877) {
                s(this.f10572u, jVar, i7);
                return;
            }
            if (i6 == 16981) {
                byte[] bArr = new byte[i7];
                this.f10572u.f10587i = bArr;
                jVar.readFully(bArr, 0, i7);
                return;
            }
            if (i6 == 18402) {
                byte[] bArr2 = new byte[i7];
                jVar.readFully(bArr2, 0, i7);
                this.f10572u.f10588j = new a0.a(1, bArr2, 0, 0);
                return;
            }
            if (i6 == 21419) {
                Arrays.fill(this.f10560i.c(), (byte) 0);
                jVar.readFully(this.f10560i.c(), 4 - i7, i7);
                this.f10560i.M(0);
                this.f10574w = (int) this.f10560i.C();
                return;
            }
            if (i6 == 25506) {
                byte[] bArr3 = new byte[i7];
                this.f10572u.f10589k = bArr3;
                jVar.readFully(bArr3, 0, i7);
                return;
            } else if (i6 == 30322) {
                byte[] bArr4 = new byte[i7];
                this.f10572u.f10600v = bArr4;
                jVar.readFully(bArr4, 0, i7);
                return;
            } else {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i6);
                throw new f1(sb.toString());
            }
        }
        int i11 = 8;
        if (this.G == 0) {
            this.M = (int) this.f10553b.d(jVar, false, true, 8);
            this.N = this.f10553b.b();
            this.I = -9223372036854775807L;
            this.G = 1;
            this.f10558g.I(0);
        }
        c cVar = (c) this.f10554c.get(this.M);
        if (cVar == null) {
            jVar.h(i7 - this.N);
            this.G = 0;
            return;
        }
        if (this.G == 1) {
            z(jVar, 3);
            int i12 = (this.f10558g.c()[2] & 6) >> 1;
            byte b6 = 255;
            if (i12 == 0) {
                this.K = 1;
                int[] iArrN = n(this.L, 1);
                this.L = iArrN;
                iArrN[0] = (i7 - this.N) - 3;
            } else {
                int i13 = 4;
                z(jVar, 4);
                int i14 = (this.f10558g.c()[3] & 255) + 1;
                this.K = i14;
                int[] iArrN2 = n(this.L, i14);
                this.L = iArrN2;
                if (i12 == 2) {
                    int i15 = (i7 - this.N) - 4;
                    int i16 = this.K;
                    Arrays.fill(iArrN2, 0, i16, i15 / i16);
                } else if (i12 == 1) {
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        i8 = this.K;
                        if (i17 >= i8 - 1) {
                            break;
                        }
                        this.L[i17] = 0;
                        do {
                            i13++;
                            z(jVar, i13);
                            i9 = this.f10558g.c()[i13 - 1] & 255;
                            int[] iArr = this.L;
                            i10 = iArr[i17] + i9;
                            iArr[i17] = i10;
                        } while (i9 == 255);
                        i18 += i10;
                        i17++;
                    }
                    this.L[i8 - 1] = ((i7 - this.N) - i13) - i18;
                } else {
                    if (i12 != 3) {
                        StringBuilder sb2 = new StringBuilder(36);
                        sb2.append("Unexpected lacing value: ");
                        sb2.append(i12);
                        throw new f1(sb2.toString());
                    }
                    int i19 = 0;
                    int i20 = 0;
                    while (true) {
                        int i21 = this.K;
                        if (i19 >= i21 - 1) {
                            this.L[i21 - 1] = ((i7 - this.N) - i13) - i20;
                            break;
                        }
                        this.L[i19] = 0;
                        i13++;
                        z(jVar, i13);
                        int i22 = i13 - 1;
                        if (this.f10558g.c()[i22] == 0) {
                            throw new f1("No valid varint length mask found");
                        }
                        int i23 = 0;
                        while (true) {
                            if (i23 >= i11) {
                                j6 = 0;
                                break;
                            }
                            int i24 = 1 << (7 - i23);
                            if ((this.f10558g.c()[i22] & i24) != 0) {
                                int i25 = i13 + i23;
                                z(jVar, i25);
                                j6 = (~i24) & this.f10558g.c()[i22] & b6;
                                int i26 = i22 + 1;
                                while (i26 < i25) {
                                    j6 = (j6 << i11) | ((long) (this.f10558g.c()[i26] & b6));
                                    i26++;
                                    i25 = i25;
                                    i11 = 8;
                                    b6 = 255;
                                }
                                int i27 = i25;
                                if (i19 > 0) {
                                    j6 -= (1 << ((i23 * 7) + 6)) - 1;
                                }
                                i13 = i27;
                            } else {
                                i23++;
                                i11 = 8;
                                b6 = 255;
                            }
                        }
                        if (j6 < -2147483648L || j6 > 2147483647L) {
                            break;
                        }
                        int i28 = (int) j6;
                        int[] iArr2 = this.L;
                        if (i19 != 0) {
                            i28 += iArr2[i19 - 1];
                        }
                        iArr2[i19] = i28;
                        i20 += i28;
                        i19++;
                        i11 = 8;
                        b6 = 255;
                    }
                }
            }
            this.H = this.B + B((this.f10558g.c()[0] << 8) | (this.f10558g.c()[1] & 255));
            this.O = (cVar.f10582d == 2 || (i6 == 163 && (this.f10558g.c()[2] & 128) == 128)) ? 1 : 0;
            this.G = 2;
            this.J = 0;
        }
        if (i6 == 163) {
            while (true) {
                int i29 = this.J;
                if (i29 >= this.K) {
                    this.G = 0;
                    return;
                } else {
                    l(cVar, ((long) ((this.J * cVar.f10583e) / 1000)) + this.H, this.O, F(jVar, cVar, this.L[i29]), 0);
                    this.J++;
                }
            }
        } else {
            while (true) {
                int i30 = this.J;
                if (i30 >= this.K) {
                    return;
                }
                int[] iArr3 = this.L;
                iArr3[i30] = F(jVar, cVar, iArr3[i30]);
                this.J++;
            }
        }
    }

    protected void m(int i6) throws f1 {
        if (i6 == 160) {
            if (this.G != 2) {
                return;
            }
            int i7 = 0;
            for (int i8 = 0; i8 < this.K; i8++) {
                i7 += this.L[i8];
            }
            c cVar = (c) this.f10554c.get(this.M);
            for (int i9 = 0; i9 < this.K; i9++) {
                long j6 = ((long) ((cVar.f10583e * i9) / 1000)) + this.H;
                int i10 = this.O;
                if (i9 == 0 && !this.Q) {
                    i10 |= 1;
                }
                int i11 = this.L[i9];
                i7 -= i11;
                l(cVar, j6, i10, i11, i7);
            }
            this.G = 0;
            return;
        }
        if (i6 == 174) {
            if (v(this.f10572u.f10580b)) {
                c cVar2 = this.f10572u;
                cVar2.e(this.f10552a0, cVar2.f10581c);
                SparseArray sparseArray = this.f10554c;
                c cVar3 = this.f10572u;
                sparseArray.put(cVar3.f10581c, cVar3);
            }
            this.f10572u = null;
            return;
        }
        if (i6 == 19899) {
            int i12 = this.f10574w;
            if (i12 != -1) {
                long j7 = this.f10575x;
                if (j7 != -1) {
                    if (i12 == 475249515) {
                        this.f10577z = j7;
                        return;
                    }
                    return;
                }
            }
            throw new f1("Mandatory element SeekID or SeekPosition not found");
        }
        if (i6 == 25152) {
            c cVar4 = this.f10572u;
            if (cVar4.f10586h) {
                if (cVar4.f10588j == null) {
                    throw new f1("Encrypted Track found but ContentEncKeyID was not found");
                }
                cVar4.f10590l = new com.google.android.exoplayer2.drm.k(new k.b(p.f4076a, "video/webm", this.f10572u.f10588j.f3285b));
                return;
            }
            return;
        }
        if (i6 == 28032) {
            c cVar5 = this.f10572u;
            if (cVar5.f10586h && cVar5.f10587i != null) {
                throw new f1("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i6 == 357149030) {
            if (this.f10569r == -9223372036854775807L) {
                this.f10569r = 1000000L;
            }
            long j8 = this.f10570s;
            if (j8 != -9223372036854775807L) {
                this.f10571t = B(j8);
                return;
            }
            return;
        }
        if (i6 == 374648427) {
            if (this.f10554c.size() == 0) {
                throw new f1("No valid tracks were found");
            }
            this.f10552a0.g();
        } else if (i6 == 475249515 && !this.f10573v) {
            this.f10552a0.r(k());
            this.f10573v = true;
        }
    }

    protected void p(int i6, double d6) {
        if (i6 == 181) {
            this.f10572u.Q = (int) d6;
        }
        if (i6 == 17545) {
            this.f10570s = (long) d6;
            return;
        }
        switch (i6) {
            case 21969:
                this.f10572u.D = (float) d6;
                break;
            case 21970:
                this.f10572u.E = (float) d6;
                break;
            case 21971:
                this.f10572u.F = (float) d6;
                break;
            case 21972:
                this.f10572u.G = (float) d6;
                break;
            case 21973:
                this.f10572u.H = (float) d6;
                break;
            case 21974:
                this.f10572u.I = (float) d6;
                break;
            case 21975:
                this.f10572u.J = (float) d6;
                break;
            case 21976:
                this.f10572u.K = (float) d6;
                break;
            case 21977:
                this.f10572u.L = (float) d6;
                break;
            case 21978:
                this.f10572u.M = (float) d6;
                break;
            default:
                switch (i6) {
                    case 30323:
                        this.f10572u.f10597s = (float) d6;
                        break;
                    case 30324:
                        this.f10572u.f10598t = (float) d6;
                        break;
                    case 30325:
                        this.f10572u.f10599u = (float) d6;
                        break;
                }
                break;
        }
    }

    protected int r(int i6) {
        switch (i6) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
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
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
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

    protected void s(c cVar, j jVar, int i6) {
        if (cVar.f10585g != 1685485123 && cVar.f10585g != 1685480259) {
            jVar.h(i6);
            return;
        }
        byte[] bArr = new byte[i6];
        cVar.N = bArr;
        jVar.readFully(bArr, 0, i6);
    }

    protected void t(c cVar, int i6, j jVar, int i7) {
        if (i6 != 4 || !"V_VP9".equals(cVar.f10580b)) {
            jVar.h(i7);
        } else {
            this.f10565n.I(i7);
            jVar.readFully(this.f10565n.c(), 0, i7);
        }
    }

    protected void u(int i6, long j6) throws f1 {
        if (i6 == 20529) {
            if (j6 == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j6);
            sb.append(" not supported");
            throw new f1(sb.toString());
        }
        if (i6 == 20530) {
            if (j6 == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j6);
            sb2.append(" not supported");
            throw new f1(sb2.toString());
        }
        switch (i6) {
            case 131:
                this.f10572u.f10582d = (int) j6;
                return;
            case 136:
                this.f10572u.V = j6 == 1;
                return;
            case 155:
                this.I = B(j6);
                return;
            case 159:
                this.f10572u.O = (int) j6;
                return;
            case 176:
                this.f10572u.f10591m = (int) j6;
                return;
            case 179:
                this.C.a(B(j6));
                return;
            case 186:
                this.f10572u.f10592n = (int) j6;
                return;
            case 215:
                this.f10572u.f10581c = (int) j6;
                return;
            case 231:
                this.B = B(j6);
                return;
            case 238:
                this.P = (int) j6;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                this.D.a(j6);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16871:
                this.f10572u.f10585g = (int) j6;
                return;
            case 16980:
                if (j6 == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j6);
                sb3.append(" not supported");
                throw new f1(sb3.toString());
            case 17029:
                if (j6 < 1 || j6 > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j6);
                    sb4.append(" not supported");
                    throw new f1(sb4.toString());
                }
                return;
            case 17143:
                if (j6 == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(50);
                sb5.append("EBMLReadVersion ");
                sb5.append(j6);
                sb5.append(" not supported");
                throw new f1(sb5.toString());
            case 18401:
                if (j6 == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j6);
                sb6.append(" not supported");
                throw new f1(sb6.toString());
            case 18408:
                if (j6 == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j6);
                sb7.append(" not supported");
                throw new f1(sb7.toString());
            case 21420:
                this.f10575x = j6 + this.f10568q;
                return;
            case 21432:
                int i7 = (int) j6;
                if (i7 == 0) {
                    this.f10572u.f10601w = 0;
                    return;
                }
                if (i7 == 1) {
                    this.f10572u.f10601w = 2;
                    return;
                } else if (i7 == 3) {
                    this.f10572u.f10601w = 1;
                    return;
                } else {
                    if (i7 != 15) {
                        return;
                    }
                    this.f10572u.f10601w = 3;
                    return;
                }
            case 21680:
                this.f10572u.f10593o = (int) j6;
                return;
            case 21682:
                this.f10572u.f10595q = (int) j6;
                return;
            case 21690:
                this.f10572u.f10594p = (int) j6;
                return;
            case 21930:
                this.f10572u.U = j6 == 1;
                return;
            case 21998:
                this.f10572u.f10584f = (int) j6;
                return;
            case 22186:
                this.f10572u.R = j6;
                return;
            case 22203:
                this.f10572u.S = j6;
                return;
            case 25188:
                this.f10572u.P = (int) j6;
                return;
            case 30321:
                int i8 = (int) j6;
                if (i8 == 0) {
                    this.f10572u.f10596r = 0;
                    return;
                }
                if (i8 == 1) {
                    this.f10572u.f10596r = 1;
                    return;
                } else if (i8 == 2) {
                    this.f10572u.f10596r = 2;
                    return;
                } else {
                    if (i8 != 3) {
                        return;
                    }
                    this.f10572u.f10596r = 3;
                    return;
                }
            case 2352003:
                this.f10572u.f10583e = (int) j6;
                return;
            case 2807729:
                this.f10569r = j6;
                return;
            default:
                switch (i6) {
                    case 21945:
                        int i9 = (int) j6;
                        if (i9 == 1) {
                            this.f10572u.A = 2;
                            return;
                        } else {
                            if (i9 != 2) {
                                return;
                            }
                            this.f10572u.A = 1;
                            return;
                        }
                    case 21946:
                        int i10 = (int) j6;
                        if (i10 != 1) {
                            if (i10 == 16) {
                                this.f10572u.f10604z = 6;
                                return;
                            } else if (i10 == 18) {
                                this.f10572u.f10604z = 7;
                                return;
                            } else if (i10 != 6 && i10 != 7) {
                                return;
                            }
                        }
                        this.f10572u.f10604z = 3;
                        return;
                    case 21947:
                        c cVar = this.f10572u;
                        cVar.f10602x = true;
                        int i11 = (int) j6;
                        if (i11 == 1) {
                            cVar.f10603y = 1;
                            return;
                        }
                        if (i11 == 9) {
                            cVar.f10603y = 6;
                            return;
                        } else {
                            if (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) {
                                cVar.f10603y = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.f10572u.B = (int) j6;
                        return;
                    case 21949:
                        this.f10572u.C = (int) j6;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean w(int i6) {
        return i6 == 357149030 || i6 == 524531317 || i6 == 475249515 || i6 == 374648427;
    }

    public e(int i6) {
        this(new g1.a(), i6);
    }

    e(g1.c cVar, int i6) {
        this.f10568q = -1L;
        this.f10569r = -9223372036854775807L;
        this.f10570s = -9223372036854775807L;
        this.f10571t = -9223372036854775807L;
        this.f10577z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f10551a = cVar;
        cVar.a(new b());
        this.f10555d = (i6 & 1) == 0;
        this.f10553b = new g();
        this.f10554c = new SparseArray();
        this.f10558g = new y(4);
        this.f10559h = new y(ByteBuffer.allocate(4).putInt(-1).array());
        this.f10560i = new y(4);
        this.f10556e = new y(r.f4780a);
        this.f10557f = new y(4);
        this.f10561j = new y();
        this.f10562k = new y();
        this.f10563l = new y(8);
        this.f10564m = new y();
        this.f10565n = new y();
        this.L = new int[1];
    }
}
