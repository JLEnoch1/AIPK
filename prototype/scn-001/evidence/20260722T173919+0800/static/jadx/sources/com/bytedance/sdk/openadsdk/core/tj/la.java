package com.bytedance.sdk.openadsdk.core.tj;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class la {
    private static int av;
    private static int az;
    private static int cw;
    private static int g;
    private static int i;
    private static int j;
    private static int jy;
    private static int oq;
    private static int qv;
    private static int r;
    private static int vl;
    private static int w;
    private static int ws;
    private static int xt;
    private final int f;
    private final int kt;
    private final int mi;
    private final int tj;
    private final int v;
    private final String x;
    private static final ArrayList<int[]> up = new ArrayList<>();
    private static final ArrayList<int[]> m = new ArrayList<>();
    private static final ArrayList<int[]> ae = new ArrayList<>();
    private static final ArrayList<int[]> tl = new ArrayList<>();

    public la(JSONObject jSONObject) {
        this.v = jSONObject.optInt("carousel_pos", -1);
        this.mi = jSONObject.optInt("insert_ad_control", 0);
        this.kt = jSONObject.optInt("refresh_ad_control", 0);
        this.f = jSONObject.optInt("refresh_ad_imp_max_time", 0);
        this.tj = jSONObject.optInt("force_refresh_ad_control", 0);
        this.x = jSONObject.optString("carousel_tip_content", "秒后将继续播放下一个");
    }

    public static int ae() {
        return az;
    }

    public static boolean cw() {
        return ws == 1;
    }

    public static int g() {
        return i;
    }

    public static void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                int iOptInt = jSONObjectOptJSONObject.optInt("insert_ad_control", 1);
                j = iOptInt;
                if (iOptInt < 0 || iOptInt > 1) {
                    j = 1;
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt("insert_ad_control_fs", 1);
                xt = iOptInt2;
                if (iOptInt2 < 0 || iOptInt2 > 1) {
                    xt = 1;
                }
                cw = jSONObjectOptJSONObject.optInt("insert_ad_req_num", 3);
                r = jSONObjectOptJSONObject.optInt("insert_ad_req_num_fs", 2);
                g = jSONObjectOptJSONObject.optInt("insert_ad_toast_max_time", 5);
                oq = jSONObjectOptJSONObject.optInt("insert_ad_tip_max_time", 0);
                qv = jSONObjectOptJSONObject.optInt("insert_ad_tip_max_time_fs", 3);
                vl = jSONObjectOptJSONObject.optInt("refresh_ad_tip_max_time", 3);
                jy = jSONObjectOptJSONObject.optInt("refresh_ad_tip_max_time_fs", 3);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("refresh_ad_control", 1);
                ws = iOptInt3;
                if (iOptInt3 < 0 || iOptInt3 > 1) {
                    ws = 1;
                }
                az = jSONObjectOptJSONObject.optInt("refresh_ad_req_num", 3);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("force_refresh_ad_control", 1);
                av = iOptInt4;
                if (iOptInt4 < 0 || iOptInt4 > 1) {
                    av = 1;
                }
                i = jSONObjectOptJSONObject.optInt("force_refresh_ad_pause_over_time", 5000);
                w = jSONObjectOptJSONObject.optInt("refresh_ad_reduce_time", 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("insert_ad_pt_show_time");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    up.add(new int[]{0, 500});
                } else {
                    up.clear();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i2);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 2) {
                            up.add(new int[]{jSONArrayOptJSONArray2.optInt(0), jSONArrayOptJSONArray2.optInt(1)});
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("insert_ad_vd_show_time");
                if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                    m.add(new int[]{0, 500});
                } else {
                    m.clear();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i3);
                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() == 2) {
                            m.add(new int[]{jSONArrayOptJSONArray4.optInt(0), jSONArrayOptJSONArray4.optInt(1)});
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("insert_ad_pt_show_time_fs");
                if (jSONArrayOptJSONArray5 == null || jSONArrayOptJSONArray5.length() <= 0) {
                    ae.add(new int[]{0, 500});
                } else {
                    ae.clear();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray5.length(); i4++) {
                        JSONArray jSONArrayOptJSONArray6 = jSONArrayOptJSONArray5.optJSONArray(i4);
                        if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() == 2) {
                            ae.add(new int[]{jSONArrayOptJSONArray6.optInt(0), jSONArrayOptJSONArray6.optInt(1)});
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject.optJSONArray("insert_ad_vd_show_time_fs");
                if (jSONArrayOptJSONArray7 == null || jSONArrayOptJSONArray7.length() <= 0) {
                    tl.add(new int[]{0, 500});
                    return;
                }
                tl.clear();
                for (int i5 = 0; i5 < jSONArrayOptJSONArray7.length(); i5++) {
                    JSONArray jSONArrayOptJSONArray8 = jSONArrayOptJSONArray7.optJSONArray(i5);
                    if (jSONArrayOptJSONArray8 != null && jSONArrayOptJSONArray8.length() == 2) {
                        tl.add(new int[]{jSONArrayOptJSONArray8.optInt(0), jSONArrayOptJSONArray8.optInt(1)});
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static int m() {
        return r;
    }

    public static int oq() {
        return w / 1000;
    }

    public static boolean r() {
        return av == 1;
    }

    public static int tl() {
        return g;
    }

    public static int up() {
        return cw;
    }

    public static boolean xt() {
        return xt == 1;
    }

    private static la ae(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.z();
    }

    public static int cw(n nVar) {
        la laVarAe = ae(nVar);
        if (laVarAe == null) {
            return 0;
        }
        return laVarAe.tj;
    }

    public static String m(n nVar) {
        la laVarAe = ae(nVar);
        return laVarAe == null ? "秒后将继续播放下一个" : laVarAe.x;
    }

    public static int r(n nVar) {
        la laVarAe = ae(nVar);
        if (laVarAe == null) {
            return -1;
        }
        return laVarAe.v;
    }

    public static int up(n nVar) {
        la laVarAe = ae(nVar);
        if (laVarAe == null) {
            return 0;
        }
        return laVarAe.f;
    }

    public static int xt(boolean z) {
        return z ? vl : jy;
    }

    private static boolean cw(n nVar, boolean z) {
        return (!z || j == 1) && j(nVar) == 1 && r(nVar) > 0;
    }

    private static boolean r(n nVar, boolean z) {
        return (!z || xt == 1) && j(nVar) == 1 && r(nVar) > 0;
    }

    private static boolean xt(boolean z, int i2) {
        if (z) {
            for (int[] iArr : tl) {
                if (i2 >= iArr[0] && i2 <= iArr[1]) {
                    return true;
                }
            }
        } else {
            for (int[] iArr2 : ae) {
                if (i2 >= iArr2[0] && i2 <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void xt(com.bytedance.sdk.component.r.j.xt xtVar) {
        try {
            xtVar.j("insert_ad_control", j);
            xtVar.j("insert_ad_control_fs", xt);
            xtVar.j("insert_ad_req_num", cw);
            xtVar.j("insert_ad_req_num_fs", r);
            xtVar.j("insert_ad_toast_max_time", g);
            xtVar.j("insert_ad_tip_max_time", oq);
            xtVar.j("insert_ad_tip_max_time_fs", qv);
            xtVar.j("refresh_ad_tip_max_time", vl);
            xtVar.j("refresh_ad_tip_max_time_fs", jy);
            xtVar.j("refresh_ad_control", ws);
            xtVar.j("refresh_ad_req_num", az);
            xtVar.j("force_refresh_ad_control", av);
            xtVar.j("force_refresh_ad_pause_over_time", i);
            xtVar.j("refresh_ad_reduce_time", w);
            ArrayList<int[]> arrayList = up;
            if (!arrayList.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (int[] iArr : arrayList) {
                    if (iArr != null && iArr.length == 2) {
                        hashSet.add(iArr[0] + Constants.ACCEPT_TIME_SEPARATOR_SP + iArr[1]);
                    }
                }
                xtVar.j("insert_ad_pt_show_time", hashSet);
            }
            ArrayList<int[]> arrayList2 = m;
            if (!arrayList2.isEmpty()) {
                HashSet hashSet2 = new HashSet();
                for (int[] iArr2 : arrayList2) {
                    if (iArr2 != null && iArr2.length == 2) {
                        hashSet2.add(iArr2[0] + Constants.ACCEPT_TIME_SEPARATOR_SP + iArr2[1]);
                    }
                }
                xtVar.j("insert_ad_vd_show_time", hashSet2);
            }
            ArrayList<int[]> arrayList3 = ae;
            if (!arrayList3.isEmpty()) {
                HashSet hashSet3 = new HashSet();
                for (int[] iArr3 : arrayList3) {
                    if (iArr3 != null && iArr3.length == 2) {
                        hashSet3.add(iArr3[0] + Constants.ACCEPT_TIME_SEPARATOR_SP + iArr3[1]);
                    }
                }
                xtVar.j("insert_ad_pt_show_time_fs", hashSet3);
            }
            ArrayList<int[]> arrayList4 = tl;
            if (arrayList4.isEmpty()) {
                return;
            }
            HashSet hashSet4 = new HashSet();
            for (int[] iArr4 : arrayList4) {
                if (iArr4 != null && iArr4.length == 2) {
                    hashSet4.add(iArr4[0] + Constants.ACCEPT_TIME_SEPARATOR_SP + iArr4[1]);
                }
            }
            xtVar.j("insert_ad_vd_show_time_fs", hashSet4);
        } catch (Exception unused) {
        }
    }

    public void xt(JSONObject jSONObject) {
        try {
            jSONObject.put("carousel_pos", this.v);
            jSONObject.put("insert_ad_control", this.mi);
            jSONObject.put("refresh_ad_control", this.kt);
            jSONObject.put("refresh_ad_imp_max_time", this.f);
            jSONObject.put("force_refresh_ad_control", this.tj);
            jSONObject.put("carousel_tip_content", this.x);
        } catch (JSONException unused) {
        }
    }

    public static int xt(n nVar) {
        la laVarAe = ae(nVar);
        if (laVarAe == null) {
            return 0;
        }
        return laVarAe.kt;
    }

    public static boolean xt(n nVar, boolean z) {
        return (!z || av == 1) && cw(nVar) == 1 && r(nVar) > 0;
    }

    public static boolean xt(boolean z, n nVar, boolean z2) {
        return j(z, nVar, z2) || j(nVar, z2) || xt(nVar, z2);
    }

    public static boolean j() {
        return j == 1;
    }

    public static int j(boolean z) {
        if (z) {
            return oq;
        }
        return qv;
    }

    public static boolean j(boolean z, boolean z2, int i2) {
        return z ? j(z2, i2) : xt(z2, i2);
    }

    private static boolean j(boolean z, int i2) {
        if (z) {
            for (int[] iArr : m) {
                if (i2 >= iArr[0] && i2 <= iArr[1]) {
                    return true;
                }
            }
        } else {
            for (int[] iArr2 : up) {
                if (i2 >= iArr2[0] && i2 <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j(int i2, n nVar, boolean z) {
        return up(nVar) > 0 && i2 * 1000 >= up(nVar) - (xt(z) * 1000);
    }

    public static boolean j(int i2, n nVar) {
        return up(nVar) > 0 && i2 * 1000 >= up(nVar);
    }

    public static void j(com.bytedance.sdk.component.r.j.xt xtVar) {
        try {
            j = xtVar.getInt("insert_ad_control", 1);
            xt = xtVar.getInt("insert_ad_control_fs", 1);
            cw = xtVar.getInt("insert_ad_req_num", 3);
            r = xtVar.getInt("insert_ad_req_num_fs", 2);
            g = xtVar.getInt("insert_ad_toast_max_time", 5);
            oq = xtVar.getInt("insert_ad_tip_max_time", 0);
            qv = xtVar.getInt("insert_ad_tip_max_time_fs", 3);
            vl = xtVar.getInt("refresh_ad_tip_max_time", 3);
            jy = xtVar.getInt("refresh_ad_tip_max_time_fs", 3);
            ws = xtVar.getInt("refresh_ad_control", 1);
            az = xtVar.getInt("refresh_ad_req_num", 3);
            av = xtVar.getInt("force_refresh_ad_control", 1);
            i = xtVar.getInt("force_refresh_ad_pause_over_time", 5000);
            w = xtVar.getInt("refresh_ad_reduce_time", 0);
            Set<String> stringSet = xtVar.getStringSet("insert_ad_pt_show_time", null);
            if (stringSet != null && !stringSet.isEmpty()) {
                up.clear();
                Iterator<String> it = stringSet.iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = it.next().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 2) {
                        up.add(new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])});
                    }
                }
            }
            Set<String> stringSet2 = xtVar.getStringSet("insert_ad_vd_show_time", null);
            if (stringSet2 != null && !stringSet2.isEmpty()) {
                m.clear();
                Iterator<String> it2 = stringSet2.iterator();
                while (it2.hasNext()) {
                    String[] strArrSplit2 = it2.next().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit2.length == 2) {
                        m.add(new int[]{Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1])});
                    }
                }
            }
            Set<String> stringSet3 = xtVar.getStringSet("insert_ad_pt_show_time_fs", null);
            if (stringSet3 != null && !stringSet3.isEmpty()) {
                ae.clear();
                Iterator<String> it3 = stringSet3.iterator();
                while (it3.hasNext()) {
                    String[] strArrSplit3 = it3.next().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit3.length == 2) {
                        ae.add(new int[]{Integer.parseInt(strArrSplit3[0]), Integer.parseInt(strArrSplit3[1])});
                    }
                }
            }
            Set<String> stringSet4 = xtVar.getStringSet("insert_ad_vd_show_time_fs", null);
            if (stringSet4 == null || stringSet4.isEmpty()) {
                return;
            }
            tl.clear();
            Iterator<String> it4 = stringSet4.iterator();
            while (it4.hasNext()) {
                String[] strArrSplit4 = it4.next().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit4.length == 2) {
                    tl.add(new int[]{Integer.parseInt(strArrSplit4[0]), Integer.parseInt(strArrSplit4[1])});
                }
            }
        } catch (Exception unused) {
        }
    }

    public static int j(n nVar) {
        la laVarAe = ae(nVar);
        if (laVarAe == null) {
            return 0;
        }
        return laVarAe.mi;
    }

    public static boolean j(boolean z, n nVar, boolean z2) {
        return z ? cw(nVar, z2) : r(nVar, z2);
    }

    public static boolean j(n nVar, boolean z) {
        return (!z || ws == 1) && xt(nVar) == 1 && r(nVar) > 0;
    }
}
