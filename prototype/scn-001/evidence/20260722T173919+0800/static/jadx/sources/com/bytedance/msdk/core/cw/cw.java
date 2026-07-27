package com.bytedance.msdk.core.cw;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.taobao.accs.common.Constants;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static void cw(String str, String str2, String str3) {
        if (com.bytedance.msdk.core.xt.xt().n() != null) {
            com.bytedance.msdk.tl.j.cw.j().insert(str, str2, str3, "fill");
        }
    }

    public static void j(String str, String str2, String str3) {
        if (com.bytedance.msdk.core.xt.xt().n() != null) {
            com.bytedance.msdk.tl.j.cw.j().insert(str, str2, str3, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW);
        }
    }

    private static boolean j(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public static void xt(String str, String str2, String str3) {
        if (com.bytedance.msdk.core.xt.xt().n() != null) {
            com.bytedance.msdk.tl.j.cw.j().insert(str, str2, str3, "send");
        }
    }

    private static boolean xt(int i) {
        return i == 3 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9;
    }

    public static void j(String str, int i) {
        if (com.bytedance.msdk.core.xt.xt().n() == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (i * 3600000));
        com.bytedance.msdk.j.up.cw.xt("TMe", "---预缓存优化删除存储的过期数据 primeRit = " + str + " startTime = " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jCurrentTimeMillis)));
        com.bytedance.msdk.tl.j.cw.j().j(str, jCurrentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.msdk.core.oq.xt j(com.bytedance.msdk.api.j.xt r29, com.bytedance.msdk.core.oq.xt r30) {
        /*
            Method dump skipped, instruction units count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.core.cw.cw.j(com.bytedance.msdk.api.j.xt, com.bytedance.msdk.core.oq.xt):com.bytedance.msdk.core.oq.xt");
    }

    private static int j(com.bytedance.msdk.core.oq.xt xtVar, xt xtVar2, int i) {
        if (!com.bytedance.msdk.core.xt.xt().c()) {
            return 0;
        }
        if (xtVar2 == null || xtVar2.up() == null) {
            return 1;
        }
        if (!xtVar2.j(i)) {
            return 2;
        }
        if (xtVar2.xt() == 0) {
            return 3;
        }
        if (xtVar2.j() == 0) {
            return 4;
        }
        if (!xtVar2.ae()) {
            return 5;
        }
        if (xtVar == null || !xtVar2.j(xtVar.rn())) {
            return 6;
        }
        if (xtVar.b() == 0) {
            return 7;
        }
        if (j(xtVar, xtVar2)) {
            return j(xtVar) ? 9 : 200;
        }
        return 8;
    }

    private static boolean j(com.bytedance.msdk.core.oq.xt xtVar, xt xtVar2) {
        if (xtVar == null || xtVar.ol() == null || xtVar2 == null) {
            return false;
        }
        for (oq oqVar : xtVar.ol()) {
            double dJ = xtVar2.j(oqVar.i(), xtVar.rn());
            double dXt = xtVar2.xt(oqVar.i(), xtVar.rn());
            if (dJ != 0.0d || dXt != 0.0d) {
                return true;
            }
        }
        return false;
    }

    private static boolean j(com.bytedance.msdk.core.oq.xt xtVar) {
        if (xtVar == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<com.bytedance.msdk.tl.j.xt> listQuery = com.bytedance.msdk.tl.j.cw.j().query("", xtVar.rn(), jCurrentTimeMillis - (((long) xtVar.b()) * 3600000), jCurrentTimeMillis);
        return listQuery == null || listQuery.isEmpty();
    }

    private static void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2, xt xtVar3, int i, Set<String> set, Map<String, j> map) {
        if (xtVar.oq() != null) {
            com.bytedance.msdk.j.up.cw.xt("TMe", "预缓存优化存在埋点数据 无需重新存储");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            if (j(i)) {
                xtVar.j(jSONObject);
                return;
            }
            jSONObject.put("perform", j(i, xtVar3, map));
            if (xt(i)) {
                xtVar.j(jSONObject);
                return;
            }
            jSONObject.put("behavior_state", j(xtVar3));
            jSONObject.put("condition", xtVar3.xt());
            if (xtVar2 != null) {
                try {
                    jSONObject.put("behavior_ttl", xtVar2.b());
                } catch (JSONException unused) {
                }
            }
            if (set != null && set.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("filtered_adn", jSONArray);
            }
            xtVar.j(jSONObject);
        } catch (JSONException unused2) {
        }
    }

    private static JSONArray j(xt xtVar) {
        List<Integer> list;
        JSONArray jSONArray = new JSONArray();
        if (xtVar != null && (list = xtVar.j) != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return jSONArray;
    }

    private static JSONObject j(int i, xt xtVar, Map<String, j> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rule_id", xtVar.cw());
        jSONObject.put("rule_timestamp", xtVar.r());
        if (xt(i)) {
            return jSONObject;
        }
        jSONObject.put("condition", xtVar.j());
        jSONObject.put("rule_inuse", (i == 10 || i == 11) ? 1 : 0);
        if (map != null) {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0.000");
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, j> entry : map.entrySet()) {
                    j value = entry.getValue();
                    if (value != null) {
                        jSONObject3.put(entry.getKey(), decimalFormat.format(value.xt()));
                        jSONObject4.put(entry.getKey(), decimalFormat.format(value.cw()));
                    }
                }
                jSONObject2.put("ssr", jSONObject3);
                jSONObject2.put("srr", jSONObject4);
                jSONObject.put(Constants.SEND_TYPE_RES, jSONObject2);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }
}
