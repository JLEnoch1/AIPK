package s1;

import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.util.y;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class h extends n1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13414b = new a() { // from class: s1.g
        @Override // s1.h.a
        public final boolean a(int i6, int i7, int i8, int i9, int i10) {
            return h.z(i6, i7, i8, i9, i10);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13415a;

    public interface a {
        boolean a(int i6, int i7, int i8, int i9, int i10);
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f13417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13418c;

        public b(int i6, boolean z5, int i7) {
            this.f13416a = i6;
            this.f13417b = z5;
            this.f13418c = i7;
        }
    }

    public h() {
        this(null);
    }

    private static int A(y yVar, int i6) {
        byte[] bArrC = yVar.c();
        int iD = yVar.d();
        int i7 = iD;
        while (true) {
            int i8 = i7 + 1;
            if (i8 >= iD + i6) {
                return i6;
            }
            if ((bArrC[i7] & 255) == 255 && bArrC[i8] == 0) {
                System.arraycopy(bArrC, i7 + 2, bArrC, i8, (i6 - (i7 - iD)) - 2);
                i6--;
            }
            i7 = i8;
        }
    }

    private static boolean B(y yVar, int i6, int i7, boolean z5) {
        int iD;
        long jD;
        int iG;
        int i8;
        int iD2 = yVar.d();
        while (true) {
            try {
                boolean z6 = true;
                if (yVar.a() < i7) {
                    return true;
                }
                if (i6 >= 3) {
                    iD = yVar.k();
                    jD = yVar.C();
                    iG = yVar.G();
                } else {
                    iD = yVar.D();
                    jD = yVar.D();
                    iG = 0;
                }
                if (iD == 0 && jD == 0 && iG == 0) {
                    return true;
                }
                if (i6 == 4 && !z5) {
                    if ((8421504 & jD) != 0) {
                        return false;
                    }
                    jD = (((jD >> 24) & 255) << 21) | (jD & 255) | (((jD >> 8) & 255) << 7) | (((jD >> 16) & 255) << 14);
                }
                if (i6 == 4) {
                    i8 = (iG & 64) != 0 ? 1 : 0;
                    if ((iG & 1) == 0) {
                        z6 = false;
                    }
                } else {
                    if (i6 == 3) {
                        i8 = (iG & 32) != 0 ? 1 : 0;
                        if ((iG & 128) == 0) {
                        }
                    } else {
                        i8 = 0;
                    }
                    z6 = false;
                }
                if (z6) {
                    i8 += 4;
                }
                if (jD < i8) {
                    return false;
                }
                if (yVar.a() < jD) {
                    return false;
                }
                yVar.N((int) jD);
            } finally {
                yVar.M(iD2);
            }
        }
    }

    private static byte[] d(byte[] bArr, int i6, int i7) {
        return i7 <= i6 ? s0.f4806f : Arrays.copyOfRange(bArr, i6, i7);
    }

    private static s1.a f(y yVar, int i6, int i7) {
        int iY;
        String strConcat;
        int iA = yVar.A();
        String strV = v(iA);
        int i8 = i6 - 1;
        byte[] bArr = new byte[i8];
        yVar.i(bArr, 0, i8);
        if (i7 == 2) {
            String strValueOf = String.valueOf(s0.S0(new String(bArr, 0, 3, "ISO-8859-1")));
            strConcat = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iY = 2;
        } else {
            iY = y(bArr, 0);
            String strS0 = s0.S0(new String(bArr, 0, iY, "ISO-8859-1"));
            if (strS0.indexOf(47) != -1) {
                strConcat = strS0;
            } else if (strS0.length() != 0) {
                strConcat = "image/".concat(strS0);
            } else {
                strS0 = new String("image/");
                strConcat = strS0;
            }
        }
        int i9 = bArr[iY + 1] & 255;
        int i10 = iY + 2;
        int iX = x(bArr, i10, iA);
        return new s1.a(strConcat, new String(bArr, i10, iX - i10, strV), i9, d(bArr, iX + u(iA), i8));
    }

    private static s1.b g(y yVar, int i6, String str) {
        byte[] bArr = new byte[i6];
        yVar.i(bArr, 0, i6);
        return new s1.b(str, bArr);
    }

    private static c h(y yVar, int i6, int i7, boolean z5, int i8, a aVar) {
        int iD = yVar.d();
        int iY = y(yVar.c(), iD);
        String str = new String(yVar.c(), iD, iY - iD, "ISO-8859-1");
        yVar.M(iY + 1);
        int iK = yVar.k();
        int iK2 = yVar.k();
        long jC = yVar.C();
        long j6 = jC == 4294967295L ? -1L : jC;
        long jC2 = yVar.C();
        long j7 = jC2 == 4294967295L ? -1L : jC2;
        ArrayList arrayList = new ArrayList();
        int i9 = iD + i6;
        while (yVar.d() < i9) {
            i iVarK = k(i7, yVar, z5, i8, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iK, iK2, j6, j7, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(y yVar, int i6, int i7, boolean z5, int i8, a aVar) {
        int iD = yVar.d();
        int iY = y(yVar.c(), iD);
        String str = new String(yVar.c(), iD, iY - iD, "ISO-8859-1");
        yVar.M(iY + 1);
        int iA = yVar.A();
        boolean z6 = (iA & 2) != 0;
        boolean z7 = (iA & 1) != 0;
        int iA2 = yVar.A();
        String[] strArr = new String[iA2];
        for (int i9 = 0; i9 < iA2; i9++) {
            int iD2 = yVar.d();
            int iY2 = y(yVar.c(), iD2);
            strArr[i9] = new String(yVar.c(), iD2, iY2 - iD2, "ISO-8859-1");
            yVar.M(iY2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i10 = iD + i6;
        while (yVar.d() < i10) {
            i iVarK = k(i7, yVar, z5, i8, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z6, z7, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(y yVar, int i6) {
        if (i6 < 4) {
            return null;
        }
        int iA = yVar.A();
        String strV = v(iA);
        byte[] bArr = new byte[3];
        yVar.i(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i7 = i6 - 4;
        byte[] bArr2 = new byte[i7];
        yVar.i(bArr2, 0, i7);
        int iX = x(bArr2, 0, iA);
        String str2 = new String(bArr2, 0, iX, strV);
        int iU = iX + u(iA);
        return new e(str, str2, p(bArr2, iU, x(bArr2, iU, iA), strV));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea A[Catch: all -> 0x012e, UnsupportedEncodingException -> 0x0222, TryCatch #0 {UnsupportedEncodingException -> 0x0222, blocks: (B:91:0x011c, B:159:0x01f4, B:93:0x0124, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:169:0x0112, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static i k(int i6, y yVar, boolean z5, int i7, a aVar) {
        int iE;
        String str;
        int i8;
        int i9;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        i iVarJ;
        int iA = yVar.A();
        int iA2 = yVar.A();
        int iA3 = yVar.A();
        int iA4 = i6 >= 3 ? yVar.A() : 0;
        if (i6 == 4) {
            iE = yVar.E();
            if (!z5) {
                iE = (((iE >> 24) & 255) << 21) | (iE & 255) | (((iE >> 8) & 255) << 7) | (((iE >> 16) & 255) << 14);
            }
        } else {
            iE = i6 == 3 ? yVar.E() : yVar.D();
        }
        int iA5 = iE;
        int iG = i6 >= 3 ? yVar.G() : 0;
        if (iA == 0 && iA2 == 0 && iA3 == 0 && iA4 == 0 && iA5 == 0 && iG == 0) {
            yVar.M(yVar.e());
            return null;
        }
        int iD = yVar.d() + iA5;
        if (iD > yVar.e()) {
            com.google.android.exoplayer2.util.n.h("Id3Decoder", "Frame size exceeds remaining tag data");
            yVar.M(yVar.e());
            return null;
        }
        if (aVar != null) {
            str = "Id3Decoder";
            i8 = iD;
            i9 = iG;
            if (!aVar.a(i6, iA, iA2, iA3, iA4)) {
                yVar.M(i8);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i8 = iD;
            i9 = iG;
        }
        if (i6 == 3) {
            int i10 = i9;
            z7 = (i10 & 128) != 0;
            z8 = (i10 & 64) != 0;
            z6 = (i10 & 32) != 0;
            z10 = z7;
            z9 = false;
        } else {
            int i11 = i9;
            if (i6 == 4) {
                boolean z11 = (i11 & 64) != 0;
                boolean z12 = (i11 & 8) != 0;
                boolean z13 = (i11 & 4) != 0;
                z9 = (i11 & 2) != 0;
                boolean z14 = (i11 & 1) != 0;
                z6 = z11;
                z7 = z14;
                z10 = z12;
                z8 = z13;
            } else {
                z6 = false;
                z7 = false;
                z8 = false;
                z9 = false;
                z10 = false;
            }
        }
        if (z10 || z8) {
            com.google.android.exoplayer2.util.n.h(str, "Skipping unsupported compressed or encrypted frame");
            yVar.M(i8);
            return null;
        }
        if (z6) {
            iA5--;
            yVar.N(1);
        }
        if (z7) {
            iA5 -= 4;
            yVar.N(4);
        }
        if (z9) {
            iA5 = A(yVar, iA5);
        }
        try {
            try {
                if (iA == 84 && iA2 == 88 && iA3 == 88 && (i6 == 2 || iA4 == 88)) {
                    iVarJ = r(yVar, iA5);
                } else if (iA == 84) {
                    iVarJ = q(yVar, iA5, w(i6, iA, iA2, iA3, iA4));
                } else if (iA == 87 && iA2 == 88 && iA3 == 88 && (i6 == 2 || iA4 == 88)) {
                    iVarJ = t(yVar, iA5);
                } else if (iA == 87) {
                    iVarJ = s(yVar, iA5, w(i6, iA, iA2, iA3, iA4));
                } else if (iA == 80 && iA2 == 82 && iA3 == 73 && iA4 == 86) {
                    iVarJ = o(yVar, iA5);
                } else if (iA == 71 && iA2 == 69 && iA3 == 79 && (iA4 == 66 || i6 == 2)) {
                    iVarJ = l(yVar, iA5);
                } else if (i6 == 2) {
                    if (iA == 80 && iA2 == 73 && iA3 == 67) {
                        iVarJ = f(yVar, iA5, i6);
                    }
                    iVarJ = (iA != 67 && iA2 == 79 && iA3 == 77 && (iA4 == 77 || i6 == 2)) ? j(yVar, iA5) : (iA != 67 && iA2 == 72 && iA3 == 65 && iA4 == 80) ? h(yVar, iA5, i6, z5, i7, aVar) : (iA != 67 && iA2 == 84 && iA3 == 79 && iA4 == 67) ? i(yVar, iA5, i6, z5, i7, aVar) : (iA != 77 && iA2 == 76 && iA3 == 76 && iA4 == 84) ? n(yVar, iA5) : g(yVar, iA5, w(i6, iA, iA2, iA3, iA4));
                } else if (iA == 65 && iA2 == 80 && iA3 == 73 && iA4 == 67) {
                    iVarJ = f(yVar, iA5, i6);
                } else if (iA != 67) {
                }
                if (iVarJ == null) {
                    String strW = w(i6, iA, iA2, iA3, iA4);
                    StringBuilder sb = new StringBuilder(String.valueOf(strW).length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(strW);
                    sb.append(", frameSize=");
                    sb.append(iA5);
                    com.google.android.exoplayer2.util.n.h(str, sb.toString());
                }
                yVar.M(i8);
                return iVarJ;
            } catch (UnsupportedEncodingException unused) {
                com.google.android.exoplayer2.util.n.h(str, "Unsupported character encoding");
                yVar.M(i8);
                return null;
            }
        } catch (Throwable th) {
            yVar.M(i8);
            throw th;
        }
    }

    private static f l(y yVar, int i6) {
        int iA = yVar.A();
        String strV = v(iA);
        int i7 = i6 - 1;
        byte[] bArr = new byte[i7];
        yVar.i(bArr, 0, i7);
        int iY = y(bArr, 0);
        String str = new String(bArr, 0, iY, "ISO-8859-1");
        int i8 = iY + 1;
        int iX = x(bArr, i8, iA);
        String strP = p(bArr, i8, iX, strV);
        int iU = iX + u(iA);
        int iX2 = x(bArr, iU, iA);
        return new f(str, strP, p(bArr, iU, iX2, strV), d(bArr, iX2 + u(iA), i7));
    }

    private static b m(y yVar) {
        String string;
        if (yVar.a() >= 10) {
            int iD = yVar.D();
            boolean z5 = false;
            if (iD != 4801587) {
                String strValueOf = String.valueOf(String.format("%06X", Integer.valueOf(iD)));
                com.google.android.exoplayer2.util.n.h("Id3Decoder", strValueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(strValueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
                return null;
            }
            int iA = yVar.A();
            yVar.N(1);
            int iA2 = yVar.A();
            int iZ = yVar.z();
            if (iA == 2) {
                if ((iA2 & 64) != 0) {
                    string = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                }
                if (iA < 4 && (iA2 & 128) != 0) {
                    z5 = true;
                }
                return new b(iA, z5, iZ);
            }
            if (iA == 3) {
                if ((iA2 & 64) != 0) {
                    int iK = yVar.k();
                    yVar.N(iK);
                    iZ -= iK + 4;
                }
            } else if (iA == 4) {
                if ((iA2 & 64) != 0) {
                    int iZ2 = yVar.z();
                    yVar.N(iZ2 - 4);
                    iZ -= iZ2;
                }
                if ((iA2 & 16) != 0) {
                    iZ -= 10;
                }
            } else {
                StringBuilder sb = new StringBuilder(57);
                sb.append("Skipped ID3 tag with unsupported majorVersion=");
                sb.append(iA);
                string = sb.toString();
            }
            if (iA < 4) {
                z5 = true;
            }
            return new b(iA, z5, iZ);
        }
        string = "Data too short to be an ID3 tag";
        com.google.android.exoplayer2.util.n.h("Id3Decoder", string);
        return null;
    }

    private static k n(y yVar, int i6) {
        int iG = yVar.G();
        int iD = yVar.D();
        int iD2 = yVar.D();
        int iA = yVar.A();
        int iA2 = yVar.A();
        x xVar = new x();
        xVar.m(yVar);
        int i7 = ((i6 - 10) * 8) / (iA + iA2);
        int[] iArr = new int[i7];
        int[] iArr2 = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            int iH = xVar.h(iA);
            int iH2 = xVar.h(iA2);
            iArr[i8] = iH;
            iArr2[i8] = iH2;
        }
        return new k(iG, iD, iD2, iArr, iArr2);
    }

    private static l o(y yVar, int i6) {
        byte[] bArr = new byte[i6];
        yVar.i(bArr, 0, i6);
        int iY = y(bArr, 0);
        return new l(new String(bArr, 0, iY, "ISO-8859-1"), d(bArr, iY + 1, i6));
    }

    private static String p(byte[] bArr, int i6, int i7, String str) {
        return (i7 <= i6 || i7 > bArr.length) ? HttpUrl.FRAGMENT_ENCODE_SET : new String(bArr, i6, i7 - i6, str);
    }

    private static m q(y yVar, int i6, String str) {
        if (i6 < 1) {
            return null;
        }
        int iA = yVar.A();
        String strV = v(iA);
        int i7 = i6 - 1;
        byte[] bArr = new byte[i7];
        yVar.i(bArr, 0, i7);
        return new m(str, null, new String(bArr, 0, x(bArr, 0, iA), strV));
    }

    private static m r(y yVar, int i6) {
        if (i6 < 1) {
            return null;
        }
        int iA = yVar.A();
        String strV = v(iA);
        int i7 = i6 - 1;
        byte[] bArr = new byte[i7];
        yVar.i(bArr, 0, i7);
        int iX = x(bArr, 0, iA);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iA);
        return new m("TXXX", str, p(bArr, iU, x(bArr, iU, iA), strV));
    }

    private static n s(y yVar, int i6, String str) {
        byte[] bArr = new byte[i6];
        yVar.i(bArr, 0, i6);
        return new n(str, null, new String(bArr, 0, y(bArr, 0), "ISO-8859-1"));
    }

    private static n t(y yVar, int i6) {
        if (i6 < 1) {
            return null;
        }
        int iA = yVar.A();
        String strV = v(iA);
        int i7 = i6 - 1;
        byte[] bArr = new byte[i7];
        yVar.i(bArr, 0, i7);
        int iX = x(bArr, 0, iA);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iA);
        return new n("WXXX", str, p(bArr, iU, y(bArr, iU), "ISO-8859-1"));
    }

    private static int u(int i6) {
        return (i6 == 0 || i6 == 3) ? 1 : 2;
    }

    private static String v(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    private static String w(int i6, int i7, int i8, int i9, int i10) {
        return i6 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
    }

    private static int x(byte[] bArr, int i6, int i7) {
        int iY = y(bArr, i6);
        if (i7 == 0 || i7 == 3) {
            return iY;
        }
        while (iY < bArr.length - 1) {
            if (iY % 2 == 0 && bArr[iY + 1] == 0) {
                return iY;
            }
            iY = y(bArr, iY + 1);
        }
        return bArr.length;
    }

    private static int y(byte[] bArr, int i6) {
        while (i6 < bArr.length) {
            if (bArr[i6] == 0) {
                return i6;
            }
            i6++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean z(int i6, int i7, int i8, int i9, int i10) {
        return false;
    }

    @Override // n1.h
    protected n1.a b(n1.e eVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public n1.a e(byte[] bArr, int i6) {
        ArrayList arrayList = new ArrayList();
        y yVar = new y(bArr, i6);
        b bVarM = m(yVar);
        if (bVarM == null) {
            return null;
        }
        int iD = yVar.d();
        int i7 = bVarM.f13416a == 2 ? 6 : 10;
        int iA = bVarM.f13418c;
        if (bVarM.f13417b) {
            iA = A(yVar, bVarM.f13418c);
        }
        yVar.L(iD + iA);
        boolean z5 = false;
        if (!B(yVar, bVarM.f13416a, i7, false)) {
            if (bVarM.f13416a != 4 || !B(yVar, 4, i7, true)) {
                int i8 = bVarM.f13416a;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i8);
                com.google.android.exoplayer2.util.n.h("Id3Decoder", sb.toString());
                return null;
            }
            z5 = true;
        }
        while (yVar.a() >= i7) {
            i iVarK = k(bVarM.f13416a, yVar, z5, i7, this.f13415a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new n1.a(arrayList);
    }

    public h(a aVar) {
        this.f13415a = aVar;
    }
}
