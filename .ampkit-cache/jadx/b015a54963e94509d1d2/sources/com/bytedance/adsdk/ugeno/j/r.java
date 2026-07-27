package com.bytedance.adsdk.ugeno.j;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.j.cw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static float[] cw(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayJ = com.bytedance.adsdk.ugeno.m.xt.j(str, (JSONArray) null);
        if (jSONArrayJ != null && jSONArrayJ.length() == 2) {
            fArr[0] = (float) jSONArrayJ.optDouble(0);
            fArr[1] = (float) jSONArrayJ.optDouble(1);
        }
        return fArr;
    }

    public static int j(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return 1;
        }
        return i - 1;
    }

    public static List<cw> j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(j(jSONObjectOptJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static cw.j r(String str) {
        JSONArray jSONArrayJ;
        if (TextUtils.isEmpty(str) || (jSONArrayJ = com.bytedance.adsdk.ugeno.m.xt.j(str, (JSONArray) null)) == null || jSONArrayJ.length() != 2) {
            return null;
        }
        cw.j jVar = new cw.j();
        jVar.j = jSONArrayJ.optString(0);
        jVar.xt = jSONArrayJ.optString(1);
        return jVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Interpolator xt(String str) {
        byte b2;
        switch (str.hashCode()) {
            case -1965072618:
                b2 = !str.equals("ease_in") ? (byte) -1 : (byte) 0;
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    b2 = 3;
                    break;
                }
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    b2 = 2;
                    break;
                }
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    b2 = 1;
                    break;
                }
                break;
        }
        return b2 != 0 ? b2 != 1 ? b2 != 2 ? new LinearInterpolator() : new DecelerateInterpolator() : new AccelerateDecelerateInterpolator() : new AccelerateInterpolator();
    }

    public static cw j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        cw cwVar = new cw();
        cwVar.xt(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("delay"), jSONObject2), 0L));
        cwVar.cw(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("name"), jSONObject2));
        cwVar.xt(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("playState"), jSONObject2), 1));
        cwVar.j(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("duration"), jSONObject2), 0L));
        cwVar.j(com.bytedance.adsdk.ugeno.m.cw.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("playCount"), jSONObject2), 1));
        cwVar.j(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("playDirection"), jSONObject2));
        cwVar.j(r(jSONObject.optString("transformOrigin")));
        cwVar.xt(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        cwVar.j(jSONObject.optJSONObject("effect"));
        cwVar.j(j(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return cwVar;
    }

    public static Map<String, TreeMap<Float, String>> j(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (map.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectOptJSONObject.optString(next), jSONObject));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectOptJSONObject.optString(next), jSONObject));
                            map.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int j(String str) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1408024454) {
            b2 = (iHashCode == -1039745817 && str.equals("normal")) ? (byte) 1 : (byte) -1;
        } else if (str.equals("alternate")) {
            b2 = 0;
        }
        return b2 != 0 ? 1 : 2;
    }

    public static int j(String str, int i) {
        int i2 = i / 2;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        str.hashCode();
        switch (str) {
            case "bottom":
            case "right":
                return i;
            case "center":
                return i2;
            case "top":
            case "left":
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i2;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i2;
                }
        }
    }
}
