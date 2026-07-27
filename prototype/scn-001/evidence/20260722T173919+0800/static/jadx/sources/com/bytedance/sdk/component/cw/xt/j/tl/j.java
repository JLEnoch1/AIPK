package com.bytedance.sdk.component.cw.xt.j.tl;

import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.cw.j.oq;
import com.bytedance.sdk.component.cw.j.up;
import com.bytedance.sdk.component.cw.j.vl;
import com.bytedance.sdk.component.cw.xt.j.cw;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private byte[] ae;
    private byte[] tl;
    private static final byte[] j = {42};
    private static final String[] xt = new String[0];
    private static final String[] cw = {ProxyConfig.MATCH_ALL_SCHEMES};
    private static final j r = new j();
    private final AtomicBoolean up = new AtomicBoolean(false);
    private final CountDownLatch m = new CountDownLatch(1);

    private void cw() throws IOException {
        InputStream resourceAsStream = j.class.getResourceAsStream(PublicSuffixDatabase.PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream == null) {
            return;
        }
        up upVarJ = vl.j(new oq(vl.j(resourceAsStream)));
        try {
            byte[] bArr = new byte[upVarJ.oq()];
            upVarJ.j(bArr);
            byte[] bArr2 = new byte[upVarJ.oq()];
            upVarJ.j(bArr2);
            synchronized (this) {
                this.ae = bArr;
                this.tl = bArr2;
            }
            this.m.countDown();
        } finally {
            cw.j(upVarJ);
        }
    }

    public static j j() {
        return r;
    }

    private void xt() {
        boolean z = false;
        while (true) {
            try {
                try {
                    cw();
                    break;
                } catch (InterruptedIOException unused) {
                    z = true;
                } catch (IOException e) {
                    com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(5, "Failed to read public suffix list", e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public String j(String str) {
        int length;
        int length2;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrJ = j(strArrSplit);
        if (strArrSplit.length == strArrJ.length && strArrJ[0].charAt(0) != '!') {
            return null;
        }
        if (strArrJ[0].charAt(0) == '!') {
            length = strArrSplit.length;
            length2 = strArrJ.length;
        } else {
            length = strArrSplit.length;
            length2 = strArrJ.length + 1;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = str.split("\\.");
        for (int i = length - length2; i < strArrSplit2.length; i++) {
            sb.append(strArrSplit2[i]);
            sb.append('.');
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    private String[] j(String[] strArr) {
        String str;
        String strJ;
        String strJ2;
        int i = 0;
        if (!this.up.get() && this.up.compareAndSet(false, true)) {
            xt();
        } else {
            try {
                this.m.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (this.ae == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(cw.up);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                strJ = null;
                break;
            }
            strJ = j(this.ae, bArr, i3);
            if (strJ != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = j;
                strJ2 = j(this.ae, bArr2, i4);
                if (strJ2 != null) {
                    break;
                }
            }
            strJ2 = null;
        } else {
            strJ2 = null;
        }
        if (strJ2 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String strJ3 = j(this.tl, bArr, i);
                if (strJ3 != null) {
                    str = strJ3;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return ("!" + str).split("\\.");
        }
        if (strJ == null && strJ2 == null) {
            return cw;
        }
        String[] strArrSplit = strJ != null ? strJ.split("\\.") : xt;
        String[] strArrSplit2 = strJ2 != null ? strJ2.split("\\.") : xt;
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    private static String j(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 >= 0 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    z = z2;
                    i3 = bArr2[i10][i11] & 255;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    z2 = true;
                    i11 = -1;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, cw.up);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i7 - 1;
        }
        return null;
    }
}
