package com.bytedance.sdk.component.panglearmor;

import android.util.Base64;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static AtomicInteger cw = new AtomicInteger(0);
    private static volatile g j = null;
    private static volatile boolean xt = false;

    private g() {
    }

    public static int cw() {
        return cw.get();
    }

    public static g j() {
        if (j == null) {
            synchronized (g.class) {
                if (j == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        com.bytedance.sdk.openadsdk.l.m.j("panglearmor");
                        xt = true;
                        cw.set(1);
                    } catch (Throwable unused) {
                        xt = false;
                        cw.set(2);
                    }
                    j = new g();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    tl tlVarAe = m.ae();
                    if (tlVarAe != null) {
                        tlVarAe.j(jCurrentTimeMillis2 - jCurrentTimeMillis, xt);
                    }
                }
            }
        }
        return j;
    }

    public static boolean xt() {
        return xt;
    }

    public byte[] xt(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && xt) {
            try {
                return SoftDecTool.bc(1011, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public byte[] j(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && xt) {
            try {
                return SoftDecTool.bc(1010, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public String j(String str) {
        if (str == null || str.length() == 0 || !xt) {
            return null;
        }
        try {
            byte[] bArrXt = xt(Base64.decode(str, 0));
            if (bArrXt != null) {
                return new String(bArrXt);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
