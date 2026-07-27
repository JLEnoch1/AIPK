package com.bytedance.msdk.core.tl;

import android.text.TextUtils;
import android.util.Pair;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class jy {
    private Map<String, Long> j;
    private Map<String, Pair<String, String>> xt;

    private static class j {
        private static jy j = new jy();
    }

    public void ae(final String str) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.tl.jy.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "addShowFreqctlCount ritId = " + str);
                ae aeVarOq = jy.this.oq(str);
                if (aeVarOq == null || !aeVarOq.tl()) {
                    return;
                }
                for (up upVar : aeVarOq.qv()) {
                    if (upVar.up() < upVar.j()) {
                        jy.this.j(aeVarOq, upVar.cw(), upVar.up() + 1);
                    }
                }
            }
        });
    }

    public boolean cw(String str) {
        g gVarUp = up(str);
        if (gVarUp != null && gVarUp.tl() && gVarUp.vl()) {
            long time = new Date().getTime();
            long jQv = gVarUp.qv();
            long jQv2 = gVarUp.qv() + gVarUp.g();
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "checkPacing currentTime = " + m.xt(time) + " showTime = " + m.xt(jQv) + " pacingBean.getPacing() = " + gVarUp.g() + " pacingTime = " + m.xt(jQv2));
            if (time <= jQv2) {
                this.j.put(str, Long.valueOf(time - jQv));
                return false;
            }
        }
        return true;
    }

    public void g(String str) {
        tl.j().j(str);
    }

    public Pair<String, String> m(String str) {
        return this.xt.get(str);
    }

    public ae oq(String str) {
        return tl.j().xt(str);
    }

    public void r(String str) {
        oq.j().j(str);
    }

    public boolean tl(String str) {
        ae aeVarOq = oq(str);
        if (aeVarOq == null || !aeVarOq.tl()) {
            return true;
        }
        for (up upVar : aeVarOq.qv()) {
            Date date = new Date();
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "checkFreqctl date = " + date.getTime() + " item.getEffectiveTime() = " + upVar.r());
            if (date.getTime() > upVar.r()) {
                j(aeVarOq, upVar.cw(), 0);
                j(aeVarOq, upVar.cw(), m.j(upVar.xt()));
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + upVar.cw());
            } else {
                if (upVar.up() >= upVar.j()) {
                    com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "checkFreqctl 到了上线不可以展示 ruleId = " + upVar.cw() + " count = " + upVar.up());
                    Map<String, Pair<String, String>> map = this.xt;
                    String strCw = upVar.cw();
                    StringBuilder sb = new StringBuilder();
                    sb.append(upVar.up());
                    map.put(str, new Pair<>(strCw, sb.toString()));
                    return false;
                }
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "checkFreqctl 未到上线可以展示 ruleId = " + upVar.cw() + " count = " + upVar.up());
            }
        }
        return true;
    }

    public g up(String str) {
        return oq.j().xt(str);
    }

    public void xt() {
        this.xt = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
    }

    private jy() {
        xt();
    }

    public static jy j() {
        return j.j;
    }

    public long j(String str) {
        Long l = this.j.get(str);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public void xt(final String str) {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.core.tl.jy.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "updateShowPacingTime ritId = " + str);
                g gVarUp = jy.this.up(str);
                if (gVarUp == null || !gVarUp.tl()) {
                    return;
                }
                Date date = new Date();
                com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "updateShowPacingTime save time = " + m.xt(date.getTime()));
                jy.this.j(str, date.getTime());
            }
        });
    }

    public void xt(g gVar) {
        oq.j().j(gVar);
    }

    public boolean j(g gVar) {
        if (gVar == null) {
            return false;
        }
        g gVarUp = up(gVar.xt());
        if (gVarUp == null) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(gVar.oq())) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "pacing ruleId 为空 清空本地数据 ");
            r(gVar.r());
            return false;
        }
        if (TextUtils.equals(gVarUp.oq(), gVar.oq())) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "pacing ruleId 一致 ruleId = " + gVarUp.oq() + " 无需处理");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "pacing ruleId不一致，缓存新规则 old ruleId = " + gVarUp.oq() + "  new ruleId = " + gVar.oq());
        StringBuilder sb = new StringBuilder("pacing 删除 ritId = ");
        sb.append(gVar.r());
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", sb.toString());
        r(gVar.r());
        return true;
    }

    public void xt(ae aeVar) {
        tl.j().j(aeVar);
    }

    public void j(String str, long j2) {
        oq.j().j(str, j2);
    }

    public boolean j(ae aeVar) {
        if (aeVar == null) {
            return false;
        }
        ae aeVarOq = oq(aeVar.xt());
        if (aeVarOq == null) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(aeVar.up())) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "freqctl version 为空 清空本地数据 ");
            g(aeVarOq.xt());
            return false;
        }
        if (TextUtils.equals(aeVarOq.up(), aeVar.up())) {
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "freqctl version 一致 version = " + aeVarOq.up() + "无需处理");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_IntervalShowControl", "freqctl version不一致，缓存新规则 old version = " + aeVarOq.up() + "  new version " + aeVar.up());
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
