package com.bytedance.msdk.up.cw;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media2.session.SessionCommand;
import com.bytedance.msdk.api.j.xt;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.m.cw;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.p;
import com.bytedance.msdk.up.m;
import com.bytedance.msdk.up.r;
import com.bytedance.msdk.up.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    private static void xt(r rVar) {
        rVar.j("block_pacing", "-1");
        rVar.j("rit_adn_show_rule_id", "-1");
        rVar.j("block_show_count", "-1");
    }

    public void j(r rVar, xt xtVar, String str, boolean z, String str2, int i, Map<String, Object> map) {
        String strJ;
        if (i > 0) {
            strJ = com.bytedance.msdk.api.j.j(i);
        } else {
            strJ = "";
            i = 0;
        }
        rVar.j("mediation_request").j("server_bidding_extra", str2).j("mediation_req_type", Integer.valueOf(i != 0 ? z ? 2 : 3 : !z ? 1 : 0)).j("ad_count", Integer.valueOf(xtVar != null ? xtVar.a() : 0)).xt(i).oq(strJ);
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        if (xtVar != null && xtVar.cw() == 5) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("parallel_num", com.bytedance.msdk.core.up.xt.r.j().cw());
                jSONObject.put("interval", com.bytedance.msdk.core.up.xt.r.j().r());
                jSONObject.put("primerit_list", com.bytedance.msdk.core.up.xt.r.j().xt());
                map2.put("preload_info", jSONObject);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        if (xtVar != null && xtVar.f() == 3 && (com.bytedance.msdk.ae.xt.j.j().qv() || com.bytedance.msdk.ae.xt.j.j().vl())) {
            map2.put("init_splash_request_duration", Long.valueOf(com.bytedance.msdk.ae.xt.j.j().g()));
        }
        map2.put("csj_plugin_version", cw.cw());
        m.j(rVar, xtVar, (oq) null, (com.bytedance.msdk.xt.cw) null, map2);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map2);
    }

    public void j(r rVar, com.bytedance.msdk.xt.cw cwVar, xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2, long j2, String str, boolean z, int i, boolean z2, boolean z3) {
        rVar.j("mediation_fill").j(j2).j("server_bidding_extra", str).j("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).j("ad_count", Integer.valueOf(i)).xt(0).oq("");
        HashMap map = new HashMap();
        if (xtVar != null && xtVar.f() == 3) {
            if (com.bytedance.msdk.ae.xt.j.j().qv()) {
                com.bytedance.msdk.ae.xt.j.j().j(com.bytedance.msdk.up.j.cw);
                map.put("init_splash_fill_duration", Long.valueOf(com.bytedance.msdk.ae.xt.j.j().oq()));
            } else if (com.bytedance.msdk.ae.xt.j.j().vl()) {
                map.put("init_splash_fill_duration", Long.valueOf(com.bytedance.msdk.ae.xt.j.j().oq()));
            }
        }
        m.j(rVar, xtVar, (oq) null, cwVar, map);
        map.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        map.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, xt xtVar, com.bytedance.msdk.xt.cw cwVar, long j2, int i, int i2, int i3, String str, int i4, int i5, com.bytedance.msdk.core.oq.xt xtVar2, JSONObject jSONObject) {
        JSONObject jSONObjectOq;
        rVar.j("mediation_request_end").j(j2).j("ad_count", Integer.valueOf(i4)).j(MediationConstant.KEY_REASON, Integer.valueOf(i5)).xt(i3);
        HashMap map = new HashMap();
        m.j(rVar, xtVar, (oq) null, cwVar, map);
        map.put("requested_adn_count", Integer.valueOf(i));
        map.put("requested_level_count", Integer.valueOf(i2));
        if (jSONObject != null) {
            map.put("auto_detail", jSONObject);
        }
        if (xtVar2 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("layer_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(xtVar2.xt())));
                jSONObject2.putOpt("req_interval", Long.valueOf(xtVar2.r()));
                jSONObject2.putOpt("total_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(xtVar2.cw())));
                map.put("preload_req", jSONObject2);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        if (xtVar != null && (jSONObjectOq = xtVar.oq()) != null) {
            map.put("behavior", jSONObjectOq);
        }
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, @Nullable xt xtVar, com.bytedance.msdk.api.j jVar, String str) {
        JSONObject jSONObjectOq;
        rVar.j("total_load_fail").j("server_bidding_extra", str);
        int i = jVar.j;
        if (i == 10003) {
            rVar.xt(SessionCommand.COMMAND_CODE_PLAYER_SET_SHUFFLE_MODE).oq("延长瀑布流总超时时长或者缩短层超时并添加兜底代码位");
            j(rVar);
        } else if (i == 810085) {
            rVar.xt(i).oq(jVar.xt);
            j(rVar);
        } else if (jVar instanceof com.bytedance.msdk.api.xt.cw) {
            com.bytedance.msdk.api.xt.cw cwVar = (com.bytedance.msdk.api.xt.cw) jVar;
            rVar.xt(i).oq(jVar.xt);
            rVar.j("block_pacing", cwVar.j());
            rVar.j("waterfall_show_rule_id", cwVar.xt());
        } else if (jVar instanceof com.bytedance.msdk.api.xt.xt) {
            com.bytedance.msdk.api.xt.xt xtVar2 = (com.bytedance.msdk.api.xt.xt) jVar;
            rVar.xt(i).oq(jVar.xt);
            rVar.j("block_show_count", xtVar2.j());
            rVar.j("waterfall_show_rule_id", xtVar2.xt());
        } else if (jVar instanceof com.bytedance.msdk.api.xt.j) {
            rVar.xt(i).oq(jVar.xt);
            j(rVar);
        } else {
            rVar.xt(10086).oq("Ad load fail all loadsorts! ");
            j(rVar);
        }
        HashMap map = new HashMap();
        if (xtVar != null && (jSONObjectOq = xtVar.oq()) != null) {
            map.put("behavior", jSONObjectOq);
        }
        rVar.j("ad_count", Integer.valueOf(xtVar != null ? xtVar.a() : 0));
        m.j(rVar, xtVar, (oq) null, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, oq oqVar, xt xtVar, String str, boolean z, int i, int i2, int i3, int i4, com.bytedance.msdk.api.j jVar, long j2, boolean z2, boolean z3, String str2) {
        int iJ;
        if ((jVar instanceof com.bytedance.msdk.api.xt.cw) || (jVar instanceof com.bytedance.msdk.api.xt.xt) || (jVar instanceof com.bytedance.msdk.api.xt.j)) {
            rVar.xt(jVar.j).oq(jVar.xt);
        }
        rVar.j("media_request").m(str).j("ad_count", Integer.valueOf(xtVar != null ? xtVar.a() : 0)).j("adn_count", Integer.valueOf(i2)).j("mediationrit_req_type", Integer.valueOf(i3)).j("mediationrit_req_type_src", Integer.valueOf(i4)).j("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).j("media_req_type", Integer.valueOf(i));
        HashMap map = new HashMap();
        map.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        map.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        if (xtVar != null && xtVar.sm() && !TextUtils.isEmpty(str2)) {
            map.put("origin_link_id", str2);
        }
        if (xtVar != null && xtVar.n() != null && oqVar != null && MediationConstant.ADN_PANGLE.equals(oqVar.az()) && oqVar.jy() == 5 && (iJ = xtVar.n().j()) == 1) {
            map.put("support_render_control", Integer.valueOf(iJ));
        }
        if (j2 != -1) {
            map.put(f.p, Long.valueOf(SystemClock.elapsedRealtime() - j2));
        }
        m.j(rVar, xtVar, oqVar, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, com.bytedance.msdk.xt.cw cwVar, int i, String str, long j2, xt xtVar, int i2, int i3, int i4, String str2, long j3, long j4) {
        rVar.j("media_fill").j(j2).xt(i).oq(str).j("adn_count", Integer.valueOf(i2)).j("adn_preload", Integer.valueOf((cwVar == null || !cwVar.nd()) ? 0 : 1)).j("ad_count", Integer.valueOf(i3));
        rVar.j("fill_type", Integer.valueOf(i4));
        if (str2 != null) {
            rVar.j("sub_adn_name", str2);
        }
        HashMap map = new HashMap();
        boolean z = j3 >= 0;
        if (cwVar != null && cwVar.dj()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j3));
            }
        }
        if (j4 != -1) {
            map.put(f.q, Long.valueOf(j4));
        }
        if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff()) && cwVar.om() == 5 && cwVar.ch() == 1) {
            map.put("if_to_express", Integer.valueOf(cwVar.ch()));
        }
        if (com.bytedance.msdk.core.xt.xt().hh() && cwVar != null && 5 == cwVar.om()) {
            rVar.j("ex_info", tl.j().j(cwVar));
        }
        m.j(rVar, xtVar, (oq) null, cwVar, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, com.bytedance.msdk.api.j jVar, xt xtVar, oq oqVar, int i, int i2, int i3, String str, long j2, String str2, String str3, String str4, long j3) {
        if (jVar instanceof com.bytedance.msdk.api.xt.cw) {
            com.bytedance.msdk.api.xt.cw cwVar = (com.bytedance.msdk.api.xt.cw) jVar;
            rVar.xt(jVar.j).oq(jVar.xt);
            rVar.j("block_pacing", cwVar.j());
            rVar.j("adn_rit_show_rule_id", cwVar.xt());
        } else if (jVar instanceof com.bytedance.msdk.api.xt.xt) {
            com.bytedance.msdk.api.xt.xt xtVar2 = (com.bytedance.msdk.api.xt.xt) jVar;
            rVar.xt(jVar.j).oq(jVar.xt);
            rVar.j("block_show_count", xtVar2.j());
            rVar.j("adn_rit_show_rule_id", xtVar2.xt());
        } else if (jVar instanceof com.bytedance.msdk.api.xt.j) {
            rVar.xt(jVar.j);
            rVar.oq(jVar.xt);
            xt(rVar);
        } else {
            rVar.xt(jVar != null ? jVar.cw : -1).oq(jVar != null ? jVar.r : "unknown error");
            xt(rVar);
        }
        rVar.j("media_fill_fail").j(j2).m(str).j("adn_count", Integer.valueOf(i)).j("adn_preload", 0).j("mediationrit_req_type", Integer.valueOf(i2)).j("mediationrit_req_type_src", Integer.valueOf(i3));
        HashMap map = new HashMap();
        boolean z = j3 >= 0;
        if (oqVar != null && oqVar.c()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(mi.cw()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j3));
            }
        }
        m.j(rVar, xtVar, oqVar, (com.bytedance.msdk.xt.cw) null, map);
        if (!TextUtils.isEmpty(str2)) {
            rVar.g(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            rVar.j("level_tag", str3);
        }
        if (str4 != null) {
            rVar.j("sub_adn_name", str4);
        }
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, oq oqVar, xt xtVar, int i, int i2) {
        rVar.j("adapter_request_fail").j(0L).m((String) null).xt(-99999).oq("adapter create fail !").j("mediationrit_req_type", Integer.valueOf(i)).j("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap map = new HashMap();
        m.j(rVar, xtVar, oqVar, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, xt xtVar, int i) {
        rVar.j("get_config_error").xt(i);
        HashMap map = new HashMap();
        m.j(rVar, xtVar, (oq) null, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, com.bytedance.msdk.xt.cw cwVar, xt xtVar, List<com.bytedance.msdk.xt.cw> list, List<com.bytedance.msdk.xt.cw> list2) {
        Iterator<com.bytedance.msdk.xt.cw> it;
        HashMap map;
        Iterator<com.bytedance.msdk.xt.cw> it2;
        rVar.j("bidding_win_event");
        HashMap map2 = new HashMap();
        m.j(rVar, xtVar, (oq) null, cwVar, map2);
        JSONArray jSONArray = new JSONArray();
        if (!p.j(list)) {
            Iterator<com.bytedance.msdk.xt.cw> it3 = list.iterator();
            while (it3.hasNext()) {
                com.bytedance.msdk.xt.cw next = it3.next();
                if (next != null) {
                    it2 = it3;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        map = map2;
                        try {
                            jSONObject.putOpt("mediation_rit", next.qa());
                            jSONObject.putOpt(MediationConstant.EXTRA_ADN_NAME, next.ff());
                            jSONObject.putOpt("load_sort", Integer.valueOf(next.wi()));
                            jSONObject.putOpt("show_sort", Integer.valueOf(next.d()));
                            jSONObject.putOpt("exchange_rate", next.k());
                            jSONObject.putOpt("rit_cpm", Double.valueOf(next.t()));
                            jSONObject.putOpt("m_aid", next.gx());
                            jSONObject.putOpt("req_bidding_type", Integer.valueOf(next.xw()));
                            jSONObject.putOpt("win_state", 1);
                            jSONObject.putOpt("ad_extra", next.n());
                            jSONObject.putOpt("win_callback", next.ed());
                            jSONObject.putOpt("loss_callback", next.c());
                            if (next.qo()) {
                                jSONObject.putOpt("pricing_type", Integer.valueOf(next.wq()));
                            }
                            jSONArray.put(jSONObject);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        map = map2;
                    }
                } else {
                    map = map2;
                    it2 = it3;
                }
                it3 = it2;
                map2 = map;
            }
        }
        HashMap map3 = map2;
        if (!p.j(list2)) {
            Iterator<com.bytedance.msdk.xt.cw> it4 = list2.iterator();
            while (it4.hasNext()) {
                com.bytedance.msdk.xt.cw next2 = it4.next();
                if (next2 != null) {
                    it = it4;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = jSONArray;
                        try {
                            jSONObject2.putOpt("mediation_rit", next2.qa());
                            jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, next2.ff());
                            jSONObject2.putOpt("load_sort", Integer.valueOf(next2.wi()));
                            jSONObject2.putOpt("show_sort", Integer.valueOf(next2.d()));
                            jSONObject2.putOpt("exchange_rate", next2.k());
                            jSONObject2.putOpt("rit_cpm", Double.valueOf(next2.t()));
                            jSONObject2.putOpt("m_aid", next2.gx());
                            jSONObject2.putOpt("req_bidding_type", Integer.valueOf(next2.xw()));
                            jSONObject2.putOpt("win_state", 0);
                            jSONObject2.putOpt("ad_extra", next2.n());
                            jSONObject2.putOpt("win_callback", next2.ed());
                            jSONObject2.putOpt("loss_callback", next2.c());
                            if (next2.qo()) {
                                try {
                                    jSONObject2.putOpt("pricing_type", Integer.valueOf(next2.wq()));
                                    jSONArray = jSONArray2;
                                    jSONArray.put(jSONObject2);
                                } catch (Exception unused3) {
                                    jSONArray = jSONArray2;
                                }
                            } else {
                                jSONArray = jSONArray2;
                                jSONArray.put(jSONObject2);
                            }
                        } catch (Exception unused4) {
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused5) {
                    }
                } else {
                    it = it4;
                }
                it4 = it;
            }
        }
        map3.put("others", jSONArray);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map3);
    }

    public void j(r rVar, xt xtVar, JSONObject jSONObject) {
        rVar.j("start_bidding_request").j(2).j("ad_count", Integer.valueOf(xtVar != null ? xtVar.a() : 0));
        HashMap map = new HashMap();
        if (jSONObject != null) {
            map.put("token_time", jSONObject);
        }
        m.j(rVar, xtVar, (oq) null, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, xt xtVar, com.bytedance.msdk.core.r.xt xtVar2, int i) {
        if (xtVar2 == null) {
            return;
        }
        r result = rVar.j("return_bidding_result").j(xtVar2.ae).setResult(xtVar2.m);
        com.bytedance.msdk.api.j jVar = xtVar2.tl;
        r rVarXt = result.xt(jVar == null ? 0 : jVar.j);
        com.bytedance.msdk.api.j jVar2 = xtVar2.tl;
        rVarXt.oq(jVar2 == null ? "" : jVar2.xt).j(2).j("fill_type", Integer.valueOf(i)).j("server_bidding_extra", xtVar2.r).j("ad_count", Integer.valueOf(xtVar2.g));
        HashMap map = new HashMap();
        com.bytedance.msdk.core.g.r.j(xtVar2.oq, xtVar2.j, map);
        JSONObject jSONObject = xtVar2.qv;
        if (jSONObject != null) {
            map.put("token_time", jSONObject);
        }
        m.j(rVar, xtVar, (oq) null, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, oq oqVar, xt xtVar, String str) {
        rVar.j("get_bidding_adm_to_adn").m(str);
        HashMap map = new HashMap();
        m.j(rVar, xtVar, oqVar, (com.bytedance.msdk.xt.cw) null, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, com.bytedance.msdk.xt.cw cwVar, xt xtVar, oq oqVar, long j2) {
        rVar.j("bidding_adm_load").j(j2);
        HashMap map = new HashMap();
        if (com.bytedance.msdk.core.xt.xt().hh() && cwVar != null && 5 == cwVar.om()) {
            rVar.j("ex_info", tl.j().j(cwVar));
        }
        m.j(rVar, xtVar, oqVar, cwVar, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, com.bytedance.msdk.xt.cw cwVar, xt xtVar, oq oqVar) {
        rVar.j("bidding_adm_cache");
        HashMap map = new HashMap();
        m.j(rVar, xtVar, oqVar, cwVar, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, xt xtVar, com.bytedance.msdk.xt.cw cwVar, oq oqVar) {
        rVar.j("media_cache_success");
        HashMap map = new HashMap();
        m.j(rVar, xtVar, oqVar, cwVar, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    public void j(r rVar, xt xtVar, com.bytedance.msdk.xt.cw cwVar, long j2) {
        rVar.j("mediation_video_cached").j(j2);
        HashMap map = new HashMap();
        m.j(rVar, xtVar, (oq) null, cwVar, map);
        com.bytedance.msdk.up.cw.j(com.bytedance.msdk.core.xt.getContext(), rVar, map);
    }

    private static void j(r rVar) {
        rVar.j("block_pacing", "-1");
        rVar.j("waterfall_show_rule_id", "-1");
        rVar.j("block_show_count", "-1");
    }
}
