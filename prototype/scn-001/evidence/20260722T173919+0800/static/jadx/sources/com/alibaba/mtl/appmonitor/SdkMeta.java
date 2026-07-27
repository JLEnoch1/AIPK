package com.alibaba.mtl.appmonitor;

import android.content.Context;
import com.alibaba.mtl.log.d.i;
import java.util.HashMap;
import java.util.Map;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes.dex */
public class SdkMeta {
    public static final String SDK_VERSION = "2.6.4.11_for_bc";
    private static final Map<String, String> d;

    static {
        HashMap map = new HashMap();
        d = map;
        map.put("sdk-version", SDK_VERSION);
    }

    public static Map<String, String> getSDKMetaData() {
        com.alibaba.mtl.log.a.getContext();
        Map<String, String> map = d;
        if (!map.containsKey("sdk-version")) {
            map.put("sdk-version", SDK_VERSION);
        }
        return map;
    }

    public static String getString(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            identifier = context.getResources().getIdentifier(str, ResIdentify.RES_TYPE_STRING, context.getPackageName());
        } catch (Throwable th) {
            i.a("SdkMeta", "getString Id error", th);
            identifier = 0;
        }
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return null;
    }

    public static void setExtra(Map<String, String> map) {
        if (map != null) {
            d.putAll(map);
        }
    }
}
