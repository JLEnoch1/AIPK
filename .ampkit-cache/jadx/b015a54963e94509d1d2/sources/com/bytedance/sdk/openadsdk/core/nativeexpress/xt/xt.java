package com.bytedance.sdk.openadsdk.core.nativeexpress.xt;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.ed;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.rr;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static JSONObject ae(n nVar) {
        JSONObject jSONObject = new JSONObject();
        if (nVar != null && com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            try {
                jSONObject.put("live_show_time", ed.xt(nVar));
                jSONObject.put("live_author_nickname", ed.cw(nVar));
                if (ed.r(nVar) > 0) {
                    jSONObject.put("live_author_follower_count", ed.r(nVar));
                }
                if (ed.up(nVar) > 0) {
                    jSONObject.put("live_watch_count", ed.up(nVar));
                }
                jSONObject.put("live_description", ed.m(nVar));
                jSONObject.put("live_feed_url", ed.ae(nVar));
                jSONObject.put("live_cover_image_url", ed.tl(nVar));
                jSONObject.put("live_avatar_url", ed.g(nVar));
                jSONObject.put("live_cover_image_width", ed.vl(nVar));
                jSONObject.put("live_cover_image_height", ed.jy(nVar));
                jSONObject.put("live_avatar_width", ed.oq(nVar));
                jSONObject.put("live_avatar_height", ed.qv(nVar));
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static boolean cw(n nVar) {
        return nVar != null && tj.vl(nVar) == 2;
    }

    public static JSONObject j(float f, float f2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediaFormat.KEY_WIDTH, f);
            jSONObject.put(MediaFormat.KEY_HEIGHT, f2);
            if (z) {
                jSONObject.put("isLandscape", true);
            }
            return jSONObject;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    private static JSONObject m(n nVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strFs = nVar.fs();
            if (!TextUtils.isEmpty(strFs)) {
                jSONObject.put("cid", strFs);
            }
            String strOs = nVar.os();
            if (!TextUtils.isEmpty(strOs)) {
                jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, strOs);
            }
            String strAv = uf.av(nVar);
            if (!TextUtils.isEmpty(strAv)) {
                jSONObject.put("download_url", strAv);
            }
            if (kt.qv(nVar)) {
                jSONObject.put("voice_btn_position", kt.az(nVar));
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject;
    }

    public static String r(n nVar) {
        if (hh.m(nVar) == null) {
            return null;
        }
        return hh.m(nVar).xt();
    }

    public static Map<String, String> up(n nVar) {
        HashMap map = null;
        if (nVar == null) {
            return null;
        }
        List<h> listFp = nVar.fp();
        if (listFp != null && listFp.size() > 0) {
            map = new HashMap();
            for (h hVar : listFp) {
                if (hVar != null) {
                    map.put(hVar.j(), hVar.ae());
                }
            }
        }
        return map;
    }

    public static JSONObject xt(n nVar) {
        int[] iArrUp;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", nVar.sf());
            if (nVar.ig() != null) {
                jSONObject.put(RemoteMessageConst.Notification.ICON, nVar.ig().j());
            }
            JSONArray jSONArray = new JSONArray();
            if (nVar.fp() != null) {
                for (int i = 0; i < nVar.fp().size(); i++) {
                    h hVar = nVar.fp().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MediaFormat.KEY_HEIGHT, hVar.cw());
                    jSONObject2.put(MediaFormat.KEY_WIDTH, hVar.xt());
                    jSONObject2.put("url", hVar.j());
                    jSONObject2.put("image_key", hVar.ae());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", nVar.ve());
            jSONObject.put("interaction_type", nVar.jl());
            jSONObject.put("is_compliance_template", cw(nVar));
            jSONObject.put("title", nVar.hw());
            jSONObject.put("description", nVar.zk());
            jSONObject.put("source", nVar.rs());
            if (nVar.by() != null) {
                jSONObject.put("comment_num", nVar.by().m());
                jSONObject.put("score", nVar.by().up());
                jSONObject.put("app_size", nVar.by().ae());
                jSONObject.put("app", nVar.by().tl());
            }
            if (ln.ws(nVar) != null) {
                JSONObject jSONObjectMi = ln.jy(nVar).mi();
                if (nVar.to() == 2 && ln.m(nVar) > 60.0d) {
                    jSONObjectMi.put("video_duration", 60);
                }
                if (com.bytedance.sdk.openadsdk.up.j.j(nVar) && (iArrUp = ln.up(nVar)) != null && iArrUp.length >= 2 && !com.bytedance.sdk.openadsdk.up.j.ae(nVar)) {
                    jSONObjectMi.put("cover_width", iArrUp[0]);
                    jSONObjectMi.put("cover_height", iArrUp[1]);
                }
                jSONObject.put("video", jSONObjectMi);
            }
            if (e.i(nVar)) {
                jSONObject.put("reward_full_play_time", e.az(nVar));
                jSONObject.put("reward_full_time_type", 1);
            }
            jSONObject.put("reward_need_click", e.s(nVar));
            if (hh.m(nVar) != null) {
                jSONObject.put("dynamic_creative", hh.m(nVar).ae());
            }
            jSONObject.put("live_ad", ae(nVar));
            j(nVar, jSONObject);
            if (com.bytedance.sdk.openadsdk.core.live.xt.j().xt(nVar)) {
                jSONObject.put("live_interaction_type", 2);
            } else {
                jSONObject.put("live_interaction_type", 1);
            }
            jSONObject.put("adx_name", nVar.ek());
            jSONObject.put("can_show_interactive", nVar.fw());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject j(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return null;
        }
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            Context context = v.getContext();
            jSONObject.put(MediaFormat.KEY_WIDTH, com.bytedance.sdk.openadsdk.core.rn.ed.r(context, width) * 1.0f);
            jSONObject.put(MediaFormat.KEY_HEIGHT, com.bytedance.sdk.openadsdk.core.rn.ed.r(context, height) * 1.0f);
            return jSONObject;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static JSONObject j(n nVar) {
        rr rrVarAe = hh.ae(nVar);
        if (rrVarAe == null) {
            return null;
        }
        String strR = rrVarAe.r();
        try {
            if (!TextUtils.isEmpty(strR)) {
                return new JSONObject(strR);
            }
            String strJ = com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.j().j("ad", rrVarAe.j(), rrVarAe.xt());
            if (!TextUtils.isEmpty(strJ)) {
                return new JSONObject(strJ);
            }
            vl.r("TemplateUtils", "template is null");
            return null;
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static JSONObject j(n nVar, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        JSONObject jSONObjectTv = nVar.tv();
        try {
            jSONObjectTv.put("xSetting", rn.j(nVar, (AtomicBoolean) null));
            jSONObjectTv.put("xAdInfo", m(nVar));
            JSONObject jSONObject3 = new JSONObject();
            rn.cw(jSONObject3);
            jSONObject3.put(DispatchConstants.PLATFORM, "android");
            jSONObjectTv.put("xAppInfo", jSONObject3);
            jSONObjectTv.put("xCreative", xt(nVar));
            if (jSONObject2 != null) {
                jSONObjectTv.put("xTemplate", jSONObject2);
            }
            if (jSONObject != null) {
                jSONObjectTv.put("xSize", jSONObject);
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            Context context = v.getContext();
            jSONObject5.put(MediaFormat.KEY_WIDTH, com.bytedance.sdk.openadsdk.core.rn.ed.r(context, com.bytedance.sdk.openadsdk.core.rn.ed.r(context)));
            jSONObject5.put(MediaFormat.KEY_HEIGHT, com.bytedance.sdk.openadsdk.core.rn.ed.r(context, com.bytedance.sdk.openadsdk.core.rn.ed.up(context)));
            jSONObject4.put("screen_size", jSONObject5);
            jSONObject4.put("content_size", jSONObject);
            jSONObject4.put(DispatchConstants.PLATFORM, "android");
            jSONObjectTv.put("xEnvInfo", jSONObject4);
            jSONObjectTv.put("gesture_through_enable", z && v.xt().xw());
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObjectTv;
    }

    public static JSONObject j(float f, float f2, boolean z, n nVar) {
        String strUp;
        String strM;
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DispatchConstants.PLATFORM, "android");
            JSONObject jSONObject2 = new JSONObject();
            if (v.xt().gs()) {
                float f3 = v.getContext().getResources().getDisplayMetrics().density;
                float f4 = Resources.getSystem().getDisplayMetrics().density;
                jSONObject2.put(MediaFormat.KEY_WIDTH, com.bytedance.sdk.openadsdk.core.rn.ed.xt(f4, com.bytedance.sdk.openadsdk.core.rn.ed.j(f3, f)));
                jSONObject2.put(MediaFormat.KEY_HEIGHT, com.bytedance.sdk.openadsdk.core.rn.ed.xt(f4, com.bytedance.sdk.openadsdk.core.rn.ed.j(f3, f2)));
            } else {
                jSONObject2.put(MediaFormat.KEY_WIDTH, f);
                jSONObject2.put(MediaFormat.KEY_HEIGHT, f2);
            }
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put("creative", xt(nVar));
            if (hh.m(nVar) != null) {
                strUp = hh.m(nVar).up();
                strM = hh.m(nVar).m();
            } else {
                strUp = null;
                strM = null;
            }
            if (TextUtils.isEmpty(strUp)) {
                strUp = (hh.m(nVar) == null || (xtVarJ = com.bytedance.sdk.component.adexpress.j.xt.xt.j(hh.m(nVar).xt())) == null) ? null : xtVarJ.up();
            }
            jSONObject.put("template_Plugin", strUp);
            jSONObject.put("diff_template_Plugin", strM);
            jSONObject.put("dynamic_configs", nVar.sz());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void j(n nVar, JSONObject jSONObject) {
        if (uf.tl(nVar) == 7 && hl.j(nVar)) {
            nVar.zd().j(jSONObject);
        }
    }

    public static String j(n nVar, String str) {
        List<h> listFp;
        if (nVar != null && (listFp = nVar.fp()) != null && listFp.size() > 0) {
            for (h hVar : listFp) {
                if (hVar != null && TextUtils.equals(str, hVar.j())) {
                    return hVar.ae();
                }
            }
        }
        return null;
    }
}
