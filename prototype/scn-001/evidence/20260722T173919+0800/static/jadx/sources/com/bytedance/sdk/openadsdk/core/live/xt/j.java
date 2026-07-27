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
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object j(com.bykv.vk.openvk.api.proto.PluginValueSet r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = r6.stringValue(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 0
            if (r2 == 0) goto Ld
            return r3
        Ld:
            r1.hashCode()
            int r2 = r1.hashCode()
            r4 = -1
            switch(r2) {
                case -1828730287: goto L5c;
                case -955478604: goto L51;
                case -366799433: goto L46;
                case 862273347: goto L3b;
                case 1186389324: goto L30;
                case 1388496268: goto L25;
                case 1979487267: goto L1a;
                default: goto L18;
            }
        L18:
            r0 = -1
            goto L65
        L1a:
            java.lang.String r0 = "reportPangleEvent"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L23
            goto L18
        L23:
            r0 = 6
            goto L65
        L25:
            java.lang.String r0 = "onAuthCallback"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2e
            goto L18
        L2e:
            r0 = 5
            goto L65
        L30:
            java.lang.String r0 = "getPanglePluginVersion"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L39
            goto L18
        L39:
            r0 = 4
            goto L65
        L3b:
            java.lang.String r0 = "onLiveFakeInitFinish"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L44
            goto L18
        L44:
            r0 = 3
            goto L65
        L46:
            java.lang.String r0 = "onTaskFinish"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4f
            goto L18
        L4f:
            r0 = 2
            goto L65
        L51:
            java.lang.String r0 = "getBiddingToken"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5a
            goto L18
        L5a:
            r0 = 1
            goto L65
        L5c:
            java.lang.String r2 = "sendGoldExchangeCoupon"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L65
            goto L18
        L65:
            switch(r0) {
                case 0: goto L85;
                case 1: goto L80;
                case 2: goto L7c;
                case 3: goto L78;
                case 4: goto L71;
                case 5: goto L6d;
                case 6: goto L69;
                default: goto L68;
            }
        L68:
            goto L88
        L69:
            r5.m(r6)
            goto L88
        L6d:
            r5.ae(r6)
            goto L88
        L71:
            r6 = 7012(0x1b64, float:9.826E-42)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        L78:
            r5.xt(r6)
            goto L88
        L7c:
            r5.r(r6)
            goto L88
        L80:
            java.lang.Object r6 = r5.up(r6)
            return r6
        L85:
            r5.cw(r6)
        L88:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.live.xt.j.j(com.bykv.vk.openvk.api.proto.PluginValueSet):java.lang.Object");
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
