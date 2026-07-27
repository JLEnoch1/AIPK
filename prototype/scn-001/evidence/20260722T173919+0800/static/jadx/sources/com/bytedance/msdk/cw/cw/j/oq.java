package com.bytedance.msdk.cw.cw.j;

import android.text.TextUtils;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends xt {
    private final List<com.bytedance.msdk.core.oq.oq> ae;
    private final com.bytedance.msdk.core.oq.xt m;
    private final HashSet<String> tl = new HashSet<>();
    private final com.bytedance.msdk.cw.m.j.xt up;

    public oq(com.bytedance.msdk.cw.m.j.xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2, List<com.bytedance.msdk.core.oq.oq> list) {
        this.up = xtVar;
        this.m = xtVar2;
        this.ae = list;
    }

    private com.bytedance.msdk.core.oq.oq m() {
        List<com.bytedance.msdk.core.oq.oq> list = this.ae;
        if (list == null) {
            return null;
        }
        for (com.bytedance.msdk.core.oq.oq oqVar : list) {
            if (oqVar != null) {
                if (!this.tl.contains(oqVar.w())) {
                    return oqVar;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.cw.cw.j.xt
    public boolean xt(com.bytedance.msdk.core.oq.oq oqVar, int i) {
        com.bytedance.msdk.core.oq.oq oqVarM;
        if (i == 1) {
            com.bytedance.msdk.core.oq.oq oqVarM2 = m();
            if (oqVarM2 != null && oqVar != null && TextUtils.equals(oqVarM2.w(), oqVar.w())) {
                cw();
                return true;
            }
        } else if (i == 2) {
            if (oqVar != null) {
                this.tl.add(oqVar.w());
                CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayListTl = this.up.tl();
                com.bytedance.msdk.xt.cw cwVar = (copyOnWriteArrayListTl == null || copyOnWriteArrayListTl.size() <= 0) ? null : copyOnWriteArrayListTl.get(0);
                if (cwVar != null && (oqVarM = m()) != null && TextUtils.equals(oqVarM.w(), cwVar.qa())) {
                    cw();
                    return true;
                }
            }
            if (this.xt.tl()) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "全部广告完成响应...");
                if (p.j(this.up.tl())) {
                    j(new com.bytedance.msdk.api.j(20005, com.bytedance.msdk.api.j.j(20005)));
                }
                return true;
            }
        } else if (this.xt.up()) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.m) + "触发总超时或全部代码位响应结束.....totalTimeout：" + this.xt.up() + "  allWtfFinish:" + this.xt.tl());
            if (p.j(this.up.tl())) {
                j(new com.bytedance.msdk.api.j(10003, com.bytedance.msdk.api.j.j(10003)));
            } else {
                cw();
            }
            return true;
        }
        return false;
    }
}
