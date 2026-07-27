package com.bytedance.adsdk.xt.xt.r;

import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum r implements up {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(Constants.ACCEPT_TIME_SEPARATOR_SP);

    private static final Map<String, r> m;
    private final String ae;

    static {
        HashMap map = new HashMap(128);
        m = map;
        for (r rVar : map.values()) {
            m.put(rVar.j(), rVar);
        }
    }

    r(String str) {
        this.ae = str;
    }

    public static boolean j(up upVar) {
        return upVar instanceof r;
    }

    public String j() {
        return this.ae;
    }
}
