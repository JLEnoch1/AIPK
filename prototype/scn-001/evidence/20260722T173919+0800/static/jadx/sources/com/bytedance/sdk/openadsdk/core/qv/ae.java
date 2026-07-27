package com.bytedance.sdk.openadsdk.core.qv;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.qv.r.az;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae implements r {
    private cw j;

    public ae(cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(final String str, final String str2, final String str3, final int i, final String str4, String str5, int i2, final String str6, final String str7) {
        if (!this.j.cw()) {
            return false;
        }
        long jR = this.j.r();
        final TTAdInteractionListener tTAdInteractionListenerJ = az.j();
        if (tTAdInteractionListenerJ == null || !j(1440L, this.j.ae())) {
            return false;
        }
        com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.ae.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap();
                map.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, str);
                map.put("app_icon_url", str2);
                map.put("event_id", Integer.valueOf(i));
                map.put("package_name", str3);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("value", str7);
                    jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, str4);
                    jSONObject.putOpt(RemoteMessageConst.Notification.TAG, str6);
                } catch (Exception unused) {
                }
                boolean zCw = uf.cw(v.getContext(), str3);
                map.put("event_token", com.bytedance.sdk.component.utils.j.xt(jSONObject.toString()));
                tTAdInteractionListenerJ.onAdEvent(zCw ? 102 : 101, map);
            }
        }, jR * 1000);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.r
    public boolean j(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        return false;
    }

    public boolean j(long j, int i) {
        try {
            Long lValueOf = -1L;
            boolean z = true;
            try {
                lValueOf = Long.valueOf(j * 60 * 1000);
            } catch (Exception e) {
                vl.xt(RemoteMessageConst.NOTIFICATION, "error", e.getMessage());
                i = -1;
            }
            if (lValueOf.longValue() >= 0 && i >= 0 && lValueOf.longValue() != 0 && i != 0) {
                String strJ = j();
                StringBuilder sb = new StringBuilder();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strJ)) {
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
                String[] strArrSplit = strJ.split(HXBridgeUtil.UNDERLINE_STR);
                int length = strArrSplit.length;
                if (length < i) {
                    Long.parseLong(strArrSplit[length - 1]);
                    for (String str : strArrSplit) {
                        sb.append(str);
                        sb.append(HXBridgeUtil.UNDERLINE_STR);
                    }
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
                int i2 = length - i;
                if (jCurrentTimeMillis - Long.valueOf(Long.parseLong(strArrSplit[i2])).longValue() <= lValueOf.longValue()) {
                    z = false;
                }
                for (int i3 = i2; i3 < length; i3++) {
                    String str2 = strArrSplit[i3];
                    if (i3 != i2 && !TextUtils.isEmpty(str2)) {
                        sb.append(str2);
                        sb.append(HXBridgeUtil.UNDERLINE_STR);
                    }
                }
                sb.append(jCurrentTimeMillis);
                j(sb.toString());
                return z;
            }
            return false;
        } catch (Exception e2) {
            vl.j(e2);
            return false;
        }
    }

    public static String j() {
        return com.bytedance.sdk.openadsdk.core.xt.j().xt("notification_b", "");
    }

    public static void j(String str) {
        com.bytedance.sdk.openadsdk.core.xt.j().j("notification_b", str);
    }
}
