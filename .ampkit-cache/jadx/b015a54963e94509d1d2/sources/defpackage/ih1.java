package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.common.collect.ImmutableList;
import com.luck.picture.lib.compress.Checker;
import io.flutter.embedding.android.KeyboardMap;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class ih1 extends wl3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f22229b = new a() { // from class: hh1
        @Override // ih1.a
        public final boolean a(int i, int i2, int i3, int i4, int i5) {
            return ih1.A(i, i2, i3, i4, i5);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a f22230a;

    public interface a {
        boolean a(int i, int i2, int i3, int i4, int i5);
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f22232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22233c;

        public b(int i, boolean z, int i2) {
            this.f22231a = i;
            this.f22232b = z;
            this.f22233c = i2;
        }
    }

    public ih1() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean A(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    private static int B(cq2 cq2Var, int i) {
        byte[] bArrE = cq2Var.e();
        int iF = cq2Var.f();
        int i2 = iF;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iF + i) {
                return i;
            }
            if ((bArrE[i2] & 255) == 255 && bArrE[i3] == 0) {
                System.arraycopy(bArrE, i2 + 2, bArrE, i3, (i - (i2 - iF)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static boolean C(cq2 cq2Var, int i, int i2, boolean z) {
        int I;
        long jI;
        int iL;
        int i3;
        int iF = cq2Var.f();
        while (true) {
            try {
                boolean z2 = true;
                if (cq2Var.a() < i2) {
                    return true;
                }
                if (i >= 3) {
                    I = cq2Var.o();
                    jI = cq2Var.H();
                    iL = cq2Var.L();
                } else {
                    I = cq2Var.I();
                    jI = cq2Var.I();
                    iL = 0;
                }
                if (I == 0 && jI == 0 && iL == 0) {
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jI) != 0) {
                        return false;
                    }
                    jI = (((jI >> 24) & 255) << 21) | (jI & 255) | (((jI >> 8) & 255) << 7) | (((jI >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iL & 64) != 0 ? 1 : 0;
                    if ((iL & 1) == 0) {
                        z2 = false;
                    }
                } else {
                    if (i == 3) {
                        i3 = (iL & 32) != 0 ? 1 : 0;
                        if ((iL & 128) == 0) {
                        }
                    } else {
                        i3 = 0;
                    }
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jI < i3) {
                    return false;
                }
                if (cq2Var.a() < jI) {
                    return false;
                }
                cq2Var.T((int) jI);
            } finally {
                cq2Var.S(iF);
            }
        }
    }

    private static byte[] d(byte[] bArr, int i, int i2) {
        return i2 <= i ? p54.f : Arrays.copyOfRange(bArr, i, i2);
    }

    private static ApicFrame f(cq2 cq2Var, int i, int i2) {
        int iZ;
        String str;
        int iF = cq2Var.F();
        Charset charsetW = w(iF);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        cq2Var.j(bArr, 0, i3);
        if (i2 == 2) {
            str = "image/" + lf.e(new String(bArr, 0, 3, iw.f22875b));
            if (Checker.MIME_TYPE_JPG.equals(str)) {
                str = Checker.MIME_TYPE_JPEG;
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = lf.e(new String(bArr, 0, iZ, iw.f22875b));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i4 = bArr[iZ + 1] & 255;
        int i5 = iZ + 2;
        int iY = y(bArr, i5, iF);
        return new ApicFrame(str, new String(bArr, i5, iY - i5, charsetW), i4, d(bArr, iY + v(iF), i3));
    }

    private static BinaryFrame g(cq2 cq2Var, int i, String str) {
        byte[] bArr = new byte[i];
        cq2Var.j(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    private static ChapterFrame h(cq2 cq2Var, int i, int i2, boolean z, int i3, @Nullable a aVar) {
        int iF = cq2Var.f();
        int iZ = z(cq2Var.e(), iF);
        String str = new String(cq2Var.e(), iF, iZ - iF, iw.f22875b);
        cq2Var.S(iZ + 1);
        int iO = cq2Var.o();
        int iO2 = cq2Var.o();
        long jH = cq2Var.H();
        long j = jH == KeyboardMap.kValueMask ? -1L : jH;
        long jH2 = cq2Var.H();
        long j2 = jH2 == KeyboardMap.kValueMask ? -1L : jH2;
        ArrayList arrayList = new ArrayList();
        int i4 = iF + i;
        while (cq2Var.f() < i4) {
            Id3Frame id3FrameK = k(i2, cq2Var, z, i3, aVar);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterFrame(str, iO, iO2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static ChapterTocFrame i(cq2 cq2Var, int i, int i2, boolean z, int i3, @Nullable a aVar) {
        int iF = cq2Var.f();
        int iZ = z(cq2Var.e(), iF);
        String str = new String(cq2Var.e(), iF, iZ - iF, iw.f22875b);
        cq2Var.S(iZ + 1);
        int iF2 = cq2Var.F();
        boolean z2 = (iF2 & 2) != 0;
        boolean z3 = (iF2 & 1) != 0;
        int iF3 = cq2Var.F();
        String[] strArr = new String[iF3];
        for (int i4 = 0; i4 < iF3; i4++) {
            int iF4 = cq2Var.f();
            int iZ2 = z(cq2Var.e(), iF4);
            strArr[i4] = new String(cq2Var.e(), iF4, iZ2 - iF4, iw.f22875b);
            cq2Var.S(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iF + i;
        while (cq2Var.f() < i5) {
            Id3Frame id3FrameK = k(i2, cq2Var, z, i3, aVar);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    @Nullable
    private static CommentFrame j(cq2 cq2Var, int i) {
        if (i < 4) {
            return null;
        }
        int iF = cq2Var.F();
        Charset charsetW = w(iF);
        byte[] bArr = new byte[3];
        cq2Var.j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        cq2Var.j(bArr2, 0, i2);
        int iY = y(bArr2, 0, iF);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iF);
        return new CommentFrame(str, str2, p(bArr2, iV, y(bArr2, iV, iF), charsetW));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea A[Catch: all -> 0x012e, TryCatch #0 {all -> 0x012e, blocks: (B:91:0x011c, B:159:0x01f4, B:93:0x0124, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:166:0x0112 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Id3Frame k(int i, cq2 cq2Var, boolean z, int i2, @Nullable a aVar) {
        int iJ;
        String str;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Id3Frame id3FrameJ;
        int iF = cq2Var.F();
        int iF2 = cq2Var.F();
        int iF3 = cq2Var.F();
        int iF4 = i >= 3 ? cq2Var.F() : 0;
        if (i == 4) {
            iJ = cq2Var.J();
            if (!z) {
                iJ = (((iJ >> 24) & 255) << 21) | (iJ & 255) | (((iJ >> 8) & 255) << 7) | (((iJ >> 16) & 255) << 14);
            }
        } else {
            iJ = i == 3 ? cq2Var.J() : cq2Var.I();
        }
        int iB = iJ;
        int iL = i >= 3 ? cq2Var.L() : 0;
        if (iF == 0 && iF2 == 0 && iF3 == 0 && iF4 == 0 && iB == 0 && iL == 0) {
            cq2Var.S(cq2Var.g());
            return null;
        }
        int iF5 = cq2Var.f() + iB;
        if (iF5 > cq2Var.g()) {
            yy1.i("Id3Decoder", "Frame size exceeds remaining tag data");
            cq2Var.S(cq2Var.g());
            return null;
        }
        if (aVar != null) {
            str = "Id3Decoder";
            i3 = iF5;
            i4 = iL;
            if (!aVar.a(i, iF, iF2, iF3, iF4)) {
                cq2Var.S(i3);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i3 = iF5;
            i4 = iL;
        }
        if (i == 3) {
            int i5 = i4;
            z3 = (i5 & 128) != 0;
            z4 = (i5 & 64) != 0;
            z2 = (i5 & 32) != 0;
            z6 = z3;
            z5 = false;
        } else {
            int i6 = i4;
            if (i == 4) {
                boolean z7 = (i6 & 64) != 0;
                boolean z8 = (i6 & 8) != 0;
                boolean z9 = (i6 & 4) != 0;
                z5 = (i6 & 2) != 0;
                boolean z10 = (i6 & 1) != 0;
                z2 = z7;
                z3 = z10;
                z6 = z8;
                z4 = z9;
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        }
        if (z6 || z4) {
            yy1.i(str, "Skipping unsupported compressed or encrypted frame");
            cq2Var.S(i3);
            return null;
        }
        if (z2) {
            iB--;
            cq2Var.T(1);
        }
        if (z3) {
            iB -= 4;
            cq2Var.T(4);
        }
        if (z5) {
            iB = B(cq2Var, iB);
        }
        try {
            if (iF == 84 && iF2 == 88 && iF3 == 88 && (i == 2 || iF4 == 88)) {
                id3FrameJ = s(cq2Var, iB);
            } else if (iF == 84) {
                id3FrameJ = q(cq2Var, iB, x(i, iF, iF2, iF3, iF4));
            } else if (iF == 87 && iF2 == 88 && iF3 == 88 && (i == 2 || iF4 == 88)) {
                id3FrameJ = u(cq2Var, iB);
            } else if (iF == 87) {
                id3FrameJ = t(cq2Var, iB, x(i, iF, iF2, iF3, iF4));
            } else if (iF == 80 && iF2 == 82 && iF3 == 73 && iF4 == 86) {
                id3FrameJ = o(cq2Var, iB);
            } else if (iF == 71 && iF2 == 69 && iF3 == 79 && (iF4 == 66 || i == 2)) {
                id3FrameJ = l(cq2Var, iB);
            } else if (i == 2) {
                if (iF == 80 && iF2 == 73 && iF3 == 67) {
                    id3FrameJ = f(cq2Var, iB, i);
                }
                id3FrameJ = (iF != 67 && iF2 == 79 && iF3 == 77 && (iF4 == 77 || i == 2)) ? j(cq2Var, iB) : (iF != 67 && iF2 == 72 && iF3 == 65 && iF4 == 80) ? h(cq2Var, iB, i, z, i2, aVar) : (iF != 67 && iF2 == 84 && iF3 == 79 && iF4 == 67) ? i(cq2Var, iB, i, z, i2, aVar) : (iF != 77 && iF2 == 76 && iF3 == 76 && iF4 == 84) ? n(cq2Var, iB) : g(cq2Var, iB, x(i, iF, iF2, iF3, iF4));
            } else if (iF == 65 && iF2 == 80 && iF3 == 73 && iF4 == 67) {
                id3FrameJ = f(cq2Var, iB, i);
            } else if (iF != 67) {
            }
            if (id3FrameJ == null) {
                yy1.i(str, "Failed to decode frame: id=" + x(i, iF, iF2, iF3, iF4) + ", frameSize=" + iB);
            }
            cq2Var.S(i3);
            return id3FrameJ;
        } catch (Throwable th) {
            cq2Var.S(i3);
            throw th;
        }
    }

    private static GeobFrame l(cq2 cq2Var, int i) {
        int iF = cq2Var.F();
        Charset charsetW = w(iF);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        cq2Var.j(bArr, 0, i2);
        int iZ = z(bArr, 0);
        String str = new String(bArr, 0, iZ, iw.f22875b);
        int i3 = iZ + 1;
        int iY = y(bArr, i3, iF);
        String strP = p(bArr, i3, iY, charsetW);
        int iV = iY + v(iF);
        int iY2 = y(bArr, iV, iF);
        return new GeobFrame(str, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iF), i2));
    }

    @Nullable
    private static b m(cq2 cq2Var) {
        if (cq2Var.a() < 10) {
            yy1.i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int I = cq2Var.I();
        boolean z = false;
        if (I != 4801587) {
            yy1.i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(I)));
            return null;
        }
        int iF = cq2Var.F();
        cq2Var.T(1);
        int iF2 = cq2Var.F();
        int iE = cq2Var.E();
        if (iF == 2) {
            if ((iF2 & 64) != 0) {
                yy1.i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iF == 3) {
            if ((iF2 & 64) != 0) {
                int iO = cq2Var.o();
                cq2Var.T(iO);
                iE -= iO + 4;
            }
        } else {
            if (iF != 4) {
                yy1.i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iF);
                return null;
            }
            if ((iF2 & 64) != 0) {
                int iE2 = cq2Var.E();
                cq2Var.T(iE2 - 4);
                iE -= iE2;
            }
            if ((iF2 & 16) != 0) {
                iE -= 10;
            }
        }
        if (iF < 4 && (iF2 & 128) != 0) {
            z = true;
        }
        return new b(iF, z, iE);
    }

    private static MlltFrame n(cq2 cq2Var, int i) {
        int iL = cq2Var.L();
        int I = cq2Var.I();
        int I2 = cq2Var.I();
        int iF = cq2Var.F();
        int iF2 = cq2Var.F();
        bq2 bq2Var = new bq2();
        bq2Var.m(cq2Var);
        int i2 = ((i - 10) * 8) / (iF + iF2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iH = bq2Var.h(iF);
            int iH2 = bq2Var.h(iF2);
            iArr[i3] = iH;
            iArr2[i3] = iH2;
        }
        return new MlltFrame(iL, I, I2, iArr, iArr2);
    }

    private static PrivFrame o(cq2 cq2Var, int i) {
        byte[] bArr = new byte[i];
        cq2Var.j(bArr, 0, i);
        int iZ = z(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iZ, iw.f22875b), d(bArr, iZ + 1, i));
    }

    private static String p(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    @Nullable
    private static TextInformationFrame q(cq2 cq2Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iF = cq2Var.F();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        cq2Var.j(bArr, 0, i2);
        return new TextInformationFrame(str, null, r(bArr, iF, 0));
    }

    private static ImmutableList<String> r(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return ImmutableList.of("");
        }
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        int iY = y(bArr, i2, i);
        while (i2 < iY) {
            aVarBuilder.a(new String(bArr, i2, iY - i2, w(i)));
            i2 = v(i) + iY;
            iY = y(bArr, i2, i);
        }
        ImmutableList<String> immutableListL = aVarBuilder.l();
        return immutableListL.isEmpty() ? ImmutableList.of("") : immutableListL;
    }

    @Nullable
    private static TextInformationFrame s(cq2 cq2Var, int i) {
        if (i < 1) {
            return null;
        }
        int iF = cq2Var.F();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        cq2Var.j(bArr, 0, i2);
        int iY = y(bArr, 0, iF);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iY, w(iF)), r(bArr, iF, iY + v(iF)));
    }

    private static UrlLinkFrame t(cq2 cq2Var, int i, String str) {
        byte[] bArr = new byte[i];
        cq2Var.j(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, z(bArr, 0), iw.f22875b));
    }

    @Nullable
    private static UrlLinkFrame u(cq2 cq2Var, int i) {
        if (i < 1) {
            return null;
        }
        int iF = cq2Var.F();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        cq2Var.j(bArr, 0, i2);
        int iY = y(bArr, 0, iF);
        String str = new String(bArr, 0, iY, w(iF));
        int iV = iY + v(iF);
        return new UrlLinkFrame("WXXX", str, p(bArr, iV, z(bArr, iV), iw.f22875b));
    }

    private static int v(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static Charset w(int i) {
        return i != 1 ? i != 2 ? i != 3 ? iw.f22875b : iw.f22876c : iw.d : iw.f;
    }

    private static String x(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int y(byte[] bArr, int i, int i2) {
        int iZ = z(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    @Override // defpackage.wl3
    @Nullable
    protected Metadata b(fa2 fa2Var, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    @Nullable
    public Metadata e(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        cq2 cq2Var = new cq2(bArr, i);
        b bVarM = m(cq2Var);
        if (bVarM == null) {
            return null;
        }
        int iF = cq2Var.f();
        int i2 = bVarM.f22231a == 2 ? 6 : 10;
        int iB = bVarM.f22233c;
        if (bVarM.f22232b) {
            iB = B(cq2Var, bVarM.f22233c);
        }
        cq2Var.R(iF + iB);
        boolean z = false;
        if (!C(cq2Var, bVarM.f22231a, i2, false)) {
            if (bVarM.f22231a != 4 || !C(cq2Var, 4, i2, true)) {
                yy1.i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f22231a);
                return null;
            }
            z = true;
        }
        while (cq2Var.a() >= i2) {
            Id3Frame id3FrameK = k(bVarM.f22231a, cq2Var, z, i2, this.f22230a);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new Metadata(arrayList);
    }

    public ih1(@Nullable a aVar) {
        this.f22230a = aVar;
    }
}
