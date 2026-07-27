package com.netease.nimlib.mixpush;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public static boolean a(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        return "1".equals(map.get("nim"));
    }
}
