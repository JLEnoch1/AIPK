package com.bytedance.msdk.core.m;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.j.up.r;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final Map<String, com.bytedance.msdk.api.r.j.xt.m.j> j = new ConcurrentHashMap();

    public Map<String, com.bytedance.msdk.api.r.j.xt.m.j> j() {
        return this.j;
    }

    public Map<String, Object> xt(Context context, Map<String, Object> map, String str) {
        r.j(context);
        com.bytedance.msdk.api.r.j.xt.m.j jVarJ = j(str);
        if (jVarJ != null) {
            HashMap map2 = new HashMap();
            map2.put("buyerId", jVarJ.j(context, map));
            map2.put("sdkInfo", jVarJ.xt(context, map));
            return map2;
        }
        com.bytedance.msdk.j.j.r rVarXt = xt(str);
        if (rVarXt == null) {
            return null;
        }
        return rVarXt.xt(context, map);
    }

    public void j(String str, com.bytedance.msdk.api.r.j.xt.m.j jVar) {
        this.j.put(str, jVar);
    }

    public com.bytedance.msdk.api.r.j.xt.m.j j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.j.get(str);
    }

    public String j(Context context, Map<String, Object> map, String str) {
        r.j(context);
        com.bytedance.msdk.api.r.j.xt.m.j jVarJ = j(str);
        if (jVarJ != null) {
            return jVarJ.j(null, null);
        }
        com.bytedance.msdk.j.j.r rVarXt = xt(str);
        if (rVarXt == null) {
            return null;
        }
        return rVarXt.j(context, map);
    }

    public com.bytedance.msdk.j.j.r xt(String str) {
        return com.bytedance.msdk.m.xt.xt.j().j(str);
    }
}
