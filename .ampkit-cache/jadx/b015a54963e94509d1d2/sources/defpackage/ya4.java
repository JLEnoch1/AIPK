package defpackage;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ya4 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f28351c;
        public final int d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f28349a = i;
            this.f28350b = i2;
            this.f28351c = jArr;
            this.d = i3;
            this.e = z;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f28353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28354c;

        public b(String str, String[] strArr, int i) {
            this.f28352a = str;
            this.f28353b = strArr;
            this.f28354c = i;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28357c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.f28355a = z;
            this.f28356b = i;
            this.f28357c = i2;
            this.d = i3;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28360c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f28358a = i;
            this.f28359b = i2;
            this.f28360c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = z;
            this.j = bArr;
        }
    }

    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    private static long b(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    @Nullable
    public static Metadata c(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrX0 = p54.X0(str, ContainerUtils.KEY_VALUE_DELIMITER);
            if (strArrX0.length != 2) {
                yy1.i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrX0[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.a(new cq2(Base64.decode(strArrX0[1], 0))));
                } catch (RuntimeException e) {
                    yy1.j("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(strArrX0[0], strArrX0[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static a d(wa4 wa4Var) throws ParserException {
        if (wa4Var.d(24) != 5653314) {
            throw ParserException.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + wa4Var.b(), null);
        }
        int iD = wa4Var.d(16);
        int iD2 = wa4Var.d(24);
        long[] jArr = new long[iD2];
        boolean zC = wa4Var.c();
        long jB = 0;
        if (zC) {
            int iD3 = wa4Var.d(5) + 1;
            int i = 0;
            while (i < iD2) {
                int iD4 = wa4Var.d(a(iD2 - i));
                for (int i2 = 0; i2 < iD4 && i < iD2; i2++) {
                    jArr[i] = iD3;
                    i++;
                }
                iD3++;
            }
        } else {
            boolean zC2 = wa4Var.c();
            for (int i3 = 0; i3 < iD2; i3++) {
                if (!zC2) {
                    jArr[i3] = wa4Var.d(5) + 1;
                } else if (wa4Var.c()) {
                    jArr[i3] = wa4Var.d(5) + 1;
                } else {
                    jArr[i3] = 0;
                }
            }
        }
        int iD5 = wa4Var.d(4);
        if (iD5 > 2) {
            throw ParserException.createForMalformedContainer("lookup type greater than 2 not decodable: " + iD5, null);
        }
        if (iD5 == 1 || iD5 == 2) {
            wa4Var.e(32);
            wa4Var.e(32);
            int iD6 = wa4Var.d(4) + 1;
            wa4Var.e(1);
            if (iD5 != 1) {
                jB = ((long) iD2) * ((long) iD);
            } else if (iD != 0) {
                jB = b(iD2, iD);
            }
            wa4Var.e((int) (jB * ((long) iD6)));
        }
        return new a(iD, iD2, jArr, iD5, zC);
    }

    private static void e(wa4 wa4Var) throws ParserException {
        int iD = wa4Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            int iD2 = wa4Var.d(16);
            if (iD2 == 0) {
                wa4Var.e(8);
                wa4Var.e(16);
                wa4Var.e(16);
                wa4Var.e(6);
                wa4Var.e(8);
                int iD3 = wa4Var.d(4) + 1;
                for (int i2 = 0; i2 < iD3; i2++) {
                    wa4Var.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw ParserException.createForMalformedContainer("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = wa4Var.d(5);
                int[] iArr = new int[iD4];
                int i3 = -1;
                for (int i4 = 0; i4 < iD4; i4++) {
                    int iD5 = wa4Var.d(4);
                    iArr[i4] = iD5;
                    if (iD5 > i3) {
                        i3 = iD5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = wa4Var.d(3) + 1;
                    int iD6 = wa4Var.d(2);
                    if (iD6 > 0) {
                        wa4Var.e(8);
                    }
                    for (int i7 = 0; i7 < (1 << iD6); i7++) {
                        wa4Var.e(8);
                    }
                }
                wa4Var.e(2);
                int iD7 = wa4Var.d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iD4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        wa4Var.e(iD7);
                        i9++;
                    }
                }
            }
        }
    }

    private static void f(int i, wa4 wa4Var) throws ParserException {
        int iD = wa4Var.d(6) + 1;
        for (int i2 = 0; i2 < iD; i2++) {
            int iD2 = wa4Var.d(16);
            if (iD2 != 0) {
                yy1.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = wa4Var.c() ? wa4Var.d(4) + 1 : 1;
                if (wa4Var.c()) {
                    int iD4 = wa4Var.d(8) + 1;
                    for (int i3 = 0; i3 < iD4; i3++) {
                        int i4 = i - 1;
                        wa4Var.e(a(i4));
                        wa4Var.e(a(i4));
                    }
                }
                if (wa4Var.d(2) != 0) {
                    throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        wa4Var.e(4);
                    }
                }
                for (int i6 = 0; i6 < iD3; i6++) {
                    wa4Var.e(8);
                    wa4Var.e(8);
                    wa4Var.e(8);
                }
            }
        }
    }

    private static c[] g(wa4 wa4Var) {
        int iD = wa4Var.d(6) + 1;
        c[] cVarArr = new c[iD];
        for (int i = 0; i < iD; i++) {
            cVarArr[i] = new c(wa4Var.c(), wa4Var.d(16), wa4Var.d(16), wa4Var.d(8));
        }
        return cVarArr;
    }

    private static void h(wa4 wa4Var) throws ParserException {
        int iD = wa4Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            if (wa4Var.d(16) > 2) {
                throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            wa4Var.e(24);
            wa4Var.e(24);
            wa4Var.e(24);
            int iD2 = wa4Var.d(6) + 1;
            wa4Var.e(8);
            int[] iArr = new int[iD2];
            for (int i2 = 0; i2 < iD2; i2++) {
                iArr[i2] = ((wa4Var.c() ? wa4Var.d(5) : 0) * 8) + wa4Var.d(3);
            }
            for (int i3 = 0; i3 < iD2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        wa4Var.e(8);
                    }
                }
            }
        }
    }

    public static b i(cq2 cq2Var) throws ParserException {
        return j(cq2Var, true, true);
    }

    public static b j(cq2 cq2Var, boolean z, boolean z2) throws ParserException {
        if (z) {
            m(3, cq2Var, false);
        }
        String strC = cq2Var.C((int) cq2Var.v());
        int length = 11 + strC.length();
        long jV = cq2Var.v();
        String[] strArr = new String[(int) jV];
        int length2 = length + 4;
        for (int i = 0; i < jV; i++) {
            String strC2 = cq2Var.C((int) cq2Var.v());
            strArr[i] = strC2;
            length2 = length2 + 4 + strC2.length();
        }
        if (z2 && (cq2Var.F() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new b(strC, strArr, length2 + 1);
    }

    public static d k(cq2 cq2Var) throws ParserException {
        m(1, cq2Var, false);
        int iW = cq2Var.w();
        int iF = cq2Var.F();
        int iW2 = cq2Var.w();
        int iS = cq2Var.s();
        if (iS <= 0) {
            iS = -1;
        }
        int iS2 = cq2Var.s();
        if (iS2 <= 0) {
            iS2 = -1;
        }
        int iS3 = cq2Var.s();
        if (iS3 <= 0) {
            iS3 = -1;
        }
        int iF2 = cq2Var.F();
        return new d(iW, iF, iW2, iS, iS2, iS3, (int) Math.pow(2.0d, iF2 & 15), (int) Math.pow(2.0d, (iF2 & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) >> 4), (cq2Var.F() & 1) > 0, Arrays.copyOf(cq2Var.e(), cq2Var.g()));
    }

    public static c[] l(cq2 cq2Var, int i) throws ParserException {
        m(5, cq2Var, false);
        int iF = cq2Var.F() + 1;
        wa4 wa4Var = new wa4(cq2Var.e());
        wa4Var.e(cq2Var.f() * 8);
        for (int i2 = 0; i2 < iF; i2++) {
            d(wa4Var);
        }
        int iD = wa4Var.d(6) + 1;
        for (int i3 = 0; i3 < iD; i3++) {
            if (wa4Var.d(16) != 0) {
                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        e(wa4Var);
        h(wa4Var);
        f(i, wa4Var);
        c[] cVarArrG = g(wa4Var);
        if (wa4Var.c()) {
            return cVarArrG;
        }
        throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static boolean m(int i, cq2 cq2Var, boolean z) throws ParserException {
        if (cq2Var.a() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + cq2Var.a(), null);
        }
        if (cq2Var.F() != i) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i), null);
        }
        if (cq2Var.F() == 118 && cq2Var.F() == 111 && cq2Var.F() == 114 && cq2Var.F() == 98 && cq2Var.F() == 105 && cq2Var.F() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }
}
