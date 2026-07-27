package com.bytedance.msdk.core.g;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static final Map<String, com.bytedance.msdk.core.oq.xt> j = new ConcurrentHashMap();

    public static void j(int i, String str, int i2, double d) {
        com.bytedance.msdk.core.oq.xt xtVarJ;
        com.bytedance.msdk.core.oq.r rVarUp;
        if (com.bytedance.msdk.core.xt.xt().hl() && (xtVarJ = com.bytedance.msdk.core.xt.xt().j(str, i2, 101)) != null) {
            if (xtVarJ.m() == 1 && i == 1) {
                up.r().j(i2, d);
                return;
            }
            if (xtVarJ.m() != 2 || (rVarUp = com.bytedance.msdk.core.xt.xt().up(str)) == null) {
                return;
            }
            if (i == 2 && rVarUp.cw() == 2) {
                xt.r().j(str, 2, d);
            } else {
                if (i != 1 || rVarUp.cw() == 2) {
                    return;
                }
                xt.r().j(str, rVarUp.cw(), d);
            }
        }
    }

    public static void j(com.bytedance.msdk.core.oq.xt xtVar, double d, String str, int i) {
        if (!com.bytedance.msdk.core.xt.xt().hl() || xtVar == null) {
            return;
        }
        if (xtVar.m() == 2) {
            j(2, str, i, d);
        } else if (xtVar.m() == 3 || xtVar.m() == 4) {
            xt.r().j(xtVar.rn(), "_last_load_cpm_", xtVar.la(), d);
        }
    }

    public static void j(String str, String str2, int i, JSONObject jSONObject) {
        com.bytedance.msdk.core.oq.xt xtVarJ;
        if (com.bytedance.msdk.core.xt.xt().hl() && (xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(str, i, 101)) != null) {
            if ("mediation_request".equals(str2)) {
                if (xtVarJ.m() == 1) {
                    up.r().j(String.valueOf(i), jSONObject, xtVarJ.up());
                    return;
                } else {
                    if (xtVarJ.m() == 2) {
                        xt.r().j(String.valueOf(i), jSONObject, xtVarJ.up());
                        return;
                    }
                    return;
                }
            }
            if (xtVarJ.m() != 2 || "sdk_init".equals(str2) || "sdk_init_end".equals(str2) || "get_config_start".equals(str2) || "get_config_final".equals(str2)) {
                return;
            }
            xt.r().cw(String.valueOf(i), jSONObject, xtVarJ.up());
        }
    }

    public static com.bytedance.msdk.core.oq.xt j(com.bytedance.msdk.core.oq.xt xtVar, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (xtVar != null && com.bytedance.msdk.core.xt.xt().hl()) {
            if (i == 101) {
                return j.get(xtVar.rn());
            }
            if (i == 100 && (xtVar.m() == 2 || xtVar.m() == 3 || xtVar.m() == 4)) {
                List<oq> listJ = cw.j(xtVar, xtVar.rn());
                Object obj = xtVar.up().get("rule_in_use");
                int iIntValue = obj != null ? ((Integer) obj).intValue() : -1;
                xtVar.up().put(HiAnalyticsConstant.BI_KEY_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (listJ == null || iIntValue == 0) {
                    return xtVar;
                }
                com.bytedance.msdk.core.oq.xt xtVarClone = xtVar.clone();
                if (xtVarClone.qv()) {
                    xtVarClone.xt(listJ);
                } else {
                    xtVarClone.j(listJ);
                }
                Object obj2 = xtVarClone.up().get("max_ecpm");
                Object obj3 = xtVarClone.up().get("min_ecpm");
                if (obj2 != null) {
                    xtVarClone.r(((Double) obj2).doubleValue());
                }
                if (obj3 != null) {
                    xtVarClone.up(((Double) obj3).doubleValue());
                }
                j.put(xtVar.rn(), xtVarClone);
                xtVarClone.up().put(HiAnalyticsConstant.BI_KEY_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return xtVarClone;
            }
        }
        return null;
    }

    public static int j(String str, int i, Map<String, Object> map) {
        com.bytedance.msdk.core.oq.r rVarUp;
        int iJ;
        if (!TextUtils.isEmpty(str) && i == 1 && (rVarUp = com.bytedance.msdk.core.xt.xt().up(str)) != null) {
            int iCw = rVarUp.cw();
            String strR = rVarUp.r();
            if (iCw > 0 && !TextUtils.isEmpty(strR)) {
                double dJ = xt.r().j(3, str, iCw);
                List<com.bytedance.msdk.core.oq.cw> listM = com.bytedance.msdk.core.xt.xt().m(String.valueOf(i));
                if (listM == null || listM.size() <= 0) {
                    iJ = 0;
                    if (iJ < 10000 && iJ <= 180000) {
                        return iJ;
                    }
                } else {
                    for (com.bytedance.msdk.core.oq.cw cwVar : listM) {
                        if (dJ > cwVar.m() && dJ <= cwVar.up()) {
                            iJ = rVarUp.j(String.valueOf(cwVar.cw()));
                            map.put("refresh_time", Integer.valueOf(iJ));
                            break;
                        }
                    }
                    iJ = 0;
                    if (iJ < 10000) {
                    }
                }
            }
        }
        return 0;
    }

    public static void j(int i, String str, JSONObject jSONObject) {
        com.bytedance.msdk.core.oq.r rVarUp;
        if (com.bytedance.msdk.core.xt.xt().hl() && i == 2 && (rVarUp = com.bytedance.msdk.core.xt.xt().up(str)) != null) {
            try {
                jSONObject.putOpt("dynamic_rule_id", rVarUp.r());
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }

    public static void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.core.oq.xt xtVar) {
        Object obj;
        if (!com.bytedance.msdk.core.xt.xt().hl() || list == null || xtVar == null) {
            return;
        }
        for (com.bytedance.msdk.xt.cw cwVar : list) {
            if (cwVar != null) {
                if (xtVar.m() == 1) {
                    cwVar.p().put(MediationConstant.KEY_GM_USB, up.cw(xtVar.wq()));
                } else if (xtVar.m() == 2 && (obj = xtVar.up().get("user_label_value")) != null) {
                    cwVar.p().put(MediationConstant.KEY_GM_USB, ((com.bytedance.msdk.core.oq.cw) obj).j());
                }
            }
        }
    }

    public static void j(boolean z, com.bytedance.msdk.up.r rVar, JSONObject jSONObject, Map<String, Object> map) {
        if (rVar == null || !com.bytedance.msdk.core.xt.xt().hl()) {
            return;
        }
        up.r().j(z, rVar, jSONObject, map);
    }

    public static void j(int i, List<oq> list, Map<String, Object> map) {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (oq oqVar : list) {
            if (oqVar != null && oqVar.mi() == 0) {
                jSONArray.put(oqVar.w());
            }
        }
        if (map != null) {
            map.put("rit_ids", jSONArray);
        }
    }
}
