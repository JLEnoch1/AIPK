package com.bytedance.msdk.up;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.mi;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static int cw;
    private static int j;
    private static int xt;

    public static void cw(com.bytedance.msdk.api.j.xt xtVar, int i) {
        r rVarXt = r.xt();
        rVarXt.j("mt_ra_c").xt(i);
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, String str, long j2, int i2, int i3, String str2) {
        com.bytedance.msdk.core.ws.cw cwVarXt;
        com.bytedance.msdk.core.oq.xt xtVarJ;
        r rVarXt = r.xt();
        rVarXt.j("media_reward_verify").j("adn_preload", Integer.valueOf((cwVar == null || !cwVar.nd()) ? 0 : 1)).j(MediationConstant.KEY_REASON, Integer.valueOf(i2)).j("play_again", Integer.valueOf(i));
        if (i3 != 0 && i3 != 20000) {
            rVarXt.xt(i3).oq(str2);
        }
        HashMap map = new HashMap();
        boolean z = j2 >= 0;
        if (cwVar != null && cwVar.dj()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        if (xtVar != null && (cwVarXt = com.bytedance.msdk.core.xt.xt()) != null && (xtVarJ = cwVarXt.j(xtVar.v(), xtVar.f(), 101)) != null) {
            map.put("reward_callback_type", Integer.valueOf(xtVarJ.nd()));
            map.put("reward_start_time", Integer.valueOf(xtVarJ.n()));
        }
        if (str != null) {
            rVarXt.j("sub_adn_name", str);
        }
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void xt(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, String str, long j2, boolean z) {
        xt(cwVar, xtVar, i, str, j2, null, z);
    }

    public static void xt(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, String str, long j2, String str2, boolean z) {
        r rVarXt = r.xt();
        rVarXt.j("media_click_listen").j("adn_preload", Integer.valueOf((cwVar == null || !cwVar.nd()) ? 0 : 1)).j("play_again", Integer.valueOf(i)).j("is_repeat", Integer.valueOf(z ? 1 : 0));
        if (str != null) {
            rVarXt.j("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            rVarXt.j("callstack_message", str2);
        }
        HashMap map = new HashMap();
        boolean z2 = j2 >= 0;
        if (cwVar != null && cwVar.dj()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
            if (z2) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void xt(final com.bytedance.msdk.api.j.xt xtVar, final int i) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.5
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, i);
            }
        });
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, String str, long j2, boolean z) {
        j(cwVar, xtVar, i, str, j2, (String) null, z);
    }

    public static void xt() {
        r rVarXt = r.xt();
        rVarXt.j("start_up");
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, (Map<String, Object>) null);
    }

    public static void j() {
        r rVarXt = r.xt();
        rVarXt.j("mediation_sdk_init");
        HashMap map = new HashMap();
        map.put("call_init_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.j));
        map.put("call_init_csj_start_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.xt));
        map.put("call_init_csj_end_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.cw));
        map.put("call_init_csj_duration", Long.valueOf(com.bytedance.sdk.gromore.init.up.xt - com.bytedance.sdk.gromore.init.up.j));
        map.put("init_csj_duration", Long.valueOf(com.bytedance.sdk.gromore.init.up.cw - com.bytedance.sdk.gromore.init.up.xt));
        map.put("call_init_gromore_start_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.r));
        map.put("call_init_gromore_end_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.up));
        map.put("call_init_gromore_duration", Long.valueOf(com.bytedance.sdk.gromore.init.up.r - com.bytedance.sdk.gromore.init.up.j));
        map.put("init_gromore_duration", Long.valueOf(com.bytedance.sdk.gromore.init.up.up - com.bytedance.sdk.gromore.init.up.r));
        map.put("init_total_duration", Long.valueOf(com.bytedance.sdk.gromore.init.up.up - com.bytedance.sdk.gromore.init.up.j));
        try {
            j(rVarXt, (com.bytedance.msdk.api.j.xt) null, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
            cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static void xt(long j2) {
        r rVarXt = r.xt();
        rVarXt.j("sdk_backstage").j(j2);
        HashMap map = new HashMap();
        if (com.bytedance.msdk.ae.xt.j.j().qv()) {
            if (com.bytedance.msdk.ae.xt.j.j().tl() > 0) {
                com.bytedance.msdk.ae.xt.j.j().j(j.cw);
                map.put("call_init_method_duration", Long.valueOf(com.bytedance.msdk.ae.xt.j.j().tl()));
            }
        } else if (com.bytedance.msdk.ae.xt.j.j().vl()) {
            map.put("call_init_method_duration", Long.valueOf(com.bytedance.msdk.ae.xt.j.j().tl()));
        }
        map.put("v3", l.ae("v3"));
        map.put("v1", l.ae("v1"));
        map.put("v2Enc_config", l.ae("v2Enc_config"));
        map.put("v4Enc_config", l.ae("v4Enc_config"));
        map.put("v2Enc_exchange", l.ae("v2Enc_exchange"));
        map.put("v4Enc_exchange", l.ae("v4Enc_exchange"));
        map.put("v2Enc_reward", l.ae("v2Enc_reward"));
        map.put("v4Enc_reward", l.ae("v4Enc_reward"));
        map.put("enable_label_return", Integer.valueOf(com.bytedance.msdk.core.xt.xt().uf() ? 1 : 0));
        map.put("if_labelapi_call", Integer.valueOf(com.bytedance.msdk.core.j.qv().j() ? 1 : 0));
        map.put("adn_init_duration", com.bytedance.msdk.m.xt.up.xt());
        com.bytedance.msdk.core.j.j.up.j(map);
        JSONArray jSONArrayR = l.r();
        if (jSONArrayR != null) {
            jSONArrayR.length();
            map.put("sp_v3_bug", jSONArrayR);
        }
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, String str, long j2, String str2, boolean z) {
        r rVarXt = r.xt();
        rVarXt.j("media_show_listen").j("adn_preload", Integer.valueOf((cwVar == null || !cwVar.nd()) ? 0 : 1)).j("play_again", Integer.valueOf(i)).j("is_repeat", Integer.valueOf(z ? 1 : 0));
        if (str != null) {
            rVarXt.j("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            rVarXt.j("callstack_message", str2);
        }
        HashMap map = new HashMap();
        map.put("enable_label_return", Integer.valueOf(com.bytedance.msdk.core.xt.xt().uf() ? 1 : 0));
        map.put("if_labelapi_call", Integer.valueOf(com.bytedance.msdk.core.j.qv().j() ? 1 : 0));
        com.bytedance.msdk.core.xt.cw.j(cwVar, xtVar, map);
        boolean z2 = j2 >= 0;
        if (cwVar != null && cwVar.dj()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
            if (z2) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void xt(com.bytedance.msdk.api.j.xt xtVar) {
        r rVarXt = r.xt();
        rVarXt.j("mt_ra_cc");
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, String str) {
        r rVarXt = r.xt();
        rVarXt.j("media_show_dislike").oq(str);
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, boolean z, int i) {
        j(cwVar, xtVar, z, i, (Map<String, Object>) null);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, boolean z, int i, Map<String, Object> map) {
        r rVarXt = r.xt();
        rVarXt.j("media_show").j("adn_preload", Integer.valueOf((cwVar == null || !cwVar.nd()) ? 0 : 1)).j("play_again", Integer.valueOf(i)).j("is_repeat", Integer.valueOf(z ? 1 : 0));
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map2);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map2);
    }

    public static void j(List<com.bytedance.msdk.xt.cw> list, List<com.bytedance.msdk.xt.cw> list2, List<com.bytedance.msdk.xt.cw> list3, com.bytedance.msdk.api.j.xt xtVar, int i) {
        boolean zWq;
        ArrayList<com.bytedance.msdk.xt.cw> arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && list2.size() > 0) {
            arrayList.addAll(list2);
        }
        if (list3 != null && list3.size() > 0) {
            arrayList.addAll(list3);
        }
        int i2 = 0;
        com.bytedance.msdk.xt.cw cwVar = arrayList.size() > 0 ? (com.bytedance.msdk.xt.cw) arrayList.get(0) : null;
        r rVarXt = r.xt();
        rVarXt.j("media_show_is_ready");
        if (i == 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                loop0: while (true) {
                    zWq = false;
                    for (com.bytedance.msdk.xt.cw cwVar2 : arrayList) {
                        if (cwVar2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("adn", cwVar2.ff());
                            jSONObject.put("type", com.bytedance.msdk.xt.j.j(cwVar2.om(), cwVar2.rh()));
                            jSONObject.put("adnSlotId", cwVar2.qa());
                            jSONObject.put("loadSort", cwVar2.wi());
                            jSONObject.put("showSort", cwVar2.d());
                            if (xtVar != null) {
                                jSONObject.put("isReady", cwVar2.wq(xtVar.v()) ? 1 : 0);
                            }
                            jSONObject.put("hasShown", cwVar2.qb() ? 1 : 0);
                            if (cwVar2.lx()) {
                                jSONObject.put("is_video_cache_success", cwVar2.fp() ? 1 : 0);
                            }
                            jSONObject.put("mediationrit_req_type", cwVar2.tl(xtVar != null ? xtVar.j() : null));
                            jSONObject.put("mediationrit_req_type_src", cwVar2.g(xtVar != null ? xtVar.j() : null));
                            jSONArray.put(jSONObject);
                            if (!zWq && xtVar != null) {
                                if (xtVar.f() == 5) {
                                    zWq = cwVar2.wq(xtVar.v());
                                } else if (!cwVar2.wq(xtVar.v()) || cwVar2.qb()) {
                                    break;
                                } else {
                                    zWq = true;
                                }
                            }
                        }
                    }
                }
                if (!zWq) {
                    i2 = -1;
                }
                rVarXt.xt(i2);
                rVarXt.oq(jSONArray.toString());
            } catch (JSONException e) {
                vl.j(e);
            }
        } else {
            rVarXt.xt(2);
            rVarXt.oq(com.bytedance.msdk.api.j.j(i));
        }
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.api.j.xt xtVar, int i) {
        com.bytedance.msdk.xt.cw cwVar = (list == null || list.size() <= 0) ? null : list.get(0);
        r rVarXt = r.xt();
        rVarXt.j("media_show_fail");
        if (i == 0) {
            rVarXt.xt(40052);
            if (cwVar != null) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.msdk.xt.cw cwVar2 : list) {
                        if (cwVar2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("adn", cwVar2.ff());
                            jSONObject.put("type", com.bytedance.msdk.xt.j.j(cwVar2.om(), cwVar2.rh()));
                            jSONObject.put("adnSlotId", cwVar2.qa());
                            jSONObject.put("loadSort", cwVar2.wi());
                            jSONObject.put("showSort", cwVar2.d());
                            int i2 = 1;
                            if (xtVar != null) {
                                jSONObject.put("isReady", cwVar2.wq(xtVar.v()) ? 1 : 0);
                            }
                            if (!cwVar2.qb()) {
                                i2 = 0;
                            }
                            jSONObject.put("hasShown", i2);
                            jSONArray.put(jSONObject);
                        }
                    }
                    rVarXt.oq(jSONArray.toString());
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        } else {
            rVarXt.xt(i);
            rVarXt.oq(com.bytedance.msdk.api.j.j(i));
        }
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        rVarXt.j("is_video_cache_success", 0);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, int i) {
        r rVarXt = r.xt();
        rVarXt.j("media_carousel_fail").xt(i).oq(com.bytedance.msdk.api.j.j(i));
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        rVarXt.j("is_video_cache_success", 0);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(final int i, final int i2, final long j2, final String str, final String str2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.1
            @Override // java.lang.Runnable
            public void run() {
                rVarCw.j("rit_map_query").setResult(i2).j(j2).up(i);
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(str)) {
                    rVarCw.tl(str);
                    map.put("origin_rit", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    rVarCw.xt(str2);
                    map.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
                }
                cw.j(com.bytedance.msdk.core.xt.getContext(), rVarCw, map);
            }
        });
    }

    public static void j(final com.bytedance.msdk.core.oq.oq oqVar, final com.bytedance.msdk.api.j.xt xtVar, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final com.bytedance.msdk.api.j jVar, final long j2, final boolean z2, final boolean z3) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.12
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, oqVar, xtVar, str, z, i, i2, i3, i4, jVar, j2, z2, z3, null);
            }
        });
    }

    public static void j(final com.bytedance.msdk.core.oq.oq oqVar, final com.bytedance.msdk.api.j.xt xtVar, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final com.bytedance.msdk.api.j jVar, final long j2, final boolean z2, final boolean z3, final String str2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.16
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, oqVar, xtVar, str, z, i, i2, i3, i4, jVar, j2, z2, z3, str2);
            }
        });
    }

    public static void j(com.bytedance.msdk.core.oq.oq oqVar, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.xt.cw cwVar, int i, String str) {
        r rVarXt = r.xt();
        r rVarJ = rVarXt.j("bidding_info_invalid").xt(i).oq(str).j("ad_count", Integer.valueOf(xtVar != null ? xtVar.a() : 0));
        com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt());
        rVarJ.j("grouping_params", com.bytedance.msdk.core.ws.xt.xt()).j("log_source", 2);
        HashMap map = new HashMap();
        j(rVarXt, xtVar, oqVar, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final int i, final String str, final long j2, final com.bytedance.msdk.api.j.xt xtVar, final int i2, final int i3, final int i4, final String str2, final long j3, final long j4) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.17
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, cwVar, i, str, j2, xtVar, i2, i3, i4, str2, j3, j4);
            }
        });
    }

    public static void j(final com.bytedance.msdk.api.j jVar, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.oq.oq oqVar, final int i, final int i2, final int i3, final String str, final long j2, final String str2, final String str3, final String str4, final long j3) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.18
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, jVar, xtVar, oqVar, i, i2, i3, str, j2, str2, str3, str4, j3);
            }
        });
    }

    public static void j(com.bytedance.msdk.api.j jVar, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.oq oqVar, int i, int i2, int i3, String str, long j2) {
        r rVarXt = r.xt();
        rVarXt.j("bidding_adm_load_fail").j(j2).m(str).xt(jVar != null ? jVar.cw : -1).oq(jVar != null ? jVar.r : "unknown error").j("adn_count", Integer.valueOf(i)).j("adn_preload", 0).j("mediationrit_req_type", Integer.valueOf(i2)).j("mediationrit_req_type_src", Integer.valueOf(i3));
        if (jVar instanceof com.bytedance.msdk.api.xt.j) {
            rVarXt.ws = jVar.j;
            rVarXt.qv = jVar.xt;
        }
        HashMap map = new HashMap();
        j(rVarXt, xtVar, oqVar, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(@Nullable final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.api.j jVar, final String str) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.19
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, jVar, str);
            }
        });
    }

    public static void j(final com.bytedance.msdk.core.oq.oq oqVar, final com.bytedance.msdk.api.j.xt xtVar, final int i, final int i2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.20
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, oqVar, xtVar, i, i2);
            }
        });
    }

    public static void j(final com.bytedance.msdk.api.j.xt xtVar, final String str, final boolean z, final String str2, final int i, final Map<String, Object> map) {
        if (xtVar != null) {
            com.bytedance.sdk.gromore.xt.j.j().j(xtVar.j(), j.cw);
        }
        final r rVarCw = r.cw();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.21
            @Override // java.lang.Runnable
            public void run() {
                rVarCw.j(System.currentTimeMillis() - jCurrentTimeMillis);
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, str, z, str2, i, map);
            }
        });
    }

    public static void j(Map<String, Object> map, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.xt.cw cwVar, final long j2, final int i, final int i2, final int i3, final String str, final int i4, final int i5, final com.bytedance.msdk.core.oq.xt xtVar2) {
        final JSONObject jSONObject;
        int i6;
        final r rVarCw = r.cw();
        if (map != null) {
            int iIntValue = map.get("group_type") instanceof Integer ? ((Integer) map.get("group_type")).intValue() : 0;
            double dDoubleValue = map.get(MediationConstant.KEY_ECPM) instanceof Double ? ((Double) map.get(MediationConstant.KEY_ECPM)).doubleValue() : 0.0d;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("price_from", map.get("price_from"));
                jSONObject2.put("grout_type", iIntValue);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("target_ecpm_origin", dDoubleValue);
                jSONObject3.put("target_ecpm_upper", map.get("upper_cpm_x"));
                jSONObject2.put("price", jSONObject3);
                if (map.get("price_source") != null) {
                    jSONObject2.put("price_source", map.get("price_source"));
                }
                int iIntValue2 = map.get("rule_in_use") instanceof Integer ? ((Integer) map.get("rule_in_use")).intValue() : 0;
                boolean zBooleanValue = map.get("has_serverBidding") instanceof Boolean ? ((Boolean) map.get("has_serverBidding")).booleanValue() : false;
                if (iIntValue != 3 && iIntValue != 4) {
                    i6 = 0;
                } else if (!zBooleanValue) {
                    i6 = 1;
                } else if (dDoubleValue == 0.0d) {
                    i6 = 2;
                } else if (iIntValue2 == 0) {
                    i6 = 5;
                } else {
                    i6 = (iIntValue != 4 || (map.get("serverBidding_timeout") instanceof Boolean ? ((Boolean) map.get("serverBidding_timeout")).booleanValue() : false)) ? 4 : 3;
                }
                jSONObject2.put("pos_state", i6);
                jSONObject2.put("rule_id", map.get("rule_id"));
                jSONObject2.put("rule_inuse", iIntValue2);
            } catch (JSONException unused) {
            }
            jSONObject = jSONObject2;
        } else {
            jSONObject = null;
        }
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.22
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, cwVar, j2, i, i2, i3, str, i4, i5, xtVar2, jSONObject);
            }
        });
    }

    public static void j(final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.xt.cw cwVar, final long j2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, cwVar, j2);
            }
        });
    }

    public static void j(final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.core.oq.oq oqVar) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, cwVar, oqVar);
            }
        });
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.oq.xt xtVar2, final long j2, final String str, final boolean z, final int i, final boolean z2, final boolean z3) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, cwVar, xtVar, xtVar2, j2, str, z, i, z2, z3);
            }
        });
    }

    public static void j(final boolean z) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.6
            @Override // java.lang.Runnable
            public void run() {
                rVarCw.j("get_config_start").j(MediationConstant.KEY_REASON, Integer.valueOf(z ? com.bytedance.msdk.ae.j.j().up("is_config_from_assert") ? 2 : 1 : 0));
                cw.j(com.bytedance.msdk.core.xt.getContext(), rVarCw, (Map<String, Object>) null);
            }
        });
    }

    public static void j(long j2) {
        String str;
        r rVarXt = r.xt();
        rVarXt.j("sdk_init").cw(j2);
        l lVarM = com.bytedance.msdk.ae.j.m();
        boolean zUp = lVarM.up("check_unity3d");
        long jR = lVarM.r("check_unity3d_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zUp && jCurrentTimeMillis - jR > 2592000000L) {
            try {
                Class.forName("com.unity3d.player.UnityPlayer");
                str = "unity_pure";
                try {
                    Class.forName("com.bytedance.android.NativeAdManager");
                    str = MediationConstant.ADN_UNITY;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str = null;
            }
            if (str != null) {
                rVarXt.j("develop_type", str);
            }
            lVarM.j("check_unity3d", true);
            lVarM.j("check_unity3d_time", jCurrentTimeMillis);
        }
        HashMap map = new HashMap();
        int iR = com.bytedance.msdk.ae.xt.j.j().r();
        if (iR > 0) {
            com.bytedance.msdk.ae.xt.j.j().up();
            map.put("discard_num", Integer.valueOf(iR));
        }
        map.put("csj_plugin_version", com.bytedance.msdk.m.cw.cw());
        JSONObject jSONObjectUp = l.up();
        if (jSONObjectUp != null) {
            map.put("init_time", jSONObjectUp);
        }
        l.j(map);
        l.xt(map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.7
            @Override // java.lang.Runnable
            public void run() {
                rVarCw.j("callstack_dynamic");
                rVarCw.j("callstack_message", str);
                rVarCw.j("callstack_report_time", 1);
                cw.j(com.bytedance.msdk.core.xt.getContext(), rVarCw, (Map<String, Object>) null);
            }
        });
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.api.j.xt xtVar, final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.8
            @Override // java.lang.Runnable
            public void run() {
                rVarCw.j("callstack_static").j("callstack_message", str).j("callstack_report_time", Integer.valueOf(i));
                HashMap map = new HashMap();
                m.j(rVarCw, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
                cw.j(com.bytedance.msdk.core.xt.getContext(), rVarCw, map);
            }
        });
    }

    public static void j(long j2, int i, int i2, long j3, JSONObject jSONObject, Map<String, Object> map) {
        r rVarXt = r.xt();
        rVarXt.j("sdk_init_end");
        rVarXt.j(j2);
        rVarXt.cw(j3);
        rVarXt.j("adn_count", Integer.valueOf(i));
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        map2.put("is_from_local_config", Integer.valueOf(i2));
        map2.put("adapter_version_list", com.bytedance.msdk.tl.ae.j());
        if (jSONObject != null) {
            map2.put("local_init_time", jSONObject);
        }
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map2);
    }

    public static void j(int i, int i2, long j2, boolean z, boolean z2, JSONObject jSONObject, long j3, JSONObject jSONObject2) {
        r rVarXt = r.xt();
        boolean zUp = com.bytedance.msdk.ae.j.j().up("is_config_from_assert");
        if (i != 1) {
            i = (z || (i == 0 && zUp)) ? 2 : 0;
        }
        rVarXt.setResult(i).j(j2).j("get_config_final").m(i2).xt(i2).j("transparent_params", com.bytedance.msdk.core.xt.xt().g());
        HashMap map = new HashMap();
        com.bytedance.msdk.core.g.r.j(z2, rVarXt, jSONObject, map);
        if (jSONObject2 != null) {
            map.put("cfg_handle_time", jSONObject2);
        }
        map.put("config_size", Long.valueOf(j3));
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(final com.bytedance.msdk.api.j.xt xtVar, final JSONObject jSONObject) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.9
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, jSONObject);
            }
        });
    }

    public static void j(final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.r.xt xtVar2, final int i) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.10
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, xtVar, xtVar2, i);
            }
        });
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.api.j.xt xtVar, final List<com.bytedance.msdk.xt.cw> list, final List<com.bytedance.msdk.xt.cw> list2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.11
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, cwVar, xtVar, list, list2);
            }
        });
    }

    public static void j(final com.bytedance.msdk.core.oq.oq oqVar, final com.bytedance.msdk.api.j.xt xtVar, final String str) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.13
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, oqVar, xtVar, str);
            }
        });
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.oq.oq oqVar, final long j2) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.14
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, cwVar, xtVar, oqVar, j2);
            }
        });
    }

    public static void j(final com.bytedance.msdk.xt.cw cwVar, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.oq.oq oqVar) {
        final r rVarCw = r.cw();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.up.m.15
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.up.cw.j.j().j(rVarCw, cwVar, xtVar, oqVar);
            }
        });
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, String str) {
        r rVarXt = r.xt();
        rVarXt.j("cache_cannot_use").j("cache_invalid_info", str);
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.xt.cw cwVar, String str) {
        r rVarXt = r.xt();
        rVarXt.j("rit_cache_cannot_use").j("cache_invalid_info", str);
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        rVarXt.j("mediationrit_req_type", 2);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar) {
        r rVarXt = r.xt();
        rVarXt.j("media_will_show");
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.j jVar, int i, int i2, String str, long j2) {
        j(cwVar, xtVar, jVar, i, i2, str, j2, (String) null);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.j jVar, int i, int i2, String str, long j2, String str2) {
        r rVarXt = r.xt();
        rVarXt.setResult(i).xt(jVar != null ? jVar.cw : 0).oq(jVar != null ? jVar.r : null).j("media_show_fail_listen").j("play_again", Integer.valueOf(i2));
        if (str != null) {
            rVarXt.j("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            rVarXt.j("callstack_message", str2);
        }
        HashMap map = new HashMap();
        boolean z = j2 >= 0;
        if (cwVar != null && cwVar.dj()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, int i, int i2, int i3, String str) {
        r rVarXt = r.xt();
        rVarXt.setResult(i2).j("media_show_after").j("play_again", Integer.valueOf(i3)).j(MediationConstant.KEY_REASON, Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            rVarXt.j("callstack_message", str);
        }
        HashMap map = new HashMap();
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(String str, com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.oq oqVar, com.bytedance.msdk.api.j jVar) {
        r rVarXt = r.xt();
        r rVarOq = rVarXt.xt(jVar != null ? jVar.j : 0).oq(jVar != null ? jVar.xt : null);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        rVarOq.up(str).j("custom_adn_init_fail");
        HashMap map = new HashMap();
        j(rVarXt, xtVar, oqVar, cwVar, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, int i, int i2) {
        r rVarXt = r.xt();
        rVarXt.j("mt_ra_s").xt(i);
        HashMap map = new HashMap();
        map.put("pre_req", Integer.valueOf(i2));
        j(rVarXt, xtVar, (com.bytedance.msdk.core.oq.oq) null, (com.bytedance.msdk.xt.cw) null, map);
        cw.j(com.bytedance.msdk.core.xt.getContext(), rVarXt, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.Object>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(com.bytedance.msdk.up.r r16, com.bytedance.msdk.api.j.xt r17, com.bytedance.msdk.core.oq.oq r18, com.bytedance.msdk.xt.cw r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instruction units count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.up.m.j(com.bytedance.msdk.up.r, com.bytedance.msdk.api.j.xt, com.bytedance.msdk.core.oq.oq, com.bytedance.msdk.xt.cw, java.util.Map):void");
    }
}
