package com.bytedance.msdk.core.up;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.msdk.api.j.xt;
import com.bytedance.msdk.core.up.xt.ae;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final Map<String, Integer> j = new HashMap();
    private final Map<String, Integer> xt = new HashMap();

    public void j(String str, String str2, int i) {
        this.j.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Integer.valueOf(i));
    }

    public void xt(String str, String str2, int i) {
        this.xt.put(str + HXBridgeUtil.UNDERLINE_STR + str2, Integer.valueOf(i));
    }

    public int j(String str, String str2) {
        Integer num = this.j.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1800000;
    }

    public int xt(String str, String str2) {
        Integer num = this.xt.get(str + HXBridgeUtil.UNDERLINE_STR + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    protected int j(ae aeVar, xt xtVar, xt xtVar2, String str) {
        if (aeVar == null || aeVar.j == null) {
            return 4;
        }
        String strV = xtVar2 != null ? xtVar2.v() : "";
        String strFf = aeVar.j.ff();
        String strQa = aeVar.j.qa();
        Integer numM = aeVar.j.m();
        if (numM.intValue() == 1) {
            if (aeVar.j.qb()) {
                cw.j(MediationConstant.TAG, "--==-- " + str + ":广告已show过 ---: " + strFf + ", adSlotId: " + strQa);
                return 7;
            }
            if (j(strV, aeVar.j)) {
                cw.j(MediationConstant.TAG, "--==-- " + str + ":广告过期了(M配置) ---: " + strFf + ", adSlotId: " + strQa);
                return 2;
            }
            if (!j(xtVar, xtVar2, aeVar.j)) {
                cw.j(MediationConstant.TAG, "--==-- " + str + ":AdSlot不符合 ---: " + strFf + ", adSlotId: " + strQa);
                return 6;
            }
            cw.j(MediationConstant.TAG, "--==-- " + str + ":复用成功：---" + strFf + ", adSlotId: " + strQa);
            return -1;
        }
        if (aeVar.j.qb()) {
            cw.j(MediationConstant.TAG, "--==-- " + str + ":广告已show过 ---: " + strFf + ", adSlotId: " + strQa);
            return 7;
        }
        if (numM.intValue() == 3) {
            cw.j(MediationConstant.TAG, "--==-- " + str + ":广告过期了(adn api) ---: " + strFf + ", adSlotId: " + strQa);
            return 1;
        }
        if (numM.intValue() == 4) {
            cw.j(MediationConstant.TAG, "--==-- " + str + ":isReady是false ---: " + strFf + ", adSlotId: " + strQa);
            return 5;
        }
        if (!j(xtVar, xtVar2, aeVar.j)) {
            cw.j(MediationConstant.TAG, "--==-- " + str + ":AdSlot不符合 ---: " + strFf + ", adSlotId: " + strQa);
            return 6;
        }
        cw.j(MediationConstant.TAG, "--==-- " + str + ":复用成功：---" + strFf + ", adSlotId: " + strQa);
        return -1;
    }

    public final boolean j(String str, com.bytedance.msdk.xt.cw cwVar) {
        if (cwVar != null && !cwVar.up()) {
            boolean z = SystemClock.elapsedRealtime() > cwVar.sm() + ((long) j(str, cwVar.qa()));
            cw.j(MediationConstant.TAG, "--==-- 使用了配置的过期时间进行判断 ------");
            return z;
        }
        cw.j(MediationConstant.TAG, "--==-- 广告已经destroy了，视为过期 ------");
        return true;
    }

    public static boolean j(xt xtVar, xt xtVar2, com.bytedance.msdk.xt.cw cwVar) {
        if (xtVar != null && xtVar2 != null) {
            if (xtVar.rn() != xtVar2.rn()) {
                cw.j("TMe", "--==-- orientation, a1: " + xtVar.rn() + ", a2: " + xtVar2.rn());
                return false;
            }
            if (xtVar.wq() != xtVar2.wq()) {
                cw.j("TMe", "--==-- isMuted, a1: " + xtVar.wq() + ", a2: " + xtVar2.wq());
                return false;
            }
            if (xtVar.ch() != xtVar2.ch()) {
                cw.j("TMe", "--==-- ImgWidth, a1: " + xtVar.ch() + ", a2: " + xtVar2.ch());
                return false;
            }
            if (xtVar.s() != xtVar2.s()) {
                cw.j("TMe", "--==-- ImgHeight, a1: " + xtVar.s() + ", a2: " + xtVar2.s());
                return false;
            }
            if (xtVar.p() != null && xtVar2.p() != null) {
                if (!xtVar.p().equals(xtVar2.p())) {
                    cw.j("TMe", "--==-- rewardName, a1: " + xtVar.p() + ", a2: " + xtVar2.p());
                    return false;
                }
            } else if (xtVar.p() != null || xtVar2.p() != null) {
                cw.j("TMe", "--==-- rewardName=null, a1: " + xtVar.p() + ", a2: " + xtVar2.p());
                return false;
            }
            if (xtVar.h() != xtVar2.h()) {
                cw.j("TMe", "--==-- rewardAmount, a1: " + xtVar.h() + ", a2: " + xtVar2.h());
                return false;
            }
            if (xtVar.gq() != null && xtVar2.gq() != null) {
                if (!xtVar.gq().equals(xtVar2.gq())) {
                    cw.j("TMe", "--==-- reward, userId, a1: " + xtVar.gq() + ", a2: " + xtVar2.gq());
                    return false;
                }
            } else if (xtVar.gq() != null || xtVar2.gq() != null) {
                cw.j("TMe", "--==-- reward, userId=null, a1: " + xtVar.gq() + ", a2: " + xtVar2.gq());
                return false;
            }
            if (xtVar.c() != null && xtVar2.c() != null) {
                if (j(xtVar.c(), xtVar2.c())) {
                    return true;
                }
                cw.j("TMe", "--==-- customData, a1: " + xtVar.c().toString() + ", a2: " + xtVar2.c().toString());
                return false;
            }
            if (xtVar.c() == null && xtVar2.c() == null) {
                return true;
            }
            cw.j("TMe", "--==-- customData=null, a1: " + xtVar.c() + ", a2: " + xtVar2.c());
            return false;
        }
        cw.j("TMe", "--==-- adSlot = null, a1: " + xtVar + ", a2: " + xtVar2);
        return false;
    }

    public static boolean j(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        Set<String> setKeySet = map.keySet();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                if (str != null) {
                    Object obj = map.get(str);
                    String str2 = obj instanceof String ? (String) obj : null;
                    Object obj2 = map2.get(str);
                    String str3 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 != null || str3 != null) {
                        if (!TextUtils.equals(str2, str3)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
