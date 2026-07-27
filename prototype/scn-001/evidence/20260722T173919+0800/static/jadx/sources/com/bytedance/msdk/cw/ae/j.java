package com.bytedance.msdk.cw.ae;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.xt;
import com.bytedance.msdk.j.up.up;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static void j(xt xtVar, com.bytedance.msdk.cw.m.j.xt xtVar2, List<oq> list) {
        boolean z;
        if (xtVar == null || xtVar2 == null || list == null || list.size() == 0) {
            return;
        }
        for (cw cwVar : xtVar2.tl()) {
            Iterator<oq> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                oq next = it.next();
                if (cwVar != null && next != null && cwVar.qa().equals(next.w())) {
                    z = false;
                    break;
                }
            }
            if (z) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, up.j(xtVar) + "已经响应的广告: " + cwVar.qa() + "  没有在severBidding的waterFall列表中，需要被移除掉");
                xtVar2.tl().remove(cwVar);
                xtVar2.g().add(cwVar);
            }
        }
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, up.j(xtVar) + "已经响应的广告被serverBidding过滤完还剩: " + xtVar2.tl().size());
    }

    public static boolean j(com.bytedance.msdk.cw.m.j.j jVar, List<oq> list, String str) {
        if (list == null || jVar == null || TextUtils.isEmpty(str) || jVar.xt() != 1) {
            return false;
        }
        Iterator<oq> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().w())) {
                return false;
            }
        }
        return true;
    }
}
