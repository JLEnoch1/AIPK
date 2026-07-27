package com.bytedance.sdk.openadsdk.core;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.ff;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.k;
import com.bytedance.sdk.openadsdk.core.tj.kc;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.ol;
import com.bytedance.sdk.openadsdk.core.tj.qb;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.bytedance.sdk.openadsdk.core.tj.xq;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.tj.zz;
import com.bytedance.sdk.openadsdk.core.v.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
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
    */
    public static n j(JSONObject jSONObject, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar) {
        int i;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        com.bytedance.sdk.openadsdk.core.tj.ed edVar;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        Map<String, Object> mapLg;
        String strFj;
        JSONObject jSONObjectOptJSONObject8;
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarJ;
        if (jSONObject == null) {
            return null;
        }
        if (ndVar != null && xtVar != null) {
            v.xt().cw(jSONObject.optInt("settings_open", 1));
        }
        final n nVar = new n();
        nVar.h(jSONObject.optString("s_sig_ts"));
        nVar.g(jSONObject.optLong("ad_rec_stamp", 0L));
        nVar.gq(jSONObject.optInt("interaction_type"));
        nVar.ws(jSONObject.optString("target_url"));
        nVar.jy(jSONObject.optInt("use_media_video_player", 0));
        nVar.rn(jSONObject.optInt("landing_scroll_percentage", -1));
        nVar.az(jSONObject.optString("gecko_id"));
        nVar.tl(jSONObject.optBoolean("is_from_local_cache"));
        nVar.c(jSONObject.optInt("is_from_cache_type", -1));
        nVar.ae(jSONObject.optLong("correct_action_code", -1L));
        nVar.tl(jSONObject.optLong("correct_result_code", -1L));
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("set_click_type");
            nVar.xt(jSONObjectOptJSONObject9.optDouble("cta", 2.0d));
            nVar.j(jSONObjectOptJSONObject9.optDouble("other", 2.0d));
        }
        nVar.vl(jSONObject.optInt("feed_video_finish_type"));
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("extension");
        nVar.r(jSONObjectOptJSONObject10);
        nVar.up(jSONObject.optJSONObject("overlay"));
        nVar.kt(jSONObject.optString(MediationConstant.EXTRA_ADID));
        nVar.xt(jSONObject.optInt("get_phone_num_status"));
        nVar.jy(jSONObject.optString("source"));
        nVar.a(jSONObject.optString("package_name"));
        nVar.v(jSONObject.optInt("play_bar_show_time", -200));
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(RemoteMessageConst.Notification.ICON);
        nVar.ae(jSONObject.optBoolean("screenshot", false));
        nVar.kt(jSONObject.optInt("play_bar_style", 0));
        nVar.s(jSONObject.optString("market_url", ""));
        nVar.w(jSONObject.optInt("video_adaptation", 0));
        nVar.av(jSONObject.optInt("feed_video_opentype", 0));
        nVar.i(jSONObject.optInt("feed_reward_type", -1));
        nVar.m(jSONObject.optJSONObject("session_params"));
        nVar.ae(jSONObject.optJSONObject("cache_control"));
        nVar.l(jSONObject.optString("auction_price", ""));
        nVar.nd(jSONObject.optInt("no_default_ttdsp_price", 0));
        int iOptInt = jSONObject.optInt("meta_hashcode", 0);
        nVar.up(iOptInt != 0 ? iOptInt : (int) SystemClock.elapsedRealtime());
        if (jSONObjectOptJSONObject11 != null) {
            com.bytedance.sdk.openadsdk.core.tj.h hVar = new com.bytedance.sdk.openadsdk.core.tj.h();
            hVar.j(jSONObjectOptJSONObject11.optString("url"));
            hVar.xt(jSONObjectOptJSONObject11.optInt(MediaFormat.KEY_HEIGHT));
            hVar.j(jSONObjectOptJSONObject11.optInt(MediaFormat.KEY_WIDTH));
            nVar.j(hVar);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            while (i2 < jSONArrayOptJSONArray.length()) {
                com.bytedance.sdk.openadsdk.core.tj.h hVar2 = new com.bytedance.sdk.openadsdk.core.tj.h();
                JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray.optJSONObject(i2);
                hVar2.j(jSONObjectOptJSONObject12.optString("url"));
                hVar2.xt(jSONObjectOptJSONObject12.optInt(MediaFormat.KEY_HEIGHT));
                hVar2.j(jSONObjectOptJSONObject12.optInt(MediaFormat.KEY_WIDTH));
                hVar2.j(jSONObjectOptJSONObject12.optInt("duration"));
                hVar2.j(jSONObjectOptJSONObject12.optBoolean("image_preview"));
                hVar2.xt(jSONObjectOptJSONObject12.optString("image_key"));
                nVar.xt(hVar2);
                i2++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                nVar.dj().add(jSONArrayOptJSONArray2.optString(i3));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                nVar.kk().add(jSONArrayOptJSONArray3.optString(i4));
            }
        }
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject13 != null) {
            com.bytedance.sdk.openadsdk.core.tj.g gVar = new com.bytedance.sdk.openadsdk.core.tj.g();
            gVar.j = jSONObjectOptJSONObject13.optBoolean("click_upper_content_area", true);
            gVar.xt = jSONObjectOptJSONObject13.optBoolean("click_upper_non_content_area", true);
            gVar.cw = jSONObjectOptJSONObject13.optBoolean("click_lower_content_area", true);
            gVar.r = jSONObjectOptJSONObject13.optBoolean("click_lower_non_content_area", true);
            gVar.up = jSONObjectOptJSONObject13.optBoolean("click_button_area", true);
            gVar.m = jSONObjectOptJSONObject13.optBoolean("click_video_area", true);
            nVar.j(gVar);
        }
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("adslot");
        nVar.j(jSONObjectOptJSONObject14 != null ? com.bytedance.sdk.openadsdk.core.rn.a.j(jSONObjectOptJSONObject14.toString()) : xtVar);
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.a(jSONObject.optJSONObject("extension")));
        nVar.tj(jSONObject.optInt("intercept_flag", 0));
        nVar.f(jSONObject.optInt("web_inspector", 0));
        nVar.av(jSONObject.optString("phone_num"));
        nVar.i(jSONObject.optString("title"));
        nVar.r(jSONObject.optLong("download_num"));
        nVar.w(jSONObject.optString("description"));
        nVar.mi(jSONObject.optString("button_text"));
        nVar.mi(jSONObject.optInt("ad_logo", 1));
        nVar.cw(jSONObject.optBoolean("isDirectDownload", false));
        String strOptString2 = jSONObject.optString("ext");
        nVar.tj(strOptString2);
        try {
            if (!TextUtils.isEmpty(strOptString2)) {
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                nVar.f(jSONObject2.optString("req_id"));
                nVar.m(jSONObject2.optString("req_id"));
                nVar.v(jSONObject2.optString(MediationConstant.EXTRA_ADID));
                com.bytedance.sdk.openadsdk.core.rn.oq.j(jSONObject2.optLong("global_did", -1L));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        nVar.g(jSONObject.optString("price"));
        nVar.uf(jSONObject.optInt("image_mode"));
        nVar.rh(jSONObject.optInt("orientation", 1));
        nVar.j((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        nVar.xt((float) jSONObject.optDouble("aspect_margin", 0.07000000029802322d));
        nVar.cw((float) jSONObject.optDouble("corner_radius", 0.0d));
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("app");
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("download_sdk_conf");
        nVar.j(xt(jSONObjectOptJSONObject15));
        nVar.j(m(jSONObjectOptJSONObject16));
        nVar.xt(jSONObject.optLong("parse_material_ts", System.currentTimeMillis()));
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("deep_link");
        if (jSONObjectOptJSONObject17 != null) {
            nVar.j(new com.bytedance.sdk.openadsdk.core.tj.i(jSONObjectOptJSONObject17));
        }
        nVar.j(new e(jSONObject));
        nVar.j(new hh(jSONObject, String.valueOf(com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar)), ndVar));
        nVar.j(new ol(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.kt(jSONObject));
        nVar.j(new xq(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.dislike.cw.xt(jSONObject, com.bytedance.sdk.openadsdk.core.dislike.r.j()));
        nVar.j(new rh(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.rn(jSONObject));
        nVar.j(new hl(jSONObject));
        nVar.j(new z(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.la(jSONObject));
        nVar.ed(jSONObject.optInt("count_down"));
        nVar.up(jSONObject.optLong("expiration_time"));
        nVar.uf(jSONObject.optString("_child_metas"));
        nVar.ch(jSONObject.optString("src_req_id"));
        nVar.la(jSONObject.optInt("video_encode_type", 0));
        nVar.b(jSONObject.optInt("player_type", 0));
        if (!h.r() && nVar.ly() == 1) {
            nVar.la(0);
            nVar.b(0);
        }
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject18 != null) {
            nVar.j(new com.bytedance.sdk.openadsdk.core.tj.tj(jSONObjectOptJSONObject18));
        }
        nVar.gx(jSONObject.optInt("if_both_open"));
        nVar.n(jSONObject.optInt("if_double_deeplink"));
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("app_manage");
        if (jSONObjectOptJSONObject19 != null) {
            nVar.j(up(jSONObjectOptJSONObject19));
            nVar.vl(jSONObjectOptJSONObject19.toString());
        }
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("easy_dl_dialog");
        if (jSONObjectOptJSONObject20 != null) {
            nVar.j(cw(jSONObjectOptJSONObject20));
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("easy_pl_material");
        if (jSONObjectOptJSONObject21 != null) {
            nVar.tl(jSONObjectOptJSONObject21);
            nVar.j(r(jSONObjectOptJSONObject21));
        }
        nVar.h(jSONObject.optString("lp_down_rule", "0").equals("1") ? 1 : 0);
        nVar.cw(jSONObject.optInt("micro_app_type", -1));
        String strOptString3 = jSONObject.optString("app_manage_type", "0");
        if (strOptString3.equals("1")) {
            nVar.p(1);
        } else if (strOptString3.equals("2")) {
            nVar.p(2);
        } else {
            i = 0;
            nVar.p(0);
            nVar.j(ae(jSONObject.optJSONObject("media_ext")));
            nVar.ws(jSONObject.optInt("if_block_lp", i));
            nVar.x(jSONObject.optInt("cache_sort", 1));
            nVar.ch(jSONObject.optInt("if_sp_cache", 1));
            nVar.s(jSONObject.optInt("splash_timeout_stage", 1));
            nVar.oq(jSONObject.optInt("page_render_type", 0));
            if (nVar.l() == 1 && (jSONObjectOptJSONObject8 = jSONObject.optJSONObject("ugeno")) != null) {
                jVarJ = j(jSONObjectOptJSONObject8, nVar);
                nVar.j(jVarJ);
                if (!com.bytedance.sdk.openadsdk.core.ugeno.ae.j().xt(jVarJ.j(), jVarJ.xt())) {
                    com.bytedance.sdk.openadsdk.core.v.xt.j(jVarJ, (xt.InterfaceC0367xt) null);
                }
            }
            nVar.g(jSONObject.optInt("native_lp_tpl_id"));
            nVar.xt(jSONObject.optString("native_lp_data"));
            nVar.cw(jSONObject.optString("native_lp_ugen_url"));
            nVar.r(jSONObject.optString("native_lp_ugen_md5"));
            nVar.r(jSONObject.optBoolean("native_lp_is_preload"));
            nVar.j(jSONObject.optString("download_url"));
            if (nVar.v()) {
                JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("native_lp_content");
                if (jSONObjectOptJSONObject22 != null) {
                    nVar.xt(jSONObjectOptJSONObject22);
                } else {
                    com.bytedance.sdk.openadsdk.core.v.xt.j(nVar.mi(), new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.j.1
                        @Override // com.bytedance.sdk.openadsdk.core.v.xt.j
                        public void j(int i5, String str) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.v.xt.j
                        public void j(JSONObject jSONObject3) {
                            nVar.xt(jSONObject3);
                        }
                    });
                }
            }
            nVar.qv(jSONObject.optInt("promotion_type"));
            jSONObjectOptJSONObject = jSONObject.optJSONObject("dylite_info");
            if (jSONObjectOptJSONObject != null) {
                com.bytedance.sdk.openadsdk.core.ugeno.g.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.g.j();
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("product_infos");
                if (jSONArrayOptJSONArray4 != null) {
                    jVar.j(jSONArrayOptJSONArray4);
                }
                JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject.optJSONObject("coupon");
                if (jSONObjectOptJSONObject23 != null) {
                    jVar.j(jSONObjectOptJSONObject23);
                }
                JSONObject jSONObjectOptJSONObject24 = jSONObjectOptJSONObject.optJSONObject("render_config");
                if (jSONObjectOptJSONObject24 != null) {
                    jVar.xt(jSONObjectOptJSONObject24);
                }
                JSONObject jSONObjectOptJSONObject25 = jSONObjectOptJSONObject.optJSONObject("live_room_data");
                if (jSONObjectOptJSONObject25 != null) {
                    jVar.cw(jSONObjectOptJSONObject25);
                }
                JSONObject jSONObjectOptJSONObject26 = jSONObjectOptJSONObject.optJSONObject("ec_mall_conf");
                if (jSONObjectOptJSONObject26 != null) {
                    jVar.r(jSONObjectOptJSONObject26);
                }
                nVar.j(jVar);
            }
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("splash_control");
            if (jSONObjectOptJSONObject2 != null) {
                nVar.j(j(jSONObjectOptJSONObject2, nVar.zw()));
            }
            nVar.p(jSONObject.optString("ad_info"));
            nVar.qv(jSONObject.optBoolean("close_on_dislike", false));
            nVar.la(jSONObject.optString("adx_name"));
            nVar.z(jSONObject.optInt("endcard_close_time", 0));
            nVar.hl(jSONObject.optInt("proportion_watching", 100));
            nVar.ya(jSONObject.optInt("video_skip_result", 3));
            edVar = new com.bytedance.sdk.openadsdk.core.tj.ed(jSONObject);
            nVar.j(edVar);
            if (edVar.j()) {
                if (h.r()) {
                    nVar.b(-2);
                } else {
                    nVar.b(0);
                }
            }
            nVar.j(new ln(jSONObject));
            nVar.j(new com.bytedance.sdk.openadsdk.core.tj.v(jSONObject));
            nVar.j(new com.bytedance.sdk.openadsdk.core.tj.gq(jSONObject));
            j(nVar, jSONObject);
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject("skip_control");
            if (jSONObjectOptJSONObject3 != null) {
                zz zzVar = new zz();
                zzVar.j(jSONObjectOptJSONObject3.optInt("position", 2));
                zzVar.xt(jSONObjectOptJSONObject3.optInt("left_or_right_margin", 16));
                zzVar.cw(jSONObjectOptJSONObject3.optInt("top_or_bottom_margin", 30));
                zzVar.r(jSONObjectOptJSONObject3.optInt("skip_style", 1));
                zzVar.up(jSONObjectOptJSONObject3.optInt("hide_native_skip_logo", 0));
                nVar.j(zzVar);
            }
            nVar.ol(jSONObject.optInt("shake_value", 13));
            nVar.sm(jSONObject.optInt("deep_shake_value"));
            nVar.hh(jSONObject.optInt("rotation_angle", 50));
            nVar.wq(jSONObject.optInt("dynamic_join_type", 0));
            nVar.a(jSONObject.optInt("calculation_method", 0));
            jSONObjectOptJSONObject4 = jSONObject.optJSONObject("splash_compliance_bar");
            if (jSONObjectOptJSONObject4 != null) {
                k kVar = new k();
                kVar.j(jSONObjectOptJSONObject4.optInt("show_type", 0));
                kVar.xt(jSONObjectOptJSONObject4.optInt("blank", 90));
                kVar.cw(jSONObjectOptJSONObject4.optInt("half_blank", 90));
                nVar.j(kVar);
            }
            nVar.e(jSONObject.optInt("show_poll_time", Integer.MIN_VALUE));
            nVar.oq(jSONObject.optString("adm"));
            nVar.up(jSONObject.optBoolean("is_cache"));
            nVar.ae(jSONObject.optString("log_ext"));
            nVar.up(jSONObject.optString("cache_ext"));
            strOptString = jSONObject.optString("req_id");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(nVar.la())) {
                nVar.m(strOptString);
            }
            nVar.j(jSONObject.optLong("cache_time"));
            nVar.tl(jSONObject.optString("material_key"));
            nVar.m(jSONObject.optBoolean("need_get_materials"));
            nVar.cw(jSONObject.optLong("s_send_ts"));
            nVar.j(xp.j(jSONObject.optJSONObject("wc_miniapp_info")));
            nVar.rn(jSONObject.optString("live_room_id", ""));
            nVar.q(jSONObject.optInt("ad_type", 0));
            nVar.qb(jSONObject.optInt("live_interaction_type", 1));
            nVar.qv(jSONObject.optString("ec_schema", ""));
            nVar.az(jSONObject.optInt("draw_video_playcount", 2));
            jSONObjectOptJSONObject5 = jSONObject.optJSONObject("dynamic_join_coupon_style");
            if (jSONObjectOptJSONObject5 != null) {
                com.bytedance.sdk.openadsdk.core.tj.az azVar = new com.bytedance.sdk.openadsdk.core.tj.az();
                azVar.j(jSONObjectOptJSONObject5.optInt("style_type"));
                azVar.j(jSONObjectOptJSONObject5.optString("image_url"));
                azVar.xt(jSONObjectOptJSONObject5.optInt("position"));
                azVar.j(jSONObjectOptJSONObject5.optDouble("image_height"));
                azVar.xt(jSONObjectOptJSONObject5.optString("image_gif_url"));
                azVar.xt(jSONObjectOptJSONObject5.optDouble("image_scale_rate"));
                azVar.cw(jSONObjectOptJSONObject5.optDouble("image_gif_aspect_ratio"));
                nVar.j(azVar);
            }
            nVar.wq(jSONObject.optString("ecom_live_params"));
            nVar.cw(jSONObject.optJSONObject(com.umeng.analytics.pro.f.K));
            nVar.j(com.bytedance.sdk.openadsdk.core.tj.ws.j(jSONObject.optJSONObject("coupon")));
            nVar.j(com.bytedance.sdk.openadsdk.core.tj.c.j(jSONObject.optJSONObject("live_info")));
            nVar.j(qb.j(jSONObject.optJSONObject("saas_info")));
            jSONObjectOptJSONObject6 = jSONObject.optJSONObject("video_config");
            if (jSONObjectOptJSONObject6 != null) {
                kc kcVar = new kc();
                kcVar.j(jSONObjectOptJSONObject6.optInt("video_adapter_type", 1));
                kcVar.xt(jSONObjectOptJSONObject6.optInt("video_mute_type", 1));
                nVar.j(kcVar);
            }
            jSONObjectOptJSONObject7 = jSONObject.optJSONObject("click_trigger_config");
            if (jSONObjectOptJSONObject7 != null) {
                com.bytedance.sdk.openadsdk.core.tj.vl vlVar = new com.bytedance.sdk.openadsdk.core.tj.vl();
                vlVar.j(jSONObjectOptJSONObject7.optInt("click_trigger_type"));
                vlVar.j((float) jSONObjectOptJSONObject7.optDouble("shake_start_time", 0.0d));
                vlVar.xt((float) jSONObjectOptJSONObject7.optDouble("shake_end_time", 2.147483648E9d));
                nVar.j(vlVar);
            }
            nVar.l(jSONObject.optInt("calculation_method_twist"));
            nVar.gq(jSONObject.optString("dynamic_configs"));
            nVar.xq(jSONObject.optInt("gnd_prefetch_timing"));
            nVar.ed(jSONObject.optString("gnd_prefetch_cache_key"));
            mapLg = nVar.lg();
            if (mapLg == null) {
                mapLg = new HashMap<>();
                nVar.j(mapLg);
            }
            strFj = nVar.fj();
            if (strFj != null) {
                mapLg.put("ad_token", strFj);
                r.j().xt(strFj);
            }
            if (jSONObjectOptJSONObject10 != null && jSONObjectOptJSONObject10.optInt("style_category") != 0) {
                mapLg.put("style_category", Integer.valueOf(jSONObjectOptJSONObject10.optInt("style_category")));
            }
            nVar.k(jSONObject.optInt("click_freq"));
            nVar.ff(jSONObject.optInt("if_lpua_package"));
            nVar.g(jSONObject.optJSONObject("twist_config"));
            nVar.oq(jSONObject.optJSONObject("shake_interact_conf"));
            nVar.qv(jSONObject.optJSONObject("twist_interact_conf"));
            nVar.j(com.bytedance.sdk.openadsdk.core.tj.l.j(jSONObject));
            nVar.j(jSONObject.optJSONObject("sdk_derive_info"));
            nVar.r(jSONObject.optInt("disable_video_join"));
            nVar.ae(jSONObject.optInt("disable_top_bar"));
            nVar.tl(jSONObject.optInt("disable_rtn_button"));
            nVar.j(jSONObject.optInt("web_monitor_rate", 0));
            nVar.m(jSONObject.optInt("disable_slide_return"));
            nVar.xt(jSONObject.optBoolean("disable_safe_area"));
            return nVar;
        }
        i = 0;
        nVar.j(ae(jSONObject.optJSONObject("media_ext")));
        nVar.ws(jSONObject.optInt("if_block_lp", i));
        nVar.x(jSONObject.optInt("cache_sort", 1));
        nVar.ch(jSONObject.optInt("if_sp_cache", 1));
        nVar.s(jSONObject.optInt("splash_timeout_stage", 1));
        nVar.oq(jSONObject.optInt("page_render_type", 0));
        if (nVar.l() == 1) {
            jVarJ = j(jSONObjectOptJSONObject8, nVar);
            nVar.j(jVarJ);
            if (!com.bytedance.sdk.openadsdk.core.ugeno.ae.j().xt(jVarJ.j(), jVarJ.xt())) {
            }
        }
        nVar.g(jSONObject.optInt("native_lp_tpl_id"));
        nVar.xt(jSONObject.optString("native_lp_data"));
        nVar.cw(jSONObject.optString("native_lp_ugen_url"));
        nVar.r(jSONObject.optString("native_lp_ugen_md5"));
        nVar.r(jSONObject.optBoolean("native_lp_is_preload"));
        nVar.j(jSONObject.optString("download_url"));
        if (nVar.v()) {
        }
        nVar.qv(jSONObject.optInt("promotion_type"));
        jSONObjectOptJSONObject = jSONObject.optJSONObject("dylite_info");
        if (jSONObjectOptJSONObject != null) {
        }
        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject2 != null) {
        }
        nVar.p(jSONObject.optString("ad_info"));
        nVar.qv(jSONObject.optBoolean("close_on_dislike", false));
        nVar.la(jSONObject.optString("adx_name"));
        nVar.z(jSONObject.optInt("endcard_close_time", 0));
        nVar.hl(jSONObject.optInt("proportion_watching", 100));
        nVar.ya(jSONObject.optInt("video_skip_result", 3));
        edVar = new com.bytedance.sdk.openadsdk.core.tj.ed(jSONObject);
        nVar.j(edVar);
        if (edVar.j()) {
        }
        nVar.j(new ln(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.v(jSONObject));
        nVar.j(new com.bytedance.sdk.openadsdk.core.tj.gq(jSONObject));
        j(nVar, jSONObject);
        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("skip_control");
        if (jSONObjectOptJSONObject3 != null) {
        }
        nVar.ol(jSONObject.optInt("shake_value", 13));
        nVar.sm(jSONObject.optInt("deep_shake_value"));
        nVar.hh(jSONObject.optInt("rotation_angle", 50));
        nVar.wq(jSONObject.optInt("dynamic_join_type", 0));
        nVar.a(jSONObject.optInt("calculation_method", 0));
        jSONObjectOptJSONObject4 = jSONObject.optJSONObject("splash_compliance_bar");
        if (jSONObjectOptJSONObject4 != null) {
        }
        nVar.e(jSONObject.optInt("show_poll_time", Integer.MIN_VALUE));
        nVar.oq(jSONObject.optString("adm"));
        nVar.up(jSONObject.optBoolean("is_cache"));
        nVar.ae(jSONObject.optString("log_ext"));
        nVar.up(jSONObject.optString("cache_ext"));
        strOptString = jSONObject.optString("req_id");
        if (!TextUtils.isEmpty(strOptString)) {
            nVar.m(strOptString);
        }
        nVar.j(jSONObject.optLong("cache_time"));
        nVar.tl(jSONObject.optString("material_key"));
        nVar.m(jSONObject.optBoolean("need_get_materials"));
        nVar.cw(jSONObject.optLong("s_send_ts"));
        nVar.j(xp.j(jSONObject.optJSONObject("wc_miniapp_info")));
        nVar.rn(jSONObject.optString("live_room_id", ""));
        nVar.q(jSONObject.optInt("ad_type", 0));
        nVar.qb(jSONObject.optInt("live_interaction_type", 1));
        nVar.qv(jSONObject.optString("ec_schema", ""));
        nVar.az(jSONObject.optInt("draw_video_playcount", 2));
        jSONObjectOptJSONObject5 = jSONObject.optJSONObject("dynamic_join_coupon_style");
        if (jSONObjectOptJSONObject5 != null) {
        }
        nVar.wq(jSONObject.optString("ecom_live_params"));
        nVar.cw(jSONObject.optJSONObject(com.umeng.analytics.pro.f.K));
        nVar.j(com.bytedance.sdk.openadsdk.core.tj.ws.j(jSONObject.optJSONObject("coupon")));
        nVar.j(com.bytedance.sdk.openadsdk.core.tj.c.j(jSONObject.optJSONObject("live_info")));
        nVar.j(qb.j(jSONObject.optJSONObject("saas_info")));
        jSONObjectOptJSONObject6 = jSONObject.optJSONObject("video_config");
        if (jSONObjectOptJSONObject6 != null) {
        }
        jSONObjectOptJSONObject7 = jSONObject.optJSONObject("click_trigger_config");
        if (jSONObjectOptJSONObject7 != null) {
        }
        nVar.l(jSONObject.optInt("calculation_method_twist"));
        nVar.gq(jSONObject.optString("dynamic_configs"));
        nVar.xq(jSONObject.optInt("gnd_prefetch_timing"));
        nVar.ed(jSONObject.optString("gnd_prefetch_cache_key"));
        mapLg = nVar.lg();
        if (mapLg == null) {
        }
        strFj = nVar.fj();
        if (strFj != null) {
        }
        if (jSONObjectOptJSONObject10 != null) {
            mapLg.put("style_category", Integer.valueOf(jSONObjectOptJSONObject10.optInt("style_category")));
        }
        nVar.k(jSONObject.optInt("click_freq"));
        nVar.ff(jSONObject.optInt("if_lpua_package"));
        nVar.g(jSONObject.optJSONObject("twist_config"));
        nVar.oq(jSONObject.optJSONObject("shake_interact_conf"));
        nVar.qv(jSONObject.optJSONObject("twist_interact_conf"));
        nVar.j(com.bytedance.sdk.openadsdk.core.tj.l.j(jSONObject));
        nVar.j(jSONObject.optJSONObject("sdk_derive_info"));
        nVar.r(jSONObject.optInt("disable_video_join"));
        nVar.ae(jSONObject.optInt("disable_top_bar"));
        nVar.tl(jSONObject.optInt("disable_rtn_button"));
        nVar.j(jSONObject.optInt("web_monitor_rate", 0));
        nVar.m(jSONObject.optInt("disable_slide_return"));
        nVar.xt(jSONObject.optBoolean("disable_safe_area"));
        return nVar;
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
    */
    public static int j(n nVar, int i) {
        if (TextUtils.isEmpty(nVar.fs()) || nVar.fs().length() <= 1) {
            return 401;
        }
        int iJ = j(nVar.m125if());
        if (iJ != 200) {
            return iJ;
        }
        int iJ2 = j(nVar);
        if (iJ2 != 200) {
            return iJ2;
        }
        int iJl = nVar.jl();
        if (iJl == 2 || iJl == 3) {
            if (TextUtils.isEmpty(nVar.yb())) {
                return 405;
            }
        } else if (iJl != 4) {
            if (iJl == 5 && TextUtils.isEmpty(nVar.ym())) {
                return TTAdConstant.INTERACTION_TYPE_CODE;
            }
        } else {
            iJ2 = j(nVar.by());
            if (iJ2 != 200) {
                return iJ2;
            }
        }
        int iVe = nVar.ve();
        if (iVe == 2 || iVe == 3 || iVe == 4) {
            iJ2 = j(nVar.fp());
            if (iJ2 != 200) {
            }
        } else if (iVe == 5 || iVe == 15) {
            iJ2 = ln.g(nVar);
            if (iJ2 != 200) {
                return iJ2;
            }
        } else if (iVe != 16) {
            if (iVe == 166 && (iJ2 = xt(nVar, i)) != 200) {
                return iJ2;
            }
        }
        return iJ2;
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
