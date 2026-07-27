package com.bytedance.msdk.core.tl;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static final String j = "TTMediationSDK_" + tl.class.getSimpleName();
    private com.bytedance.msdk.up.j.j<ae> cw;
    private Map<String, ae> xt;

    private static class j {
        private static tl j = new tl();
    }

    public static tl j() {
        return j.j;
    }

    public ae xt(String str) {
        if (this.cw != null) {
            Map<String, ae> map = this.xt;
            ae aeVar = map != null ? map.get(str) : null;
            if (aeVar != null) {
                return aeVar;
            }
            ae aeVarQuery = this.cw.query(str);
            if (aeVarQuery != null) {
                Map<String, ae> map2 = this.xt;
                if (map2 != null) {
                    map2.put(aeVarQuery.r(), aeVarQuery);
                }
                return aeVarQuery;
            }
        }
        return null;
    }

    private tl() {
        this.cw = new com.bytedance.msdk.up.j.xt(com.bytedance.msdk.core.xt.getContext());
        this.xt = new ConcurrentHashMap();
    }

    public void j(String str) {
        if (this.cw != null) {
            Map<String, ae> map = this.xt;
            if (map != null) {
                map.remove(str);
            }
            this.cw.delete(str);
        }
    }

    public void j(String str, String str2) {
        if (this.cw != null) {
            Map<String, ae> map = this.xt;
            if (map != null) {
                map.remove(str + HXBridgeUtil.UNDERLINE_STR + str2);
            }
            this.cw.delete(str, str2);
        }
    }

    public ae xt(String str, String str2) {
        ae aeVar;
        if (this.cw != null) {
            Map<String, ae> map = this.xt;
            if (map != null) {
                aeVar = map.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
            } else {
                aeVar = null;
            }
            if (aeVar != null) {
                return aeVar;
            }
            ae aeVarQuery = this.cw.query(str, str2);
            if (aeVarQuery != null) {
                Map<String, ae> map2 = this.xt;
                if (map2 != null) {
                    map2.put(aeVarQuery.r(), aeVarQuery);
                }
                return aeVarQuery;
            }
        }
        return null;
    }

    public void j(ae aeVar) {
        ae aeVarXt;
        up upVar;
        if (aeVar.j()) {
            aeVarXt = xt(aeVar.xt(), aeVar.cw());
        } else {
            aeVarXt = xt(aeVar.xt());
        }
        if (aeVarXt == null) {
            if (this.cw != null) {
                Map<String, ae> map = this.xt;
                if (map != null) {
                    map.put(aeVar.r(), aeVar);
                }
                this.cw.xt(aeVar);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        for (up upVar2 : aeVarXt.qv()) {
            map2.put(upVar2.cw(), upVar2);
        }
        for (up upVar3 : aeVar.qv()) {
            if (map2.containsKey(upVar3.cw()) && (upVar = (up) map2.get(upVar3.cw())) != null) {
                upVar3.j(upVar);
            }
        }
        Map<String, ae> map3 = this.xt;
        if (map3 != null) {
            map3.put(aeVar.r(), aeVar);
        }
        xt(aeVar);
    }

    public void xt(ae aeVar) {
        if (this.cw != null) {
            Map<String, ae> map = this.xt;
            if (map != null) {
                map.put(aeVar.r(), aeVar);
            }
            this.cw.j(aeVar);
        }
    }

    public void j(ae aeVar, String str, int i) {
        if (this.cw != null) {
            aeVar.j(str, i);
            Map<String, ae> map = this.xt;
            if (map != null) {
                map.put(aeVar.r(), aeVar);
            }
            this.cw.j(aeVar);
        }
    }

    public void j(ae aeVar, String str, long j2) {
        if (this.cw != null) {
            aeVar.j(str, j2);
            Map<String, ae> map = this.xt;
            if (map != null) {
                map.put(aeVar.r(), aeVar);
            }
            this.cw.j(aeVar);
        }
    }
}
