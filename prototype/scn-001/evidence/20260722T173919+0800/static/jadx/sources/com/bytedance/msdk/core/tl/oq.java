package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class oq {
    private static final String j = "TTMediationSDK_" + oq.class.getSimpleName();
    private com.bytedance.msdk.up.j.cw<g> cw;
    private Map<String, g> xt;

    private static class j {
        private static oq j = new oq();
    }

    public static oq j() {
        return j.j;
    }

    public g xt(String str) {
        if (this.cw == null) {
            return null;
        }
        Map<String, g> map = this.xt;
        g gVar = map != null ? map.get(str) : null;
        if (gVar != null) {
            return gVar;
        }
        g gVarQuery = this.cw.query(str);
        if (gVarQuery != null) {
            this.xt.put(gVarQuery.xt(), gVarQuery);
        }
        return gVarQuery;
    }

    private oq() {
        this.cw = new com.bytedance.msdk.up.j.r(com.bytedance.msdk.core.xt.getContext());
        this.xt = new ConcurrentHashMap();
    }

    public void j(String str, long j2) {
        if (this.cw != null) {
            Map<String, g> map = this.xt;
            g gVar = map != null ? map.get(str) : null;
            if (gVar != null) {
                gVar.j(j2);
            }
            this.cw.j(str, j2);
        }
    }

    public g xt(String str, String str2) {
        g gVar = null;
        if (this.cw == null) {
            return null;
        }
        Map<String, g> map = this.xt;
        if (map != null) {
            gVar = map.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        }
        if (gVar != null) {
            return gVar;
        }
        g gVarQuery = this.cw.query(str, str2);
        if (gVarQuery != null) {
            this.xt.put(gVarQuery.r(), gVarQuery);
        }
        return gVarQuery;
    }

    public void j(String str, String str2, long j2) {
        g gVar;
        if (this.cw != null) {
            Map<String, g> map = this.xt;
            if (map != null) {
                gVar = map.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
            } else {
                gVar = null;
            }
            if (gVar != null) {
                gVar.j(j2);
            }
            this.cw.j(str, str2, j2);
        }
    }

    public void j(String str) {
        if (this.cw != null) {
            Map<String, g> map = this.xt;
            if (map != null) {
                map.remove(str);
            }
            this.cw.delete(str);
        }
    }

    public void j(String str, String str2) {
        if (this.cw != null) {
            Map<String, g> map = this.xt;
            if (map != null) {
                map.remove(str + HXBridgeUtil.UNDERLINE_STR + str2);
            }
            this.cw.delete(str, str2);
        }
    }

    public void j(g gVar) {
        if (this.cw == null || TextUtils.isEmpty(gVar.oq())) {
            return;
        }
        Map<String, g> map = this.xt;
        if (map != null) {
            map.put(gVar.r(), gVar);
        }
        this.cw.xt(gVar);
    }
}
