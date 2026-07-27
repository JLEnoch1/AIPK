package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import android.util.Pair;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private static final String j = "TTMediationSDK_" + qv.class.getSimpleName();
    private Map<String, Pair<String, String>> xt;

    private static class j {
        private static qv j = new qv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ae r(String str, String str2) {
        return tl.j().xt(str, str2);
    }

    public boolean cw(String str, String str2) {
        com.bytedance.msdk.j.up.cw.j(j, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2);
        ae aeVarR = r(str, str2);
        if (aeVarR == null || !aeVarR.tl()) {
            return true;
        }
        for (up upVar : aeVarR.qv()) {
            Date date = new Date();
            String str3 = j;
            com.bytedance.msdk.j.up.cw.j(str3, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2 + "  date = " + date.getTime() + " item.getEffectiveTime() = " + upVar.r());
            if (date.getTime() > upVar.r()) {
                j(aeVarR, upVar.cw(), 0);
                j(aeVarR, upVar.cw(), m.j(upVar.xt()));
                com.bytedance.msdk.j.up.cw.j(str3, "adn checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + upVar.cw());
            } else {
                if (upVar.up() >= upVar.j()) {
                    com.bytedance.msdk.j.up.cw.j(str3, "adn checkFreqctl 到了上线不可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + upVar.cw() + " count = " + upVar.up());
                    Map<String, Pair<String, String>> map = this.xt;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                    sb.append(str2);
                    String string = sb.toString();
                    String strCw = upVar.cw();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upVar.up());
                    map.put(string, new Pair<>(strCw, sb2.toString()));
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j(str3, "adn checkFreqctl 未到上线可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + upVar.cw() + " count = " + upVar.up());
            }
        }
        return true;
    }

    public void delete(String str, String str2) {
        tl.j().j(str, str2);
    }

    private qv() {
        this.xt = new ConcurrentHashMap();
    }

    public void xt(final String str, final String str2) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.tl.qv.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.j.up.cw.j(qv.j, "adn addShowFreqctlCount ritId = " + str + " adnSlotId = " + str2);
                ae aeVarR = qv.this.r(str, str2);
                if (aeVarR == null || !aeVarR.tl()) {
                    return;
                }
                for (up upVar : aeVarR.qv()) {
                    if (upVar.up() < upVar.j()) {
                        qv.this.j(aeVarR, upVar.cw(), upVar.up() + 1);
                    }
                }
            }
        });
    }

    public static qv j() {
        return j.j;
    }

    public void xt(ae aeVar) {
        jy.j().xt(aeVar);
    }

    public Pair<String, String> j(String str, String str2) {
        return this.xt.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
    }

    public boolean j(ae aeVar) {
        if (aeVar == null) {
            return false;
        }
        ae aeVarR = r(aeVar.xt(), aeVar.cw());
        if (aeVarR == null) {
            com.bytedance.msdk.j.up.cw.j(j, "adn freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(aeVar.m())) {
            com.bytedance.msdk.j.up.cw.j(j, "adn freqctl version 为空 清空本地数据 ");
            delete(aeVarR.xt(), aeVarR.cw());
            return false;
        }
        if (TextUtils.equals(aeVarR.m(), aeVar.m())) {
            com.bytedance.msdk.j.up.cw.j(j, "adn freqctl version 一致 version = " + aeVarR.m() + " 无需处理");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j(j, "adn freqctl version不一致，缓存新规则 old version = " + aeVarR.m() + "  new version " + aeVar.m());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(ae aeVar, String str, int i) {
        tl.j().j(aeVar, str, i);
    }

    private void j(ae aeVar, String str, long j2) {
        tl.j().j(aeVar, str, j2);
    }
}
