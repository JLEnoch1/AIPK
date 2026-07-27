package com.bytedance.msdk.core.cw;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.taobao.accs.common.Constants;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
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
    */
    public static com.bytedance.msdk.core.oq.xt j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2) {
        com.bytedance.msdk.core.oq.xt xtVar3;
        HashMap map;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Iterator<oq> it;
        j jVar;
        j jVar2;
        double d;
        xt xtVarN = com.bytedance.msdk.core.xt.xt().n();
        com.bytedance.msdk.j.up.cw.xt("TMe", "----预缓存优化判断是否可以发起预缓存开始");
        if (xtVar == null) {
            return null;
        }
        com.bytedance.msdk.j.up.cw.xt("TMe", "待检测的 behaviorState = " + xtVar.g());
        int iJ = j(xtVar2, xtVarN, xtVar.g());
        HashSet hashSet = new HashSet();
        if (iJ == 200) {
            List<oq> listOl = xtVar2.ol();
            HashSet<String> hashSet2 = new HashSet();
            Iterator<oq> it2 = listOl.iterator();
            while (true) {
                str = " adnrit = ";
                str2 = "adnName = ";
                if (!it2.hasNext()) {
                    break;
                }
                oq next = it2.next();
                com.bytedance.msdk.j.up.cw.xt("TMe", "adnName = " + next.i() + " adnrit = " + next.w());
                hashSet2.add(next.i());
            }
            LinkedList linkedList = new LinkedList();
            HashMap map2 = new HashMap();
            Iterator<oq> it3 = listOl.iterator();
            while (it3.hasNext()) {
                oq next2 = it3.next();
                if (next2 != null) {
                    j jVar3 = (j) map2.get(next2.i());
                    if (jVar3 == null) {
                        String strI = next2.i();
                        String strRn = xtVar2.rn();
                        int iB = xtVar2.b();
                        double dJ = xtVarN.j(strI, strRn);
                        double dXt = xtVarN.xt(strI, strRn);
                        it = it3;
                        if (dJ == 0.0d && dXt == 0.0d) {
                            com.bytedance.msdk.j.up.cw.xt("TMe", "没有配置规则，直接添加到adn list中 adnName = " + next2.i() + " adnRit " + next2.w());
                            linkedList.add(next2);
                            it3 = it;
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            jVar = jVar3;
                            List<com.bytedance.msdk.tl.j.xt> listQuery = com.bytedance.msdk.tl.j.cw.j().query(strI, strRn, jCurrentTimeMillis - ((long) (iB * 3600000)), jCurrentTimeMillis);
                            if (listQuery != null && listQuery.size() != 0) {
                                Iterator<com.bytedance.msdk.tl.j.xt> it4 = listQuery.iterator();
                                int i2 = 0;
                                int i3 = 0;
                                int i4 = 0;
                                while (it4.hasNext()) {
                                    com.bytedance.msdk.tl.j.xt next3 = it4.next();
                                    Iterator<com.bytedance.msdk.tl.j.xt> it5 = it4;
                                    if (TextUtils.equals(next3.j(), "send")) {
                                        i4++;
                                    } else if (TextUtils.equals(next3.j(), "fill")) {
                                        i2++;
                                    } else if (TextUtils.equals(next3.j(), AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW)) {
                                        i3++;
                                    }
                                    it4 = it5;
                                }
                                str3 = str;
                                if (i2 != 0) {
                                    str4 = str2;
                                    d = ((double) i3) / ((double) i2);
                                } else {
                                    str4 = str2;
                                    d = 0.0d;
                                }
                                j jVar4 = new j(d, i4 != 0 ? ((double) i2) / ((double) i4) : 0.0d, dJ, dXt, xtVarN.j(), xtVarN.m());
                                jVar4.xt(i2);
                                jVar4.j(i4);
                                jVar4.cw(i3);
                                map2.put(next2.i(), jVar4);
                                jVar2 = jVar4;
                                if (jVar2 != null) {
                                    jVar2.j(next2.i());
                                    jVar2.xt(next2.w());
                                    com.bytedance.msdk.j.up.cw.xt("TMe", "compareData ".concat(String.valueOf(jVar2)));
                                }
                                if (jVar2 != null && jVar2.j()) {
                                    linkedList.add(next2);
                                }
                            } else {
                                str3 = str;
                                str4 = str2;
                                com.bytedance.msdk.j.up.cw.xt("TMe", "数据库里没有查询到数据，直接添加到adn list中 adnName = " + next2.i() + " adnRit " + next2.w());
                                linkedList.add(next2);
                            }
                        }
                    } else {
                        str3 = str;
                        str4 = str2;
                        it = it3;
                        jVar = jVar3;
                    }
                    jVar2 = jVar;
                    if (jVar2 != null) {
                    }
                    if (jVar2 != null) {
                        linkedList.add(next2);
                    }
                } else {
                    str3 = str;
                    str4 = str2;
                    it = it3;
                }
                str = str3;
                it3 = it;
                str2 = str4;
            }
            String str5 = str;
            String str6 = str2;
            com.bytedance.msdk.j.up.cw.xt("TMe", "筛选掉代码位 后留下的代码位 ------- ");
            HashSet hashSet3 = new HashSet();
            for (oq oqVar : linkedList) {
                com.bytedance.msdk.j.up.cw.xt("TMe", str6 + oqVar.i() + str5 + oqVar.w());
                hashSet3.add(oqVar.i());
            }
            for (String str7 : hashSet2) {
                if (!hashSet3.contains(str7)) {
                    hashSet.add(str7);
                }
            }
            int i5 = listOl.size() == linkedList.size() ? 11 : 10;
            com.bytedance.msdk.core.oq.xt xtVarClone = xtVar2.clone();
            xtVarClone.j(linkedList);
            if (xtVarClone.qv()) {
                xtVarClone.xt(linkedList);
            } else {
                xtVarClone.j(linkedList);
            }
            i = i5;
            xtVar3 = xtVarClone;
            map = map2;
        } else {
            xtVar3 = null;
            map = null;
            i = iJ;
        }
        if (xtVar3 == null) {
            j(xtVar, xtVar2, xtVarN, i, hashSet, map);
        } else {
            j(xtVar, xtVar3, xtVarN, i, hashSet, map);
        }
        if (xtVar2 != null) {
            j(xtVar.v(), xtVar2.b());
        }
        return xtVar3;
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
