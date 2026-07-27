package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qb {
    private static final String[] j = {"ab_version", bt.F, "language", "os_api", "resolution", "google_aid", "build_serial", "carrier", "install_id", "package", "app_version", "device_model", "udid", "density_dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};
    private static final String[] xt = {"ab_version", bt.F, "language", "os_api", "resolution", "google_aid", "build_serial", "carrier", "iid", NativeUnifiedADAppInfoImpl.Keys.APP_NAME, NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, bt.ac, "uuid", "dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};

    public static String j(Context context, JSONObject jSONObject, String str, boolean z, xt xtVar) {
        HashMap<String, String> mapJ;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap map = new HashMap(j.length + 10);
        int i = 0;
        while (true) {
            String[] strArr = j;
            if (i >= strArr.length) {
                break;
            }
            String strOptString = jSONObject.optString(strArr[i], null);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(xt[i], strOptString);
            }
            i++;
        }
        if (xtVar != null) {
            try {
                mapJ = xtVar.j(context);
            } catch (Exception e) {
                uc.xt(e);
            }
        } else {
            mapJ = null;
        }
        if (ri.xt(context) && mapJ != null) {
            map.putAll(mapJ);
        }
        try {
            HashMap<String, String> mapJ2 = j.cw() == null ? null : j.cw().j();
            if (mapJ2 != null) {
                map.putAll(mapJ2);
            }
        } catch (Exception e2) {
            uc.xt(e2);
        }
        if (j.cw.size() > 0) {
            map.putAll(j.cw);
        }
        if (z) {
            map.put("ssmix", bt.at);
        }
        String strJ = ln.j(context);
        if (!TextUtils.isEmpty(strJ)) {
            map.put("ac", strJ);
        }
        String str2 = (String) j.j("tweaked_channel", "");
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) j.j("channel", "");
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("channel", str2);
        }
        String strOptString2 = jSONObject.optString(bt.y, null);
        if (strOptString2 != null && strOptString2.length() > 10) {
            strOptString2 = strOptString2.substring(0, 10);
        }
        map.put(bt.y, strOptString2);
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put("device_platform", "android");
        int iIntValue = ((Integer) j.j("version_code", -1)).intValue();
        if (iIntValue != -1) {
            map.put("version_code", String.valueOf(iIntValue));
        }
        int iIntValue2 = ((Integer) j.j("manifest_version_code", -1)).intValue();
        if (iIntValue2 != -1) {
            map.put("manifest_version_code", String.valueOf(iIntValue2));
        }
        int iIntValue3 = ((Integer) j.j("update_version_code", -1)).intValue();
        if (iIntValue3 != -1) {
            map.put("update_version_code", String.valueOf(iIntValue3));
        }
        String strJ2 = wo.j(jSONObject.optJSONObject("oaid"));
        if (!TextUtils.isEmpty(strJ2)) {
            map.put("oaid", strJ2);
        }
        String strOptString3 = jSONObject.optString("cdid");
        if (!TextUtils.isEmpty(strOptString3)) {
            map.put("cdid", strOptString3);
        }
        if (!str.endsWith(HXBridgeUtil.SPLIT_MARK)) {
            str = str + HXBridgeUtil.SPLIT_MARK;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.indexOf(63) >= 0 ? '&' : '?');
        return ri.j(sb.toString(), map, "UTF-8");
    }

    public static String[] j(f fVar, Context context, JSONObject jSONObject) {
        String[] strArrXt = fVar.tl().xt();
        String[] strArr = new String[strArrXt.length];
        String str = j.ae() ? "?tt_data=a" : "?";
        for (int i = 0; i < strArrXt.length; i++) {
            String strJ = j(context, jSONObject, strArrXt[i] + str, true, j.r());
            strArr[i] = strJ;
            strArr[i] = q.j(strJ, q.xt);
        }
        return strArr;
    }
}
