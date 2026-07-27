package defpackage;

import com.bouncycastle.math.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class lb5 extends vd5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static lb5[][] f23870c = new lb5[256][];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f23872b;

    public lb5(String str) {
        if (str == null) {
            throw new IllegalArgumentException("'identifier' cannot be null");
        }
        if (!r(str)) {
            throw new IllegalArgumentException(a.a("string ", str, " not an OID"));
        }
        this.f23871a = str;
    }

    public lb5(lb5 lb5Var, String str) {
        if (!p(str, 0)) {
            throw new IllegalArgumentException(a.a("string ", str, " not a valid OID branch"));
        }
        this.f23871a = lb5Var.t() + "." + str;
    }

    public lb5(byte[] bArr) {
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
        this.f23871a = stringBuffer.toString();
        this.f23872b = ip4.c(bArr);
    }

    public static lb5 m(Object obj) {
        if (obj == null || (obj instanceof lb5)) {
            return (lb5) obj;
        }
        if (obj instanceof wx4) {
            wx4 wx4Var = (wx4) obj;
            if (wx4Var.b() instanceof lb5) {
                return (lb5) wx4Var.b();
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException(st4.a(obj, ko4.a("illegal object in getInstance: ")));
        }
        try {
            return (lb5) vd5.f((byte[]) obj);
        } catch (IOException e) {
            throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct object identifier from byte[]: ")));
        }
    }

    public static boolean p(String str, int i) {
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

    public static lb5 q(byte[] bArr) {
        if (bArr.length < 3) {
            return new lb5(bArr);
        }
        int i = bArr[bArr.length - 2] & 255;
        int i2 = bArr[bArr.length - 1] & 127;
        lb5[][] lb5VarArr = f23870c;
        synchronized (lb5VarArr) {
            lb5[] lb5VarArr2 = lb5VarArr[i];
            if (lb5VarArr2 == null) {
                lb5VarArr2 = new lb5[128];
                lb5VarArr[i] = lb5VarArr2;
            }
            lb5 lb5Var = lb5VarArr2[i2];
            if (lb5Var == null) {
                lb5 lb5Var2 = new lb5(bArr);
                lb5VarArr2[i2] = lb5Var2;
                return lb5Var2;
            }
            if (ip4.b(bArr, lb5Var.s())) {
                return lb5Var;
            }
            int i3 = (i + 1) & 255;
            lb5[] lb5VarArr3 = lb5VarArr[i3];
            if (lb5VarArr3 == null) {
                lb5VarArr3 = new lb5[128];
                lb5VarArr[i3] = lb5VarArr3;
            }
            lb5 lb5Var3 = lb5VarArr3[i2];
            if (lb5Var3 == null) {
                lb5 lb5Var4 = new lb5(bArr);
                lb5VarArr3[i2] = lb5Var4;
                return lb5Var4;
            }
            if (ip4.b(bArr, lb5Var3.s())) {
                return lb5Var3;
            }
            int i4 = (i2 + 1) & 127;
            lb5 lb5Var5 = lb5VarArr3[i4];
            if (lb5Var5 != null) {
                return ip4.b(bArr, lb5Var5.s()) ? lb5Var5 : new lb5(bArr);
            }
            lb5 lb5Var6 = new lb5(bArr);
            lb5VarArr3[i4] = lb5Var6;
            return lb5Var6;
        }
    }

    public static boolean r(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2') {
            return false;
        }
        return p(str, 2);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        byte[] bArrS = s();
        pd5Var.b(6);
        pd5Var.i(bArrS.length);
        pd5Var.f25217a.write(bArrS);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof lb5) {
            return this.f23871a.equals(((lb5) vd5Var).f23871a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return this.f23871a.hashCode();
    }

    @Override // defpackage.vd5
    public int i() {
        int length = s().length;
        return ue5.a(length) + 1 + length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public final void n(ByteArrayOutputStream byteArrayOutputStream, long j) {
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

    public final void o(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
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

    public synchronized byte[] s() {
        String strSubstring;
        int i;
        String strSubstring2;
        int i2;
        String strSubstring3;
        if (this.f23872b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            String str = this.f23871a;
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
                n(byteArrayOutputStream, ((long) i3) + Long.parseLong(strSubstring2));
            } else {
                o(byteArrayOutputStream, new BigInteger(strSubstring2).add(BigInteger.valueOf(i3)));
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
                    n(byteArrayOutputStream, Long.parseLong(strSubstring3));
                } else {
                    o(byteArrayOutputStream, new BigInteger(strSubstring3));
                }
            }
            this.f23872b = byteArrayOutputStream.toByteArray();
        }
        return this.f23872b;
    }

    public String t() {
        return this.f23871a;
    }

    public String toString() {
        return this.f23871a;
    }
}
