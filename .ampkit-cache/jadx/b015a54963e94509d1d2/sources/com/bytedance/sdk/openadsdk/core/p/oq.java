package com.bytedance.sdk.openadsdk.core.p;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.media2.session.SessionCommand;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.component.widget.web.MultiWebview;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.cw.up;
import com.bytedance.sdk.openadsdk.core.nativeexpress.tj;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.s;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.gq;
import com.bytedance.sdk.openadsdk.core.tj.gx;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.mi;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.p;
import com.bytedance.sdk.openadsdk.core.tj.pz;
import com.bytedance.sdk.openadsdk.core.tj.wq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class oq implements up {
    private static volatile boolean er = false;
    private static final String lx = null;
    private static volatile boolean sz = false;
    private int ag;
    private int al;
    private boolean ar;
    private int ay;
    private volatile int bh;
    private int by;
    private JSONObject cb;
    private Boolean cr;
    public volatile com.bytedance.sdk.component.r.j.xt cw;
    private String d;
    private int dj;
    private String ed;
    private boolean ej;
    private Boolean ek;
    private int el;
    private volatile boolean et;
    private boolean fj;
    private int fk;
    private int fp;
    private String fs;
    private boolean fv;
    private int fx;
    private m fz;
    private int gr;
    private Object gs;
    private String h;
    private String hk;
    private String hu;
    private JSONObject hw;
    private String id;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private String f145if;
    private JSONObject ig;
    private String ih;
    private volatile SharedPreferences ij;
    private int ik;
    private gx im;
    private JSONObject ja;
    private int jl;
    private int ju;
    private float ka;
    private int ki;
    private String kj;
    private JSONObject kk;
    private Map<String, Object> km;
    private String la;
    private long lc;
    private int lg;
    private float ll;
    private int ln;
    private int lo;
    private JSONObject lv;
    private int lw;
    private boolean mc;
    private boolean mm;
    private int mp;
    private volatile int mz;
    private String n;
    private int na;
    private wq nd;
    private int nt;
    private volatile com.bytedance.sdk.component.r.j.xt nu;
    private String nv;
    private boolean nw;
    private boolean o;
    private SharedPreferences om;
    private int os;
    private JSONObject ot;
    private float ov;
    private boolean oy;
    private long pm;
    private boolean px;
    private String qe;
    private int qf;
    private JSONObject qg;
    private boolean qn;
    private float qo;
    public volatile com.bytedance.sdk.component.r.j.xt r;
    private boolean rf;
    private com.bytedance.sdk.openadsdk.core.az.j.j rh;
    private String ri;
    private int rs;
    private int sf;
    private volatile SharedPreferences sh;
    private int si;
    private tj sj;
    private xt so;
    private int t;
    private int tk;
    private boolean to;
    private int tv;
    private float u;
    private boolean ua;
    private String uc;
    private long uf;
    private boolean uh;
    private int uo;
    public int up;
    private int uq;
    private String ve;
    private int vm;
    private int vr;
    private int vu;
    private final int wf;
    private String wi;
    private boolean wo;
    private JSONObject wq;
    private boolean xa;
    private int xc;
    private int xj;
    private final String xp;
    private String xw;
    private int y;
    private JSONObject yb;
    private String yl;
    private int ym;
    private int yu;
    private volatile int yv;
    private volatile boolean zd;
    private ae zi;
    private JSONObject zk;
    private float zs;
    private boolean zw;
    private int m = Integer.MAX_VALUE;
    private Set<String> ae = Collections.synchronizedSet(new HashSet());
    private int tl = Integer.MAX_VALUE;
    private int g = Integer.MAX_VALUE;
    private int oq = Integer.MAX_VALUE;
    private int qv = Integer.MAX_VALUE;
    private String vl = null;
    private int jy = Integer.MAX_VALUE;
    private int ws = Integer.MAX_VALUE;
    private int az = Integer.MIN_VALUE;
    private int av = Integer.MIN_VALUE;
    private int i = Integer.MIN_VALUE;
    private int w = -1;
    private int mi = Integer.MIN_VALUE;
    private String kt = null;
    public int j = 0;
    private int tj = Integer.MIN_VALUE;
    private int f = Integer.MAX_VALUE;
    public int xt = 10;
    private int v = Integer.MAX_VALUE;
    private com.bytedance.sdk.openadsdk.core.ae.xt x = null;
    private com.bytedance.sdk.openadsdk.core.dislike.r ch = null;
    private boolean s = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8156a = Integer.MAX_VALUE;
    private final Map<String, j> l = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.component.adexpress.j.cw.r> p = new HashMap();
    private Set<String> gq = Collections.synchronizedSet(new HashSet());
    private final List<Object> rn = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f8158c = null;
    private String gx = "";
    private int ol = Integer.MAX_VALUE;
    private int hh = Integer.MAX_VALUE;
    private long z = 0;
    private Set<String> hl = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f8157b = new ConcurrentSkipListSet();
    private Set<String> e = new ConcurrentSkipListSet();
    private int q = Integer.MAX_VALUE;
    private int qb = Integer.MAX_VALUE;
    private long ya = 2147483647L;
    private int sm = Integer.MAX_VALUE;
    private int xq = Integer.MAX_VALUE;
    private int k = Integer.MAX_VALUE;
    private int ff = Integer.MAX_VALUE;
    private int ry = 0;
    private long zz = 0;
    private int kc = 0;
    private long aq = 0;
    private int rr = Integer.MAX_VALUE;
    private JSONObject st = null;
    private JSONObject pz = null;
    private int qa = 3;

    public oq() {
        int iCw = com.bytedance.sdk.openadsdk.j.xt.xt.cw();
        this.wf = iCw;
        this.ln = iCw;
        this.xp = "live_sdk_conf";
        this.y = Integer.MAX_VALUE;
        this.nt = Integer.MAX_VALUE;
        this.uc = null;
        this.ri = null;
        this.ki = Integer.MAX_VALUE;
        this.t = Integer.MAX_VALUE;
        this.uq = Integer.MAX_VALUE;
        this.ik = 0;
        this.ka = 0.0f;
        this.u = 0.0f;
        this.wo = false;
        this.qo = 8.5f;
        this.ll = 7.3f;
        this.xw = null;
        this.d = null;
        this.wi = "apps.bytesfield.com";
        this.tk = Integer.MAX_VALUE;
        this.fx = Integer.MAX_VALUE;
        this.na = 3;
        this.gr = 2;
        this.et = false;
        this.ov = -1.0f;
        this.zs = 2.1474836E9f;
        this.qg = null;
        this.rs = Integer.MAX_VALUE;
        this.jl = 2;
        this.ig = null;
        this.yb = null;
        this.o = false;
        this.el = 3;
        this.fp = 0;
        this.ym = 1;
        this.dj = Integer.MAX_VALUE;
        this.zk = null;
        this.sf = 0;
        this.fs = null;
        this.by = 0;
        this.yu = 0;
        this.f145if = null;
        this.os = 1;
        this.to = true;
        this.ej = false;
        this.ot = null;
        this.fk = 1;
        this.ve = "跳过";
        this.xj = 0;
        this.fz = new m();
        this.lo = 0;
        this.vr = 0;
        this.id = "";
        this.kj = "21ea2d6d4f321553dd684e6b864bf0b7";
        this.hk = "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/uchain/20103/uchain_dsl.bin";
        this.ay = -1;
        this.pm = -1L;
        this.xc = 0;
        this.lc = 2147483647L;
        this.vu = Integer.MAX_VALUE;
        this.lg = Integer.MAX_VALUE;
        this.ag = Integer.MAX_VALUE;
        this.qf = Integer.MAX_VALUE;
        this.vm = Integer.MAX_VALUE;
        this.mz = Integer.MAX_VALUE;
        this.sh = null;
        this.cb = null;
        this.ij = null;
        this.gs = new Object();
        this.cw = null;
        this.lv = null;
        this.uh = false;
        this.ua = false;
        this.mm = false;
        this.up = 0;
        this.zi = new ae();
        this.fj = true;
        this.zw = false;
        this.uo = 0;
        this.lw = Integer.MAX_VALUE;
        this.xa = false;
        this.si = 0;
        this.km = new HashMap();
        this.ih = "";
        this.ek = null;
        this.cr = null;
        this.ar = false;
        this.qn = false;
        this.mc = false;
        this.fv = false;
        this.ju = Integer.MAX_VALUE;
        this.zd = false;
        this.yv = Integer.MAX_VALUE;
        this.bh = Integer.MAX_VALUE;
        this.rf = true;
        this.al = 1;
        this.tv = 1;
    }

    private static j cw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("code_id");
        boolean zJ = a.j(jSONObject, "enable_bidding_cache", false);
        long j = a.j(jSONObject, "bidding_cache_skip_time", 0L);
        boolean zJ2 = a.j(jSONObject, "enable_bidding_pre_fetch", false);
        int iJ = a.j(jSONObject, "auto_play", 1);
        int iJ2 = a.j(jSONObject, "voice_control", 1);
        int iJ3 = a.j(jSONObject, "voice_control", 0);
        int iJ4 = a.j(jSONObject, "rv_preload", 2);
        int iJ5 = a.j(jSONObject, "nv_preload", 1);
        int iJ6 = a.j(jSONObject, "sp_preload", 0);
        int iJ7 = a.j(jSONObject, "skip_time_displayed", 0);
        int iJ8 = a.j(jSONObject, "reg_creative_control", 1);
        int iJ9 = a.j(jSONObject, "rv_skip_time", 0);
        int iJ10 = a.j(jSONObject, "iv_skip_time", 0);
        int iJ11 = a.j(jSONObject, "if_show_win", 1);
        int iJ12 = a.j(jSONObject, "stop_time", TTAdConstant.STYLE_SIZE_RADIO_3_2);
        boolean zJ3 = a.j(jSONObject, "close_on_click", false);
        int iJ13 = a.j(jSONObject, "splash_load_type", 2);
        int iJ14 = a.j(jSONObject, "splash_buffer_time", 100);
        int iJ15 = a.j(jSONObject, "time_out_control", 2000);
        int iJ16 = a.j(jSONObject, "time_out_control_type", 0);
        int iJ17 = a.j(jSONObject, "slot_type", -1);
        int iJ18 = a.j(jSONObject, "refresh_rit_sw", 0);
        if (!vl(iJ2)) {
            iJ2 = 1;
        }
        return j.j().j(strOptString).g(iJ).oq(iJ2).qv(iJ4).vl(iJ5).jy(iJ7).ws(iJ8).ae(iJ9).m(vl(iJ3) ? iJ3 : 0).az(iJ11).r(iJ6).up(iJ12).cw(iJ15).av(iJ13).i(iJ14).tl(iJ10).cw(zJ3).w(iJ16).j(j).xt(zJ).j(zJ2).xt(iJ17).j(iJ18);
    }

    public static String cw() {
        return "tt_sdk_settings_other_bst";
    }

    private void fj() {
        xt();
        this.cw.j("url_stats", this.yl);
        this.cw.j("mini_game_preload", this.al);
        if (!"https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".equals(this.qe) && !TextUtils.isEmpty(this.qe)) {
            this.cw.j("img_bucket", this.qe);
        }
        SharedPreferences.Editor editorEdit = zw().edit();
        editorEdit.putString("url_stats", this.yl);
        this.cw.j("url_alog", this.ri);
        editorEdit.putString("url_alog", this.ri);
        this.cw.j("xpath", this.ed);
        if (this.wq != null) {
            this.cw.j("digest", this.wq.toString());
        }
        this.cw.j("data_time", this.uf);
        this.cw.j("fetch_template", this.nt);
        this.cw.j("pyload_h5", this.n);
        com.bytedance.sdk.component.r.j.xt xtVar = this.cw;
        wq wqVar = this.nd;
        xtVar.j("insert_js_config", wqVar != null ? wqVar.toString() : "");
        com.bytedance.sdk.component.r.j.xt xtVar2 = this.cw;
        com.bytedance.sdk.openadsdk.core.az.j.j jVar = this.rh;
        xtVar2.j("white_check_config", jVar != null ? jVar.toString() : "");
        this.cw.j("splash_check_type", this.ol);
        this.cw.j("if_both_open", this.q);
        this.cw.j("adlog_exception_batch", this.xq);
        this.cw.j("adlog_interval", this.ya);
        this.cw.j("adlog_batch", this.sm);
        this.cw.j("adlog_debug", this.k);
        this.cw.j("adlog_monitor", this.ff);
        this.cw.j("enable_ttvideo", this.w);
        this.cw.j("enable_zaid", this.mi);
        this.cw.j("ext_use_type", this.aq);
        this.cw.j("enable_dl_ext", this.kc);
        this.cw.j("download_receiver_enable", this.v);
        this.cw.j("launch_strategy", this.j);
        this.cw.j("dl_popup_duration", this.tj);
        this.cw.j("switch_audio_focus", this.rr);
        this.cw.j("opt_show_check", this.f);
        if (this.st != null) {
            this.cw.j("pitaya_general_settings", this.st.toString());
        }
        if (this.kk != null) {
            this.cw.j("live_stream_cof", this.kk.toString());
        }
        if (this.hw != null) {
            this.cw.j("dl_notification", this.hw.toString());
        }
        this.cw.j("disable_show_url", this.dj);
        if (this.zk != null) {
            this.cw.j("sensor_direction", this.zk.toString());
        }
        if (this.ja != null) {
            this.cw.j("pitaya_business_conf", this.ja.toString());
        }
        com.bytedance.sdk.component.r.j.xt xtVar3 = this.cw;
        JSONObject jSONObject = this.pz;
        xtVar3.j("http_drop", jSONObject == null ? "" : jSONObject.toString());
        this.cw.j("stats_batch", this.qa);
        this.cw.j("event_switch", this.ln);
        this.cw.j("pre_fetch_cnt", this.xt);
        this.cw.j("web_upload_enable", this.m);
        this.cw.j("web_upload_content_type", this.ae);
        this.cw.j("web_upload_send_restowv", this.tl);
        this.cw.j("web_upload_max_retry", this.ws);
        this.cw.j("web_upload_max_single_file", this.g);
        this.cw.j("web_upload_max_zip_file", this.oq);
        this.cw.j("web_upload_report_url", this.vl);
        this.cw.j("web_upload_storage_type", this.jy);
        this.cw.j("web_upload_report_only_wifi", this.qv);
        this.cw.j("app_list_control", this.hh);
        this.cw.j("max_tpl_cnts", this.ki);
        this.cw.j("fetch_tpl_timeout_ctrl", this.t);
        this.cw.j("interact_show_after_time", this.uq);
        this.cw.j("fetch_tpl_timeout_ctrl_bad_device", this.ik);
        this.cw.j("tpl_render_error_rate_h5", this.ka);
        this.cw.j("tpl_render_error_rate_native", this.u);
        this.cw.j("mid_value", this.qo);
        this.cw.j("low_value", this.ll);
        this.cw.j("tpl_enable_render_timeout_opt", this.wo);
        this.cw.j("open_single_abi", this.oy);
        com.bytedance.sdk.component.r.j.xt xtVar4 = this.cw;
        int i = this.ju;
        if (i == Integer.MAX_VALUE) {
            i = 0;
        }
        xtVar4.j("show_callback_mult", i);
        this.cw.j("webview_cache_count", this.fx);
        this.cw.j("webview_cache_count_v3", this.na);
        this.cw.j("webview_render_concurrent_count", this.gr);
        this.cw.j("enable_apm_pv", this.px);
        this.cw.j("hit_app_list_time", this.z);
        this.cw.j("hit_app_list_data", this.hl);
        this.cw.j("scheme_list_data", this.f8157b);
        this.cw.j("top_scheme_list_data", this.e);
        this.cw.j("policy_url", this.hu);
        com.bytedance.sdk.component.r.j.xt xtVar5 = this.cw;
        Boolean bool = this.ek;
        xtVar5.j("use_mediation_map", bool != null ? bool.booleanValue() : false);
        this.cw.j("apm_pv_config", this.kt);
        this.cw.j("dyn_draw_engine_url", this.xw);
        this.cw.j("play_component_ugen_engine_url", this.d);
        this.cw.j("ad_pkg_info_url", this.wi);
        this.cw.j("sp_key_if_sp_cache", this.tk);
        this.cw.j("download_sdk_config", this.gx);
        com.bytedance.sdk.component.r.j.xt xtVar6 = this.cw;
        JSONObject jSONObject2 = this.yb;
        xtVar6.j("thread_config", jSONObject2 != null ? jSONObject2.toString() : "");
        this.cw.j("npth_enable_type", this.up);
        this.cw.j("is_sp_send_meta", this.fj);
        this.cw.j("opt_config", this.zi.toString());
        this.cw.j("kv_config", this.fz.toString());
        this.cw.j("is_first_plugin_resources", this.zw);
        this.cw.j("vbtt", this.y);
        this.cw.j("preload_switch", this.xa);
        this.cw.j("preload_time_point", this.si);
        this.cw.j("app_info_cache_switch", this.nw);
        this.cw.j("is_adapt_density", this.ar);
        this.cw.j("disable_easy_playable", this.zd);
        this.cw.j("enable_target_34", this.yv);
        this.cw.j("enable_xm_market", this.bh);
        this.cw.j("disable_repeat_render", this.rf);
        this.cw.j("status_bar_adapt", this.tv);
        if (!TextUtils.isEmpty(this.la)) {
            this.cw.j("template_ids", this.la);
        }
        if (!TextUtils.isEmpty(this.h)) {
            this.cw.j("tpl_infos", this.h);
        }
        com.bytedance.sdk.component.r.j.xt xtVar7 = this.cw;
        tj tjVar = this.sj;
        xtVar7.j("tpl_timeout_ctrl", tjVar != null ? tjVar.toString() : "");
        this.cw.j("call_stack_rate", this.ov);
        this.cw.j("gnd_prefetch_cache_ttl", this.pm);
        this.cw.j("gnd_prefetch_cache_size", this.ay);
        this.cw.j("global_rate", this.zs);
        this.cw.j("read_video_from_cache", this.rs);
        this.cw.j("brand_video_cache_count", this.jl);
        this.cw.j("enable_bw_screen_detection", this.o);
        this.cw.j("splash_card_show_max_count", this.el);
        com.bytedance.sdk.component.r.j.xt xtVar8 = this.cw;
        com.bytedance.sdk.openadsdk.core.ae.xt xtVar9 = this.x;
        xtVar8.j("clog_config", xtVar9 != null ? xtVar9.toString() : "");
        com.bytedance.sdk.component.r.j.xt xtVar10 = this.cw;
        com.bytedance.sdk.openadsdk.core.dislike.r rVar = this.ch;
        xtVar10.j("clog_config", rVar != null ? rVar.toString() : "");
        this.cw.j("check_live_room", this.s);
        this.cw.j("can_init_live", this.to);
        this.cw.j("new_app_list", this.ej);
        com.bytedance.sdk.component.r.j.xt xtVar11 = this.cw;
        xt xtVar12 = this.so;
        xtVar11.j("app_live_config", xtVar12 != null ? xtVar12.toString() : "");
        com.bytedance.sdk.component.r.j.xt xtVar13 = this.cw;
        JSONObject jSONObject3 = this.ot;
        xtVar13.j("plugin_update_state", jSONObject3 != null ? jSONObject3.toString() : "");
        com.bytedance.sdk.component.r.j.xt xtVar14 = this.cw;
        JSONObject jSONObject4 = this.cb;
        xtVar14.j("antispam_autoclick_detect", jSONObject4 != null ? jSONObject4.toString() : "");
        this.cw.j("pglam_main_enable", this.by);
        this.cw.j("pglam_dns_check_enable", this.yu);
        this.cw.j("pglam_clazz_check", this.f145if);
        this.cw.j("ud_enable", this.os);
        this.cw.j("is_open_isw", this.fk);
        editorEdit.putInt("is_kv_cache_type", this.xj);
        editorEdit.putInt("kv_init_type", this.lo);
        editorEdit.putString(FileAttachment.KEY_MD5, this.kj);
        editorEdit.putString("url", this.hk);
        editorEdit.apply();
        this.cw.j("lp_url_sw", this.vr);
        if (this.vr == 1 && (com.bytedance.sdk.openadsdk.core.cw.cw.j().g() || !com.bytedance.sdk.openadsdk.core.oq.i().la())) {
            mm().j("lp_list", this.id);
        }
        if (this.im != null) {
            this.cw.j("live_sdk_conf", this.im.toString());
        }
        this.cw.j("open_dl_type", this.uo);
        this.cw.j("app_dl_scheme_list", this.nv);
        this.cw.j("scheme_get_type", this.fp);
        this.cw.j("scheme_get_num", this.ym);
        this.cw.j("if_query_all_package", this.sf);
        if (this.ig != null) {
            this.cw.j("video_cache_config", this.ig.toString());
        }
        if (this.qg != null) {
            this.cw.j("log_rate_conf", this.qg.toString());
        }
        this.cw.j("splash_close_text", this.ve);
        this.cw.j("network_module", this.f8156a);
        this.cw.j("m_vids_join", this.lw);
        this.cw.j("mini_event_upload_version", this.xc);
        this.cw.j("bg_web_readd_t", this.lc);
        this.cw.j("title_priority", this.vu);
        this.cw.j("splash_video_opt_enable", this.lg);
        this.cw.j("gesture_through_enable", this.ag);
        this.cw.j("refresh_req_num", this.qf);
        this.cw.j("refresh_max_times", this.vm);
        this.cw.j("shake_trigger_control", this.mp);
        this.cw.j("net_rating", this.uh);
        this.cw.j("device_rating", this.ua);
        this.cw.j("bytebench_rating", this.mm);
        com.bytedance.sdk.component.r.j.xt xtVar15 = this.cw;
        JSONObject jSONObject5 = this.lv;
        xtVar15.j("net_rating_config", jSONObject5 != null ? jSONObject5.toString() : "");
        this.cw.j("express_gesture_enable", this.az);
        this.cw.j("enable_download_proto", this.i);
        this.cw.j("app_express_gesture_priority", this.av);
        this.cw.j("ad_slot_conf_block", this.ih);
        this.cw.j("view_check_by_window", this.qn);
        this.cw.j("shake_twist_bind_show", this.mc);
        this.cw.j("view_check_by_click", this.fv);
        gq.j(this.cw);
        e.j(this.cw);
        com.bytedance.sdk.openadsdk.core.tj.tl.xt(this.cw);
        mi.j(this.cw);
        p.xt(this.cw);
        la.xt(this.cw);
    }

    public static void g() {
        oq oqVarXt = v.xt();
        if (oqVarXt != null) {
            boolean zAq = oqVarXt.aq();
            if (com.bytedance.sdk.openadsdk.i.cw.xt(com.bytedance.sdk.openadsdk.core.oq.i().gx()).booleanValue(1) != zAq) {
                com.bytedance.sdk.openadsdk.core.oq.i().gx().apply(com.bytedance.sdk.openadsdk.i.r.j().j(10).j(Void.class).j(0, new com.bytedance.sdk.openadsdk.core.rn.la().j("downloadPath", com.bytedance.sdk.openadsdk.core.qv.g.j(zAq))).xt());
            }
            if (oqVarXt.to && oqVarXt.im != null) {
                com.bytedance.sdk.openadsdk.core.live.xt.j().xt();
            }
            com.bytedance.sdk.openadsdk.core.wq.cw();
            com.bytedance.sdk.openadsdk.core.uf.j.j().j(v.getContext());
        }
    }

    private String kt(String str) {
        return "ad_slot_conf_".concat(String.valueOf(str));
    }

    public static String m() {
        return com.bytedance.sdk.openadsdk.core.r.j.ae() ? "tt_sdk_settings_slot_splash_bst" : "tt_sdk_settings_slot_splash";
    }

    private com.bytedance.sdk.component.r.j.xt mm() {
        if (this.r == null) {
            this.r = h.j(r());
        }
        return this.r;
    }

    public static String r() {
        return com.bytedance.sdk.openadsdk.core.r.j.ae() ? "tt_sdk_lp_w_list_bst" : "tt_sdk_lp_w_list";
    }

    public static String up() {
        return com.bytedance.sdk.openadsdk.core.r.j.ae() ? "tt_sdk_settings_slot_bst" : "tt_sdk_settings_slot";
    }

    private static boolean vl(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    private void zi() {
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("") { // from class: com.bytedance.sdk.openadsdk.core.p.oq.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.ch.xt.j.j();
            }
        });
    }

    private SharedPreferences zw() {
        if (this.om == null) {
            this.om = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), cw(), 0);
        }
        return this.om;
    }

    public boolean a() {
        if (this.v == Integer.MAX_VALUE) {
            this.v = xt().xt("download_receiver_enable", 1);
        }
        return this.v != 0;
    }

    public boolean ae() {
        return this.al == 1;
    }

    public String ag() {
        if (TextUtils.isEmpty(this.kj)) {
            this.kj = zw().getString(FileAttachment.KEY_MD5, "");
        }
        return this.kj;
    }

    public boolean aq() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().tl();
    }

    public String av() {
        if (TextUtils.isEmpty(this.yl)) {
            String strXt = xt().xt("url_stats", "api-access.pangolin-sdk-toutiao1.com");
            this.yl = strXt;
            if (TextUtils.isEmpty(strXt)) {
                this.yl = "api-access.pangolin-sdk-toutiao1.com";
            }
        }
        return this.yl;
    }

    public xt ay() {
        return this.so;
    }

    public int az() {
        if (this.av == Integer.MIN_VALUE) {
            this.av = xt().xt("app_express_gesture_priority", -1);
        }
        return this.av;
    }

    public int b() {
        if (this.qv == Integer.MAX_VALUE) {
            this.qv = xt().xt("web_upload_report_only_wifi", 0);
        }
        return this.qv;
    }

    public int by() {
        return this.tv;
    }

    public JSONObject c() {
        if (this.wq == null) {
            String strXt = xt().xt("digest", "");
            if (!TextUtils.isEmpty(strXt)) {
                try {
                    this.wq = new JSONObject(strXt);
                } catch (Exception unused) {
                }
            }
        }
        return this.wq;
    }

    public boolean cb() {
        return this.mm;
    }

    public boolean ch() {
        if (this.kc == this.ry) {
            this.kc = xt().xt("enable_dl_ext", this.ry);
        }
        return this.kc == 1;
    }

    public int d() {
        if (this.qf == Integer.MAX_VALUE) {
            this.qf = xt().xt("refresh_req_num", 2);
        }
        if (this.qf <= 0) {
            this.qf = 2;
        }
        return this.qf;
    }

    public void dj() {
        if (this.ij == null) {
            synchronized (this.gs) {
                if (this.ij == null) {
                    this.ij = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), m(), 0);
                }
            }
        }
    }

    public String e() {
        if (TextUtils.equals(this.vl, "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/")) {
            this.vl = xt().xt("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
        }
        return this.vl;
    }

    public String ed() {
        if (TextUtils.isEmpty(this.ed)) {
            this.ed = xt().xt("xpath", "");
        }
        return this.ed;
    }

    public boolean ej() {
        return this.fj;
    }

    public float el() {
        if (this.u == 0.0f) {
            this.u = xt().xt("tpl_render_error_rate_native", 1.0f);
        }
        return this.u;
    }

    public JSONObject et() {
        if (this.ig == null) {
            try {
                String strXt = xt().xt("video_cache_config", "");
                if (!TextUtils.isEmpty(strXt)) {
                    this.ig = new JSONObject(strXt);
                }
            } catch (Throwable th) {
                vl.xt("TTSdkSettings", th.getMessage());
            }
        }
        return this.ig;
    }

    public boolean f() {
        if (this.ff == Integer.MAX_VALUE) {
            this.ff = xt().xt("adlog_monitor", 1);
        }
        return this.ff != 0;
    }

    public boolean ff() {
        return k() == 1;
    }

    public ae fk() {
        return this.zi;
    }

    public int fp() {
        if (this.na == Integer.MAX_VALUE) {
            this.na = xt().xt("webview_cache_count_v3", 3);
        }
        int i = this.na;
        if (i < 0) {
            return 3;
        }
        return i;
    }

    public boolean fs() {
        return this.rf;
    }

    public boolean fx() {
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.h.cw) && com.bytedance.sdk.openadsdk.core.h.cw.compareTo(com.bytedance.sdk.openadsdk.core.h.tl) < 0) {
            return false;
        }
        Boolean bool = this.cr;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.ek == null) {
            this.ek = Boolean.valueOf(xt().xt("use_mediation_map", false));
        }
        Boolean bool2 = this.ek;
        this.cr = bool2;
        return bool2.booleanValue();
    }

    public boolean fz() {
        return this.s;
    }

    public boolean gq() {
        if (this.j == 0) {
            this.j = xt().xt("launch_strategy", 0);
        }
        return this.j == 1;
    }

    public int gr() {
        if (this.tk == Integer.MAX_VALUE) {
            this.tk = xt().xt("sp_key_if_sp_cache", 1);
        }
        return this.tk;
    }

    public boolean gs() {
        return this.ar;
    }

    public long gx() {
        if (this.uf == 0) {
            this.uf = xt().xt("data_time", 0L);
        }
        return this.uf;
    }

    public int h() {
        if (this.xt == 10) {
            this.xt = xt().xt("pre_fetch_cnt", 10);
        }
        return this.xt;
    }

    public int hh() {
        if (this.g == Integer.MAX_VALUE) {
            this.g = xt().xt("web_upload_max_single_file", 2);
        }
        return this.g;
    }

    public JSONObject hk() {
        return this.ot;
    }

    public int hl() {
        if (this.ws == Integer.MAX_VALUE) {
            this.ws = xt().xt("web_upload_max_retry", 0);
        }
        return this.ws;
    }

    public float hu() {
        if (this.ll == 0.0f) {
            this.ll = xt().xt("low_value", 7.3f);
        }
        return this.ll;
    }

    public int hw() {
        if (this.ay == -1) {
            this.ay = xt().xt("gnd_prefetch_cache_size", 5);
        }
        return this.ay;
    }

    public String i() {
        if (TextUtils.isEmpty(this.qe)) {
            this.qe = xt().xt("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        }
        return this.qe;
    }

    public boolean id() {
        return this.to;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public int m124if() {
        return this.el;
    }

    public int ig() {
        if (this.ik == 0) {
            this.ik = xt().xt("fetch_tpl_timeout_ctrl_bad_device", 300);
        }
        return this.ik;
    }

    public boolean ij() {
        return this.nw;
    }

    public boolean ik() {
        int iUq = uq();
        return (iUq == 40001 || iUq == 40002 || iUq == 4) && com.bytedance.sdk.component.panglearmor.g.xt();
    }

    public com.bytedance.sdk.openadsdk.core.ae.xt im() {
        return this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x060b A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0630 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x06af A[Catch: all -> 0x08cf, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x06f8 A[Catch: all -> 0x08cf, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x08a5 A[Catch: Exception -> 0x08c4, all -> 0x08cf, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0885 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0183 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0866 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0569 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0640 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x061b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01ca A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0204 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0234 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0250 A[Catch: all -> 0x08cf, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0440 A[Catch: all -> 0x08cf, LOOP:0: B:51:0x043a->B:53:0x0440, LOOP_END, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04b7 A[Catch: all -> 0x08cf, LOOP:1: B:59:0x04b1->B:61:0x04b7, LOOP_END, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x057e A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #7 {, blocks: (B:3:0x0001, B:5:0x015b, B:9:0x0167, B:11:0x0177, B:15:0x0183, B:17:0x0193, B:18:0x019a, B:20:0x01aa, B:24:0x01ca, B:26:0x01e4, B:30:0x0204, B:32:0x0214, B:36:0x0234, B:38:0x0244, B:42:0x0250, B:46:0x040b, B:48:0x0430, B:50:0x0436, B:51:0x043a, B:53:0x0440, B:54:0x044c, B:56:0x04a7, B:58:0x04ad, B:59:0x04b1, B:61:0x04b7, B:62:0x04c3, B:63:0x04c5, B:73:0x04fb, B:74:0x04fd, B:84:0x0533, B:86:0x0545, B:90:0x0559, B:92:0x0569, B:96:0x057e, B:98:0x05ff, B:102:0x060b, B:104:0x061b, B:108:0x0630, B:110:0x0640, B:111:0x064b, B:113:0x06af, B:114:0x06bd, B:116:0x06f8, B:117:0x06fe, B:119:0x0866, B:123:0x0875, B:125:0x0885, B:126:0x088c, B:128:0x08a5, B:129:0x08ae, B:131:0x08b4, B:133:0x08c4, B:122:0x0872, B:107:0x062d, B:101:0x0608, B:95:0x0575, B:89:0x0550, B:138:0x08cb, B:141:0x08ce, B:41:0x024d, B:35:0x021d, B:29:0x01ed, B:23:0x01b3, B:14:0x0180, B:8:0x0164, B:75:0x04fe, B:77:0x0516, B:79:0x051c, B:80:0x0520, B:82:0x0526, B:83:0x0532, B:64:0x04c6, B:66:0x04de, B:68:0x04e4, B:69:0x04e8, B:71:0x04ee, B:72:0x04fa), top: B:163:0x0001, inners: #1, #2, #3, #4, #5, #6, #8, #9, #10, #11, #14, #16, #17 }] */
    @Override // com.bytedance.sdk.openadsdk.core.p.up
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void j() {
        String strXt;
        String strXt2;
        String strXt3;
        String strXt4;
        String strXt5;
        String strXt6;
        Set<String> setXt;
        Set<String> setXt2;
        String strXt7;
        String strXt8;
        String strXt9;
        String strXt10;
        int iXt;
        String strXt11;
        String strXt12;
        String strXt13;
        JSONObject jSONObject;
        Iterator<String> it;
        Iterator<String> it2;
        xt();
        this.et = true;
        this.xq = this.cw.xt("adlog_exception_batch", 100);
        this.yl = this.cw.xt("url_stats", "api-access.pangolin-sdk-toutiao1.com");
        this.al = this.cw.xt("mini_game_preload", 1);
        this.qe = this.cw.xt("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        this.px = this.cw.xt("enable_apm_pv", false);
        this.ri = this.cw.xt("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.ed = this.cw.xt("xpath", "");
        this.uf = this.cw.xt("data_time", 0L);
        this.nt = this.cw.xt("fetch_template", 3600);
        this.y = this.cw.xt("vbtt", 5);
        this.la = this.cw.xt("template_ids", this.fs);
        this.n = this.cw.xt("pyload_h5", this.fs);
        this.nd = wq.j(this.cw.xt("insert_js_config", this.fs));
        this.ol = this.cw.xt("splash_check_type", 1);
        this.k = this.cw.xt("adlog_debug", 0);
        this.sm = this.cw.xt("adlog_batch", 10);
        this.ya = this.cw.xt("adlog_interval", PushUIConfig.dismissTime);
        this.xq = this.cw.xt("adlog_exception_batch", 100);
        this.ff = this.cw.xt("adlog_monitor", 1);
        this.w = this.cw.xt("enable_ttvideo", -1);
        this.mi = this.cw.xt("enable_zaid", 0);
        this.kc = this.cw.xt("enable_dl_ext", this.ry);
        this.aq = this.cw.xt("ext_use_type", this.zz);
        this.j = this.cw.xt("launch_strategy", 0);
        this.tj = this.cw.xt("dl_popup_duration", 1000);
        this.f = this.cw.xt("opt_show_check", 0);
        this.sj = tj.cw(this.cw.xt("tpl_timeout_ctrl", ""));
        MultiWebview.setMaxWebViewCount(this.cw.xt("open_webview_count", 0));
        String strXt14 = this.cw.xt("digest", "");
        if (TextUtils.isEmpty(strXt14)) {
            strXt = this.cw.xt("pitaya_general_settings", "");
            if (TextUtils.isEmpty(strXt)) {
            }
        } else {
            try {
                this.wq = new JSONObject(strXt14);
            } catch (Exception e) {
                vl.j(e);
            }
            strXt = this.cw.xt("pitaya_general_settings", "");
            if (TextUtils.isEmpty(strXt)) {
                try {
                    this.st = new JSONObject(strXt);
                } catch (Exception e2) {
                    vl.j(e2);
                }
                strXt2 = this.cw.xt("dl_notification", "");
                if (!TextUtils.isEmpty(strXt2)) {
                    try {
                        this.hw = new JSONObject(strXt2);
                    } catch (Exception unused) {
                    }
                }
                strXt3 = this.cw.xt("live_stream_cof", "");
                if (TextUtils.isEmpty(strXt3)) {
                    try {
                        this.kk = new JSONObject(strXt3);
                    } catch (Exception e3) {
                        vl.r("parse exception", "e:" + e3.getMessage());
                    }
                    this.dj = this.cw.xt("disable_show_url", 0);
                    strXt4 = this.cw.xt("sensor_direction", "");
                    if (TextUtils.isEmpty(strXt4)) {
                        try {
                            this.zk = new JSONObject(strXt4);
                        } catch (Exception e4) {
                            vl.r("parse ex", "e:" + e4.getMessage());
                        }
                        strXt5 = this.cw.xt("pitaya_business_conf", "");
                        if (TextUtils.isEmpty(strXt5)) {
                            try {
                                this.ja = new JSONObject(strXt5);
                            } catch (Exception e5) {
                                vl.r("parse exception", "e:" + e5.getMessage());
                            }
                            strXt6 = this.cw.xt("http_drop", "");
                            if (TextUtils.isEmpty(strXt6)) {
                                try {
                                    this.pz = new JSONObject(strXt6);
                                } catch (Exception e6) {
                                    vl.j(e6);
                                }
                                this.qa = this.cw.xt("stats_batch", 5);
                                this.rr = this.cw.xt("switch_audio_focus", 0);
                                this.v = this.cw.xt("download_receiver_enable", 1);
                                this.ln = this.cw.xt("event_switch", this.wf);
                                this.xt = this.cw.xt("pre_fetch_cnt", 10);
                                this.q = this.cw.xt("if_both_open", 0);
                                this.h = this.cw.xt("tpl_infos", this.fs);
                                this.pm = this.cw.xt("gnd_prefetch_cache_ttl", 0L);
                                this.ay = this.cw.xt("gnd_prefetch_cache_size", 5);
                                this.zs = this.cw.xt("global_rate", 1.0f);
                                this.hh = this.cw.xt("app_list_control", 0);
                                this.ki = this.cw.xt("max_tpl_cnts", 100);
                                this.t = this.cw.xt("fetch_tpl_timeout_ctrl", 5000);
                                this.uq = this.cw.xt("interact_show_after_time", 500);
                                this.ik = this.cw.xt("fetch_tpl_timeout_ctrl_bad_device", 300);
                                this.ka = this.cw.xt("tpl_render_error_rate_h5", 4.5f);
                                this.wo = this.cw.xt("tpl_enable_render_timeout_opt", false);
                                this.u = this.cw.xt("tpl_render_error_rate_native", 1.0f);
                                this.mm = this.cw.xt(cj.q, false);
                                this.qo = this.cw.xt("mid_value", 8.5f);
                                this.ll = this.cw.xt("low_value", 7.3f);
                                this.oy = this.cw.xt("open_single_abi", false);
                                this.ju = this.cw.xt("show_callback_mult", 0);
                                this.fx = this.cw.xt("webview_cache_count", 3);
                                this.na = this.cw.xt("webview_cache_count_v3", 3);
                                this.gr = this.cw.xt("webview_render_concurrent_count", 2);
                                this.hu = this.cw.xt("policy_url", lx);
                                this.ek = Boolean.valueOf(this.cw.xt("use_mediation_map", false));
                                this.z = this.cw.xt("hit_app_list_time", 0L);
                                this.hl.clear();
                                this.kt = this.cw.xt("apm_pv_config", "");
                                this.xw = this.cw.xt("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
                                this.d = this.cw.xt("play_component_ugen_engine_url", "");
                                this.wi = this.cw.xt("ad_pkg_info_url", "apps.bytesfield.com");
                                this.tk = this.cw.xt("sp_key_if_sp_cache", 1);
                                this.az = this.cw.xt("express_gesture_enable", 0);
                                this.i = this.cw.xt("enable_download_proto", 1);
                                this.av = this.cw.xt("app_express_gesture_priority", -1);
                                this.ve = this.cw.xt("splash_close_text", "跳过");
                                this.f8156a = this.cw.xt("network_module", 1);
                                com.bytedance.sdk.component.xt.j.j.j.j().j(this.f8156a == 2);
                                this.m = this.cw.xt("web_upload_enable", 0);
                                setXt = this.cw.xt("web_upload_content_type", Collections.synchronizedSet(new HashSet()));
                                this.ae.clear();
                                if (setXt != null && setXt.size() != 0) {
                                    it2 = setXt.iterator();
                                    while (it2.hasNext()) {
                                        this.ae.add(it2.next());
                                    }
                                }
                                this.tl = this.cw.xt("web_upload_send_restowv", 0);
                                this.g = this.cw.xt("web_upload_max_single_file", 2);
                                this.oq = this.cw.xt("web_upload_max_zip_file", 5);
                                this.ws = this.cw.xt("web_upload_max_retry", 0);
                                this.vl = this.cw.xt("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
                                this.jy = this.cw.xt("web_upload_storage_type", 0);
                                this.qv = this.cw.xt("web_upload_report_only_wifi", 0);
                                setXt2 = this.cw.xt("hit_app_list_data", Collections.synchronizedSet(new HashSet()));
                                if (setXt2 != null && !setXt2.isEmpty()) {
                                    it = setXt2.iterator();
                                    while (it.hasNext()) {
                                        this.hl.add(it.next());
                                    }
                                }
                                synchronized (this.f8157b) {
                                    this.f8157b.clear();
                                    Set<String> setXt3 = this.cw.xt("scheme_list_data", Collections.synchronizedSet(new HashSet()));
                                    if (setXt3 != null && !setXt3.isEmpty()) {
                                        Iterator<String> it3 = setXt3.iterator();
                                        while (it3.hasNext()) {
                                            this.f8157b.add(it3.next());
                                        }
                                    }
                                }
                                synchronized (this.e) {
                                    this.e.clear();
                                    Set<String> setXt4 = this.cw.xt("top_scheme_list_data", Collections.synchronizedSet(new HashSet()));
                                    if (setXt4 != null && !setXt4.isEmpty()) {
                                        Iterator<String> it4 = setXt4.iterator();
                                        while (it4.hasNext()) {
                                            this.e.add(it4.next());
                                        }
                                    }
                                }
                                String strXt15 = this.cw.xt("download_sdk_config", "");
                                this.gx = strXt15;
                                if (TextUtils.isEmpty(strXt15)) {
                                    strXt7 = this.cw.xt("thread_config", "");
                                    if (TextUtils.isEmpty(strXt7)) {
                                    }
                                } else {
                                    try {
                                        this.f8158c = new JSONObject(this.gx);
                                    } catch (JSONException e7) {
                                        vl.cw("TTSdkSettings", e7);
                                    }
                                    strXt7 = this.cw.xt("thread_config", "");
                                    if (TextUtils.isEmpty(strXt7)) {
                                        try {
                                            this.yb = new JSONObject(strXt7);
                                            com.bytedance.sdk.openadsdk.core.h.j.xt();
                                        } catch (JSONException e8) {
                                            vl.cw("TTSdkSettings", e8);
                                        }
                                        this.ov = this.cw.xt("call_stack_rate", 0.0f);
                                        this.rs = this.cw.xt("read_video_from_cache", 1);
                                        this.jl = this.cw.xt("brand_video_cache_count", 2);
                                        this.o = this.cw.xt("enable_bw_screen_detection", false);
                                        this.el = this.cw.xt("splash_card_show_max_count", 3);
                                        this.x = com.bytedance.sdk.openadsdk.core.ae.xt.j(this.cw.xt("clog_config", this.fs));
                                        this.ch = com.bytedance.sdk.openadsdk.core.dislike.r.j(this.cw.xt("oncall_upload", ""));
                                        this.s = this.cw.xt("check_live_room", false);
                                        this.to = this.cw.xt("can_init_live", true);
                                        this.ej = this.cw.xt("new_app_list", false);
                                        strXt8 = this.cw.xt("plugin_update_state", "");
                                        if (TextUtils.isEmpty(strXt8)) {
                                            try {
                                                this.ot = new JSONObject(strXt8);
                                            } catch (JSONException e9) {
                                                vl.j(e9);
                                            }
                                            strXt9 = this.cw.xt("antispam_autoclick_detect", "");
                                            if (TextUtils.isEmpty(strXt9)) {
                                                try {
                                                    this.cb = new JSONObject(strXt9);
                                                    com.bytedance.sdk.component.panglearmor.xt.up.j().j(this.cb);
                                                } catch (JSONException e10) {
                                                    vl.j(e10);
                                                }
                                                strXt10 = this.cw.xt("app_live_config", "");
                                                if (!TextUtils.isEmpty(strXt10)) {
                                                    try {
                                                        this.so = xt.j(new JSONObject(strXt10));
                                                    } catch (JSONException unused2) {
                                                    }
                                                }
                                                this.by = this.cw.xt("pglam_main_enable", 0);
                                                this.yu = this.cw.xt("pglam_dns_check_enable", 0);
                                                this.f145if = this.cw.xt("pglam_clazz_check", "");
                                                this.os = this.cw.xt("ud_enable", 1);
                                                this.xj = zw().getInt("is_kv_cache_type", 0);
                                                this.lo = zw().getInt("kv_init_type", 0);
                                                this.uo = this.cw.xt("open_dl_type", 0);
                                                this.nv = this.cw.xt("app_dl_scheme_list", "");
                                                iXt = this.cw.xt("lp_url_sw", 0);
                                                this.vr = iXt;
                                                if (iXt == 1) {
                                                    this.id = mm().xt("lp_list", "");
                                                }
                                                this.kj = zw().getString(FileAttachment.KEY_MD5, "");
                                                String string = zw().getString("url", "");
                                                this.hk = string;
                                                com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.kj, string);
                                                this.fk = this.cw.xt("is_open_isw", 1);
                                                strXt11 = this.cw.xt("live_sdk_conf", this.fs);
                                                if (!TextUtils.isEmpty(strXt11)) {
                                                    this.im = gx.j(strXt11);
                                                }
                                                this.up = this.cw.xt("npth_enable_type", 0);
                                                this.fp = this.cw.xt("scheme_get_type", 0);
                                                this.ym = this.cw.xt("scheme_get_num", 1);
                                                this.sf = this.cw.xt("if_query_all_package", 0);
                                                this.fj = this.cw.xt("is_sp_send_meta", true);
                                                this.zi = ae.j(this.cw.xt("opt_config", ""));
                                                this.fz = m.j(this.cw.xt("kv_config", ""));
                                                this.zw = this.cw.xt("is_first_plugin_resources", false);
                                                this.lw = this.cw.xt("m_vids_join", 0);
                                                this.xc = this.cw.xt("mini_event_upload_version", 0);
                                                this.lc = this.cw.xt("bg_web_readd_t", SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                                                this.vu = this.cw.xt("title_priority", 0);
                                                this.lg = this.cw.xt("splash_video_opt_enable", 0);
                                                this.ag = this.cw.xt("gesture_through_enable", 0);
                                                this.qf = this.cw.xt("refresh_req_num", 2);
                                                this.vm = this.cw.xt("refresh_max_times", 1);
                                                this.mz = this.cw.xt("settings_open", 1);
                                                this.mp = this.cw.xt("shake_trigger_control", 0);
                                                this.xa = this.cw.xt("preload_switch", false);
                                                this.si = this.cw.xt("preload_time_point", 0);
                                                this.ar = this.cw.xt("is_adapt_density", false);
                                                this.nw = this.cw.xt("app_info_cache_switch", false);
                                                this.zd = this.cw.xt("disable_easy_playable", false);
                                                this.yv = this.cw.xt("enable_target_34", 1);
                                                this.bh = this.cw.xt("enable_xm_market", 1);
                                                this.rf = this.cw.xt("disable_repeat_render", true);
                                                this.tv = this.cw.xt("status_bar_adapt", 1);
                                                this.qn = this.cw.xt("view_check_by_window", false);
                                                this.mc = this.cw.xt("shake_twist_bind_show", false);
                                                this.fv = this.cw.xt("view_check_by_click", false);
                                                gq.xt(this.cw);
                                                e.xt(this.cw);
                                                com.bytedance.sdk.openadsdk.core.tj.tl.j(this.cw);
                                                mi.xt(this.cw);
                                                p.j(this.cw);
                                                la.j(this.cw);
                                                strXt12 = this.cw.xt("video_cache_config", "");
                                                if (!TextUtils.isEmpty(strXt12)) {
                                                    try {
                                                        JSONObject jSONObject2 = new JSONObject(strXt12);
                                                        this.ig = jSONObject2;
                                                        com.bykv.vk.openvk.component.video.j.j.j(jSONObject2);
                                                    } catch (JSONException e11) {
                                                        vl.j(e11);
                                                    }
                                                }
                                                strXt13 = this.cw.xt("log_rate_conf", "");
                                                if (!TextUtils.isEmpty(strXt13)) {
                                                    try {
                                                        this.qg = new JSONObject(strXt13);
                                                    } catch (Exception unused3) {
                                                    }
                                                }
                                                try {
                                                    this.ih = this.cw.xt("ad_slot_conf_block", "");
                                                    jSONObject = new JSONObject(this.ih);
                                                    if (jSONObject.length() > 0) {
                                                        this.km.clear();
                                                        Iterator<String> itKeys = jSONObject.keys();
                                                        while (itKeys.hasNext()) {
                                                            String next = itKeys.next();
                                                            this.km.put(next, jSONObject.opt(next));
                                                        }
                                                    }
                                                } catch (Exception unused4) {
                                                }
                                                g();
                                            } else {
                                                strXt10 = this.cw.xt("app_live_config", "");
                                                if (!TextUtils.isEmpty(strXt10)) {
                                                }
                                                this.by = this.cw.xt("pglam_main_enable", 0);
                                                this.yu = this.cw.xt("pglam_dns_check_enable", 0);
                                                this.f145if = this.cw.xt("pglam_clazz_check", "");
                                                this.os = this.cw.xt("ud_enable", 1);
                                                this.xj = zw().getInt("is_kv_cache_type", 0);
                                                this.lo = zw().getInt("kv_init_type", 0);
                                                this.uo = this.cw.xt("open_dl_type", 0);
                                                this.nv = this.cw.xt("app_dl_scheme_list", "");
                                                iXt = this.cw.xt("lp_url_sw", 0);
                                                this.vr = iXt;
                                                if (iXt == 1) {
                                                }
                                                this.kj = zw().getString(FileAttachment.KEY_MD5, "");
                                                String string2 = zw().getString("url", "");
                                                this.hk = string2;
                                                com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.kj, string2);
                                                this.fk = this.cw.xt("is_open_isw", 1);
                                                strXt11 = this.cw.xt("live_sdk_conf", this.fs);
                                                if (!TextUtils.isEmpty(strXt11)) {
                                                }
                                                this.up = this.cw.xt("npth_enable_type", 0);
                                                this.fp = this.cw.xt("scheme_get_type", 0);
                                                this.ym = this.cw.xt("scheme_get_num", 1);
                                                this.sf = this.cw.xt("if_query_all_package", 0);
                                                this.fj = this.cw.xt("is_sp_send_meta", true);
                                                this.zi = ae.j(this.cw.xt("opt_config", ""));
                                                this.fz = m.j(this.cw.xt("kv_config", ""));
                                                this.zw = this.cw.xt("is_first_plugin_resources", false);
                                                this.lw = this.cw.xt("m_vids_join", 0);
                                                this.xc = this.cw.xt("mini_event_upload_version", 0);
                                                this.lc = this.cw.xt("bg_web_readd_t", SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                                                this.vu = this.cw.xt("title_priority", 0);
                                                this.lg = this.cw.xt("splash_video_opt_enable", 0);
                                                this.ag = this.cw.xt("gesture_through_enable", 0);
                                                this.qf = this.cw.xt("refresh_req_num", 2);
                                                this.vm = this.cw.xt("refresh_max_times", 1);
                                                this.mz = this.cw.xt("settings_open", 1);
                                                this.mp = this.cw.xt("shake_trigger_control", 0);
                                                this.xa = this.cw.xt("preload_switch", false);
                                                this.si = this.cw.xt("preload_time_point", 0);
                                                this.ar = this.cw.xt("is_adapt_density", false);
                                                this.nw = this.cw.xt("app_info_cache_switch", false);
                                                this.zd = this.cw.xt("disable_easy_playable", false);
                                                this.yv = this.cw.xt("enable_target_34", 1);
                                                this.bh = this.cw.xt("enable_xm_market", 1);
                                                this.rf = this.cw.xt("disable_repeat_render", true);
                                                this.tv = this.cw.xt("status_bar_adapt", 1);
                                                this.qn = this.cw.xt("view_check_by_window", false);
                                                this.mc = this.cw.xt("shake_twist_bind_show", false);
                                                this.fv = this.cw.xt("view_check_by_click", false);
                                                gq.xt(this.cw);
                                                e.xt(this.cw);
                                                com.bytedance.sdk.openadsdk.core.tj.tl.j(this.cw);
                                                mi.xt(this.cw);
                                                p.j(this.cw);
                                                la.j(this.cw);
                                                strXt12 = this.cw.xt("video_cache_config", "");
                                                if (!TextUtils.isEmpty(strXt12)) {
                                                }
                                                strXt13 = this.cw.xt("log_rate_conf", "");
                                                if (!TextUtils.isEmpty(strXt13)) {
                                                }
                                                this.ih = this.cw.xt("ad_slot_conf_block", "");
                                                jSONObject = new JSONObject(this.ih);
                                                if (jSONObject.length() > 0) {
                                                }
                                                g();
                                            }
                                        } else {
                                            strXt9 = this.cw.xt("antispam_autoclick_detect", "");
                                            if (TextUtils.isEmpty(strXt9)) {
                                            }
                                        }
                                    } else {
                                        this.ov = this.cw.xt("call_stack_rate", 0.0f);
                                        this.rs = this.cw.xt("read_video_from_cache", 1);
                                        this.jl = this.cw.xt("brand_video_cache_count", 2);
                                        this.o = this.cw.xt("enable_bw_screen_detection", false);
                                        this.el = this.cw.xt("splash_card_show_max_count", 3);
                                        this.x = com.bytedance.sdk.openadsdk.core.ae.xt.j(this.cw.xt("clog_config", this.fs));
                                        this.ch = com.bytedance.sdk.openadsdk.core.dislike.r.j(this.cw.xt("oncall_upload", ""));
                                        this.s = this.cw.xt("check_live_room", false);
                                        this.to = this.cw.xt("can_init_live", true);
                                        this.ej = this.cw.xt("new_app_list", false);
                                        strXt8 = this.cw.xt("plugin_update_state", "");
                                        if (TextUtils.isEmpty(strXt8)) {
                                        }
                                    }
                                }
                            } else {
                                this.qa = this.cw.xt("stats_batch", 5);
                                this.rr = this.cw.xt("switch_audio_focus", 0);
                                this.v = this.cw.xt("download_receiver_enable", 1);
                                this.ln = this.cw.xt("event_switch", this.wf);
                                this.xt = this.cw.xt("pre_fetch_cnt", 10);
                                this.q = this.cw.xt("if_both_open", 0);
                                this.h = this.cw.xt("tpl_infos", this.fs);
                                this.pm = this.cw.xt("gnd_prefetch_cache_ttl", 0L);
                                this.ay = this.cw.xt("gnd_prefetch_cache_size", 5);
                                this.zs = this.cw.xt("global_rate", 1.0f);
                                this.hh = this.cw.xt("app_list_control", 0);
                                this.ki = this.cw.xt("max_tpl_cnts", 100);
                                this.t = this.cw.xt("fetch_tpl_timeout_ctrl", 5000);
                                this.uq = this.cw.xt("interact_show_after_time", 500);
                                this.ik = this.cw.xt("fetch_tpl_timeout_ctrl_bad_device", 300);
                                this.ka = this.cw.xt("tpl_render_error_rate_h5", 4.5f);
                                this.wo = this.cw.xt("tpl_enable_render_timeout_opt", false);
                                this.u = this.cw.xt("tpl_render_error_rate_native", 1.0f);
                                this.mm = this.cw.xt(cj.q, false);
                                this.qo = this.cw.xt("mid_value", 8.5f);
                                this.ll = this.cw.xt("low_value", 7.3f);
                                this.oy = this.cw.xt("open_single_abi", false);
                                this.ju = this.cw.xt("show_callback_mult", 0);
                                this.fx = this.cw.xt("webview_cache_count", 3);
                                this.na = this.cw.xt("webview_cache_count_v3", 3);
                                this.gr = this.cw.xt("webview_render_concurrent_count", 2);
                                this.hu = this.cw.xt("policy_url", lx);
                                this.ek = Boolean.valueOf(this.cw.xt("use_mediation_map", false));
                                this.z = this.cw.xt("hit_app_list_time", 0L);
                                this.hl.clear();
                                this.kt = this.cw.xt("apm_pv_config", "");
                                this.xw = this.cw.xt("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
                                this.d = this.cw.xt("play_component_ugen_engine_url", "");
                                this.wi = this.cw.xt("ad_pkg_info_url", "apps.bytesfield.com");
                                this.tk = this.cw.xt("sp_key_if_sp_cache", 1);
                                this.az = this.cw.xt("express_gesture_enable", 0);
                                this.i = this.cw.xt("enable_download_proto", 1);
                                this.av = this.cw.xt("app_express_gesture_priority", -1);
                                this.ve = this.cw.xt("splash_close_text", "跳过");
                                this.f8156a = this.cw.xt("network_module", 1);
                                com.bytedance.sdk.component.xt.j.j.j.j().j(this.f8156a == 2);
                                this.m = this.cw.xt("web_upload_enable", 0);
                                setXt = this.cw.xt("web_upload_content_type", Collections.synchronizedSet(new HashSet()));
                                this.ae.clear();
                                if (setXt != null) {
                                    it2 = setXt.iterator();
                                    while (it2.hasNext()) {
                                    }
                                }
                                this.tl = this.cw.xt("web_upload_send_restowv", 0);
                                this.g = this.cw.xt("web_upload_max_single_file", 2);
                                this.oq = this.cw.xt("web_upload_max_zip_file", 5);
                                this.ws = this.cw.xt("web_upload_max_retry", 0);
                                this.vl = this.cw.xt("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
                                this.jy = this.cw.xt("web_upload_storage_type", 0);
                                this.qv = this.cw.xt("web_upload_report_only_wifi", 0);
                                setXt2 = this.cw.xt("hit_app_list_data", Collections.synchronizedSet(new HashSet()));
                                if (setXt2 != null) {
                                    it = setXt2.iterator();
                                    while (it.hasNext()) {
                                    }
                                }
                                synchronized (this.f8157b) {
                                }
                            }
                        } else {
                            strXt6 = this.cw.xt("http_drop", "");
                            if (TextUtils.isEmpty(strXt6)) {
                            }
                        }
                    } else {
                        strXt5 = this.cw.xt("pitaya_business_conf", "");
                        if (TextUtils.isEmpty(strXt5)) {
                        }
                    }
                } else {
                    this.dj = this.cw.xt("disable_show_url", 0);
                    strXt4 = this.cw.xt("sensor_direction", "");
                    if (TextUtils.isEmpty(strXt4)) {
                    }
                }
            } else {
                strXt2 = this.cw.xt("dl_notification", "");
                if (!TextUtils.isEmpty(strXt2)) {
                }
                strXt3 = this.cw.xt("live_stream_cof", "");
                if (TextUtils.isEmpty(strXt3)) {
                }
            }
        }
    }

    public long ja() {
        if (this.pm == -1) {
            this.pm = xt().xt("gnd_prefetch_cache_ttl", 0L);
        }
        return this.pm;
    }

    public int jl() {
        if (this.uq == Integer.MAX_VALUE) {
            this.uq = xt().xt("interact_show_after_time", 500);
        }
        return this.uq;
    }

    public boolean jy() {
        if (this.mi == Integer.MIN_VALUE) {
            this.mi = xt().xt("enable_zaid", 0);
        }
        return this.mi != 0;
    }

    public int k() {
        if (this.ol == Integer.MAX_VALUE) {
            this.ol = xt().xt("splash_check_type", 1);
        }
        return this.ol;
    }

    public boolean ka() {
        if (this.mz == Integer.MAX_VALUE) {
            this.mz = xt().xt("settings_open", 1);
        }
        return this.mz == 1;
    }

    public JSONObject kc() {
        if (this.qg == null) {
            try {
                this.qg = new JSONObject(xt().xt("log_rate_conf", ""));
            } catch (Exception unused) {
            }
        }
        return this.qg;
    }

    public String ki() {
        if (TextUtils.isEmpty(this.wi)) {
            this.wi = xt().xt("ad_pkg_info_url", "apps.bytesfield.com");
        }
        if (TextUtils.isEmpty(this.wi)) {
            this.wi = "apps.bytesfield.com";
        }
        return this.wi;
    }

    public boolean kj() {
        return this.ej;
    }

    public boolean kk() {
        return this.et;
    }

    public boolean l() {
        if (this.rr == Integer.MAX_VALUE) {
            this.rr = xt().xt("switch_audio_focus", 0);
        }
        return this.rr == 1;
    }

    public long la() {
        if (this.aq == this.zz) {
            this.aq = xt().xt("ext_use_type", this.zz);
        }
        return this.aq;
    }

    public int lc() {
        return this.xj;
    }

    public String lg() {
        if (this.vr != 1) {
            return "";
        }
        if (!TextUtils.isEmpty(this.id)) {
            return this.id;
        }
        String strXt = mm().xt("lp_list", this.id);
        this.id = strXt;
        return strXt;
    }

    public int ll() {
        if (this.lw == Integer.MAX_VALUE) {
            this.lw = xt().xt("m_vids_join", 0);
        }
        int i = this.lw;
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public JSONObject ln() {
        return this.ja;
    }

    public int lo() {
        return this.yu;
    }

    public boolean lv() {
        return this.qn;
    }

    public int lx() {
        if (this.fx == Integer.MAX_VALUE) {
            this.fx = xt().xt("webview_cache_count", 3);
        }
        int i = this.fx;
        if (i < 0) {
            return 3;
        }
        return i;
    }

    public void mi() {
        this.uc = "api-access.pangolin-sdk-toutiao-b.com";
    }

    public int mp() {
        return this.si;
    }

    public boolean mz() {
        if (this.os == 1) {
            this.os = xt().xt("ud_enable", 1);
        }
        return this.os == 1;
    }

    public float n() {
        if (this.ov < 0.0f) {
            this.ov = xt().xt("call_stack_rate", 0.0f);
        }
        return this.ov;
    }

    public List<String> na() {
        if (this.z + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.hl.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public int nd() {
        if (this.m == Integer.MAX_VALUE) {
            this.m = xt().xt("web_upload_enable", 0);
        }
        return this.m;
    }

    public boolean nt() {
        if (this.dj == Integer.MAX_VALUE) {
            this.dj = this.cw.xt("disable_show_url", 0);
        }
        return this.dj == 1;
    }

    public Set<String> nu() {
        if (this.e.size() == 0) {
            return null;
        }
        return this.e;
    }

    public float o() {
        if (this.ka == 0.0f) {
            this.ka = xt().xt("tpl_render_error_rate_h5", 4.5f);
        }
        return this.ka;
    }

    public int ol() {
        if (this.tl == Integer.MAX_VALUE) {
            this.tl = xt().xt("web_upload_send_restowv", 0);
        }
        return this.tl;
    }

    public boolean om() {
        if (this.hh == Integer.MAX_VALUE) {
            this.hh = xt().xt("app_list_control", 0);
        }
        return this.hh == 1;
    }

    public boolean oq() {
        return this.mp == 1;
    }

    public int os() {
        return this.jl;
    }

    public boolean ot() {
        return this.zi.j;
    }

    public List<String> ov() {
        if (this.z + 172800000 < System.currentTimeMillis()) {
            return null;
        }
        Map<String, Boolean> mapXt = s.xt(86400000L);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f8157b) {
            for (String str : this.f8157b) {
                if (!mapXt.containsKey(str.replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""))) {
                    arrayList.add(str);
                }
            }
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.bytedance.sdk.openadsdk.core.p.oq.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compare(String str2, String str3) {
                try {
                    return Integer.parseInt(Uri.parse(str2).getQueryParameter("tt_csj_scheme_priority")) - Integer.parseInt(Uri.parse(str3).getQueryParameter("tt_csj_scheme_priority"));
                } catch (Throwable unused) {
                    return 0;
                }
            }
        });
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ((String) arrayList.get(i)).replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""));
        }
        return arrayList;
    }

    public boolean oy() {
        return Build.VERSION.SDK_INT < this.xc;
    }

    public boolean p() {
        if (this.ln == this.wf) {
            this.ln = xt().xt("event_switch", this.wf);
        }
        return this.ln == 1;
    }

    public boolean pm() {
        return com.bytedance.sdk.openadsdk.core.h.m() && this.fk == 1;
    }

    public boolean px() {
        if (this.lg == Integer.MAX_VALUE) {
            this.lg = xt().xt("splash_video_opt_enable", 0);
        }
        return this.lg == 1;
    }

    public JSONObject pz() {
        return this.kk;
    }

    public int q() {
        if (this.jy == Integer.MAX_VALUE) {
            this.jy = xt().xt("web_upload_storage_type", 0);
        }
        return this.jy;
    }

    public JSONObject qa() {
        return this.hw;
    }

    public wq qb() {
        if (this.nd == null) {
            this.nd = wq.j(xt().xt("insert_js_config", ""));
        }
        return this.nd;
    }

    public boolean qe() {
        if (this.vu == Integer.MAX_VALUE) {
            this.vu = xt().xt("title_priority", 0);
        }
        return this.vu == 1;
    }

    public String qf() {
        if (TextUtils.isEmpty(this.hk)) {
            this.hk = zw().getString("url", "");
        }
        return this.hk;
    }

    public boolean qg() {
        return this.oy;
    }

    public boolean qo() {
        return this.sf == 1;
    }

    public String qv() {
        if (TextUtils.isEmpty(this.uc)) {
            this.uc = com.bytedance.sdk.openadsdk.core.cw.cw.j().r();
        }
        return this.uc;
    }

    public Set<String> rh() {
        Set<String> setXt;
        if (this.ae.isEmpty() && (setXt = xt().xt("web_upload_content_type", Collections.synchronizedSet(new HashSet()))) != null && setXt.size() != 0) {
            Iterator<String> it = setXt.iterator();
            while (it.hasNext()) {
                this.ae.add(it.next());
            }
        }
        return this.ae;
    }

    public String ri() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = xt().xt("play_component_ugen_engine_url", "");
        }
        return this.d;
    }

    public boolean rn() {
        if (this.f == Integer.MAX_VALUE) {
            this.f = xt().xt("opt_show_check", 0);
        }
        return this.f == 1;
    }

    public JSONObject rr() {
        return this.st;
    }

    public boolean rs() {
        if (this.ju == Integer.MAX_VALUE) {
            this.ju = xt().xt("show_callback_mult", 0);
        }
        return this.ju == 1;
    }

    public boolean ry() {
        if (this.zs == 2.1474836E9f) {
            this.zs = xt().xt("global_rate", 1.0f);
        }
        return ((float) ((int) this.zs)) == 1.0f;
    }

    public int s() {
        if (this.qa == 3) {
            this.qa = xt().xt("stats_batch", 5);
        }
        int i = this.qa;
        if (i <= 0 || i > 100) {
            return 5;
        }
        return i;
    }

    public int sf() {
        if (this.bh == Integer.MAX_VALUE) {
            this.bh = xt().xt("enable_xm_market", 1);
        }
        return this.bh;
    }

    public boolean sh() {
        return this.ua;
    }

    public JSONObject sm() {
        if (this.f8158c == null) {
            String strXt = xt().xt("download_sdk_config", "");
            this.gx = strXt;
            if (!TextUtils.isEmpty(strXt)) {
                try {
                    this.f8158c = new JSONObject(this.gx);
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
        return this.f8158c;
    }

    public boolean so() {
        return this.zi.cw;
    }

    public JSONObject st() {
        if (this.pz == null) {
            String strXt = xt().xt("http_drop", "");
            if (!TextUtils.isEmpty(strXt)) {
                try {
                    this.pz = new JSONObject(strXt);
                } catch (Exception e) {
                    vl.j(e);
                }
            }
        }
        return this.pz;
    }

    public String t() {
        if (TextUtils.isEmpty(this.ve)) {
            this.ve = xt().xt("splash_close_text", "跳过");
        }
        if (TextUtils.isEmpty(this.ve)) {
            this.ve = "跳过";
        }
        return this.ve;
    }

    public boolean tj() {
        if (this.k == Integer.MAX_VALUE) {
            this.k = xt().xt("adlog_debug", 0);
        }
        return this.k == 1;
    }

    public String tk() {
        if (TextUtils.isEmpty(this.hu)) {
            this.hu = xt().xt("policy_url", lx);
        }
        return this.hu;
    }

    public com.bytedance.sdk.component.r.j.xt tl() {
        if (this.nu == null) {
            this.nu = h.j(up());
        }
        if (h.xt() != 1) {
            return null;
        }
        return this.nu;
    }

    public int to() {
        int iXt = xt().xt("npth_enable_type", 0);
        this.up = iXt;
        return iXt;
    }

    public boolean u() {
        return this.fp != 1;
    }

    public boolean ua() {
        return this.fv;
    }

    public String uc() {
        if (TextUtils.isEmpty(this.xw)) {
            this.xw = xt().xt("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        }
        return this.xw;
    }

    public boolean uf() {
        if (this.qb == Integer.MAX_VALUE) {
            this.qb = 1;
        }
        return this.qb == 1;
    }

    public boolean uh() {
        return this.mc;
    }

    public int uq() {
        return com.bytedance.sdk.openadsdk.core.cw.up.j().g();
    }

    public long v() {
        if (this.ya == 2147483647L) {
            this.ya = xt().xt("adlog_interval", PushUIConfig.dismissTime);
        }
        return this.ya;
    }

    public m ve() {
        return this.fz;
    }

    public boolean vl() {
        if (this.w == -1) {
            this.w = xt().xt("enable_ttvideo", -1);
        }
        int i = this.w;
        if (i == 0) {
            return false;
        }
        return (i == 1 && (ch.mi() || ch.w())) ? false : true;
    }

    public boolean vm() {
        return this.xa;
    }

    public String[] vr() {
        String str = this.f145if;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.f145if.split("//");
    }

    public int vu() {
        if (this.lo == 0) {
            this.lo = zw().getInt("kv_init_type", 0);
        }
        return this.lo;
    }

    public boolean w() {
        boolean zXt = xt().xt("enable_apm_pv", false);
        this.px = zXt;
        return zXt;
    }

    public JSONObject wf() {
        return this.zk;
    }

    public int wi() {
        if (this.vm == Integer.MAX_VALUE) {
            this.vm = xt().xt("refresh_max_times", 1);
        }
        if (this.vm < 0) {
            this.vm = 1;
        }
        return this.vm;
    }

    public int wo() {
        int i = this.ym;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public int wq() {
        if (this.xq == Integer.MAX_VALUE) {
            this.xq = xt().xt("adlog_exception_batch", 100);
        }
        return this.xq;
    }

    public boolean ws() {
        if (this.az == Integer.MIN_VALUE) {
            this.az = xt().xt("express_gesture_enable", 0);
        }
        return this.az == 1;
    }

    public int x() {
        if (this.sm == Integer.MAX_VALUE) {
            this.sm = xt().xt("adlog_batch", 10);
        }
        return this.sm;
    }

    public int xc() {
        if (this.xj == 0) {
            this.xj = zw().getInt("is_kv_cache_type", 0);
        }
        return this.xj;
    }

    public synchronized boolean xj() {
        if (!sz) {
            er = this.zd;
            sz = true;
        }
        return er;
    }

    public gx xp() {
        return this.im;
    }

    public JSONObject xq() {
        return this.yb;
    }

    public com.bytedance.sdk.component.r.j.xt xt() {
        if (this.cw == null) {
            this.cw = h.j(cw());
        }
        return this.cw;
    }

    public boolean xw() {
        if (this.ag == Integer.MAX_VALUE) {
            this.ag = xt().xt("gesture_through_enable", 0);
        }
        return this.ag == 1;
    }

    public com.bytedance.sdk.openadsdk.core.dislike.r y() {
        return this.ch;
    }

    public com.bytedance.sdk.openadsdk.core.az.j.j ya() {
        if (this.rh == null) {
            this.rh = com.bytedance.sdk.openadsdk.core.az.j.j.j(xt().xt("white_check_config", ""));
        }
        return this.rh;
    }

    public boolean yb() {
        if (!this.wo) {
            this.wo = xt().xt("tpl_enable_render_timeout_opt", false);
        }
        return this.wo;
    }

    public long yl() {
        if (this.lc == 2147483647L) {
            this.lc = xt().xt("bg_web_readd_t", SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        }
        return this.lc;
    }

    public int ym() {
        if (this.y == Integer.MAX_VALUE) {
            this.y = xt().xt("vbtt", 5);
        }
        return this.y;
    }

    public boolean yu() {
        if (this.rs == Integer.MAX_VALUE) {
            this.rs = xt().xt("read_video_from_cache", 1);
        }
        return this.rs == 1;
    }

    public int z() {
        if (this.oq == Integer.MAX_VALUE) {
            this.oq = xt().xt("web_upload_max_zip_file", 5);
        }
        return this.oq;
    }

    public int zk() {
        if (this.yv == Integer.MAX_VALUE) {
            this.yv = xt().xt("enable_target_34", 1);
        }
        return this.yv;
    }

    public int zs() {
        if (this.ki == Integer.MAX_VALUE) {
            this.ki = xt().xt("max_tpl_cnts", 100);
        }
        return this.ki;
    }

    public String zz() {
        if (TextUtils.isEmpty(this.kt)) {
            this.kt = xt().xt("apm_pv_config", "");
        }
        return this.kt;
    }

    private void m(JSONObject jSONObject) {
        int length;
        SharedPreferences.Editor editorEdit;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_slot_conf_list");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return;
        }
        this.l.clear();
        dj();
        com.bytedance.sdk.component.r.j.xt xtVarTl = tl();
        SharedPreferences.Editor editorEdit2 = null;
        if (xtVarTl == null) {
            if (this.sh == null) {
                this.sh = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), up(), 0);
            }
            editorEdit = this.sh.edit();
        } else {
            editorEdit = null;
        }
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            j jVarCw = cw(jSONObjectOptJSONObject);
            if (jVarCw != null) {
                this.l.put(jVarCw.j, jVarCw);
                if (com.bytedance.sdk.openadsdk.core.cw.r.j().ae(jVarCw.cw())) {
                    if (editorEdit2 == null && this.ij != null) {
                        editorEdit2 = this.ij.edit();
                    }
                    if (editorEdit2 != null) {
                        editorEdit2.putString(kt(jVarCw.j), jSONObjectOptJSONObject.toString());
                    }
                }
                if (xtVarTl != null) {
                    xtVarTl.j(kt(jVarCw.j), jSONObjectOptJSONObject.toString());
                } else if (editorEdit != null) {
                    editorEdit.putString(kt(jVarCw.j), jSONObjectOptJSONObject.toString());
                }
                com.bytedance.sdk.openadsdk.tools.xt.j(jVarCw.j, jSONObjectOptJSONObject);
            }
        }
        if (editorEdit2 != null) {
            try {
                editorEdit2.commit();
            } catch (Throwable th) {
                vl.xt("TTSdkSetting", "saveSlotConfig failed:" + th.getMessage());
                return;
            }
        }
        if (editorEdit != null) {
            editorEdit.commit();
        }
    }

    private void r(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.m = 0;
            this.ae.clear();
            this.tl = 0;
            this.g = 2;
            this.oq = 5;
            this.ws = 0;
            this.vl = "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/";
            this.jy = 0;
            this.qv = 0;
            return;
        }
        this.m = jSONObject.optInt(cj.q, 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content_type");
        this.ae.clear();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.ae.add(strOptString);
                }
            }
        }
        this.tl = jSONObject.optInt("send_response_to_webview", 0);
        this.g = jSONObject.optInt("max_report_size_single", 2);
        this.oq = jSONObject.optInt("max_report_size_total", 5);
        this.ws = jSONObject.optInt("max_report_times", 0);
        this.vl = jSONObject.optString("report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
        this.jy = jSONObject.optInt("storage_type", 0);
        this.qv = jSONObject.optInt("report_only_wifi_enable", 0);
    }

    private int up(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("splash_check_type", 1);
        this.ol = iOptInt;
        if (iOptInt == 0 || iOptInt == 1) {
            return iOptInt;
        }
        return 1;
    }

    public boolean ae(String str) {
        return str == null || v.xt().w(str).vl == 1;
    }

    public String kt() {
        if (TextUtils.isEmpty(this.ri)) {
            String strXt = xt().xt("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
            this.ri = strXt;
            if (TextUtils.isEmpty(strXt)) {
                this.ri = "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
            }
        }
        return this.ri;
    }

    public boolean mi(String str) {
        if (TextUtils.isEmpty(str) || str.equals("http") || str.equals("https")) {
            return false;
        }
        if (this.uo == 0) {
            this.uo = xt().xt("open_dl_type", 0);
        }
        int i = this.uo;
        if (i == 0) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        return v(str);
    }

    public boolean oq(String str) {
        try {
            j jVarW = v.xt().w(String.valueOf(str));
            if (jVarW != null) {
                return jVarW.i != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public j w(String str) {
        if (str == null) {
            return cw(new JSONObject());
        }
        j jVarF = this.l.get(str);
        if (jVarF == null) {
            jVarF = f(str);
        }
        if (jVarF != null) {
            return jVarF;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return cw(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean up(String str) {
        return w(String.valueOf(str)).m == 1;
    }

    private j f(String str) {
        String strXt;
        com.bytedance.sdk.component.r.j.xt xtVarTl = tl();
        j jVarCw = null;
        try {
            if (xtVarTl == null) {
                if (this.sh == null) {
                    this.sh = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), up(), 0);
                }
                strXt = this.sh.getString(kt(str), "");
            } else {
                strXt = xtVarTl.xt(kt(str), "");
            }
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            jVarCw = cw(new JSONObject(strXt));
            this.l.put(str, jVarCw);
            return jVarCw;
        } catch (Throwable th) {
            vl.xt("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return jVarCw;
        }
    }

    private j tj(String str) {
        j jVarCw = null;
        try {
            dj();
            String string = this.ij.getString(kt(str), null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            jVarCw = cw(new JSONObject(string));
            this.l.put(str, jVarCw);
            return jVarCw;
        } catch (Throwable th) {
            vl.xt("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return jVarCw;
        }
    }

    private boolean v(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.nv)) {
            this.nv = xt().xt("app_dl_scheme_list", "");
        }
        if (TextUtils.isEmpty(this.nv)) {
            return false;
        }
        String[] strArrSplit = this.nv.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length == 0) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public int ae(int i) {
        int i2 = w(String.valueOf(i)).xt;
        if (i2 <= 0 || i2 > 5) {
            return 1;
        }
        return i2;
    }

    public int az(String str) {
        return i(String.valueOf(str)).kt;
    }

    public j i(String str) {
        if (str == null) {
            return cw(new JSONObject());
        }
        j jVarTj = this.l.get(str);
        if (jVarTj == null) {
            jVarTj = tj(str);
        }
        if (jVarTj != null) {
            return jVarTj;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return cw(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public int jy(String str) {
        int iXt;
        if (this.sj == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                iXt = this.sj.xt(MediationConstant.RIT_TYPE_BANNER);
                break;
            case "rewarded_video":
                iXt = this.sj.xt("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                iXt = this.sj.xt("fullscreen");
                break;
            case "embeded_ad":
                iXt = this.sj.xt(MediationConstant.RIT_TYPE_FEED);
                break;
            case "draw_ad":
                iXt = this.sj.xt(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                iXt = 5000;
                break;
        }
        if (iXt <= 0) {
            return 5000;
        }
        return iXt;
    }

    public int oq(int i) {
        return i(String.valueOf(i)).mi;
    }

    public boolean qv(String str) {
        try {
            j jVarI = v.xt().i(String.valueOf(str));
            if (jVarI != null) {
                return jVarI.i != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public int ws(String str) {
        int iJ;
        if (this.sj == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                iJ = this.sj.j(MediationConstant.RIT_TYPE_BANNER);
                break;
            case "rewarded_video":
                iJ = this.sj.j("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                iJ = this.sj.j("fullscreen");
                break;
            case "embeded_ad":
                iJ = this.sj.j(MediationConstant.RIT_TYPE_FEED);
                break;
            case "draw_ad":
                iJ = this.sj.j(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                iJ = 5000;
                break;
        }
        if (iJ <= 0) {
            return 5000;
        }
        return iJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p.up
    public void xt(final JSONObject jSONObject) {
        this.xw = jSONObject.optString("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        this.d = jSONObject.optString("play_component_ugen_engine_url", "");
        this.uc = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
        this.ri = jSONObject.optString("app_log_url", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.ed = jSONObject.optString("xpath");
        this.wq = jSONObject.optJSONObject("digest");
        this.uf = jSONObject.optLong("data_time");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
        up.xt xtVar = new up.xt();
        if (jSONObjectOptJSONObject != null) {
            xtVar.j(jSONObjectOptJSONObject.optLong("duration") * 1000);
            xtVar.j(jSONObjectOptJSONObject.optInt("max"));
            xtVar.j((float) jSONObjectOptJSONObject.optDouble("agg_multiple"));
        }
        this.y = jSONObject.optInt("vbtt", 5);
        this.nt = jSONObject.optInt("fetch_tpl_interval", 3600);
        this.hu = jSONObject.optString("privacy_url", lx);
        this.ek = Boolean.valueOf(jSONObject.optBoolean("use_mediation_map"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
        if (jSONObjectOptJSONObject2 != null) {
            xtVar.j(jSONObjectOptJSONObject2.optString("version"));
            xtVar.xt(jSONObjectOptJSONObject2.optString(RemoteMessageConst.MessageBody.PARAM));
        } else {
            com.bytedance.sdk.openadsdk.core.cw.up.j().ae();
        }
        this.rs = jSONObject.optInt("read_video_from_cache", 1);
        this.o = jSONObject.optBoolean("enable_bw_screen_detection", false);
        r(jSONObject.optJSONObject("web_upload"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
        this.qg = jSONObjectOptJSONObject3;
        if (jSONObjectOptJSONObject3 != null) {
            this.zs = (float) jSONObjectOptJSONObject3.optDouble("global_rate", 1.0d);
            if (this.qg.has("call_stack_rate")) {
                this.ov = (float) this.qg.optDouble("call_stack_rate");
            } else {
                this.ov = this.zs;
            }
        } else {
            this.zs = 1.0f;
        }
        this.n = jSONObject.optString("pyload_h5");
        this.nd = wq.j(jSONObject.optJSONObject("insert_js_config"));
        this.ol = up(jSONObject);
        vl.r("splashLoad", "setting-》mSplashCheckType=" + this.ol);
        this.q = jSONObject.optInt("if_both_open", 0);
        this.qb = jSONObject.optInt("support_tnc", Integer.MAX_VALUE);
        this.hh = jSONObject.optInt("al", 1);
        this.ki = jSONObject.optInt("max_tpl_cnts", 100);
        com.bytedance.sdk.openadsdk.core.cw.cw.j().j(jSONObject);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject4 != null) {
            this.yl = jSONObjectOptJSONObject4.optString("stats_url", "api-access.pangolin-sdk-toutiao1.com");
            this.al = jSONObjectOptJSONObject4.optInt("mini_game_preload", 1);
            this.qe = jSONObjectOptJSONObject4.optString("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
            this.px = jSONObjectOptJSONObject4.optBoolean("enable_apm_pv", false);
            this.oy = jSONObjectOptJSONObject4.optBoolean("open_single_abi", false);
            this.ju = jSONObjectOptJSONObject4.optBoolean("show_callback_mult", false) ? 1 : 0;
            this.t = jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl", 5000);
            this.uq = jSONObjectOptJSONObject4.optInt("interact_show_after_time", 500);
            this.ik = jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl_bad_device", 300);
            this.ka = (float) jSONObjectOptJSONObject4.optDouble("tpl_render_error_rate_h5", 4.5d);
            this.u = (float) jSONObjectOptJSONObject4.optDouble("tpl_render_error_rate_native", 1.0d);
            this.wo = jSONObjectOptJSONObject4.optBoolean("tpl_enable_render_timeout_opt", false);
            String strOptString = jSONObjectOptJSONObject4.optString("tpl_timeout_ctrl");
            if (!TextUtils.isEmpty(strOptString)) {
                this.sj = tj.cw(strOptString);
            }
            this.tk = jSONObjectOptJSONObject4.optInt("if_sp_cache", 1);
            xtVar.j(jSONObjectOptJSONObject4.optBoolean("is_spl_cache_remove_change", false));
            this.az = jSONObjectOptJSONObject4.optInt("express_gesture_enable", 0);
            this.i = jSONObjectOptJSONObject4.optInt("enable_download_proto", 1);
            this.av = jSONObjectOptJSONObject4.optInt("app_express_gesture_priority", -1);
            this.fx = jSONObjectOptJSONObject4.optInt("webview_cache_count", 3);
            this.na = jSONObjectOptJSONObject4.optInt("webview_cache_count_v3", 3);
            this.gr = jSONObjectOptJSONObject4.optInt("webview_render_concurrent_count", 2);
            this.wi = jSONObjectOptJSONObject4.optString("ad_pkg_info_url", "apps.bytesfield.com");
            this.ve = jSONObjectOptJSONObject4.optString("splash_close_text", "跳过");
            this.f8156a = jSONObjectOptJSONObject4.optInt("network_module", 1);
            xtVar.xt(jSONObjectOptJSONObject4.optInt("cypher_version", SessionCommand.COMMAND_CODE_SESSION_REWIND));
            com.bytedance.sdk.component.xt.j.j.j.j().j(this.f8156a != 2);
            this.k = jSONObjectOptJSONObject4.optInt("adlog_debug", 0);
            this.sm = jSONObjectOptJSONObject4.optInt("adlog_batch", 10);
            this.ya = jSONObjectOptJSONObject4.optLong("adlog_interval", PushUIConfig.dismissTime);
            this.xq = jSONObjectOptJSONObject4.optInt("adlog_exception_batch", 100);
            this.ff = jSONObjectOptJSONObject4.optInt("adlog_monitor", 1);
            this.w = jSONObjectOptJSONObject4.optInt("enable_ttvideo", -1);
            this.mi = jSONObjectOptJSONObject4.optInt("enable_zaid", 0);
            this.aq = jSONObjectOptJSONObject4.optLong("ext_use_type", this.zz);
            this.kc = jSONObjectOptJSONObject4.optInt("enable_dl_ext", this.ry);
            this.v = jSONObjectOptJSONObject4.optInt("download_receiver_enable", 1);
            this.j = jSONObjectOptJSONObject4.optInt("launch_strategy", 0);
            this.tj = jSONObjectOptJSONObject4.optInt("dl_popup_duration", 1000);
            this.f = jSONObjectOptJSONObject4.optInt("opt_show_check", 0);
            this.mp = jSONObjectOptJSONObject4.optInt("shake_trigger_control", 0);
            this.st = jSONObjectOptJSONObject4.optJSONObject("pitaya_general_settings");
            this.pz = jSONObjectOptJSONObject4.optJSONObject("http_drop");
            this.qa = jSONObjectOptJSONObject4.optInt("stats_batch", 5);
            this.kk = jSONObjectOptJSONObject4.optJSONObject("live_stream_cof");
            this.hw = jSONObjectOptJSONObject4.optJSONObject("dl_notification");
            this.dj = jSONObjectOptJSONObject4.optInt("disable_show_url", 0);
            this.zk = jSONObjectOptJSONObject4.optJSONObject("sensor_direction");
            this.ja = jSONObjectOptJSONObject4.optJSONObject("pitaya_business_conf");
            xtVar.cw(jSONObjectOptJSONObject4.optInt("spl_cache_conf", 14));
            xtVar.r(jSONObjectOptJSONObject4.optInt("spl_thread_conf", 1));
            xtVar.up(jSONObjectOptJSONObject4.optInt("spl_common_conf", 0));
            xtVar.m(jSONObjectOptJSONObject4.optInt("spl_cache_expired", 0));
            xtVar.cw(jSONObjectOptJSONObject4.optString("drop_cache_black_conf", ""));
            xtVar.j(this.ja);
            xtVar.ae(jSONObjectOptJSONObject4.optInt("splash_render_timeout_backup", 100));
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("client_intelligence_conf");
            if (jSONObjectOptJSONObject5 != null) {
                this.uh = jSONObjectOptJSONObject5.optBoolean("net_rating");
                this.lv = jSONObjectOptJSONObject5.optJSONObject("net_rating_config");
                this.ua = jSONObjectOptJSONObject5.optBoolean("device_rating");
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("bytebench_rating");
            if (jSONObjectOptJSONObject6 != null) {
                this.mm = jSONObjectOptJSONObject6.optBoolean(cj.q);
                this.qo = (float) jSONObjectOptJSONObject6.optDouble("mid_value");
                this.ll = (float) jSONObjectOptJSONObject6.optDouble("low_value");
            }
            this.ln = jSONObjectOptJSONObject4.optInt("event_switch", this.wf);
            this.rr = jSONObjectOptJSONObject4.optInt("switch_audio_focus", 0);
            this.kt = jSONObjectOptJSONObject4.optString("apm_pv_config", "");
            this.el = jSONObjectOptJSONObject4.optInt("splash_card_show_max_count", 3);
            this.xt = jSONObjectOptJSONObject4.optInt("pre_fetch_cnt", 10);
            this.ay = jSONObjectOptJSONObject4.optInt("gnd_prefetch_cache_size", 5);
            this.pm = jSONObjectOptJSONObject4.optLong("gnd_prefetch_cache_ttl", 0L);
            this.rh = com.bytedance.sdk.openadsdk.core.az.j.j.j(jSONObjectOptJSONObject4.optJSONObject("white_check_config"));
            this.fp = jSONObjectOptJSONObject4.optInt("scheme_get_type", 0);
            this.ym = jSONObjectOptJSONObject4.optInt("scheme_get_num", 1);
            this.sf = jSONObjectOptJSONObject4.optInt("if_query_all_package", 0);
            this.x = com.bytedance.sdk.openadsdk.core.ae.xt.j(jSONObjectOptJSONObject4.optJSONObject("clog_config"));
            this.ch = com.bytedance.sdk.openadsdk.core.dislike.r.j(jSONObjectOptJSONObject4.optJSONObject("oncall_upload"));
            this.s = jSONObjectOptJSONObject4.optBoolean("check_live_room", false);
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("pglam");
            if (jSONObjectOptJSONObject7 != null) {
                this.by = jSONObjectOptJSONObject7.optInt("pglam_main_enable", 0);
                this.yu = jSONObjectOptJSONObject7.optInt("pglam_dns_check_enable", 0);
                this.f145if = jSONObjectOptJSONObject7.optString("pglam_clazz_check", "");
            }
            this.os = jSONObjectOptJSONObject4.optInt("ud_enable", 1);
            this.yb = jSONObjectOptJSONObject4.optJSONObject("thread_config");
            com.bytedance.sdk.openadsdk.core.h.j.xt();
            this.ej = jSONObjectOptJSONObject4.optBoolean("new_app_list", false);
            this.so = xt.j(jSONObjectOptJSONObject4.optJSONObject("app_live_config"));
            this.ot = jSONObjectOptJSONObject4.optJSONObject("plugin_update_state");
            this.cb = jSONObjectOptJSONObject4.optJSONObject("antispam_autoclick_detect");
            com.bytedance.sdk.component.panglearmor.xt.up.j().j(this.cb);
            this.fk = jSONObjectOptJSONObject4.optInt("is_open_isw", 1);
            this.xj = jSONObjectOptJSONObject4.optInt("is_kv_cache_type", 0);
            this.lo = jSONObjectOptJSONObject4.optInt("kv_init_type", 0);
            this.uo = jSONObjectOptJSONObject4.optInt("open_dl_type", 0);
            this.nv = jSONObjectOptJSONObject4.optString("app_dl_scheme_list", "");
            int iOptInt = jSONObjectOptJSONObject4.optInt("lp_url_sw", 0);
            this.vr = iOptInt;
            if (iOptInt == 1) {
                this.id = jSONObjectOptJSONObject4.optString("lp_list", "");
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("uchain");
            if (jSONObjectOptJSONObject8 != null) {
                String strOptString2 = jSONObjectOptJSONObject8.optString(FileAttachment.KEY_MD5, "");
                String strOptString3 = jSONObjectOptJSONObject8.optString("url", "");
                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    this.kj = strOptString2;
                    this.hk = strOptString3;
                }
            }
            com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.kj, this.hk);
            this.lw = jSONObjectOptJSONObject4.optInt("m_vids_join", 0);
            this.xc = jSONObjectOptJSONObject4.optInt("mini_event_upload_version", 0);
            this.lc = jSONObjectOptJSONObject4.optLong("bg_web_readd_t", SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            this.vu = jSONObjectOptJSONObject4.optInt("title_priority", 0);
            this.lg = jSONObjectOptJSONObject4.optInt("splash_video_opt_enable", 0);
            this.ag = jSONObjectOptJSONObject4.optInt("gesture_through_enable", 0);
            this.qf = jSONObjectOptJSONObject4.optInt("refresh_req_num", 2);
            this.vm = jSONObjectOptJSONObject4.optInt("refresh_max_times", 1);
            zw().edit().putBoolean("_use_pl_", jSONObjectOptJSONObject4.optBoolean("_use_pl_", false)).apply();
            this.up = jSONObjectOptJSONObject4.optInt("npth_enable_type", 0);
            this.fj = jSONObjectOptJSONObject4.optBoolean("is_sp_send_meta", true);
            this.zi = ae.j(jSONObjectOptJSONObject4.optString("opt_config"));
            this.fz = m.j(jSONObjectOptJSONObject4.optString("kv_config"));
            this.xa = jSONObjectOptJSONObject4.optBoolean("preload_switch", false);
            this.si = jSONObjectOptJSONObject4.optInt("preload_time_point", 0);
            this.ar = jSONObjectOptJSONObject4.optBoolean("is_adapt_density", false);
            this.zd = jSONObjectOptJSONObject4.optBoolean("disable_easy_playable", false);
            this.yv = jSONObjectOptJSONObject4.optInt("enable_target_34", 1);
            this.bh = jSONObjectOptJSONObject4.optInt("enable_xm_market", 1);
            this.nw = jSONObjectOptJSONObject4.optBoolean("app_info_cache_switch", false);
            this.rf = jSONObjectOptJSONObject4.optBoolean("disable_repeat_render", true);
            this.tv = jSONObjectOptJSONObject4.optInt("status_bar_adapt", 1);
            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject4.optJSONObject("view_report_opt");
            if (jSONObjectOptJSONObject9 != null) {
                this.qn = jSONObjectOptJSONObject9.optBoolean("view_check_by_window", false);
                this.mc = jSONObjectOptJSONObject9.optBoolean("shake_twist_bind_show", false);
                this.fv = jSONObjectOptJSONObject9.optBoolean("view_check_by_click", false);
            }
            rn.j();
            this.zw = jSONObjectOptJSONObject4.optBoolean("is_first_plugin_resources", false);
            int iOptInt2 = jSONObjectOptJSONObject4.optInt("open_webview_count");
            MultiWebview.setMaxWebViewCount(iOptInt2);
            xt().j("open_webview_count", iOptInt2);
            new com.bytedance.sdk.openadsdk.core.p.j.xt().j(jSONObjectOptJSONObject4);
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("download_config");
        if (jSONObjectOptJSONObject10 != null) {
            xtVar.tl(jSONObjectOptJSONObject10.optInt("if_storage_internal", 1));
        }
        xtVar.j();
        gq.xt(jSONObject);
        e.j(jSONObject);
        la.j(jSONObject);
        com.bytedance.sdk.openadsdk.core.tj.tl.j(jSONObject);
        mi.j(jSONObject);
        new com.bytedance.sdk.openadsdk.core.r.xt("h5_resource_sync").xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.p.oq.1
            @Override // java.lang.Runnable
            public void run() {
                p.j(jSONObject, new p.j() { // from class: com.bytedance.sdk.openadsdk.core.p.oq.1.1
                    @Override // com.bytedance.sdk.openadsdk.core.tj.p.j
                    public void j(p.cw cwVar) {
                        p.j(oq.this.cw, cwVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tj.p.j
                    public void xt(p.cw cwVar) {
                        p.xt(oq.this.cw, cwVar);
                    }
                });
            }
        });
        pz.j(jSONObject);
        this.z = System.currentTimeMillis();
        this.hl.clear();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spam_app_list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString4 = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString4)) {
                    this.hl.add(strOptString4);
                }
            }
        }
        synchronized (this.f8157b) {
            this.f8157b.clear();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("scheme_check_list");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString5 = jSONArrayOptJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(strOptString5)) {
                        this.f8157b.add(strOptString5);
                    }
                }
            }
        }
        synchronized (this.e) {
            this.e.clear();
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("top_scheme_list");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    String strOptString6 = jSONArrayOptJSONArray3.optString(i3);
                    if (!TextUtils.isEmpty(strOptString6)) {
                        this.e.add(strOptString6);
                    }
                }
            }
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("download_sdk_config");
        if (jSONObjectOptJSONObject11 != null) {
            this.gx = jSONObjectOptJSONObject11.toString();
        } else {
            this.gx = "";
        }
        this.f8158c = jSONObjectOptJSONObject11;
        try {
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("ad_slot_conf_block");
            if (jSONObjectOptJSONObject12 != null) {
                this.ih = jSONObjectOptJSONObject12.toString();
                this.km.clear();
                Iterator<String> itKeys = jSONObjectOptJSONObject12.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.km.put(next, jSONObjectOptJSONObject12.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.cw.cw.j().g() || !com.bytedance.sdk.openadsdk.core.oq.i().la()) {
            m(jSONObject);
        }
        com.bytedance.sdk.openadsdk.tools.xt.cw(15, this.uc);
        if (com.bytedance.sdk.openadsdk.tools.xt.j()) {
            JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("test_tool_urls") : null;
            if (jSONObjectOptJSONObject13 != null) {
                if (jSONObjectOptJSONObject13.has("qa_tool_host")) {
                    try {
                        String host = new URL(jSONObjectOptJSONObject13.optString("qa_tool_host")).getHost();
                        if (!TextUtils.isEmpty(host)) {
                            com.bytedance.sdk.openadsdk.core.oq.i().oq(host);
                        }
                    } catch (MalformedURLException unused2) {
                    }
                }
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.oq.i().kc())) {
                    if (jSONObjectOptJSONObject13.has("ad_preview_url")) {
                        com.bytedance.sdk.openadsdk.core.oq.i().qv(jSONObjectOptJSONObject13.optString("ad_preview_url"));
                    }
                    if (jSONObjectOptJSONObject13.has("basic_info_url")) {
                        com.bytedance.sdk.openadsdk.core.oq.i().vl(jSONObjectOptJSONObject13.optString("basic_info_url"));
                    }
                }
            }
        }
        this.jl = jSONObject.optInt("pre_cache_brand_count", this.jl);
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("video_cache_config");
        this.ig = jSONObjectOptJSONObject14;
        if (jSONObjectOptJSONObject14 != null) {
            com.bykv.vk.openvk.component.video.j.j.j(jSONObjectOptJSONObject14);
        }
        g();
        fj();
        com.bytedance.sdk.openadsdk.core.ae.cw.j(this.x);
        zi();
    }

    public boolean tl(String str) {
        return str == null || v.xt().i(str).jy == 0;
    }

    public int up(int i) {
        return Math.max(w(String.valueOf(i)).g, 0);
    }

    public int vl(String str) {
        return w(str).tl;
    }

    public boolean av(String str) {
        return w(str).xt() == 1;
    }

    public boolean qv(int i) {
        return w(String.valueOf(i)).av;
    }

    public int tl(int i) {
        return w(String.valueOf(i)).ae;
    }

    public int g(String str) {
        return str == null ? TTAdConstant.STYLE_SIZE_RADIO_3_2 : v.xt().w(str).ws;
    }

    public int g(int i) {
        int i2 = i(String.valueOf(i)).w;
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return i2;
        }
        return 2;
    }

    public int m(String str) {
        return i(str).az;
    }

    public int m(int i) {
        return Math.max(w(String.valueOf(i)).oq, 0);
    }

    public boolean r(int i) {
        return w(String.valueOf(i)).cw == 1;
    }

    public boolean r(String str) {
        int i = v.xt().w(String.valueOf(str)).up;
        if (i != 1) {
            return i == 2 && ws.cw(v.getContext()) != 0;
        }
        return ws.r(v.getContext());
    }

    public long cw(String str) {
        return w(str).v;
    }

    public void cw(int i) {
        if (this.mz != i) {
            this.mz = i;
            xt().j("settings_open", this.mz);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p.up
    public void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject2 != null) {
            this.to = jSONObjectOptJSONObject2.optBoolean("can_init_live", true);
        }
        if (!this.to || (jSONObjectOptJSONObject = jSONObject.optJSONObject("live_sdk_conf")) == null) {
            return;
        }
        this.im = gx.j(jSONObjectOptJSONObject);
        com.bytedance.sdk.openadsdk.core.live.xt.j().xt();
    }

    public <T> T j(String str, T t) {
        try {
            if (this.km.containsKey(str)) {
                T t2 = (T) this.km.get(str);
                if (t2 != null) {
                    return t2;
                }
            }
        } catch (Exception unused) {
        }
        return t;
    }

    public void j(int i) {
        this.qb = i;
    }

    public boolean j(String str) {
        return w(str).tj;
    }

    public boolean j(n nVar, int i) {
        j jVarW = v.xt().w(String.valueOf(i));
        return com.bytedance.sdk.openadsdk.core.component.reward.r.r.j(nVar) == 4 ? jVarW.cw == 1 : jVarW.qv == 1;
    }

    public int j(String str, int i) {
        if (i != 0 && i != 9) {
            return jy(str);
        }
        return ws(str);
    }

    public boolean xt(int i) {
        return g(i) != 0;
    }

    public boolean xt(String str) {
        return w(str).f;
    }
}
