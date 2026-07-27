package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class rh {
    private String cw;
    private int j;
    private ArrayList<qa> m;
    private String r;
    private String up;
    private String xt;

    public rh(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.j = 0;
        this.cw = "再看一个获取";
        this.r = "更多奖励";
        this.m = new ArrayList<>();
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("play_again")) == null) {
            return;
        }
        this.j = jSONObjectOptJSONObject.optInt("again_type", 0);
        this.cw = jSONObjectOptJSONObject.optString("entrance_prefix", "再看一个获取");
        this.r = jSONObjectOptJSONObject.optString("entrance_suffix", "更多奖励");
        this.xt = jSONObjectOptJSONObject.optString("pre_sessions");
        this.up = jSONObjectOptJSONObject.optString("play_again_rit");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("again_dialog_config");
        if (jSONArrayOptJSONArray != null) {
            this.m = new ArrayList<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    this.m.add(new qa(jSONObjectOptJSONObject2));
                }
            }
        }
    }

    public static String cw(n nVar) {
        rh rhVarM = m(nVar);
        if (rhVarM == null) {
            return null;
        }
        return rhVarM.xt;
    }

    private static rh m(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.lv();
    }

    public static String r(n nVar) {
        rh rhVarM = m(nVar);
        if (rhVarM == null) {
            return null;
        }
        return rhVarM.up;
    }

    public static ArrayList<qa> up(n nVar) {
        rh rhVarM = m(nVar);
        return rhVarM != null ? rhVarM.m : new ArrayList<>();
    }

    public static boolean xt(n nVar) {
        rh rhVarM = m(nVar);
        if (rhVarM == null) {
            return false;
        }
        int i = rhVarM.j;
        return (i == 1 || i == 3) && j(nVar);
    }

    public void j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("again_type", this.j);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            jSONObject2.put("entrance_prefix", this.cw);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            jSONObject2.put("entrance_suffix", this.r);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
        try {
            jSONObject2.put("pre_sessions", this.xt);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.vl.j(e4);
        }
        try {
            jSONObject2.put("play_again_rit", this.up);
        } catch (JSONException e5) {
            com.bytedance.sdk.component.utils.vl.j(e5);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList<qa> arrayList = this.m;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<qa> it = this.m.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().j());
                }
            }
            jSONObject2.put("again_dialog_config", jSONArray);
            try {
                jSONObject.put("play_again", jSONObject2);
            } catch (JSONException e6) {
                com.bytedance.sdk.component.utils.vl.j(e6);
            }
        } catch (JSONException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static String xt(String str) {
        return str + "custom_again";
    }

    public static boolean j(n nVar) {
        rh rhVarM = m(nVar);
        if (rhVarM == null || z.j(nVar)) {
            return false;
        }
        int i = rhVarM.j;
        return (i == 1 || i == 2 || i == 3) && !TextUtils.isEmpty(rhVarM.xt);
    }

    public static String j(String str) {
        return str + "again";
    }

    public static String j(n nVar, String str, String str2) {
        rh rhVarM = m(nVar);
        if (rhVarM == null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return "再看一个获取更多奖励";
            }
            return "再看一个获取" + str2 + str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.isEmpty(rhVarM.cw) ? "再看一个获取" : rhVarM.cw);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            sb.append(TextUtils.isEmpty(rhVarM.r) ? "更多奖励" : rhVarM.r);
        } else {
            sb.append(str2);
            sb.append(str);
        }
        return sb.toString();
    }
}
