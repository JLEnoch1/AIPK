package com.bytedance.sdk.openadsdk.core.live.xt;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.live.j.ae;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.agoo.a.a.b;
import defpackage.o95;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    final ae j;

    public j(ae aeVar) {
        this.j = aeVar;
    }

    private void ae(PluginValueSet pluginValueSet) {
        try {
            Map map = (Map) pluginValueSet.objectValue(1, Map.class);
            this.j.j(Integer.valueOf((String) map.get("is_auth")).intValue() != 0, (String) map.get("open_uid"));
        } catch (Exception e) {
            vl.xt("LiveServiceBridge", e);
        }
    }

    private void cw(PluginValueSet pluginValueSet) {
        try {
            this.j.cw((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            vl.xt("LiveServiceBridge", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object j(PluginValueSet pluginValueSet) {
        String strStringValue = pluginValueSet.stringValue(0);
        if (TextUtils.isEmpty(strStringValue)) {
            return null;
        }
        strStringValue.hashCode();
        switch (strStringValue) {
            case "sendGoldExchangeCoupon":
                cw(pluginValueSet);
                return null;
            case "getBiddingToken":
                return up(pluginValueSet);
            case "onTaskFinish":
                r(pluginValueSet);
                return null;
            case "onLiveFakeInitFinish":
                xt(pluginValueSet);
                return null;
            case "getPanglePluginVersion":
                return 7012;
            case "onAuthCallback":
                ae(pluginValueSet);
                return null;
            case "reportPangleEvent":
                m(pluginValueSet);
                return null;
            default:
                return null;
        }
    }

    private void m(PluginValueSet pluginValueSet) {
        Map<String, String> map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null) {
            return;
        }
        this.j.j(map);
    }

    private void r(PluginValueSet pluginValueSet) {
        try {
            this.j.xt((Map<String, String>) pluginValueSet.objectValue(1, Map.class));
        } catch (Exception e) {
            vl.xt("LiveServiceBridge", e);
        }
    }

    private Integer tl(PluginValueSet pluginValueSet) {
        String strAe = com.bytedance.sdk.openadsdk.core.live.xt.j().ae();
        if (strAe == null) {
            return null;
        }
        if (strAe.replaceAll(".", "").startsWith("2112")) {
            Object[] objArrArrayValue = pluginValueSet.arrayValue(1, Object[].class);
            if (objArrArrayValue == null || objArrArrayValue.length == 0) {
                return null;
            }
            return (Integer) objArrArrayValue[0];
        }
        Map map = (Map) pluginValueSet.objectValue(1, Map.class);
        if (map == null || map.size() == 0) {
            return null;
        }
        return Integer.valueOf((String) map.get("adType"));
    }

    private Object up(PluginValueSet pluginValueSet) {
        try {
            Integer numTl = tl(pluginValueSet);
            if (numTl == null) {
                return null;
            }
            return v.j().j(a.j(numTl.intValue()));
        } catch (Throwable th) {
            vl.xt("TTLiveSDkBridge", "invokeGetBiddingToken failed:" + th.getMessage());
            return null;
        }
    }

    private void xt(PluginValueSet pluginValueSet) {
        String message;
        int i = -3;
        try {
            String str = (String) ((Map) pluginValueSet.objectValue(1, Map.class)).get(b.JSON_SUCCESS);
            message = null;
            if (str != null) {
                if (Boolean.parseBoolean(str)) {
                    i = 2;
                } else {
                    message = "fake init failed";
                }
            }
        } catch (Exception e) {
            vl.xt("LiveServiceBridge", e);
            message = e.getMessage();
        }
        this.j.j(i, message, true);
    }

    public void j(boolean z, String str, String str2, Map<String, String> map) {
        final JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!jSONObject.has(entry.getKey())) {
                            jSONObject.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                vl.j(e);
                return;
            }
        }
        new j.C0338j().j(str).xt(str2).cw("umeng").up(jSONObject.optString("value")).r(jSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA)).j(new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.live.xt.j.1
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject2) throws JSONException {
                if (!TextUtils.isEmpty(jSONObject.optString("ad_extra_data"))) {
                    jSONObject2.put("ad_extra_data", jSONObject.optString("ad_extra_data"));
                }
                if (!TextUtils.isEmpty(jSONObject.optString("is_other_channel"))) {
                    jSONObject2.put("is_other_channel", jSONObject.optString("is_other_channel"));
                }
                if (jSONObject2.has("is_ad_event")) {
                    return;
                }
                jSONObject2.putOpt("is_ad_event", "1");
            }
        });
    }

    private boolean j(PluginValueSet pluginValueSet, int i) {
        try {
            Map map = (Map) pluginValueSet.objectValue(i, Map.class);
            if (map != null && map.containsKey("onlyUpdateState")) {
                if (Boolean.parseBoolean(String.valueOf(map.get("onlyUpdateState")))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        if (iIntValue == 0) {
            return j(pluginValueSetK);
        }
        if (iIntValue == 1) {
            j(pluginValueSetK.booleanValue(0), pluginValueSetK.stringValue(1), pluginValueSetK.stringValue(2), (Map) pluginValueSetK.objectValue(3, Map.class));
        } else if (iIntValue == 2) {
            this.j.j(pluginValueSetK.intValue(0), pluginValueSetK.stringValue(1), j(pluginValueSetK, 2));
        } else if (iIntValue == 3) {
            int iIntValue2 = pluginValueSetK.intValue(0);
            boolean zJ = j(pluginValueSetK, 4);
            if (1000 == iIntValue2) {
                this.j.j(5, (String) null, zJ);
                if (!zJ) {
                    this.j.j();
                }
            } else if (1001 == iIntValue2) {
                this.j.j(-2, pluginValueSetK.stringValue(1), zJ);
            }
        }
        return null;
    }
}
