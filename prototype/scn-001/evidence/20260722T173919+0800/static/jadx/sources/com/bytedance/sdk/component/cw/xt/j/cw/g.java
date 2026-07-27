package com.bytedance.sdk.component.cw.xt.j.cw;

import com.bytedance.sdk.component.cw.xt.mi;
import com.bytedance.sdk.component.cw.xt.s;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static String j(s sVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(sVar.xt());
        sb.append(' ');
        if (xt(sVar, type)) {
            sb.append(sVar.j());
        } else {
            sb.append(j(sVar.j()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean xt(s sVar, Proxy.Type type) {
        return !sVar.tl() && type == Proxy.Type.HTTP;
    }

    public static String j(mi miVar) {
        String strG = miVar.g();
        try {
            String strQv = miVar.qv();
            if (strQv != null) {
                return strG + '?' + strQv;
            }
        } catch (OutOfMemoryError unused) {
        }
        return strG;
    }
}
