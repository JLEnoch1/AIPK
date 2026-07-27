package com.bytedance.sdk.component.qv.ae;

import com.bytedance.sdk.component.qv.j.j.cw;
import com.bytedance.sdk.component.qv.j.xt;
import com.bytedance.sdk.component.qv.r.r;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j xt;
    private Map<String, com.bytedance.sdk.component.qv.j.j.j> j = new HashMap();

    private j() {
    }

    public static j j() {
        if (xt != null) {
            return xt;
        }
        synchronized (j.class) {
            if (xt != null) {
                return xt;
            }
            j jVar = new j();
            xt = jVar;
            return jVar;
        }
    }

    public void j(String str, com.bytedance.sdk.component.qv.j.j.j jVar) {
        this.j.put(str, jVar);
    }

    public void j(String str, com.bytedance.sdk.component.qv.j.j jVar, com.bytedance.sdk.component.qv.r.j jVar2) {
        com.bytedance.sdk.component.qv.j.j.j jVarJ = this.j.get(str);
        if (jVarJ == null || jVar == null) {
            return;
        }
        Map<String, Object> mapJ = jVar.j();
        r rVarUp = jVar.up();
        if (rVarUp instanceof xt) {
            Map<String, Object> mapJ2 = com.bytedance.sdk.component.qv.up.j.j().j(String.valueOf(rVarUp.hashCode()));
            mapJ.putAll(mapJ2);
            mapJ2.clear();
            com.bytedance.sdk.component.qv.m.j jVarJ2 = com.bytedance.sdk.component.qv.m.j.j();
            jVarJ = jVarJ2.j(jVarJ);
            HashMap map = new HashMap();
            map.putAll(jVar.xt());
            map.putAll(mapJ);
            jVarJ2.j(jVarJ, map);
        }
        if (jVarJ instanceof cw) {
            ((cw) jVarJ).j(jVar.xt(), jVar.j(), jVar);
        } else if (jVarJ instanceof com.bytedance.sdk.component.qv.j.j.xt) {
            ((com.bytedance.sdk.component.qv.j.j.xt) jVarJ).j(jVar.xt(), jVar.j(), jVar);
        }
    }
}
