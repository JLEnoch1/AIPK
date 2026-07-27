package com.bytedance.msdk.core.admanager;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.msdk.j.j.r;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.msdk.m.xt.xt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final ArrayList<String> cw;
    private static final ArrayList<C0226j> j = new ArrayList<>();
    private static final ArrayList<String> r;
    private static final String[] xt;

    /* JADX INFO: renamed from: com.bytedance.msdk.core.admanager.j$j, reason: collision with other inner class name */
    private static class C0226j {
        String cw;
        String j;
        int xt;

        C0226j(String str, int i, String str2) {
            this.j = str;
            this.xt = i;
            this.cw = str2;
        }
    }

    static {
        String[] strArr = {"TTTransparentActivity", "openadsdk", "com.bykv", "com.qq", "com.kwad", MediationConstant.ADN_BAIDU, "mbridge", MediationConstant.ADN_SIGMOB, MediationConstant.ADN_UNITY, MediationConstant.ADN_KLEVIN};
        xt = strArr;
        cw = new ArrayList<>(Arrays.asList(strArr));
        r = new ArrayList<>();
    }

    private static int cw(String str, String str2) {
        String strSubstring = str2.substring(2);
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        return str.compareTo(strSubstring);
    }

    public static boolean j(String str, int i, int i2) {
        ArrayList<C0226j> arrayList = j;
        if (arrayList.size() <= 0) {
            return TextUtils.equals(MediationConstant.ADN_BAIDU, str);
        }
        for (C0226j c0226j : arrayList) {
            if (c0226j != null && TextUtils.equals(c0226j.j, str) && i2 == c0226j.xt) {
                String str2 = c0226j.cw;
                r rVarJ = xt.j().j(str);
                String strXt = rVarJ != null ? rVarJ.xt() : null;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strXt)) {
                    if (str2.startsWith("<=")) {
                        return j(strXt, str2);
                    }
                    if (str2.startsWith(">=")) {
                        return xt(strXt, str2);
                    }
                }
            }
        }
        return false;
    }

    private static boolean xt(String str, String str2) {
        return cw(str, str2) >= 0;
    }

    public static boolean xt(String str) {
        cw.xt(MediationConstant.TAG, "--==--- activityStr: ".concat(String.valueOf(str)));
        Iterator<String> it = cw.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return cw(str);
            }
        }
        return false;
    }

    private static boolean cw(String str) {
        ArrayList<String> arrayList = r;
        if (arrayList.size() == 0) {
            return true;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean j(String str, String str2) {
        return cw(str, str2) <= 0;
    }

    public static void j(String str) {
        ArrayList<String> arrayList;
        List listAsList;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                cw.clear();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("act_str");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            cw.add(strOptString);
                        }
                    }
                }
                r.clear();
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("not_act_str");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                        if (!TextUtils.isEmpty(strOptString2)) {
                            r.add(strOptString2);
                        }
                    }
                }
                j.clear();
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("not_support");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            j.add(new C0226j(jSONObjectOptJSONObject.optString("adn"), jSONObjectOptJSONObject.optInt("subtype"), jSONObjectOptJSONObject.optString("versions")));
                        }
                    }
                }
                arrayList = cw;
                listAsList = Arrays.asList(xt);
            } catch (JSONException e) {
                vl.j(e);
                arrayList = cw;
                listAsList = Arrays.asList(xt);
            }
            arrayList.addAll(listAsList);
        } catch (Throwable th) {
            cw.addAll(Arrays.asList(xt));
            throw th;
        }
    }
}
