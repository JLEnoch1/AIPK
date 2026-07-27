package com.bytedance.sdk.component.cw.xt;

import androidx.core.location.LocationRequestCompat;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class vl {
    private final long ae;
    private final String g;
    private final boolean jy;
    private final String m;
    private final boolean oq;
    private final boolean qv;
    private final String tl;
    private final String up;
    private final boolean vl;
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern xt = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern cw = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern r = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    private vl(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.up = str;
        this.m = str2;
        this.ae = j2;
        this.tl = str3;
        this.g = str4;
        this.oq = z;
        this.qv = z2;
        this.jy = z3;
        this.vl = z4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof vl)) {
            return false;
        }
        vl vlVar = (vl) obj;
        return vlVar.up.equals(this.up) && vlVar.m.equals(this.m) && vlVar.tl.equals(this.tl) && vlVar.g.equals(this.g) && vlVar.ae == this.ae && vlVar.oq == this.oq && vlVar.qv == this.qv && vlVar.vl == this.vl && vlVar.jy == this.jy;
    }

    public int hashCode() {
        int iHashCode = (((((((this.up.hashCode() + 527) * 31) + this.m.hashCode()) * 31) + this.tl.hashCode()) * 31) + this.g.hashCode()) * 31;
        long j2 = this.ae;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.oq ? 1 : 0)) * 31) + (!this.qv ? 1 : 0)) * 31) + (!this.vl ? 1 : 0)) * 31) + (!this.jy ? 1 : 0);
    }

    public String j() {
        return this.up;
    }

    public String toString() {
        return j(false);
    }

    public String xt() {
        return this.m;
    }

    private static boolean j(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !com.bytedance.sdk.component.cw.xt.j.cw.cw(str);
    }

    private static String xt(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strJ = com.bytedance.sdk.component.cw.xt.j.cw.j(str);
        if (strJ != null) {
            return strJ;
        }
        throw new IllegalArgumentException();
    }

    public static vl j(mi miVar, String str) {
        return j(System.currentTimeMillis(), miVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[PHI: r0
      0x00c0: PHI (r0v15 long) = (r0v2 long), (r0v5 long) binds: [B:42:0x00be, B:53:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.bytedance.sdk.component.cw.xt.vl j(long r23, com.bytedance.sdk.component.cw.xt.mi r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.vl.j(long, com.bytedance.sdk.component.cw.xt.mi, java.lang.String):com.bytedance.sdk.component.cw.xt.vl");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long j(java.lang.String r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.vl.j(java.lang.String, int, int):long");
    }

    private static int j(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static long j(String str) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 <= 0) {
                return Long.MIN_VALUE;
            }
            return j2;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                if (str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                    return Long.MIN_VALUE;
                }
                return LocationRequestCompat.PASSIVE_INTERVAL;
            }
            throw e;
        }
    }

    public static List<vl> j(mi miVar, w wVar) {
        List<String> listXt = wVar.xt("Set-Cookie");
        int size = listXt.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            vl vlVarJ = j(miVar, listXt.get(i));
            if (vlVarJ != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(vlVarJ);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    String j(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.up);
        sb.append('=');
        sb.append(this.m);
        if (this.vl) {
            if (this.ae == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(com.bytedance.sdk.component.cw.xt.j.cw.r.j(new Date(this.ae)));
            }
        }
        if (!this.jy) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.tl);
        }
        sb.append("; path=");
        sb.append(this.g);
        if (this.oq) {
            sb.append("; secure");
        }
        if (this.qv) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
