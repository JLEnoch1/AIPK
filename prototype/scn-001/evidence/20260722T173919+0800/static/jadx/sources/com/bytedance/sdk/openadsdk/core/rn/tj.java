package com.bytedance.sdk.openadsdk.core.rn;

import com.bytedance.sdk.openadsdk.core.tj.q;
import com.bytedance.sdk.openadsdk.core.tj.z;

/* JADX INFO: loaded from: classes3.dex */
public class tj {
    public static boolean ae(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return tl(nVar) == 3;
    }

    public static boolean cw(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null || z.j(nVar) || tl(nVar) != 3) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.core.tj.kt.j(nVar);
    }

    public static String j(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return "";
        }
        int iTl = tl(nVar);
        return iTl != 3 ? iTl != 4 ? "" : q.up(nVar) : com.bytedance.sdk.openadsdk.core.tj.kt.m(nVar);
    }

    public static int m(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return -1;
        }
        if (tl(nVar) != 3) {
            return 0;
        }
        return com.bytedance.sdk.openadsdk.core.tj.kt.oq(nVar);
    }

    public static boolean r(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return nVar != null && tl(nVar) == 4;
    }

    private static int tl(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (com.bytedance.sdk.openadsdk.core.tj.kt.j(nVar)) {
            return 3;
        }
        return q.j(nVar) ? 4 : 0;
    }

    public static int up(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar != null && tl(nVar) == 3) {
            return com.bytedance.sdk.openadsdk.core.tj.kt.g(nVar);
        }
        return 0;
    }

    public static boolean xt(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return (nVar == null || tl(nVar) == 0) ? false : true;
    }
}
