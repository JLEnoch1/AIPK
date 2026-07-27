package com.bytedance.sdk.component.cw.xt.j.cw;

import anet.channel.request.Request;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static boolean cw(String str) {
        return xt(str) || str.equals(Request.Method.OPTION) || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    public static boolean j(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean r(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean up(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean xt(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
