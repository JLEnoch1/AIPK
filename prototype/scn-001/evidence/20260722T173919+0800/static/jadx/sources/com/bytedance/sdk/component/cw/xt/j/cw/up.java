package com.bytedance.sdk.component.cw.xt.j.cw;

import anet.channel.request.Request;
import com.bytedance.sdk.component.cw.xt.jy;
import com.bytedance.sdk.component.cw.xt.mi;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.w;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class up {
    private static final Pattern j = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");

    public static boolean cw(p pVar) {
        if (pVar.j().xt().equals(Request.Method.HEAD)) {
            return false;
        }
        int iCw = pVar.cw();
        return (((iCw >= 100 && iCw < 200) || iCw == 204 || iCw == 304) && j(pVar) == -1 && !"chunked".equalsIgnoreCase(pVar.j("Transfer-Encoding"))) ? false : true;
    }

    public static long j(p pVar) {
        return j(pVar.ae());
    }

    public static Set<String> xt(w wVar) {
        Set<String> setEmptySet = Collections.emptySet();
        int iJ = wVar.j();
        for (int i = 0; i < iJ; i++) {
            if ("Vary".equalsIgnoreCase(wVar.j(i))) {
                String strXt = wVar.xt(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strXt.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static long j(w wVar) {
        return j(wVar.j("Content-Length"));
    }

    private static long j(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static w j(w wVar, w wVar2) {
        Set<String> setXt = xt(wVar2);
        if (setXt.isEmpty()) {
            return new w.j().j();
        }
        w.j jVar = new w.j();
        int iJ = wVar.j();
        for (int i = 0; i < iJ; i++) {
            String strJ = wVar.j(i);
            if (setXt.contains(strJ)) {
                jVar.j(strJ, wVar.xt(i));
            }
        }
        return jVar.j();
    }

    public static w xt(p pVar) {
        return j(pVar.oq().j().cw(), pVar.ae());
    }

    public static void j(jy jyVar, mi miVar, w wVar) {
        if (jyVar == jy.j) {
            return;
        }
        com.bytedance.sdk.component.cw.xt.vl.j(miVar, wVar).isEmpty();
    }

    public static int xt(String str, int i) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j2 < 0) {
                return 0;
            }
            return (int) j2;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int j(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int j(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }
}
