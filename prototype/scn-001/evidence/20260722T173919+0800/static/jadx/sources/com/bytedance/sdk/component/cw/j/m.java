package com.bytedance.sdk.component.cw.j;

import com.umeng.analytics.pro.ei;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class m implements Serializable, Comparable<m> {
    static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final m xt = j(new byte[0]);
    final byte[] cw;
    transient int r;
    transient String up;

    m(byte[] bArr) {
        this.cw = bArr;
    }

    public static m j(byte... bArr) {
        if (bArr != null) {
            return new m((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public int ae() {
        return this.cw.length;
    }

    public m cw() {
        return cw("SHA-1");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            int iAe = mVar.ae();
            byte[] bArr = this.cw;
            if (iAe == bArr.length && mVar.j(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.r;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.cw);
        this.r = iHashCode;
        return iHashCode;
    }

    public m m() {
        int i = 0;
        while (true) {
            byte[] bArr = this.cw;
            if (i >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i];
            if (b2 >= 65 && b2 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b3 = bArr2[i2];
                    if (b3 >= 65 && b3 <= 90) {
                        bArr2[i2] = (byte) (b3 + 32);
                    }
                }
                return new m(bArr2);
            }
            i++;
        }
    }

    public m r() {
        return cw("SHA-256");
    }

    public byte[] tl() {
        return (byte[]) this.cw.clone();
    }

    public String toString() {
        if (this.cw.length == 0) {
            return "[size=0]";
        }
        String strJ = j();
        int iJ = j(strJ, 64);
        if (iJ == -1) {
            if (this.cw.length <= 64) {
                return "[hex=" + up() + "]";
            }
            return "[size=" + this.cw.length + " hex=" + j(0, 64).up() + "…]";
        }
        String strReplace = strJ.substring(0, iJ).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iJ >= strJ.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.cw.length + " text=" + strReplace + "…]";
    }

    public String up() {
        byte[] bArr = this.cw;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = j;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & ei.m];
        }
        return new String(cArr);
    }

    public String xt() {
        return xt.j(this.cw);
    }

    private m cw(String str) {
        try {
            return j(MessageDigest.getInstance(str).digest(this.cw));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public static m xt(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((j(str.charAt(i2)) << 4) + j(str.charAt(i2 + 1)));
        }
        return j(bArr);
    }

    public static m j(String str) {
        if (str != null) {
            m mVar = new m(str.getBytes(tj.j));
            mVar.up = str;
            return mVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public String j() {
        String str = this.up;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.cw, tj.j);
        this.up = str2;
        return str2;
    }

    private static int j(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c2)));
            }
        }
        return (c2 - c3) + 10;
    }

    public m j(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.cw;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.cw.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new m(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public int compareTo(m mVar) {
        int iAe = ae();
        int iAe2 = mVar.ae();
        int iMin = Math.min(iAe, iAe2);
        for (int i = 0; i < iMin; i++) {
            int iJ = j(i) & 255;
            int iJ2 = mVar.j(i) & 255;
            if (iJ != iJ2) {
                return iJ < iJ2 ? -1 : 1;
            }
        }
        if (iAe == iAe2) {
            return 0;
        }
        return iAe < iAe2 ? -1 : 1;
    }

    public byte j(int i) {
        return this.cw[i];
    }

    void j(cw cwVar) {
        byte[] bArr = this.cw;
        cwVar.cw(bArr, 0, bArr.length);
    }

    public boolean j(int i, m mVar, int i2, int i3) {
        return mVar.j(i2, this.cw, i, i3);
    }

    public boolean j(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.cw;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && tj.j(bArr2, i, bArr, i2, i3);
    }

    public final boolean j(m mVar) {
        return j(0, mVar, 0, mVar.ae());
    }

    static int j(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
