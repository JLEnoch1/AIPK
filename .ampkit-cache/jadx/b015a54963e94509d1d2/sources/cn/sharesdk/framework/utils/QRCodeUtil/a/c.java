package cn.sharesdk.framework.utils.QRCodeUtil.a;

import cn.sharesdk.framework.utils.QRCodeUtil.WriterException;
import cn.sharesdk.framework.utils.QRCodeUtil.g;
import cn.sharesdk.framework.utils.QRCodeUtil.i;
import cn.sharesdk.framework.utils.QRCodeUtil.m;
import cn.sharesdk.framework.utils.QRCodeUtil.n;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f2823a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: cn.sharesdk.framework.utils.QRCodeUtil.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2824a;

        static {
            int[] iArr = new int[i.values().length];
            f2824a = iArr;
            try {
                iArr[i.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2824a[i.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2824a[i.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2824a[i.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static int a(b bVar) {
        return d.a(bVar) + d.b(bVar) + d.c(bVar) + d.d(bVar);
    }

    static void b(CharSequence charSequence, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iA = a(charSequence.charAt(i));
            if (iA == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iA2 = a(charSequence.charAt(i2));
                if (iA2 == -1) {
                    throw new WriterException();
                }
                bVar.a((iA * 45) + iA2, 11);
                i += 2;
            } else {
                bVar.a(iA, 6);
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f a(String str, cn.sharesdk.framework.utils.QRCodeUtil.f fVar, Map<cn.sharesdk.framework.utils.QRCodeUtil.e, ?> map) throws WriterException {
        n nVarA;
        cn.sharesdk.framework.utils.QRCodeUtil.d dVarA;
        boolean z = map != null && map.containsKey(cn.sharesdk.framework.utils.QRCodeUtil.e.CHARACTER_SET);
        String string = z ? map.get(cn.sharesdk.framework.utils.QRCodeUtil.e.CHARACTER_SET).toString() : "ISO-8859-1";
        i iVarA = a(str, string);
        cn.sharesdk.framework.utils.QRCodeUtil.b bVar = new cn.sharesdk.framework.utils.QRCodeUtil.b();
        i iVar = i.BYTE;
        if (iVarA == iVar && z && (dVarA = cn.sharesdk.framework.utils.QRCodeUtil.d.a(string)) != null) {
            a(dVarA, bVar);
        }
        if ((map != null && map.containsKey(cn.sharesdk.framework.utils.QRCodeUtil.e.GS1_FORMAT)) && Boolean.valueOf(map.get(cn.sharesdk.framework.utils.QRCodeUtil.e.GS1_FORMAT).toString()).booleanValue()) {
            a(i.FNC1_FIRST_POSITION, bVar);
        }
        a(iVarA, bVar);
        cn.sharesdk.framework.utils.QRCodeUtil.b bVar2 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
        a(str, iVarA, bVar2, string);
        if (map != null) {
            cn.sharesdk.framework.utils.QRCodeUtil.e eVar = cn.sharesdk.framework.utils.QRCodeUtil.e.QR_VERSION;
            if (map.containsKey(eVar)) {
                nVarA = n.a(Integer.parseInt(map.get(eVar).toString()));
                if (!a(a(iVarA, bVar, bVar2, nVarA), nVarA, fVar)) {
                    throw new WriterException("Data too big for requested version");
                }
            } else {
                nVarA = a(fVar, iVarA, bVar, bVar2);
            }
        }
        cn.sharesdk.framework.utils.QRCodeUtil.b bVar3 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
        bVar3.a(bVar);
        a(iVarA == iVar ? bVar2.b() : str.length(), nVarA, iVarA, bVar3);
        bVar3.a(bVar2);
        n.b bVarA = nVarA.a(fVar);
        int iB = nVarA.b() - bVarA.c();
        a(iB, bVar3);
        cn.sharesdk.framework.utils.QRCodeUtil.b bVarA2 = a(bVar3, nVarA.b(), iB, bVarA.b());
        f fVar2 = new f();
        fVar2.a(fVar);
        fVar2.a(iVarA);
        fVar2.a(nVarA);
        int iC = nVarA.c();
        b bVar4 = new b(iC, iC);
        int iA = a(bVarA2, fVar, nVarA, bVar4);
        fVar2.a(iA);
        e.a(bVarA2, fVar, nVarA, iA, bVar4);
        fVar2.a(bVar4);
        return fVar2;
    }

    private static n a(cn.sharesdk.framework.utils.QRCodeUtil.f fVar, i iVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar2) throws WriterException {
        return a(a(iVar, bVar, bVar2, a(a(iVar, bVar, bVar2, n.a(1)), fVar)), fVar);
    }

    private static int a(i iVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar2, n nVar) {
        return bVar.a() + iVar.a(nVar) + bVar2.a();
    }

    static int a(int i) {
        int[] iArr = f2823a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    private static i a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return i.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (a(cCharAt) == -1) {
                    return i.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return i.ALPHANUMERIC;
        }
        if (z2) {
            return i.NUMERIC;
        }
        return i.BYTE;
    }

    private static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static int a(cn.sharesdk.framework.utils.QRCodeUtil.b bVar, cn.sharesdk.framework.utils.QRCodeUtil.f fVar, n nVar, b bVar2) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.a(bVar, fVar, nVar, i3, bVar2);
            int iA = a(bVar2);
            if (iA < i) {
                i2 = i3;
                i = iA;
            }
        }
        return i2;
    }

    private static n a(int i, cn.sharesdk.framework.utils.QRCodeUtil.f fVar) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            n nVarA = n.a(i2);
            if (a(i, nVarA, fVar)) {
                return nVarA;
            }
        }
        throw new WriterException("Data too big");
    }

    private static boolean a(int i, n nVar, cn.sharesdk.framework.utils.QRCodeUtil.f fVar) {
        return nVar.b() - nVar.a(fVar).c() >= (i + 7) / 8;
    }

    static void a(int i, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        int i2 = i * 8;
        if (bVar.a() <= i2) {
            for (int i3 = 0; i3 < 4 && bVar.a() < i2; i3++) {
                bVar.a(false);
            }
            int iA = bVar.a() & 7;
            if (iA > 0) {
                while (iA < 8) {
                    bVar.a(false);
                    iA++;
                }
            }
            int iB = i - bVar.b();
            for (int i4 = 0; i4 < iB; i4++) {
                bVar.a((i4 & 1) == 0 ? 236 : 17, 8);
            }
            if (bVar.a() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + bVar.a() + " > " + i2);
    }

    static void a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 != i12) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i4 < i6) {
                iArr[0] = i9;
                iArr2[0] = i11;
                return;
            } else {
                iArr[0] = i10;
                iArr2[0] = i12;
                return;
            }
        }
        throw new WriterException("Block ID too large");
    }

    static cn.sharesdk.framework.utils.QRCodeUtil.b a(cn.sharesdk.framework.utils.QRCodeUtil.b bVar, int i, int i2, int i3) throws WriterException {
        if (bVar.b() == i2) {
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            int iMax = 0;
            int iMax2 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                a(i, i2, i3, i5, iArr, iArr2);
                int i6 = iArr[0];
                byte[] bArr = new byte[i6];
                bVar.a(i4 * 8, bArr, 0, i6);
                byte[] bArrA = a(bArr, iArr2[0]);
                arrayList.add(new a(bArr, bArrA));
                iMax = Math.max(iMax, i6);
                iMax2 = Math.max(iMax2, bArrA.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                cn.sharesdk.framework.utils.QRCodeUtil.b bVar2 = new cn.sharesdk.framework.utils.QRCodeUtil.b();
                for (int i7 = 0; i7 < iMax; i7++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] bArrA2 = ((a) it.next()).a();
                        if (i7 < bArrA2.length) {
                            bVar2.a(bArrA2[i7], 8);
                        }
                    }
                }
                for (int i8 = 0; i8 < iMax2; i8++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrB = ((a) it2.next()).b();
                        if (i8 < bArrB.length) {
                            bVar2.a(bArrB[i8], 8);
                        }
                    }
                }
                if (i == bVar2.b()) {
                    return bVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + bVar2.b() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new m(g.e).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static void a(i iVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) {
        bVar.a(iVar.a(), 4);
    }

    static void a(int i, n nVar, i iVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        int iA = iVar.a(nVar);
        int i2 = 1 << iA;
        if (i < i2) {
            bVar.a(i, iA);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    static void a(String str, i iVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar, String str2) throws WriterException {
        int i = AnonymousClass1.f2824a[iVar.ordinal()];
        if (i == 1) {
            a((CharSequence) str, bVar);
            return;
        }
        if (i == 2) {
            b(str, bVar);
            return;
        }
        if (i == 3) {
            a(str, bVar, str2);
        } else {
            if (i == 4) {
                a(str, bVar);
                return;
            }
            throw new WriterException("Invalid mode: " + iVar);
        }
    }

    static void a(CharSequence charSequence, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                bVar.a((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    bVar.a((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    bVar.a(iCharAt, 4);
                }
            }
        }
    }

    static void a(String str, cn.sharesdk.framework.utils.QRCodeUtil.b bVar, String str2) throws WriterException {
        try {
            for (byte b2 : str.getBytes(str2)) {
                bVar.a(b2, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    static void a(String str, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) throws WriterException {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            if (bytes.length % 2 == 0) {
                int length = bytes.length - 1;
                for (int i2 = 0; i2 < length; i2 += 2) {
                    int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                    int i4 = 33088;
                    if (i3 >= 33088 && i3 <= 40956) {
                        i = i3 - i4;
                    } else if (i3 < 57408 || i3 > 60351) {
                        i = -1;
                    } else {
                        i4 = 49472;
                        i = i3 - i4;
                    }
                    if (i != -1) {
                        bVar.a(((i >> 8) * 192) + (i & 255), 13);
                    } else {
                        throw new WriterException("Invalid byte sequence");
                    }
                }
                return;
            }
            throw new WriterException("Kanji byte size not even");
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    private static void a(cn.sharesdk.framework.utils.QRCodeUtil.d dVar, cn.sharesdk.framework.utils.QRCodeUtil.b bVar) {
        bVar.a(i.ECI.a(), 4);
        bVar.a(dVar.a(), 8);
    }
}
