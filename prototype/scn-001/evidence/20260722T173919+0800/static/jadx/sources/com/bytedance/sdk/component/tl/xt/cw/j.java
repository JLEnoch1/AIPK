package com.bytedance.sdk.component.tl.xt.cw;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final LinkedList<String> j = new LinkedList<>();
    private static final LinkedList<String> xt = new LinkedList<>();
    private static final LinkedList<String> cw = new LinkedList<>();
    private static final LinkedList<String> r = new LinkedList<>();
    private static final Map<String, Integer> up = new HashMap();
    private static String m = "upload_init";
    private static int ae = 0;
    private static int tl = 0;
    private static AtomicLong g = new AtomicLong();

    public static void ae(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        try {
            if (xtVar.r() == 0 && upVar.r() != null && upVar.r().ws()) {
                JSONObject jSONObjectAe = xtVar.ae();
                String strJ = j(xtVar, upVar);
                if (cw(strJ)) {
                    return;
                }
                String strOptString = jSONObjectAe.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("will_send_labels", up(strJ));
                    jSONObject.put("send_success_valid_labels", xt());
                    jSONObjectAe.put("ad_extra_data", jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (TextUtils.isEmpty(jSONObject2.optString("will_send_labels"))) {
                    jSONObject2.put("will_send_labels", up(strJ));
                    jSONObject2.put("send_success_valid_labels", xt());
                }
                jSONObjectAe.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static String cw(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (upVar == null || upVar.r() == null || !upVar.r().j()) {
            return "";
        }
        String strJ = j(xtVar, upVar);
        if (!TextUtils.isEmpty(strJ)) {
            return "label:" + strJ;
        }
        if (TextUtils.isEmpty(xt(xtVar, upVar))) {
            return null;
        }
        return "type:" + xt(xtVar, upVar);
    }

    public static boolean cw(String str) {
        return false;
    }

    public static boolean g(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        return xtVar != null && xtVar.r() == 0 && j(upVar);
    }

    public static synchronized int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Map<String, Integer> map = up;
        Integer num = map.get(str);
        if (num == null) {
            map.put(str, 1);
            return 1;
        }
        int iIntValue = num.intValue() + 1;
        map.put(str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public static boolean j(int i) {
        return i == 72 || i == 71;
    }

    private static synchronized void m(String str) {
        LinkedList<String> linkedList = r;
        if (linkedList.size() < 10) {
            linkedList.add(str);
        } else {
            linkedList.removeFirst();
            linkedList.add(str);
        }
    }

    private static synchronized String r(String str) {
        StringBuilder sb;
        LinkedList<String> linkedList = xt;
        if (linkedList.size() >= 10) {
            linkedList.removeFirst();
            linkedList.add(str);
        } else {
            linkedList.add(str);
        }
        sb = new StringBuilder();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return sb.toString();
    }

    public static void tl(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (upVar == null || upVar.r() == null || !upVar.r().cw()) {
            return;
        }
        try {
            com.bytedance.sdk.component.tl.xt.xt.xt.j.j(System.currentTimeMillis() - xtVar.tl());
            xtVar.xt(System.currentTimeMillis());
            if (xtVar.r() == 0 && upVar.r() != null && upVar.r().ws()) {
                String strJ = j(xtVar, upVar);
                if (cw(strJ)) {
                    return;
                }
                JSONObject jSONObjectAe = xtVar.ae();
                String strOptString = xtVar.ae().optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("save_success_labels", r(strJ));
                    jSONObjectAe.put("ad_extra_data", jSONObject.toString());
                } else {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    if (TextUtils.isEmpty(jSONObject2.optString("save_success_labels"))) {
                        jSONObject2.put("save_success_labels", r(strJ));
                    }
                    jSONObjectAe.put("ad_extra_data", jSONObject2.toString());
                }
            }
        } catch (Exception unused) {
        }
    }

    private static synchronized String up(String str) {
        StringBuilder sb;
        LinkedList<String> linkedList = cw;
        if (linkedList.size() >= 10) {
            linkedList.removeFirst();
            linkedList.add(str);
        } else {
            linkedList.add(str);
        }
        sb = new StringBuilder();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return sb.toString();
    }

    public static String xt(int i) {
        switch (i) {
            case 71:
                return "flush once";
            case 72:
                return "flush memory db";
            case 73:
                return "flush memory";
            case 74:
                return "new event";
            case 75:
            default:
                return "default";
            case 76:
                return "empty message";
            case 77:
                return "net error";
        }
    }

    public static synchronized String xt(String str) {
        StringBuilder sb;
        LinkedList<String> linkedList = j;
        if (linkedList.size() >= 10) {
            linkedList.removeFirst();
            linkedList.add(str);
        } else {
            linkedList.add(str);
        }
        sb = new StringBuilder();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return sb.toString();
    }

    public static String m(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar != null && xtVar.ae() != null && !xt(upVar) && !r(upVar)) {
            String strOptString = xtVar.ae().optString(MediationConstant.EXTRA_LOG_EXTRA);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    return new JSONObject(strOptString).optString("req_id");
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
        return null;
    }

    public static boolean cw(up upVar) {
        return upVar != null && TextUtils.equals(upVar.up(), MediationConstant.ADN_PANGLE);
    }

    public static boolean cw(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 0 && xtVar.up() == 2;
    }

    public static String j(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar == null || xtVar.ae() == null || xt(upVar) || r(upVar)) {
            return null;
        }
        if (xtVar.xt() == 3) {
            return xtVar.ae().optString(NotificationCompat.CATEGORY_EVENT);
        }
        return xtVar.ae().optString("label");
    }

    public static int r(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar != null && xtVar.ae() != null && xtVar.r() == 1) {
            try {
                return new JSONObject(xtVar.ae().optString("event_extra")).optInt("stats_index");
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return -1;
    }

    public static synchronized int up(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar != null) {
            if (xtVar.ae() != null) {
                try {
                    return new JSONObject(xtVar.ae().optString("ad_extra_data")).optInt("sdk_event_self_count");
                } catch (Exception e) {
                    vl.j(e);
                    return 0;
                }
            }
        }
        return 0;
    }

    private static synchronized String xt() {
        StringBuilder sb;
        sb = new StringBuilder();
        Iterator<String> it = r.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return sb.toString();
    }

    public static int cw(List<com.bytedance.sdk.component.tl.j.xt> list, up upVar) {
        JSONObject jSONObjectAe;
        String strOptString;
        if (list != null && list.size() == 1) {
            try {
                com.bytedance.sdk.component.tl.j.xt xtVar = list.get(0);
                if (xtVar != null && xtVar.up() == 1 && (jSONObjectAe = xtVar.ae()) != null && xtVar.r() == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectAe.optJSONObject("params");
                    if (jSONObjectOptJSONObject == null) {
                        strOptString = jSONObjectAe.optString("ad_extra_data");
                    } else {
                        strOptString = jSONObjectOptJSONObject.optString("ad_extra_data");
                    }
                    JSONObject jSONObject = new JSONObject(strOptString);
                    int iOptInt = jSONObject.optInt("inner_appid", 0);
                    if (iOptInt != 0) {
                        jSONObject.remove("inner_appid");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectAe.put("ad_extra_data", jSONObject.toString());
                        } else {
                            jSONObjectOptJSONObject.put("ad_extra_data", jSONObject.toString());
                            jSONObjectAe.put("params", jSONObjectOptJSONObject);
                        }
                        return iOptInt;
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return 0;
    }

    public static boolean m(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 2 && xtVar.up() == 3;
    }

    public static String xt(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar) {
        if (xtVar == null || xtVar.ae() == null || xt(upVar) || r(upVar)) {
            return null;
        }
        return xtVar.ae().optString("type");
    }

    public static void j(List<com.bytedance.sdk.component.tl.j.xt> list, String str, com.bytedance.sdk.component.tl.xt.j.xt xtVar) {
        JSONObject jSONObjectAe;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    com.bytedance.sdk.component.tl.j.xt xtVar2 = list.get(0);
                    if (xtVar2 == null || xtVar2.r() == 0) {
                        long jIncrementAndGet = g.incrementAndGet();
                        for (com.bytedance.sdk.component.tl.j.xt xtVar3 : list) {
                            if (xtVar3 != null && (jSONObjectAe = xtVar3.ae()) != null) {
                                String strOptString = jSONObjectAe.optString("ad_extra_data");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject = new JSONObject(strOptString);
                                    jSONObject.put("upload_count", jIncrementAndGet);
                                    jSONObject.put("upload_ts", System.currentTimeMillis());
                                    if (xtVar != null) {
                                        String strXt = xtVar.xt();
                                        boolean zJ = xtVar.j();
                                        if (!TextUtils.isEmpty(strXt)) {
                                            jSONObject.put("delete_msg", strXt + " success:" + zJ);
                                        }
                                    }
                                    jSONObjectAe.put("ad_extra_data", jSONObject.toString());
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    public static boolean r(up upVar) {
        return upVar != null && TextUtils.equals(upVar.up(), "pgl_mediation");
    }

    public static boolean r(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 1 && xtVar.up() == 2;
    }

    public static boolean xt(up upVar) {
        return upVar != null && TextUtils.equals(upVar.up(), "csj_mediation");
    }

    public static boolean up(up upVar) {
        return j(upVar) || cw(upVar);
    }

    public static boolean xt(List<com.bytedance.sdk.component.tl.j.xt> list, up upVar) {
        com.bytedance.sdk.component.tl.j.xt xtVar;
        return (list == null || list.size() == 0 || (xtVar = list.get(0)) == null || xtVar.r() != 0 || !j(upVar)) ? false : true;
    }

    public static boolean up(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 1 && xtVar.up() == 3;
    }

    public static boolean xt(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 3 && xtVar.up() == 2;
    }

    public static String j(JSONObject jSONObject, up upVar) {
        if (jSONObject != null && !xt(upVar) && !r(upVar)) {
            String strOptString = jSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    return new JSONObject(strOptString).optString("rit");
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
        return "";
    }

    public static void j(List<com.bytedance.sdk.component.tl.j.xt> list, up upVar) {
        try {
            if (upVar.r().cw()) {
                for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
                    if (xtVar != null && xtVar.g() != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - xtVar.g();
                        com.bytedance.sdk.component.tl.xt.xt.j.j jVar = com.bytedance.sdk.component.tl.xt.xt.xt.j;
                        jVar.tl().incrementAndGet();
                        jVar.jy().getAndAdd(jCurrentTimeMillis);
                        xtVar.cw(System.currentTimeMillis());
                    }
                    if (xtVar != null) {
                        ae(xtVar, upVar);
                    }
                }
                com.bytedance.sdk.component.tl.xt.xt.xt.j.oq().getAndAdd(list.size());
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static boolean j(up upVar) {
        return upVar != null && TextUtils.equals(upVar.up(), "csj");
    }

    public static void j(JSONObject jSONObject, com.bytedance.sdk.component.tl.xt.r.j.j jVar, up upVar, int i) {
        r rVarR;
        if (upVar != null && (rVarR = upVar.r()) != null && rVarR.j() && up(upVar)) {
            jSONObject.optString("label");
        }
    }

    public static void j(List<com.bytedance.sdk.component.tl.j.xt> list, int i, String str, up upVar) {
        r rVarR;
        if (upVar == null || (rVarR = upVar.r()) == null || !rVarR.j() || list == null || xt(upVar) || r(upVar)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
            if (xtVar.r() == 0) {
                JSONObject jSONObjectAe = xtVar.ae();
                String strJ = j(xtVar, upVar);
                if (xtVar.xt() == 3) {
                    if (jSONObjectAe != null) {
                        strJ = jSONObjectAe.optString(NotificationCompat.CATEGORY_EVENT);
                    }
                    sb.append(" [v3:");
                    sb.append(strJ);
                    sb.append("] ");
                } else {
                    long j2 = j(upVar, xtVar);
                    int iUp = up(xtVar, upVar);
                    sb.append(" [");
                    sb.append(j2);
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                    sb.append(strJ);
                    if (iUp == 0) {
                        sb.append("] ");
                    } else {
                        sb.append(HXBridgeUtil.UNDERLINE_STR);
                        sb.append(iUp);
                        sb.append("] ");
                    }
                }
                z = true;
            } else if (xtVar.r() == 1) {
                String strXt = xt(xtVar, upVar);
                int iR = r(xtVar, upVar);
                sb.append(" [");
                sb.append(iR);
                sb.append(HXBridgeUtil.UNDERLINE_STR);
                sb.append(strXt);
                sb.append("] ");
            }
        }
        if (z) {
            cw.xt("_upload", "ads:" + ((Object) sb) + xt(i) + Constants.ACCEPT_TIME_SEPARATOR_SP + str + ",total:" + list.size(), upVar);
            return;
        }
        cw.xt("_upload", "stats:" + ((Object) sb) + xt(i) + Constants.ACCEPT_TIME_SEPARATOR_SP + str + ",total:" + list.size(), upVar);
    }

    public static boolean j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return xtVar != null && xtVar.r() == 0 && xtVar.up() == 1;
    }

    private static void j(com.bytedance.sdk.component.tl.j.xt xtVar, String str, r rVar, up upVar) {
        String strJ = j(xtVar, upVar);
        if (cw(strJ)) {
            return;
        }
        String strM = m(xtVar, upVar);
        if (xtVar.r() == 0 && rVar.ws()) {
            m(strJ + HXBridgeUtil.UNDERLINE_STR + strM + HXBridgeUtil.UNDERLINE_STR + str);
        }
    }

    public static long j(up upVar, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (xtVar != null && xtVar.ae() != null) {
            try {
                return new JSONObject(xtVar.ae().optString("ad_extra_data")).optLong("sdk_event_index");
            } catch (Exception e) {
                cw.cw(e.getMessage(), upVar);
            }
        }
        return 0L;
    }

    public static void j(boolean z, int i, String str, String str2, int i2, String str3) {
        ae++;
        if (z) {
            tl++;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("suc", z);
            jSONObject.put("scnt", tl);
            jSONObject.put("acnt", ae);
            jSONObject.put("code", i);
            jSONObject.put("reqid", str2);
            jSONObject.put("len:", i2);
            jSONObject.put("rit", str3);
            jSONObject.put("msg", str);
            r rVarUp = com.bytedance.sdk.component.tl.xt.j.cw("csj").up();
            if (rVarUp != null) {
                jSONObject.put("url", rVarUp.vl().m());
            } else {
                jSONObject.put("url", "emptyurl");
            }
            m = jSONObject.toString();
        } catch (Exception unused) {
            m = "unknown_json";
        }
    }

    public static String j() {
        return m;
    }

    public static void j(com.bytedance.sdk.component.tl.j.xt xtVar, up upVar, String str) {
        r rVarUp;
        if (xt(upVar) || upVar == null || r(upVar) || (rVarUp = com.bytedance.sdk.component.tl.xt.j.cw(upVar.up()).up()) == null || !rVarUp.j()) {
            return;
        }
        if (!TextUtils.isEmpty(xt(xtVar, upVar))) {
            r(xtVar, upVar);
        }
        if (TextUtils.isEmpty(j(xtVar, upVar))) {
            return;
        }
        j(upVar, xtVar);
    }

    public static void j(List<com.bytedance.sdk.component.tl.j.xt> list, up upVar, String str) {
        if (upVar == null) {
            return;
        }
        try {
            r rVarR = upVar.r();
            if (rVarR == null || !rVarR.j()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
                if (xtVar.r() == 1) {
                    sb.append(xt(xtVar, upVar));
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                    sb.append(r(xtVar, upVar));
                    sb.append("; ");
                } else if (xtVar.r() == 0) {
                    if (xtVar.xt() == 3) {
                        if (xtVar.ae() != null) {
                            sb.append(xtVar.ae().optString(NotificationCompat.CATEGORY_EVENT));
                            long j2 = j(upVar, xtVar);
                            if (j2 != 0) {
                                sb.append(HXBridgeUtil.UNDERLINE_STR);
                                sb.append(j2);
                            }
                            sb.append("; ");
                        } else {
                            cw.xt("_delete", "v3_error", upVar);
                        }
                    } else {
                        sb.append(j(xtVar, upVar));
                        long j3 = j(upVar, xtVar);
                        if (j3 != 0) {
                            sb.append(HXBridgeUtil.UNDERLINE_STR);
                            sb.append(j3);
                        }
                        sb.append("; ");
                    }
                }
            }
            sb.append("]");
            sb.append(" total:" + list.size());
            sb.append(" table:" + str);
            cw.xt("_remove", sb.toString(), upVar);
        } catch (Exception e) {
            cw.cw("_delete error", e.getMessage(), upVar);
        }
    }

    public static void j(int i, List<com.bytedance.sdk.component.tl.j.xt> list, long j2, up upVar, com.bytedance.sdk.component.tl.xt.xt.cw.xt xtVar) {
        com.bytedance.sdk.component.tl.j.xt xtVar2;
        if (upVar != null) {
            try {
                if (upVar.r().cw()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                    if (i == 200) {
                        com.bytedance.sdk.component.tl.xt.xt.j.j jVar = com.bytedance.sdk.component.tl.xt.xt.xt.j;
                        jVar.v().getAndAdd(jCurrentTimeMillis);
                        jVar.tj().incrementAndGet();
                        jVar.w().getAndAdd(list.size());
                        jVar.up().getAndAdd(list.size());
                        return;
                    }
                    cw.cw("-------AdThread code is " + i + " error  ------------", upVar);
                    byte bR = -1;
                    if (i == -1) {
                        com.bytedance.sdk.component.tl.xt.xt.xt.j.mi().getAndAdd(list.size());
                    } else {
                        com.bytedance.sdk.component.tl.xt.xt.xt.j.ae().getAndAdd(list.size());
                    }
                    com.bytedance.sdk.component.tl.xt.xt.j.j jVar2 = com.bytedance.sdk.component.tl.xt.xt.xt.j;
                    jVar2.x().getAndAdd(jCurrentTimeMillis);
                    jVar2.f().incrementAndGet();
                    if (!list.isEmpty() && (xtVar2 = list.get(0)) != null) {
                        bR = xtVar2.r();
                    }
                    if (xtVar != null) {
                        String str = xtVar.r;
                        int i2 = xtVar.xt;
                        String str2 = xtVar.cw;
                        StringBuffer stringBufferCh = jVar2.ch();
                        stringBufferCh.append((int) bR);
                        stringBufferCh.append(HXBridgeUtil.UNDERLINE_STR);
                        stringBufferCh.append(str);
                        stringBufferCh.append(HXBridgeUtil.UNDERLINE_STR);
                        stringBufferCh.append(i2);
                        stringBufferCh.append(HXBridgeUtil.UNDERLINE_STR);
                        stringBufferCh.append(str2);
                        stringBufferCh.append(" ");
                        return;
                    }
                    StringBuffer stringBufferCh2 = jVar2.ch();
                    stringBufferCh2.append((int) bR);
                    stringBufferCh2.append(HXBridgeUtil.UNDERLINE_STR);
                    stringBufferCh2.append(i);
                    stringBufferCh2.append(" ");
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void j(List<com.bytedance.sdk.component.tl.j.xt> list, String str, up upVar) {
        try {
            r rVarR = upVar.r();
            if (rVarR != null && rVarR.cw() && list != null && rVarR.ws()) {
                for (com.bytedance.sdk.component.tl.j.xt xtVar : list) {
                    if (xtVar != null) {
                        j(xtVar, str, rVarR, upVar);
                    }
                }
            }
        } catch (Exception e) {
            cw.cw(e.getMessage(), upVar);
        }
    }
}
