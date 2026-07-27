package com.bytedance.msdk.core.az;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static xt j(xt xtVar, String str) {
        if (xtVar == null || TextUtils.isEmpty(str) || xtVar.ol() == null || xtVar.ol().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<oq> it = xtVar.ol().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            oq next = it.next();
            if (str.equals(next.w())) {
                arrayList.add(next.up());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        oq oqVar = arrayList.get(0);
        if (oqVar != null && oqVar.h() && !MediationConstant.ADN_PANGLE.equals(oqVar.az())) {
            Iterator<oq> it2 = xtVar.ol().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                oq next2 = it2.next();
                if (next2.h() && MediationConstant.ADN_PANGLE.equals(next2.az())) {
                    arrayList.add(next2.up());
                    break;
                }
            }
        }
        xt xtVarAz = xtVar.az();
        if (xtVarAz.qv()) {
            xtVarAz.xt(arrayList);
        } else {
            xtVarAz.j(arrayList);
        }
        oq oqVar2 = arrayList.get(0);
        oqVar2.up(0);
        if (oqVar2.mi() == 0) {
            xtVarAz.r(oqVar2.v());
        }
        if (oqVar2.mi() == 2) {
            xtVarAz.j(true);
        }
        if (oqVar2.mi() == 1 || oqVar2.mi() == 3) {
            xtVarAz.xt(true);
        }
        xtVarAz.vl(0);
        return xtVarAz;
    }

    public static String j(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("gm_test_slot_")) {
                return str.substring(13);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
