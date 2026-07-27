package com.bytedance.sdk.component.cw.xt;

import androidx.core.location.LocationRequestCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http.HttpDate;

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
    */
    static vl j(long j2, mi miVar, String str) {
        long j3;
        vl vlVar;
        String str2;
        String str3;
        int length = str.length();
        char c2 = ';';
        int iJ = com.bytedance.sdk.component.cw.xt.j.cw.j(str, 0, length, ';');
        char c3 = '=';
        int iJ2 = com.bytedance.sdk.component.cw.xt.j.cw.j(str, 0, iJ, '=');
        if (iJ2 == iJ) {
            return null;
        }
        String strCw = com.bytedance.sdk.component.cw.xt.j.cw.cw(str, 0, iJ2);
        if (strCw.isEmpty() || com.bytedance.sdk.component.cw.xt.j.cw.xt(strCw) != -1) {
            return null;
        }
        String strCw2 = com.bytedance.sdk.component.cw.xt.j.cw.cw(str, iJ2 + 1, iJ);
        if (com.bytedance.sdk.component.cw.xt.j.cw.xt(strCw2) != -1) {
            return null;
        }
        int i = iJ + 1;
        String str4 = null;
        String strXt = null;
        long j4 = -1;
        long j5 = 253402300799999L;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        while (i < length) {
            int iJ3 = com.bytedance.sdk.component.cw.xt.j.cw.j(str, i, length, c2);
            int iJ4 = com.bytedance.sdk.component.cw.xt.j.cw.j(str, i, iJ3, c3);
            String strCw3 = com.bytedance.sdk.component.cw.xt.j.cw.cw(str, i, iJ4);
            String strCw4 = iJ4 < iJ3 ? com.bytedance.sdk.component.cw.xt.j.cw.cw(str, iJ4 + 1, iJ3) : "";
            if (strCw3.equalsIgnoreCase("expires")) {
                try {
                    j5 = j(strCw4, 0, strCw4.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strCw3.equalsIgnoreCase("max-age")) {
                j4 = j(strCw4);
                z4 = true;
            } else if (strCw3.equalsIgnoreCase(DispatchConstants.DOMAIN)) {
                strXt = xt(strCw4);
                z3 = false;
            } else if (strCw3.equalsIgnoreCase(FileAttachment.KEY_PATH)) {
                str4 = strCw4;
            } else if (strCw3.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strCw3.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iJ3 + 1;
            c2 = ';';
            c3 = '=';
        }
        long j6 = Long.MIN_VALUE;
        if (j4 != Long.MIN_VALUE) {
            if (j4 != -1) {
                j6 = j2 + (j4 <= 9223372036854775L ? j4 * 1000 : LocationRequestCompat.PASSIVE_INTERVAL);
                j3 = (j6 < j2 || j6 > HttpDate.MAX_DATE) ? 253402300799999L : j6;
            } else {
                j3 = j5;
            }
        }
        String strAe = miVar.ae();
        if (strXt == null) {
            str2 = strAe;
            vlVar = null;
        } else {
            if (!j(strAe, strXt)) {
                return null;
            }
            vlVar = null;
            str2 = strXt;
        }
        if (strAe.length() != str2.length() && com.bytedance.sdk.component.cw.xt.j.tl.j.j().j(str2) == null) {
            return vlVar;
        }
        String strSubstring = HXBridgeUtil.SPLIT_MARK;
        if (str4 == null || !str4.startsWith(HXBridgeUtil.SPLIT_MARK)) {
            String strG = miVar.g();
            int iLastIndexOf = strG.lastIndexOf(47);
            if (iLastIndexOf != 0) {
                strSubstring = strG.substring(0, iLastIndexOf);
            }
            str3 = strSubstring;
        } else {
            str3 = str4;
        }
        return new vl(strCw, strCw2, j3, str2, str3, z, z2, z3, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long j(String str, int i, int i2) {
        int iJ = j(str, i, i2, false);
        Matcher matcher = r.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iIndexOf = -1;
        int i6 = -1;
        int i7 = -1;
        while (iJ < i2) {
            int iJ2 = j(str, iJ + 1, i2, true);
            matcher.region(iJ, iJ2);
            if (i4 == -1 && matcher.usePattern(r).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i6 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(cw).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern = xt;
                if (matcher.usePattern(pattern).matches()) {
                    iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i3 == -1 && matcher.usePattern(j).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            }
            iJ = j(str, iJ2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 <= 0 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        if (i7 >= 0 && i7 <= 59) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(com.bytedance.sdk.component.cw.xt.j.cw.ae);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, iIndexOf - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i6);
            gregorianCalendar.set(13, i7);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
        throw new IllegalArgumentException();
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
