package com.bytedance.msdk.core.g;

import android.text.TextUtils;
import com.bytedance.msdk.core.up.xt.ae;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.la;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up extends j {
    private static volatile up up;
    protected final Map<String, String> cw;
    private final Map<String, double[]> r;

    private up() {
        super("label_v_v_s");
        this.cw = new ConcurrentHashMap();
        this.r = new ConcurrentHashMap();
        xt();
    }

    public static String cw(int i) {
        com.bytedance.msdk.core.oq.cw cwVar;
        if (com.bytedance.msdk.core.xt.xt().hl() && (cwVar = com.bytedance.msdk.core.xt.xt().ol().get(String.valueOf(i))) != null) {
            return cwVar.j();
        }
        return null;
    }

    public static up r() {
        if (up == null) {
            synchronized (up.class) {
                if (up == null) {
                    up = new up();
                }
            }
        }
        return up;
    }

    public static String up() {
        if (!com.bytedance.msdk.core.xt.xt().hl()) {
            return null;
        }
        Set<Map.Entry<String, com.bytedance.msdk.core.oq.cw>> setEntrySet = com.bytedance.msdk.core.xt.xt().ol().entrySet();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, com.bytedance.msdk.core.oq.cw> entry : setEntrySet) {
            String key = entry.getKey();
            com.bytedance.msdk.core.oq.cw value = entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.putOpt("label_name", value.j());
                jSONObject2.putOpt("timestamp", value.xt());
                jSONObject2.putOpt("lower_bound", Double.valueOf(value.m()));
                jSONObject2.putOpt("upper_bound", Double.valueOf(value.up()));
                jSONObject.putOpt(j.j(Integer.parseInt(key)), jSONObject2);
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return jSONObject.toString();
    }

    protected void j(int i, double d) {
        if (com.bytedance.msdk.core.xt.xt().hl()) {
            j(2, String.valueOf(i), 1, d);
        }
    }

    public Map<String, JSONObject> xt(int i) {
        if (!com.bytedance.msdk.core.xt.xt().hl()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        for (Map.Entry<String, double[]> entry : (i == 2 ? this.r : xt(this.cw)).entrySet()) {
            String key = entry.getKey();
            double[] value = entry.getValue();
            try {
                if (!TextUtils.isEmpty(key)) {
                    Map<String, JSONObject> mapJ = j(key, value);
                    JSONObject jSONObject3 = mapJ.get("config_req_label_value");
                    JSONObject jSONObject4 = mapJ.get("event_label_value");
                    if (jSONObject4 != null) {
                        jSONObject.putOpt(key, jSONObject4);
                    }
                    if (jSONObject3 != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt(key, jSONObject3);
                    }
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        map.put("event_label_value_root", jSONObject);
        if (jSONObject2 != null) {
            map.put("config_req_label_value_root", jSONObject2);
        }
        r(i);
        return map;
    }

    private Map<String, JSONObject> j(String str, double[] dArr) {
        JSONObject jSONObject;
        JSONException e;
        HashMap map = new HashMap();
        String strJ = j(dArr);
        JSONObject jSONObject2 = null;
        try {
        } catch (JSONException e2) {
            jSONObject = null;
            e = e2;
        }
        if (!strJ.equals("-1")) {
            jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("input", xt(strJ));
                jSONObject.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            } catch (JSONException e3) {
                e = e3;
                vl.j(e);
            }
            jSONObject2 = jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.putOpt(MediationConstant.KEY_ECPM, strJ);
            jSONObject4.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject3.putOpt("ecpm_info", jSONObject4);
        } catch (JSONException e4) {
            vl.j(e4);
        }
        map.put("config_req_label_value", jSONObject2);
        map.put("event_label_value", jSONObject3);
        return map;
    }

    private void r(int i) {
        if (i == 2) {
            this.r.clear();
            return;
        }
        this.cw.clear();
        l lVar = this.xt;
        if (lVar != null) {
            lVar.cw();
        }
    }

    public void j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.bytedance.msdk.core.xt.xt().hl() && jSONObject2 != null) {
            try {
                jSONObject.putOpt("label_inputs", jSONObject2);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }

    private Map<String, double[]> xt(Map<String, String> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (map != null && map.size() != 0) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    String value = it.next().getValue();
                    if (!TextUtils.isEmpty(value)) {
                        String[] strArrSplit = value.split(HXBridgeUtil.UNDERLINE_STR);
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        String str3 = strArrSplit[2];
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            if (com.bytedance.msdk.core.xt.xt().j(System.currentTimeMillis() - Long.parseLong(strArrSplit[2]))) {
                                double[] dArr = (double[]) concurrentHashMap.get(str);
                                if (dArr == null) {
                                    dArr = new double[2];
                                }
                                dArr[0] = dArr[0] + 1.0d;
                                dArr[1] = dArr[1] + Double.parseDouble(str2);
                                concurrentHashMap.put(str, dArr);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return concurrentHashMap;
    }

    public void j(JSONObject jSONObject) {
        if (com.bytedance.msdk.core.xt.xt().hl()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, com.bytedance.msdk.core.oq.cw> entry : com.bytedance.msdk.core.xt.xt().ol().entrySet()) {
                String key = entry.getKey();
                com.bytedance.msdk.core.oq.cw value = entry.getValue();
                if (value != null) {
                    try {
                        jSONObject2.putOpt(key, j(value));
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject2.length();
            }
            try {
                jSONObject.putOpt("last_label_outputs", jSONObject2);
            } catch (JSONException e2) {
                vl.j(e2);
            }
        }
    }

    protected void j(boolean z, com.bytedance.msdk.up.r rVar, JSONObject jSONObject, Map<String, Object> map) {
        rVar.j(MediationConstant.KEY_REASON, Integer.valueOf(!z ? 1 : 0));
        if (map != null) {
            xt(jSONObject);
            if (jSONObject != null) {
                map.put("label", jSONObject);
            }
        }
    }

    @Override // com.bytedance.msdk.core.g.j
    protected JSONObject j(com.bytedance.msdk.core.oq.cw cwVar) {
        if (cwVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("label_name", cwVar.j());
            jSONObject.putOpt("label_id", Integer.valueOf(cwVar.cw()));
            jSONObject.putOpt("label_version", cwVar.r());
            jSONObject.putOpt("upper_bound", Double.valueOf(cwVar.up()));
            jSONObject.putOpt("lower_bound", Double.valueOf(cwVar.m()));
            jSONObject.putOpt("timestamp", cwVar.xt());
            return jSONObject;
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    private void xt(JSONObject jSONObject) {
        Map<String, com.bytedance.msdk.core.oq.cw> mapOl = com.bytedance.msdk.core.xt.xt().ol();
        if (mapOl.size() > 0 && jSONObject == null) {
            jSONObject = new JSONObject();
        }
        for (Map.Entry<String, com.bytedance.msdk.core.oq.cw> entry : mapOl.entrySet()) {
            String key = entry.getKey();
            com.bytedance.msdk.core.oq.cw value = entry.getValue();
            if (value != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(key));
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        jSONObject.put(String.valueOf(key), jSONObjectOptJSONObject);
                        jSONObjectOptJSONObject.put("ecpm_info", new JSONObject());
                    }
                    jSONObjectOptJSONObject.putOpt("label_info", j(value));
                    jSONObjectOptJSONObject.putOpt("ecpm_ttl", Integer.valueOf(com.bytedance.msdk.core.xt.xt().b()));
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
    }

    public void j(Map<String, ConcurrentHashMap<String, List<ae>>> map) {
        int iOm;
        ConcurrentHashMap<String, List<ae>> value;
        if (!com.bytedance.msdk.core.xt.xt().hl() || map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, ConcurrentHashMap<String, List<ae>>> entry : map.entrySet()) {
            String key = entry.getKey();
            ConcurrentHashMap<String, List<ae>> value2 = entry.getValue();
            if (value2 != null) {
                Iterator<Map.Entry<String, List<ae>>> it = value2.entrySet().iterator();
                while (it.hasNext()) {
                    List<ae> value3 = it.next().getValue();
                    if (value3 != null && !value3.isEmpty() && value3.get(0) != null && value3.get(0).j != null) {
                        iOm = value3.get(0).j.om();
                        break;
                    }
                }
                iOm = 0;
            } else {
                iOm = 0;
            }
            com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(key, iOm, 101);
            if (xtVarJ != null && xtVarJ.m() == 1 && (value = entry.getValue()) != null) {
                Iterator<Map.Entry<String, List<ae>>> it2 = value.entrySet().iterator();
                while (it2.hasNext()) {
                    List<ae> value4 = it2.next().getValue();
                    if (value4 != null && !value4.isEmpty() && value4.get(0) != null && value4.get(0).j != null) {
                        la.j(value4);
                        ae aeVar = value4.get(0);
                        xt(aeVar.j.om(), aeVar.j.t());
                    }
                }
            }
        }
        com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt()).j(2);
    }

    @Override // com.bytedance.msdk.core.g.j
    protected boolean xt(String str, JSONObject jSONObject, Map<String, Object> map) {
        com.bytedance.msdk.core.oq.cw cwVar = com.bytedance.msdk.core.xt.xt().ol().get(str);
        if (cwVar == null) {
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            jSONObject2.putOpt("label_info", j(cwVar));
            jSONObject2.putOpt("ecpm_ttl", Integer.valueOf(com.bytedance.msdk.core.xt.xt().b()));
            return true;
        } catch (JSONException e) {
            vl.j(e);
            return false;
        }
    }

    public void xt(int i, double d) {
        if (com.bytedance.msdk.core.xt.xt().hl()) {
            String strValueOf = String.valueOf(i);
            double[] dArr = this.r.get(strValueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            this.r.put(strValueOf, dArr);
        }
    }

    @Override // com.bytedance.msdk.core.g.j
    protected void j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.startsWith("cpm_key_")) {
            return;
        }
        this.cw.put(str, str2);
    }

    @Override // com.bytedance.msdk.core.g.j
    protected Map<String, String> j() {
        return this.cw;
    }

    @Override // com.bytedance.msdk.core.g.j
    protected void j(String str, int i, String str2) {
        if (i == 2) {
            this.cw.put(str, str2);
        }
    }
}
