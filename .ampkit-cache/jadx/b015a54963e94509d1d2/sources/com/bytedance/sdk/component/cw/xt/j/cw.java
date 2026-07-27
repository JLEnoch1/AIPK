package com.bytedance.sdk.component.cw.xt.j;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.component.cw.j.m;
import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.j.up;
import com.bytedance.sdk.component.cw.xt.a;
import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.tj;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    public static final h cw;
    public static final byte[] j;
    public static final a r;
    public static final String[] xt = new String[0];
    private static final m g = m.xt("efbbbf");
    private static final m oq = m.xt("feff");
    private static final m qv = m.xt("fffe");
    private static final m vl = m.xt("0000ffff");
    private static final m jy = m.xt("ffff0000");
    public static final Charset up = Charset.forName("UTF-8");
    public static final Charset m = Charset.forName("ISO-8859-1");
    private static final Charset ws = Charset.forName("UTF-16BE");
    private static final Charset az = Charset.forName("UTF-16LE");
    private static final Charset av = Charset.forName("UTF-32BE");
    private static final Charset i = Charset.forName("UTF-32LE");
    public static final TimeZone ae = TimeZone.getTimeZone("GMT");
    public static final Comparator<String> tl = new Comparator<String>() { // from class: com.bytedance.sdk.component.cw.xt.j.cw.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };
    private static final Pattern w = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    static {
        byte[] bArr = new byte[0];
        j = bArr;
        cw = h.j(null, bArr);
        r = a.j((tj) null, bArr);
    }

    public static String cw(String str, int i2, int i3) {
        int iJ = j(str, i2, i3);
        return str.substring(iJ, xt(str, iJ, i3));
    }

    public static int j(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    public static void j(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    private static boolean r(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static boolean xt(mi miVar, int i2, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jO_ = miVar.j().cw() ? miVar.j().o_() - jNanoTime : Long.MAX_VALUE;
        miVar.j().j(Math.min(jO_, timeUnit.toNanos(i2)) + jNanoTime);
        try {
            com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
            while (miVar.j(cwVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                cwVar.w();
            }
            if (jO_ == LocationRequestCompat.PASSIVE_INTERVAL) {
                miVar.j().m();
                return true;
            }
            miVar.j().j(jNanoTime + jO_);
            return true;
        } catch (InterruptedIOException unused) {
            if (jO_ == LocationRequestCompat.PASSIVE_INTERVAL) {
                miVar.j().m();
                return false;
            }
            miVar.j().j(jNanoTime + jO_);
            return false;
        } catch (Throwable th) {
            if (jO_ == LocationRequestCompat.PASSIVE_INTERVAL) {
                miVar.j().m();
            } else {
                miVar.j().j(jNanoTime + jO_);
            }
            throw th;
        }
    }

    public static boolean j(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean cw(String str) {
        return w.matcher(str).matches();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r4 == 16) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        if (r5 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007e, code lost:
    
        r11 = r4 - r5;
        java.lang.System.arraycopy(r1, r5, r1, 16 - r11, r11);
        java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        return java.net.InetAddress.getByAddress(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InetAddress r(String str, int i2, int i3) {
        int i4;
        byte[] bArr = new byte[16];
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            if (i2 < i3) {
                if (i5 != 16) {
                    int i8 = i2 + 2;
                    if (i8 <= i3 && str.regionMatches(i2, "::", 0, 2)) {
                        if (i6 == -1) {
                            i5 += 2;
                            i6 = i5;
                            if (i8 != i3) {
                                i7 = i8;
                                i2 = i7;
                                int i9 = 0;
                                while (i2 < i3) {
                                }
                                i4 = i2 - i7;
                                if (i4 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            break;
                        }
                        return null;
                    }
                    if (i5 != 0) {
                        if (str.regionMatches(i2, Constants.COLON_SEPARATOR, 0, 1)) {
                            i2++;
                        } else {
                            if (!str.regionMatches(i2, ".", 0, 1) || !j(str, i7, i3, bArr, i5 - 2)) {
                                return null;
                            }
                            i5 += 2;
                        }
                    }
                    i7 = i2;
                    i2 = i7;
                    int i92 = 0;
                    while (i2 < i3) {
                        int iJ = j(str.charAt(i2));
                        if (iJ == -1) {
                            break;
                        }
                        i92 = (i92 << 4) + iJ;
                        i2++;
                    }
                    i4 = i2 - i7;
                    if (i4 == 0 || i4 > 4) {
                        break;
                    }
                    int i10 = i5 + 1;
                    bArr[i5] = (byte) ((i92 >>> 8) & 255);
                    i5 = i10 + 1;
                    bArr[i10] = (byte) (i92 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    public static void j(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!j(e)) {
                    throw e;
                }
            } catch (RuntimeException unused) {
            } catch (Exception unused2) {
            }
        }
    }

    public static boolean j(mi miVar, int i2, TimeUnit timeUnit) {
        try {
            return xt(miVar, i2, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static <T> List<T> j(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> j(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory j(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.bytedance.sdk.component.cw.xt.j.cw.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(runnable, "csj_" + str);
                cwVar.setDaemon(z);
                cwVar.setPriority(10);
                return cwVar;
            }
        };
    }

    public static String[] j(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i2]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i2++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean xt(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String j(com.bytedance.sdk.component.cw.xt.mi miVar, boolean z) {
        String strAe;
        if (miVar.ae().contains(Constants.COLON_SEPARATOR)) {
            strAe = "[" + miVar.ae() + "]";
        } else {
            strAe = miVar.ae();
        }
        if (!z && miVar.tl() == com.bytedance.sdk.component.cw.xt.mi.j(miVar.cw())) {
            return strAe;
        }
        return strAe + Constants.COLON_SEPARATOR + miVar.tl();
    }

    public static int xt(String str, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i4 + 1;
            }
        }
        return i2;
    }

    public static int xt(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i2;
            }
        }
        return -1;
    }

    public static boolean j(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int j(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator.compare(strArr[i2], str) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static String[] j(String[] strArr, String str) {
        int length = strArr.length + 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length - 1] = str;
        return strArr2;
    }

    public static int j(String str, int i2, int i3) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int j(String str, int i2, int i3, String str2) {
        while (i2 < i3) {
            if (str2.indexOf(str.charAt(i2)) != -1) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int j(String str, int i2, int i3, char c2) {
        while (i2 < i3) {
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static String j(String str) {
        InetAddress inetAddressR;
        if (str.contains(Constants.COLON_SEPARATOR)) {
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressR = r(str, 1, str.length() - 1);
            } else {
                inetAddressR = r(str, 0, str.length());
            }
            if (inetAddressR == null) {
                return null;
            }
            byte[] address = inetAddressR.getAddress();
            if (address.length == 16) {
                return j(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            if (!str.contains("toutiao") && !str.contains("bytedance")) {
                str = IDN.toASCII(str);
            }
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (r(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String j(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset j(up upVar, Charset charset) throws IOException {
        if (upVar.j(0L, g)) {
            upVar.tl(r0.ae());
            return up;
        }
        if (upVar.j(0L, oq)) {
            upVar.tl(r0.ae());
            return ws;
        }
        if (upVar.j(0L, qv)) {
            upVar.tl(r0.ae());
            return az;
        }
        if (upVar.j(0L, vl)) {
            upVar.tl(r0.ae());
            return av;
        }
        if (!upVar.j(0L, jy)) {
            return charset;
        }
        upVar.tl(r0.ae());
        return i;
    }

    public static int j(String str, long j2, TimeUnit timeUnit) {
        if (j2 < 0) {
            throw new IllegalArgumentException(str + " < 0");
        }
        if (timeUnit != null) {
            long millis = timeUnit.toMillis(j2);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j2 <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }
        throw new NullPointerException("unit == null");
    }

    public static AssertionError j(String str, Exception exc) {
        return (AssertionError) new AssertionError(str).initCause(exc);
    }

    private static boolean j(String str, int i2, int i3, byte[] bArr, int i4) {
        int i5 = i4;
        while (i2 < i3) {
            if (i5 == bArr.length) {
                return false;
            }
            if (i5 != i4) {
                if (str.charAt(i2) != '.') {
                    return false;
                }
                i2++;
            }
            int i6 = i2;
            int i7 = 0;
            while (i6 < i3) {
                char cCharAt = str.charAt(i6);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                if ((i7 == 0 && i2 != i6) || (i7 = ((i7 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i6++;
            }
            if (i6 - i2 == 0) {
                return false;
            }
            bArr[i5] = (byte) i7;
            i5++;
            i2 = i6;
        }
        return i5 == i4 + 4;
    }

    private static String j(byte[] bArr) {
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < bArr.length) {
            int i6 = i4;
            while (i6 < 16 && bArr[i6] == 0 && bArr[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
        while (i3 < bArr.length) {
            if (i3 == i2) {
                cwVar.g(58);
                i3 += i5;
                if (i3 == 16) {
                    cwVar.g(58);
                }
            } else {
                if (i3 > 0) {
                    cwVar.g(58);
                }
                cwVar.qv(((bArr[i3] & 255) << 8) | (bArr[i3 + 1] & 255));
                i3 += 2;
            }
        }
        return cwVar.az();
    }
}
