package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    private static final String j = "TTMediationSDK_" + vl.class.getSimpleName();
    private Map<String, Long> xt;

    private static class j {
        private static vl j = new vl();
    }

    public boolean cw(String str, String str2) {
        String str3 = j;
        com.bytedance.msdk.j.up.cw.j(str3, "adn checkPacing ritId = " + str + " adnSlotId = " + str2);
        g gVarR = r(str, str2);
        if (gVarR != null && gVarR.tl() && gVarR.vl()) {
            long time = new Date().getTime();
            long jQv = gVarR.qv();
            long jQv2 = gVarR.qv() + gVarR.g();
            com.bytedance.msdk.j.up.cw.j(str3, "adn checkPacing currentTime = " + m.xt(time) + " showTime = " + m.xt(jQv) + " pacingBean.getPacing() = " + gVarR.g() + " pacingTime = " + m.xt(jQv2));
            if (time <= jQv2) {
                this.xt.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Long.valueOf(time - jQv));
                return false;
            }
        }
        return true;
    }

    public void delete(String str, String str2) {
        oq.j().j(str, str2);
    }

    public g r(String str, String str2) {
        return oq.j().xt(str, str2);
    }

    private vl() {
        this.xt = new ConcurrentHashMap();
    }

    public static vl j() {
        return j.j;
    }

    public void xt(final String str, final String str2) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.tl.vl.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.j.up.cw.j(vl.j, "adn updateShowPacingTime ritId = " + str + " adnSlotId = " + str2);
                g gVarR = vl.this.r(str, str2);
                if (gVarR == null || !gVarR.tl()) {
                    return;
                }
                Date date = new Date();
                com.bytedance.msdk.j.up.cw.j(vl.j, "adn updateShowPacingTime save time = " + m.xt(date.getTime()));
                vl.this.j(str, str2, date.getTime());
            }
        });
    }

    public long j(String str, String str2) {
        Long l = this.xt.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void xt(g gVar) {
        oq.j().j(gVar);
    }

    public boolean j(g gVar) {
        if (gVar == null) {
            return false;
        }
        g gVarR = r(gVar.xt(), gVar.cw());
        if (gVarR == null) {
            com.bytedance.msdk.j.up.cw.j(j, "adn pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(gVar.oq())) {
            com.bytedance.msdk.j.up.cw.j(j, "adn pacing ruleId 为空 清空本地数据 ");
            delete(gVar.xt(), gVar.cw());
            return false;
        }
        if (TextUtils.equals(gVarR.oq(), gVar.oq())) {
            com.bytedance.msdk.j.up.cw.j(j, "adn pacing ruleId 一致 ruleId = " + gVarR.oq() + " 无需处理");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j(j, "adn pacing ruleId不一致，缓存新规则 old ruleId = " + gVarR.oq() + "  new ruleId = " + gVar.oq());
        delete(gVar.xt(), gVar.cw());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2, long j2) {
        oq.j().j(str, str2, j2);
    }
}
