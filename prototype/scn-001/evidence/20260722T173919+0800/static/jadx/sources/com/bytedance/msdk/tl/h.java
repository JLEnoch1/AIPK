package com.bytedance.msdk.tl;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.core.oq.oq oqVar, com.bytedance.msdk.api.j.xt xtVar, boolean z) {
        if (cwVar == null || !cwVar.yl()) {
            return;
        }
        if (oqVar == null) {
            cwVar.j(0.0d);
        }
        String strQ = cwVar.q();
        Map<String, String> mapP = oqVar.p();
        if (TextUtils.isEmpty(strQ)) {
            if (z) {
                com.bytedance.msdk.up.m.j(oqVar, xtVar, cwVar, 40061, com.bytedance.msdk.api.j.j(40061));
            }
            cwVar.jy(com.bytedance.msdk.api.j.j(40061));
            cwVar.j(0.0d);
            return;
        }
        if (mapP == null) {
            if (z) {
                com.bytedance.msdk.up.m.j(oqVar, xtVar, cwVar, 40062, com.bytedance.msdk.api.j.j(40062));
            }
            cwVar.jy(com.bytedance.msdk.api.j.j(40062));
            cwVar.j(0.0d);
            return;
        }
        String str = mapP.get(strQ);
        if (TextUtils.isEmpty(str)) {
            if (z) {
                com.bytedance.msdk.up.m.j(oqVar, xtVar, cwVar, 40062, com.bytedance.msdk.api.j.j(40062));
            }
            cwVar.j(0.0d);
        } else {
            try {
                cwVar.j(Double.valueOf(str).doubleValue());
            } catch (Exception unused) {
                cwVar.j(0.0d);
            }
        }
    }
}
