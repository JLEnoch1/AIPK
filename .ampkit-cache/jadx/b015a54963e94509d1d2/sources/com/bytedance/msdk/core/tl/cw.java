package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private Map<String, xt> j;
    private Map<String, ConcurrentHashMap<String, com.bytedance.msdk.core.tl.j>> xt;

    private static class j {
        private static cw j = new cw();
    }

    public static cw j() {
        return j.j;
    }

    private cw() {
        this.xt = new ConcurrentHashMap();
    }

    public void j(ConcurrentHashMap<String, xt> concurrentHashMap) {
        this.j = concurrentHashMap;
        if (concurrentHashMap != null) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "mAdnControlMap = ".concat(String.valueOf(concurrentHashMap)));
        } else {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "mAdnControlMap is null ");
        }
    }

    public void j(String str, String str2, String str3) {
        boolean z;
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "setAdnError adnName = " + str + " slotId = " + str2 + " error = " + str3);
        Map<String, xt> map = this.j;
        xt xtVar = map != null ? map.get(str) : null;
        if (xtVar != null) {
            for (String str4 : xtVar.xt()) {
                if (TextUtils.equals(str4, str3)) {
                    com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "setAdnError 命中errorCode = ".concat(String.valueOf(str4)));
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            long time = new Date().getTime() + xtVar.j();
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "setAdnError 更新时间 = " + m.xt(time));
            com.bytedance.msdk.core.tl.j jVar = new com.bytedance.msdk.core.tl.j(str, str2, time);
            if (this.xt != null) {
                ConcurrentHashMap<String, com.bytedance.msdk.core.tl.j> concurrentHashMap = new ConcurrentHashMap<>();
                concurrentHashMap.put(str2, jVar);
                this.xt.put(str, concurrentHashMap);
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "setAdnError mAdnControlMap = " + this.xt);
            }
        }
    }

    public com.bytedance.msdk.api.j j(String str, String str2) {
        com.bytedance.msdk.core.tl.j jVar;
        ConcurrentHashMap<String, com.bytedance.msdk.core.tl.j> concurrentHashMap;
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "checkLoad adnName = " + str + " slotId = " + str2);
        Map<String, ConcurrentHashMap<String, com.bytedance.msdk.core.tl.j>> map = this.xt;
        if (map == null || (concurrentHashMap = map.get(str)) == null) {
            jVar = null;
        } else {
            jVar = concurrentHashMap.get(str2);
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "checkLoad 取出的showBean = ".concat(String.valueOf(jVar)));
        }
        if (jVar != null && jVar.j() != 0) {
            long time = new Date().getTime();
            if (time <= jVar.j()) {
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "checkLoad 当前时间 = " + m.xt(time));
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_AdnShowControl", "checkLoad 规则有效时间 = " + m.xt(jVar.j()));
                return new com.bytedance.msdk.api.xt.j(40044, com.bytedance.msdk.api.j.j(40044));
            }
        }
        return null;
    }
}
