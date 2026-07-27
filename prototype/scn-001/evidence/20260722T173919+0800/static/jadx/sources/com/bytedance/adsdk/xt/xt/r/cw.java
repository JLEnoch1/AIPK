package com.bytedance.adsdk.xt.xt.r;

import androidx.webkit.ProxyConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public enum cw implements up {
    QUESTION("?", 0),
    COLON(Constants.COLON_SEPARATOR, 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS(Constants.ACCEPT_TIME_SEPARATOR_SERVER, 3),
    MULTI(ProxyConfig.MATCH_ALL_SCHEMES, 4),
    DIVISION(HXBridgeUtil.SPLIT_MARK, 4),
    MOD("%", 4);

    private final int mi;
    private final String w;
    private static final Map<String, cw> av = new HashMap(128);
    private static final Set<cw> i = new HashSet();

    static {
        for (cw cwVar : values()) {
            av.put(cwVar.j(), cwVar);
            i.add(cwVar);
        }
    }

    cw(String str, int i2) {
        this.w = str;
        this.mi = i2;
    }

    public static cw j(String str) {
        return av.get(str);
    }

    public int xt() {
        return this.mi;
    }

    public static boolean j(up upVar) {
        return upVar instanceof cw;
    }

    public String j() {
        return this.w;
    }
}
