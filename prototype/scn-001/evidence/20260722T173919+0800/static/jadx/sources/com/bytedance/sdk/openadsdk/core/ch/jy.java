package com.bytedance.sdk.openadsdk.core.ch;

import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy {
    private static final ConcurrentHashMap<String, JSONObject> j = new ConcurrentHashMap<>();
    private static AtomicInteger xt = new AtomicInteger();
    private JSONObject cw;
    private JSONObject r;

    private JSONObject xt(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            n nVarJ = com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVar);
            if (nVarJ != null) {
                String strJ = uf.j(nVarJ, "");
                int i = !TextUtils.isEmpty(strJ) ? Integer.parseInt(strJ) : 0;
                int iTl = uf.tl(nVarJ);
                jSONObject.put("video_count", com.bytedance.sdk.openadsdk.m.xt.xt.j());
                JSONObject jSONObjectJ = j();
                jSONObject.put(ConstantHelper.LOG_DE, jSONObjectJ);
                JSONObject jSONObjectJ2 = j(rVar, i, iTl);
                jSONObject.put("current_video", jSONObjectJ2);
                jSONObject.put("predict_use", j(String.valueOf(i)));
                jSONObject.put("csj_plugin", xt());
                jSONObject.put("package", xt("video_cache"));
                jSONObject.put("hour", jSONObjectJ.optInt("hour"));
                jSONObject.put("video_size", rVar.vl());
                jSONObject.put("rit", i);
                jSONObject.put("preload_size", rVar.m());
                jSONObject.put(bt.Q, jSONObjectJ.optString(bt.Q));
                jSONObject.put("sdk_fg_time", jSONObjectJ.optLong("sdk_fg_time"));
                jSONObject.put("ad_slot_type", jSONObjectJ2.optInt("ad_slot_type"));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        return jSONObject;
    }

    private static String j(int i, String str) {
        int iIncrementAndGet = xt.incrementAndGet();
        return i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + kt.cw() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iIncrementAndGet + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + System.currentTimeMillis();
    }

    private static JSONObject j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return j.get(str);
    }

    public static void j(int i, long j2, n nVar, com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr;
        if (nVar == null || rVar == null || (xtVarRr = nVar.rr()) == null) {
            return;
        }
        try {
            JSONObject jSONObjectJ = j(xtVarRr.r());
            if (jSONObjectJ != null) {
                String strI = rVar.i();
                String strOptString = jSONObjectJ.optString("trace_id");
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains(strI)) {
                    jSONObjectJ.put("play_type", i);
                    jSONObjectJ.put("cache_size", j2);
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static void j(long j2, n nVar, com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr;
        if (nVar == null || rVar == null || (xtVarRr = nVar.rr()) == null) {
            return;
        }
        try {
            JSONObject jSONObjectJ = j(xtVarRr.r());
            if (jSONObjectJ != null) {
                String strOptString = jSONObjectJ.optString("trace_id");
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains(rVar.i())) {
                    jSONObjectJ.put("play_duration", j2);
                    jSONObjectJ.put("pitaya_meet_cache", 1);
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(bt.Q, ws.ae(v.getContext()));
            jSONObject.put("hour", Calendar.getInstance().get(11));
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.core.rn.j.xt;
            if (jCurrentTimeMillis > 0) {
                jSONObject.put("sdk_fg_time", jCurrentTimeMillis);
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    private JSONObject xt(final String str) {
        cw cwVar = (cw) AutoService.j(cw.class);
        if (cwVar != null) {
            cwVar.j(str, new ae() { // from class: com.bytedance.sdk.openadsdk.core.ch.jy.1
                @Override // com.bytedance.sdk.openadsdk.core.ch.ae
                protected PluginValueSet xt(int i, SparseArray<Object> sparseArray) {
                    if (sparseArray == null) {
                        return null;
                    }
                    com.bytedance.sdk.openadsdk.i.j jVar = new com.bytedance.sdk.openadsdk.i.j(sparseArray);
                    PluginValueSet pluginValueSetR = jVar.r();
                    boolean zJ = jVar.j();
                    if (pluginValueSetR != null) {
                        if (TextUtils.equals(str, pluginValueSetR.stringValue(5))) {
                            if (zJ) {
                                jy.this.cw = (JSONObject) pluginValueSetR.objectValue(3, JSONObject.class);
                                JSONObject unused = jy.this.cw;
                            } else {
                                jy.this.r = (JSONObject) pluginValueSetR.objectValue(4, JSONObject.class);
                            }
                        }
                    }
                    return super.xt(i, sparseArray);
                }
            });
        } else {
            this.cw = new JSONObject();
        }
        return this.cw;
    }

    private JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("core_api_code", h.xt);
            jSONObject.put("core_plugin_code", 7012);
            jSONObject.put("ext_api_code", h.r);
            jSONObject.put("ext_plugin_code", wq.xt());
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    private JSONObject j(com.bykv.vk.openvk.component.video.api.cw.r rVar, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_size", rVar.vl());
            jSONObject.put("preload_size", rVar.m());
            jSONObject.put("video_duration", rVar.ch().m());
            jSONObject.put("ad_slot_type", i2);
            jSONObject.put("rit", i);
            jSONObject.put("video_url", rVar.av());
            jSONObject.put("preload_all", rVar.jy());
            jSONObject.put("trace_id", j(i, rVar.i()));
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    public static void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, JSONObject jSONObject, int i, int i2) {
        int iOptInt;
        if (rVar == null || jSONObject == null || (iOptInt = jSONObject.optInt("rit", 0)) <= 0) {
            return;
        }
        j.put(String.valueOf(iOptInt), jSONObject);
    }

    public JSONObject j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        return xt(rVar);
    }
}
