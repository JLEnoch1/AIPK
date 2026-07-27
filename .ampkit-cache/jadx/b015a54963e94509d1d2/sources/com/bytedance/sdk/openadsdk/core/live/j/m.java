package com.bytedance.sdk.openadsdk.core.live.j;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.jy.ae;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.c;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qb;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.f;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends com.bytedance.sdk.openadsdk.core.live.j.j {
    protected volatile SoftReference<n> m;
    protected String r;
    protected String up;

    protected interface j {
        void j(boolean z);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0207 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0289 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0298 A[Catch: Exception -> 0x02b3, TryCatch #6 {Exception -> 0x02b3, blocks: (B:119:0x01e0, B:121:0x0207, B:122:0x025a, B:124:0x0289, B:125:0x028c, B:127:0x0298, B:128:0x029e), top: B:168:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0325 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0115 A[Catch: Exception -> 0x0123, TryCatch #7 {Exception -> 0x0123, blocks: (B:67:0x00f7, B:74:0x0115, B:76:0x011f), top: B:170:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bundle cw(Context context, n nVar, Map<String, Object> map) {
        int i;
        c cVarYx;
        String strJ;
        String str;
        int i2;
        int i3;
        Map<String, Object> map2;
        String strOptString;
        String strJ2;
        String strJ3;
        JSONObject jSONObject;
        int i4;
        int i5;
        int i6;
        Bundle bundle = new Bundle();
        if (nVar != null) {
            try {
                bundle.putLong("room_id", Long.parseLong(nVar.re()));
            } catch (Exception e) {
                vl.j(e);
            }
            Bundle bundle2 = new Bundle();
            i iVarM125if = nVar.m125if();
            int iJ = com.bytedance.sdk.openadsdk.core.live.up.cw.j(map);
            qb qbVarUw = nVar.uw();
            if (qbVarUw == null || qbVarUw.cw() != 0) {
                i = iJ;
                int iWw = nVar.ww();
                int iUp = up(nVar);
                cVarYx = nVar.yx();
                strJ = null;
                if (com.bytedance.sdk.openadsdk.core.g.j.j.j.m.j(i)) {
                    str = "live_auto_auth_login_source";
                    if (iUp > 0 && up() != 2) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            x.j(nVar.uv(), new Integer(1), Integer.class);
                            jSONObject2.put("auth_reward_gold", iUp);
                            bundle2.putString("live_auth_extra_info", jSONObject2.toString());
                        } catch (JSONException e2) {
                            vl.xt("TTLiveSDkBridge", e2);
                        }
                    } else if (cw(nVar) == 0) {
                        if (nVar.ww() == 7) {
                            bundle2.putInt("live_popup_dou_auth_dialog", 1);
                        } else if (nVar.ww() == 8) {
                            bundle2.putInt("live_popup_dou_deeplink_dialog", 1);
                            bundle2.putString("live_popup_dou_deeplink_url", iVarM125if != null ? iVarM125if.xt() : "");
                        }
                    }
                    i2 = iWw;
                    i3 = -1;
                } else if (i == 101 || i == 102 || i == 104) {
                    try {
                        jSONObject = new JSONObject();
                        if (cVarYx != null) {
                            i3 = i == 101 ? 1 : i == 104 ? 3 : 2;
                            try {
                                jSONObject.put("live_auto_auth_login_source", i3);
                                int i7 = i3;
                                try {
                                    int i8 = i;
                                    jSONObject.put("live_auto_auth_success_has_ticket", com.bytedance.sdk.openadsdk.core.live.up.cw.j(nVar.kb()));
                                    jSONObject.put("live_auto_auth_promotion_id", cVarYx.xt());
                                    i = i8;
                                    i3 = i7;
                                    if (iUp <= 0) {
                                        i5 = i3;
                                        i6 = i;
                                        str = "live_auto_auth_login_source";
                                    } else if (jSONObject == null) {
                                        try {
                                            jSONObject = new JSONObject();
                                            i5 = i3;
                                        } catch (Exception e3) {
                                            e = e3;
                                            str = "live_auto_auth_login_source";
                                            i4 = 1;
                                            Object[] objArr = new Object[i4];
                                            objArr[0] = e;
                                            vl.xt("TTLiveSDkBridge", objArr);
                                            i2 = i;
                                            if (cVarYx != null) {
                                            }
                                            if (iVarM125if != null) {
                                            }
                                            if (TextUtils.isEmpty(strJ)) {
                                            }
                                            bundle2.putString("enter_from_merge", strJ);
                                            bundle2.putString("enter_method", xt(uf.tl(nVar)));
                                            bundle2.putInt("live_pangle_interaction_type", i2);
                                            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                                            String strKb = nVar.kb();
                                            if (i3 != -1) {
                                            }
                                            map2 = map;
                                            bundle.putString("ecom_live_params", j(nVar, strKb, map2));
                                            if (nVar.zd() == null) {
                                            }
                                        }
                                        try {
                                            i6 = i;
                                        } catch (Exception e4) {
                                            e = e4;
                                            str = "live_auto_auth_login_source";
                                            i3 = i5;
                                            i4 = 1;
                                            Object[] objArr2 = new Object[i4];
                                            objArr2[0] = e;
                                            vl.xt("TTLiveSDkBridge", objArr2);
                                            i2 = i;
                                        }
                                        try {
                                            str = "live_auto_auth_login_source";
                                            try {
                                                x.j(nVar.uv(), new Integer(1), Integer.class);
                                                jSONObject.put("auth_reward_gold", iUp);
                                            } catch (Exception e5) {
                                                e = e5;
                                                i3 = i5;
                                                i = i6;
                                                i4 = 1;
                                                Object[] objArr22 = new Object[i4];
                                                objArr22[0] = e;
                                                vl.xt("TTLiveSDkBridge", objArr22);
                                                i2 = i;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            str = "live_auto_auth_login_source";
                                            i3 = i5;
                                            i = i6;
                                            i4 = 1;
                                            Object[] objArr222 = new Object[i4];
                                            objArr222[0] = e;
                                            vl.xt("TTLiveSDkBridge", objArr222);
                                            i2 = i;
                                        }
                                    } else {
                                        i5 = i3;
                                        i6 = i;
                                        str = "live_auto_auth_login_source";
                                        x.j(nVar.uv(), new Integer(1), Integer.class);
                                        jSONObject.put("auth_reward_gold", iUp);
                                    }
                                    if (jSONObject != null) {
                                        String string = jSONObject.toString();
                                        if (!TextUtils.isEmpty(string)) {
                                            bundle2.putString("live_auth_extra_info", string);
                                        }
                                    }
                                    i3 = i5;
                                    i2 = i6;
                                } catch (Exception e7) {
                                    e = e7;
                                    str = "live_auto_auth_login_source";
                                    i3 = i7;
                                    i = iWw;
                                    i4 = 1;
                                    Object[] objArr2222 = new Object[i4];
                                    objArr2222[0] = e;
                                    vl.xt("TTLiveSDkBridge", objArr2222);
                                    i2 = i;
                                    if (cVarYx != null) {
                                    }
                                    if (iVarM125if != null) {
                                    }
                                    if (TextUtils.isEmpty(strJ)) {
                                    }
                                    bundle2.putString("enter_from_merge", strJ);
                                    bundle2.putString("enter_method", xt(uf.tl(nVar)));
                                    bundle2.putInt("live_pangle_interaction_type", i2);
                                    bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                                    String strKb2 = nVar.kb();
                                    if (i3 != -1) {
                                    }
                                    map2 = map;
                                    bundle.putString("ecom_live_params", j(nVar, strKb2, map2));
                                    if (nVar.zd() == null) {
                                    }
                                }
                            } catch (Exception e8) {
                                e = e8;
                                str = "live_auto_auth_login_source";
                            }
                        } else {
                            i = iWw;
                            i3 = -1;
                            if (iUp <= 0) {
                            }
                            if (jSONObject != null) {
                            }
                            i3 = i5;
                            i2 = i6;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        str = "live_auto_auth_login_source";
                        i = iWw;
                        i4 = 1;
                        i3 = -1;
                        Object[] objArr22222 = new Object[i4];
                        objArr22222[0] = e;
                        vl.xt("TTLiveSDkBridge", objArr22222);
                        i2 = i;
                    }
                } else {
                    if (i == 103) {
                        try {
                            bundle2.putInt("live_popup_dou_auth_dialog", 1);
                        } catch (Exception e10) {
                            e = e10;
                            str = "live_auto_auth_login_source";
                            i4 = 1;
                            i3 = -1;
                            Object[] objArr222222 = new Object[i4];
                            objArr222222[0] = e;
                            vl.xt("TTLiveSDkBridge", objArr222222);
                            i2 = i;
                        }
                    } else {
                        i = iWw;
                    }
                    jSONObject = null;
                    i3 = -1;
                    if (iUp <= 0) {
                    }
                    if (jSONObject != null) {
                    }
                    i3 = i5;
                    i2 = i6;
                }
                if (cVarYx != null) {
                    if (!TextUtils.isEmpty(cVarYx.ae())) {
                        bundle2.putString("live_csj_libra_param", cVarYx.ae());
                    }
                    JSONArray jSONArrayTl = cVarYx.tl();
                    if (jSONArrayTl != null) {
                        j(jSONArrayTl, nVar);
                        bundle.putString("live_tob_task_center_config", jSONArrayTl.toString());
                        bundle.putString("live_tob_task_key", nVar.uv());
                    }
                }
                if (iVarM125if != null && !TextUtils.isEmpty(iVarM125if.xt())) {
                    try {
                        Uri uri = Uri.parse(iVarM125if.xt());
                        JSONObject jSONObject3 = new JSONObject(uri.getQueryParameter("ad_data_params"));
                        strOptString = jSONObject3.optString(MediationConstant.EXTRA_LOG_EXTRA);
                        HashMap map3 = new HashMap();
                        JSONObject jSONObject4 = new JSONObject();
                        if (!TextUtils.isEmpty(strOptString)) {
                            JSONObject jSONObject5 = new JSONObject(strOptString);
                            jSONObject5.put("ad_event_aid", jSONObject3.optString("aid"));
                            jSONObject5.put("ad_event_source", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "source"));
                            jSONObject5.put("ad_event_gd_label", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "gd_label"));
                            jSONObject5.put("ad_event_union_user_id", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "union_user_id"));
                            jSONObject5.put("ad_event_app_siteid", oq.i().f());
                            jSONObject5.put("ad_event_live_type", "1");
                            map3.put(MediationConstant.EXTRA_LOG_EXTRA, jSONObject5.toString());
                            jSONObject4.put(MediationConstant.EXTRA_LOG_EXTRA, jSONObject5.toString());
                        }
                        String strOptString2 = jSONObject3.optString("cid");
                        jSONObject4.put("creativeID", strOptString2);
                        bundle.putString("IESLiveEffectAdTrackExtraServiceKey", jSONObject4.toString());
                        map3.put("is_other_channel", "union_ad");
                        map3.put("value", strOptString2);
                        bundle.putSerializable("live_effect_ad_log_extra_map", map3);
                        strJ2 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "pangle_live_room_data");
                        if (!TextUtils.isEmpty(strJ2)) {
                            bundle.putString("pangle_live_room_data", strJ2);
                        }
                        strJ3 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "owner_open_id");
                        if (TextUtils.isEmpty(strJ3)) {
                            strJ3 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "user_id");
                        }
                        bundle2.putString("anchor_id", strJ3);
                        bundle2.putString("live.intent.extra.REQUEST_ID", com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "request_id"));
                        strJ = com.bytedance.sdk.openadsdk.core.live.cw.j(uri, "enter_from_merge");
                    } catch (Exception e11) {
                        vl.j(e11);
                    }
                }
                if (TextUtils.isEmpty(strJ)) {
                    strJ = j(uf.tl(nVar));
                }
                bundle2.putString("enter_from_merge", strJ);
                bundle2.putString("enter_method", xt(uf.tl(nVar)));
                bundle2.putInt("live_pangle_interaction_type", i2);
                bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                String strKb22 = nVar.kb();
                if (i3 != -1) {
                    try {
                        if (!TextUtils.isEmpty(strKb22)) {
                            JSONObject jSONObject6 = new JSONObject(strKb22);
                            JSONObject jSONObjectOptJSONObject = jSONObject6.optJSONObject("enter_request");
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put(str, i3);
                            jSONObjectOptJSONObject.put("live_commerce_sdk_custom_params", jSONObject7);
                            jSONObject6.remove("enter_request");
                            jSONObject6.put("enter_request", jSONObjectOptJSONObject);
                            strKb22 = jSONObject6.toString();
                        }
                    } catch (Exception unused) {
                    }
                }
                map2 = map;
                bundle.putString("ecom_live_params", j(nVar, strKb22, map2));
            } else {
                int iXt = qbVarUw.xt();
                if (iXt == 1) {
                    i = 101;
                } else if (iXt == 3) {
                    i = 104;
                }
                int iWw2 = nVar.ww();
                int iUp2 = up(nVar);
                cVarYx = nVar.yx();
                strJ = null;
                if (com.bytedance.sdk.openadsdk.core.g.j.j.j.m.j(i)) {
                }
                if (cVarYx != null) {
                }
                if (iVarM125if != null) {
                    Uri uri2 = Uri.parse(iVarM125if.xt());
                    JSONObject jSONObject32 = new JSONObject(uri2.getQueryParameter("ad_data_params"));
                    strOptString = jSONObject32.optString(MediationConstant.EXTRA_LOG_EXTRA);
                    HashMap map32 = new HashMap();
                    JSONObject jSONObject42 = new JSONObject();
                    if (!TextUtils.isEmpty(strOptString)) {
                    }
                    String strOptString22 = jSONObject32.optString("cid");
                    jSONObject42.put("creativeID", strOptString22);
                    bundle.putString("IESLiveEffectAdTrackExtraServiceKey", jSONObject42.toString());
                    map32.put("is_other_channel", "union_ad");
                    map32.put("value", strOptString22);
                    bundle.putSerializable("live_effect_ad_log_extra_map", map32);
                    strJ2 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri2, "pangle_live_room_data");
                    if (!TextUtils.isEmpty(strJ2)) {
                    }
                    strJ3 = com.bytedance.sdk.openadsdk.core.live.cw.j(uri2, "owner_open_id");
                    if (TextUtils.isEmpty(strJ3)) {
                    }
                    bundle2.putString("anchor_id", strJ3);
                    bundle2.putString("live.intent.extra.REQUEST_ID", com.bytedance.sdk.openadsdk.core.live.cw.j(uri2, "request_id"));
                    strJ = com.bytedance.sdk.openadsdk.core.live.cw.j(uri2, "enter_from_merge");
                }
                if (TextUtils.isEmpty(strJ)) {
                }
                bundle2.putString("enter_from_merge", strJ);
                bundle2.putString("enter_method", xt(uf.tl(nVar)));
                bundle2.putInt("live_pangle_interaction_type", i2);
                bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                String strKb222 = nVar.kb();
                if (i3 != -1) {
                }
                map2 = map;
                bundle.putString("ecom_live_params", j(nVar, strKb222, map2));
            }
        } else {
            map2 = map;
        }
        if (nVar.zd() == null) {
            return bundle;
        }
        Object obj = map2.get("reward_countdown");
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            if (jLongValue > 0) {
                bundle.putLong("csj.reward_countdown_duration_ms", jLongValue);
                bundle.putInt("android.app.activity.request_code", 1);
                if (map2.containsKey("reward_live_scene") && ((Integer) map2.get("reward_live_scene")).intValue() == 1) {
                    bundle.putInt("live_popup_reward_auth", 1);
                    vl.j("rewardAuthFlag", "liv pop rew auth:  1");
                }
            }
        }
        return bundle;
    }

    private int up(n nVar) {
        String strSz = nVar.sz();
        Integer num = (Integer) x.j(nVar.uv(), Integer.class);
        if ((num != null && num.intValue() > 0) || TextUtils.isEmpty(strSz)) {
            return 0;
        }
        try {
            return new JSONObject(strSz).optInt("auth_reward_gold");
        } catch (Throwable th) {
            vl.cw("TTLiveSDkBridge", th);
            return 0;
        }
    }

    public static String xt(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnterMethod.LIVE_CELL.lowerName();
            case 5:
                return EnterMethod.LIVE_CARD.lowerName();
            default:
                return EnterMethod.NO_VALUE.lowerName();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j
    public void a_(String str) {
        this.up = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public String ae() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    @Deprecated
    public int b_(n nVar) {
        return 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(n nVar, cw cwVar, String str) {
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j
    protected boolean x_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(Function<SparseArray<Object>, Object> function) {
        super.j(function);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(final Context context, final n nVar, final Map<String, Object> map) {
        r(nVar);
        if (!a_(nVar)) {
            return 6;
        }
        vl.j("TTLiveSDkBridge", "openLive key:" + nVar.uv());
        final String str = map != null ? (String) map.get("event_tag") : "";
        final int iWw = nVar.ww();
        if (!m()) {
            j(nVar, str, iWw, 1, iWw == 7 ? 1 : 2);
            return 1;
        }
        nVar.hm();
        if (this.j == null) {
            return 4;
        }
        this.xt = str;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (up() != 2 ? j(nVar, new j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.1
            @Override // com.bytedance.sdk.openadsdk.core.live.j.m.j
            public void j(boolean z) {
                boolean z2;
                if (atomicBoolean.compareAndSet(false, true)) {
                    m mVar = m.this;
                    mVar.j(context, nVar, iWw, mVar.xt, (Map<String, Object>) map);
                    z2 = false;
                } else {
                    z2 = true;
                }
                ws.j().j(nVar, System.currentTimeMillis() - jCurrentTimeMillis, z, z2);
            }
        }, true) : false) {
            qb qbVarUw = nVar.uw();
            if (qbVarUw != null) {
                long jUp = qbVarUw.up();
                if (jUp > 0) {
                    tl.cw().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }
                    }, jUp);
                }
                if (qbVarUw.m() == 1 && oq.i().r() != null) {
                    new com.bytedance.sdk.openadsdk.core.jy.ae().j(new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.3
                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j() {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j(boolean z) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.jy.ae.j
                        public void j(String str2) {
                            if (atomicBoolean.compareAndSet(false, true)) {
                                m.this.j(context, nVar, iWw, str, (Map<String, Object>) map);
                            }
                        }
                    });
                }
            }
            return 0;
        }
        return j(context, nVar, iWw, str, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int xt(Context context, n nVar, Map<String, Object> map) {
        Object obj;
        long jLongValue;
        if (map != null) {
            try {
                obj = map.get("reward_countdown");
            } catch (Exception e) {
                vl.xt("TTLiveSDkBridge", e.toString());
            }
            jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        }
        if (context == null || nVar == null) {
            return 5;
        }
        if (!(context instanceof Activity)) {
            return 7;
        }
        if (!hl.j(nVar)) {
            return 5;
        }
        if (jLongValue < 0) {
            return 8;
        }
        if (hl.xt(nVar) == 1) {
            return 9;
        }
        return j(context, nVar, map);
    }

    protected boolean j(n nVar, final j jVar, boolean z) {
        qb qbVarUw;
        if (this.up == null || (qbVarUw = nVar.uw()) == null || qbVarUw.cw() == 0) {
            return false;
        }
        try {
            if (Integer.parseInt(this.up.replaceAll("\\.", "")) < 211413) {
                return false;
            }
        } catch (Exception unused) {
        }
        int iXt = qbVarUw.xt();
        boolean z2 = iXt > 0;
        if (z) {
            z2 = iXt == 3;
        }
        if (z2) {
            this.m = new SoftReference<>(nVar);
            if (j(new com.bytedance.sdk.openadsdk.core.live.xt.xt() { // from class: com.bytedance.sdk.openadsdk.core.live.j.m.4
                @Override // com.bytedance.sdk.openadsdk.core.live.xt.xt
                protected void j(Object obj) {
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        if (map.containsKey("code")) {
                            Object obj2 = map.get("code");
                            if (obj2 instanceof String) {
                                try {
                                    int i = Integer.parseInt((String) obj2);
                                    z = i == 1;
                                    vl.j("TTLiveSDkBridge", "requestDyAuth result:".concat(String.valueOf(i)));
                                } catch (NumberFormatException unused2) {
                                }
                            }
                        }
                    }
                    jVar.j(z);
                }
            }, iXt == 3) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(Context context, n nVar, int i, String str, Map<String, Object> map) {
        int iIntValue;
        int i2;
        int i3;
        int i4;
        int i5;
        vl.j("TTLiveSDkBridge", "openLive key:" + nVar.hm());
        if (this.j != null) {
            int iCw = 0;
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(0).j(Integer.class).j(0, new la().j(f.X, context).j("bundle", cw(context, nVar, map))).xt());
            iIntValue = objApply != null ? ((Integer) objApply).intValue() : 0;
            this.xt = str;
            this.r = nVar.uv();
            if (iIntValue == 0) {
                this.m = new SoftReference<>(nVar);
                int iJ = com.bytedance.sdk.openadsdk.core.live.up.cw.j(map);
                if (iJ == 101 || iJ == 102) {
                    iIntValue |= iJ << 8;
                } else {
                    if (j(nVar, iJ)) {
                        iCw = cw(nVar);
                        i = 7;
                        if (iCw == 0) {
                            try {
                                new com.bytedance.sdk.openadsdk.core.live.cw.j().j(str).j(context, nVar);
                                iIntValue |= iJ << 8;
                            } catch (Exception e) {
                                vl.j(e);
                            }
                            i5 = 7;
                        } else {
                            i5 = 2;
                        }
                    }
                    i3 = i5;
                    i2 = i;
                    i4 = iCw;
                }
            } else {
                iCw = 3;
            }
            i5 = i;
            i3 = i5;
            i2 = i;
            i4 = iCw;
        } else {
            iIntValue = 4;
            i2 = i;
            i3 = i2;
            i4 = 1;
        }
        j(nVar, str, i2, i3, i4);
        return iIntValue;
    }

    private void j(JSONArray jSONArray, n nVar) {
        com.bytedance.sdk.openadsdk.core.live.r.j jVar;
        if (nVar == null || jSONArray == null || (jVar = (com.bytedance.sdk.openadsdk.core.live.r.j) x.j(nVar.uv(), com.bytedance.sdk.openadsdk.core.live.r.j.class)) == null || jVar.xt.isEmpty()) {
            return;
        }
        String strFs = nVar.fs();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("type");
                if (jVar.xt.contains(strFs + HXBridgeUtil.UNDERLINE_STR + strOptString)) {
                    jSONObject.put("status", 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String j(int i) {
        if (i == 7) {
            return EnterFromMerge.AD_UNION_EXCITATION.lowerName();
        }
        if (i == 8) {
            return EnterFromMerge.AD_UNION_INSERT.lowerName();
        }
        if (i == 5) {
            return EnterFromMerge.AD_UNION_FEED.lowerName();
        }
        if (i == 9) {
            return EnterFromMerge.AD_UNION_DRAW.lowerName();
        }
        return i == 1 ? "ad_union_banner" : (i == 3 || i == 4) ? "ad_union_topview" : i == 2 ? "ad_union_former_insert" : i == 6 ? "ad_union_patch" : EnterFromMerge.NO_VALUE.lowerName();
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean j(n nVar) {
        return a_(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return 10;
        }
        if (this.j == null) {
            return 12;
        }
        if (!m()) {
            return 11;
        }
        Object objRy = oq.i().ry();
        if (objRy == null) {
            return 13;
        }
        try {
            Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(Boolean.class).j(0, new la().j(f.X, objRy).j("scheme_uri", str)).xt());
            return objApply != null ? ((Boolean) objApply).booleanValue() : false ? 1 : 10;
        } catch (Exception unused) {
            return 14;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(com.bytedance.sdk.openadsdk.core.live.xt.xt xtVar, boolean z) {
        if (this.j == null) {
            return 12;
        }
        if (!m()) {
            return 11;
        }
        HashMap map = new HashMap();
        map.put("expand_method_name", "requestDyAuth");
        map.put("expand_method_param", new Object[]{oq.i().ry(), xtVar, Boolean.valueOf(z)});
        vl.j("TTLiveSDkBridge", "requestDyAuth:" + this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).j(0, map).xt()) + ", syncAuth = " + z);
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, n nVar, long j2) {
        com.bytedance.sdk.openadsdk.core.video.cw.j.j(str, nVar, j2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(String str, boolean z) {
        if (this.j != null && m()) {
            HashMap map = new HashMap();
            map.put("expand_method_name", str);
            map.put("expand_method_param", new Object[]{Boolean.valueOf(z)});
            this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).j(0, map).xt());
        }
    }
}
