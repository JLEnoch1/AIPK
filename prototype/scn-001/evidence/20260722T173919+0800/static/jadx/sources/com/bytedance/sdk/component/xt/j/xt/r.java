package com.bytedance.sdk.component.xt.j.xt;

import com.umeng.analytics.pro.ei;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class r implements Serializable, Comparable<r> {
    transient String m;
    final byte[] r;
    transient int up;
    static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset xt = Charset.forName("UTF-8");
    public static final r cw = j(new byte[0]);

    r(byte[] bArr) {
        this.r = bArr;
    }

    public static r j(byte... bArr) {
        if (bArr != null) {
            return new r((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public int cw() {
        return this.r.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            int iCw = rVar.cw();
            byte[] bArr = this.r;
            if (iCw == bArr.length && rVar.j(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.up;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.r);
        this.up = iHashCode;
        return iHashCode;
    }

    public byte[] r() {
        return (byte[]) this.r.clone();
    }

    public String toString() {
        if (this.r.length == 0) {
            return "[size=0]";
        }
        String strJ = j();
        int iJ = j(strJ, 64);
        if (iJ == -1) {
            if (this.r.length <= 64) {
                return "[hex=" + xt() + "]";
            }
            return "[size=" + this.r.length + " hex=" + j(0, 64).xt() + "…]";
        }
        String strReplace = strJ.substring(0, iJ).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iJ >= strJ.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.r.length + " text=" + strReplace + "…]";
    }

    public String xt() {
        byte[] bArr = this.r;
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

    public String j() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.r, xt);
        this.m = str2;
        return str2;
    }

    public static r j(String str) {
        if (str != null) {
            r rVar = new r(str.getBytes(oq.j));
            rVar.m = str;
            return rVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public r j(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.r;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.r.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new r(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte j(int i) {
        return this.r[i];
    }

    public boolean j(int i, r rVar, int i2, int i3) {
        return rVar.j(i2, this.r, i, i3);
    }

    public boolean j(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.r;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && oq.j(bArr2, i, bArr, i2, i3);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(r rVar) {
        int iCw = cw();
        int iCw2 = rVar.cw();
        int iMin = Math.min(iCw, iCw2);
        for (int i = 0; i < iMin; i++) {
            int iJ = j(i) & 255;
            int iJ2 = rVar.j(i) & 255;
            if (iJ != iJ2) {
                return iJ < iJ2 ? -1 : 1;
            }
        }
        if (iCw == iCw2) {
            return 0;
        }
        return iCw < iCw2 ? -1 : 1;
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
