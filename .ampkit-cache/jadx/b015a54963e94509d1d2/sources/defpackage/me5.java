package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public class me5 extends bh5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentMap<a, me5> f24208c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f24210b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f24212b;

        public a(byte[] bArr) {
            this.f24211a = fo4.f(bArr);
            this.f24212b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return fo4.b(this.f24212b, ((a) obj).f24212b);
            }
            return false;
        }

        public int hashCode() {
            return this.f24211a;
        }
    }

    public me5(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        BigInteger bigIntegerShiftLeft = null;
        long j = 0;
        for (int i = 0; i != bArr.length; i++) {
            int i2 = bArr[i] & 255;
            if (j <= 72057594037927808L) {
                long j2 = j + ((long) (i2 & 127));
                if ((i2 & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j) : bigIntegerShiftLeft).or(BigInteger.valueOf(i2 & 127));
                if ((i2 & 128) == 0) {
                    if (z) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        this.f24209a = stringBuffer.toString();
        this.f24210b = fo4.c(bArr);
    }

    public static me5 o(Object obj) {
        if (obj == null || (obj instanceof me5)) {
            return (me5) obj;
        }
        if (obj instanceof l65) {
            l65 l65Var = (l65) obj;
            if (l65Var.b() instanceof me5) {
                return (me5) l65Var.b();
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException(st4.a(obj, ko4.a("illegal object in getInstance: ")));
        }
        try {
            return (me5) bh5.f((byte[]) obj);
        } catch (IOException e) {
            throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct object identifier from byte[]: ")));
        }
    }

    public static boolean t(String str, int i) {
        boolean z;
        char cCharAt;
        int length = str.length();
        do {
            z = false;
            while (true) {
                length--;
                if (length < i) {
                    return z;
                }
                cCharAt = str.charAt(length);
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                z = true;
            }
            if (cCharAt != '.') {
                break;
            }
        } while (z);
        return false;
    }

    public static me5 u(byte[] bArr) {
        me5 me5Var = (me5) ((ConcurrentHashMap) f24208c).get(new a(bArr));
        return me5Var == null ? new me5(bArr) : me5Var;
    }

    public static boolean v(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2') {
            return false;
        }
        return t(str, 2);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return this.f24209a.hashCode();
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        byte[] bArrX = x();
        tg5Var.b(6);
        tg5Var.i(bArrX.length);
        tg5Var.f26490a.write(bArrX);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var == this) {
            return true;
        }
        if (bh5Var instanceof me5) {
            return this.f24209a.equals(((me5) bh5Var).f24209a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        int length = x().length;
        return wl5.a(length) + 1 + length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public final void p(ByteArrayOutputStream byteArrayOutputStream, long j) {
        byte[] bArr = new byte[9];
        int i = 8;
        bArr[8] = (byte) (((int) j) & 127);
        while (j >= 128) {
            j >>= 7;
            i--;
            bArr[i] = (byte) ((((int) j) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i, 9 - i);
    }

    public final void s(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i = iBitLength - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i] = (byte) (bArr[i] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    public String toString() {
        return this.f24209a;
    }

    public final synchronized byte[] x() {
        String strSubstring;
        int i;
        String strSubstring2;
        int i2;
        String strSubstring3;
        if (this.f24210b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            String str = this.f24209a;
            int iIndexOf = str.indexOf(46, 0);
            if (iIndexOf == -1) {
                strSubstring = str.substring(0);
                i = -1;
            } else {
                strSubstring = str.substring(0, iIndexOf);
                i = iIndexOf + 1;
            }
            int i3 = Integer.parseInt(strSubstring) * 40;
            if (i == -1) {
                i2 = i;
                strSubstring2 = null;
            } else {
                int iIndexOf2 = str.indexOf(46, i);
                if (iIndexOf2 == -1) {
                    strSubstring2 = str.substring(i);
                    i2 = -1;
                } else {
                    strSubstring2 = str.substring(i, iIndexOf2);
                    i2 = iIndexOf2 + 1;
                }
            }
            if (strSubstring2.length() <= 18) {
                p(byteArrayOutputStream, ((long) i3) + Long.parseLong(strSubstring2));
            } else {
                s(byteArrayOutputStream, new BigInteger(strSubstring2).add(BigInteger.valueOf(i3)));
            }
            while (true) {
                if (!(i2 != -1)) {
                    break;
                }
                if (i2 == -1) {
                    strSubstring3 = null;
                } else {
                    int iIndexOf3 = str.indexOf(46, i2);
                    if (iIndexOf3 == -1) {
                        strSubstring3 = str.substring(i2);
                        i2 = -1;
                    } else {
                        String strSubstring4 = str.substring(i2, iIndexOf3);
                        i2 = iIndexOf3 + 1;
                        strSubstring3 = strSubstring4;
                    }
                }
                if (strSubstring3.length() <= 18) {
                    p(byteArrayOutputStream, Long.parseLong(strSubstring3));
                } else {
                    s(byteArrayOutputStream, new BigInteger(strSubstring3));
                }
            }
            this.f24210b = byteArrayOutputStream.toByteArray();
        }
        return this.f24210b;
    }

    public String y() {
        return this.f24209a;
    }

    public me5 z() {
        a aVar = new a(x());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f24208c;
        me5 me5Var = (me5) concurrentHashMap.get(aVar);
        if (me5Var != null) {
            return me5Var;
        }
        me5 me5Var2 = (me5) concurrentHashMap.putIfAbsent(aVar, this);
        return me5Var2 == null ? this : me5Var2;
    }

    public me5(String str) {
        if (v(str)) {
            this.f24209a = str;
            return;
        }
        throw new IllegalArgumentException(com.bouncycastle.math.a.a("string ", str, " not an OID"));
    }

    public me5(me5 me5Var, String str) {
        if (t(str, 0)) {
            this.f24209a = me5Var.y() + "." + str;
            return;
        }
        throw new IllegalArgumentException(com.bouncycastle.math.a.a("string ", str, " not a valid OID branch"));
    }
}
