package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.tj.ff;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static Map<String, Object> ae(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    public static com.bytedance.sdk.openadsdk.core.tj.ch cw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.ch chVar = new com.bytedance.sdk.openadsdk.core.tj.ch();
        chVar.cw(jSONObject.optString("ugen_dialog_md5"));
        chVar.xt(jSONObject.optString("ugen_dialog_url"));
        chVar.j(jSONObject.optString("dialog_style"));
        return chVar;
    }

    public static Pair<com.bytedance.sdk.openadsdk.core.tj.j, ArrayList<Integer>> j(JSONObject jSONObject, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, long j) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.tj.j jVar = new com.bytedance.sdk.openadsdk.core.tj.j();
            jVar.j(jSONObject.optString("request_id"));
            jVar.j(jSONObject.optInt("ret"));
            jVar.xt(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("auction_price");
            com.bytedance.sdk.openadsdk.core.rn.oq.xt(jSONObject.optString("client_ipv4", ""));
            boolean zOptBoolean = jSONObject.optBoolean("need_get_materials");
            if (jVar.j() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    n nVarJ = j(jSONArrayOptJSONArray.optJSONObject(i), xtVar, ndVar);
                    int iJ = j(nVarJ, xtVar != null ? xtVar.kt() : 0);
                    boolean zGq = nVarJ.gq();
                    String strWq = nVarJ.wq();
                    if (iJ == 200 || ((zOptBoolean || zGq) && !TextUtils.isEmpty(strWq))) {
                        nVarJ.l(strOptString);
                        nVarJ.cw(j);
                        nVarJ.m(zOptBoolean);
                        jVar.j(nVarJ);
                    } else {
                        arrayList.add(Integer.valueOf(iJ));
                    }
                }
            }
            return new Pair<>(jVar, arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.tj.f m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.f fVar = new com.bytedance.sdk.openadsdk.core.tj.f();
        fVar.j(jSONObject.optInt("ah", 1));
        fVar.xt(jSONObject.optInt("am", 1));
        return fVar;
    }

    public static com.bytedance.sdk.openadsdk.core.tj.s r(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.s sVar = new com.bytedance.sdk.openadsdk.core.tj.s();
        sVar.r(jSONObject.optString("bg_url"));
        sVar.cw(jSONObject.optString("title"));
        sVar.j(jSONObject.optString("reward_image_url"));
        sVar.xt(jSONObject.optString("reward_title"));
        sVar.up(jSONObject.optString(MediaFormat.KEY_SUBTITLE));
        return sVar;
    }

    public static com.bytedance.sdk.openadsdk.core.tj.m up(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.m mVar = new com.bytedance.sdk.openadsdk.core.tj.m();
        mVar.r(jSONObject.optString("developer_name"));
        mVar.xt(jSONObject.optString("app_version"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("permissions");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            mVar.xt(jSONArrayOptJSONArray);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    mVar.j(jSONObjectOptJSONObject.optString("permission_name"), jSONObjectOptJSONObject.optString("permission_desc"));
                }
            }
        }
        mVar.j(jSONObject.optString("permissions_url"));
        mVar.j(jSONObject.optInt("score", 0));
        mVar.j(jSONObject.optJSONArray("creative_tags"));
        mVar.up(jSONObject.optString("privacy_policy_url"));
        mVar.m(jSONObject.optString("desc_url"));
        mVar.ae(jSONObject.optString("reg_number"));
        mVar.tl(jSONObject.optString("reg_url"));
        mVar.oq(jSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.APP_NAME));
        mVar.g(jSONObject.optString("package_name"));
        return mVar;
    }

    public static com.bytedance.sdk.openadsdk.core.tj.up xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.up upVar = new com.bytedance.sdk.openadsdk.core.tj.up();
        upVar.cw(jSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.APP_NAME));
        upVar.r(jSONObject.optString("package_name"));
        upVar.xt(jSONObject.optString("download_url"));
        upVar.j(jSONObject.optInt("score", 4));
        upVar.xt(jSONObject.optInt("comment_num", 0));
        upVar.cw(jSONObject.optInt("app_size", 0));
        upVar.j(jSONObject.optString("quick_app_url", ""));
        return upVar;
    }

    private static int xt(n nVar, int i) {
        if (i != 3 && i != 4 && i != 0) {
            if (!com.bytedance.sdk.openadsdk.core.tj.ed.j(nVar)) {
                return 416;
            }
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.tj.ed.ae(nVar))) {
                return TTAdConstant.LIVE_FEED_URL_CODE;
            }
        }
        return 200;
    }

    public static n j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return j(jSONObject, null, null);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0599  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.openadsdk.core.tj.n j(org.json.JSONObject r17, com.bytedance.sdk.openadsdk.i.cw.cw.xt r18, com.bytedance.sdk.openadsdk.core.tj.nd r19) {
        /*
            Method dump skipped, instruction units count: 2375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.j.j(org.json.JSONObject, com.bytedance.sdk.openadsdk.i.cw.cw.xt, com.bytedance.sdk.openadsdk.core.tj.nd):com.bytedance.sdk.openadsdk.core.tj.n");
    }

    private static com.bytedance.sdk.openadsdk.core.ugeno.m.j j(JSONObject jSONObject, n nVar) {
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
        jVar.j(jSONObject.optString("id"));
        jVar.xt(jSONObject.optString(FileAttachment.KEY_MD5));
        jVar.cw(jSONObject.optString("url"));
        jVar.j(jSONObject.optInt(com.umeng.ccg.a.j));
        return jVar;
    }

    private static void j(n nVar, JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.tj.i iVarM125if;
        if (nVar == null || jSONObject == null) {
            return;
        }
        if ((com.bytedance.sdk.openadsdk.core.tj.ed.j(nVar) || hl.j(nVar)) && (iVarM125if = nVar.m125if()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_live_deep_link_params");
            com.bytedance.sdk.openadsdk.core.tj.uf ufVar = new com.bytedance.sdk.openadsdk.core.tj.uf();
            if (jSONObjectOptJSONObject != null) {
                ufVar.j(jSONObjectOptJSONObject.optString("reward_live_deep_link_user_id"));
                ufVar.up(jSONObjectOptJSONObject.optString("reward_live_deep_link_request_id"));
                ufVar.xt(jSONObjectOptJSONObject.optString("reward_live_deep_link_room_id"));
                ufVar.cw(jSONObjectOptJSONObject.optString("reawrd_live_short_touch_params"));
                ufVar.r(jSONObjectOptJSONObject.optString("reawrd_live_extra_pangle_scheme_params"));
                ufVar.j(jSONObjectOptJSONObject.optLong("reward_live_last_time"));
                nVar.j(ufVar);
            } else {
                Map<String, String> mapJ = com.bytedance.sdk.openadsdk.core.rn.c.j(iVarM125if.xt());
                if (mapJ == null || mapJ.size() <= 0) {
                    return;
                }
                ufVar.j(mapJ.get("user_id"));
                ufVar.up(mapJ.get("request_id"));
                ufVar.xt(mapJ.get("room_id"));
                ufVar.cw(mapJ.get("live_short_touch_params"));
                ufVar.r(mapJ.get("extra_pangle_scheme_params"));
                nVar.j(ufVar);
            }
            nVar.oq(jSONObject.optBoolean("not_valid_download_url", false));
        }
    }

    private static ff j(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return null;
        }
        ff ffVar = new ff();
        double dOptDouble = jSONObject.optDouble("splash_clickarea", 1.0d);
        ffVar.j((int) ((dOptDouble == 1.0d || dOptDouble == 2.0d) ? dOptDouble : 1.0d));
        ffVar.ae(jSONObject.optInt("splash_style_id", 0));
        ffVar.j(jSONObject.optString("splash_clicktext", ""));
        ffVar.xt(jSONObject.optInt("area_height", 50));
        ffVar.cw(jSONObject.optInt("area_width", 236));
        if (i == 2) {
            ffVar.r(jSONObject.optInt("area_blank_height", 32));
        } else {
            ffVar.r(jSONObject.optInt("area_blank_height", 82));
        }
        ffVar.up(jSONObject.optInt("half_blank_height", 56));
        ffVar.xt(jSONObject.optString("btn_background_dest_color", "#008DEA"));
        ffVar.cw(jSONObject.optString("top_splash_clicktext"));
        ffVar.j(jSONObject.optJSONObject("text_config"));
        ffVar.xt(jSONObject.optJSONObject("top_text_config"));
        ffVar.tl(jSONObject.optInt("sliding_distance", 5));
        ffVar.j(jSONObject.optJSONObject("slide_area"), i);
        ffVar.m(jSONObject.optInt("splash_load_time_optimization"));
        return ffVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int j(com.bytedance.sdk.openadsdk.core.tj.n r7, int r8) {
        /*
            java.lang.String r0 = r7.fs()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L93
            java.lang.String r0 = r7.fs()
            int r0 = r0.length()
            r1 = 1
            if (r0 > r1) goto L17
            goto L93
        L17:
            com.bytedance.sdk.openadsdk.core.tj.i r0 = r7.m125if()
            int r0 = j(r0)
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L24
            return r0
        L24:
            int r0 = j(r7)
            if (r0 == r1) goto L2b
            return r0
        L2b:
            int r2 = r7.jl()
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L54
            if (r2 == r5) goto L54
            if (r2 == r4) goto L49
            if (r2 == r3) goto L3c
            goto L61
        L3c:
            java.lang.String r2 = r7.ym()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L61
            r7 = 408(0x198, float:5.72E-43)
            return r7
        L49:
            com.bytedance.sdk.openadsdk.core.tj.up r0 = r7.by()
            int r0 = j(r0)
            if (r0 == r1) goto L61
            return r0
        L54:
            java.lang.String r2 = r7.yb()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L61
            r7 = 405(0x195, float:5.68E-43)
            return r7
        L61:
            int r2 = r7.ve()
            if (r2 == r6) goto L88
            if (r2 == r5) goto L88
            if (r2 == r4) goto L88
            if (r2 == r3) goto L81
            r3 = 15
            if (r2 == r3) goto L81
            r3 = 16
            if (r2 == r3) goto L88
            r3 = 166(0xa6, float:2.33E-43)
            if (r2 == r3) goto L7a
            goto L92
        L7a:
            int r0 = xt(r7, r8)
            if (r0 == r1) goto L92
            return r0
        L81:
            int r0 = com.bytedance.sdk.openadsdk.core.tj.ln.g(r7)
            if (r0 == r1) goto L92
            return r0
        L88:
            java.util.List r7 = r7.fp()
            int r0 = j(r7)
            if (r0 == r1) goto L92
        L92:
            return r0
        L93:
            r7 = 401(0x191, float:5.62E-43)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.j.j(com.bytedance.sdk.openadsdk.core.tj.n, int):int");
    }

    private static int j(n nVar) {
        if (!(nVar.ve() == 166 && com.bytedance.sdk.openadsdk.core.tj.ed.j(nVar)) || h.r()) {
            return 200;
        }
        com.bytedance.sdk.component.utils.vl.cw("穿山甲sdk没有集成点播/直播aar，不支持直播物料");
        return 404;
    }

    private static int j(com.bytedance.sdk.openadsdk.core.tj.i iVar) {
        if (iVar == null) {
            return 200;
        }
        if (!TextUtils.isEmpty(iVar.xt()) && !TextUtils.isEmpty(iVar.r())) {
            return (iVar.up() == 1 || iVar.up() == 2) ? 200 : 403;
        }
        if (TextUtils.isEmpty(iVar.xt())) {
            return 402;
        }
        return TTAdConstant.DEEPLINK_FALL_BACK_CODE;
    }

    private static int j(com.bytedance.sdk.openadsdk.core.tj.up upVar) {
        if (upVar == null) {
            return 406;
        }
        return TextUtils.isEmpty(upVar.xt()) ? 407 : 200;
    }

    private static int j(List<com.bytedance.sdk.openadsdk.core.tj.h> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (com.bytedance.sdk.openadsdk.core.tj.h hVar : list) {
            if (hVar == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(hVar.j())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }
}
