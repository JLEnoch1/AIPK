package com.bytedance.adsdk.xt;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    public static Object j(com.bytedance.adsdk.xt.xt.j.j jVar) {
        tl tlVarJ;
        if (jVar == null || (tlVarJ = j(jVar.j())) == null) {
            return null;
        }
        return tlVarJ.j(null, jVar.xt());
    }

    public static tl j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "modArray":
                return new g();
            case "find":
                return new m();
            case "chunk":
                return new j();
            case "exist":
                return new up();
            case "decodeUrl":
                return new xt();
            case "translate":
                return new oq();
            case "encodeUrl":
                return new r();
            case "isDigit":
                return new ae();
            default:
                return null;
        }
    }
}
