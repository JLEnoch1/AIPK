package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.core.tj.ff;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f8165a;
    private int ag;
    private com.bytedance.sdk.openadsdk.core.ugeno.m.j al;
    private int ar;
    private long av;
    private String az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z f8166b;
    private String bh;
    private long by;
    private ch cb;
    private String ch;
    private int cr;
    private com.bytedance.sdk.openadsdk.core.dislike.cw.xt cw;
    private String d;
    private int dj;
    private ed e;
    private rn ej;
    private w ek;
    private hl et;
    private f f;
    private JSONObject fj;
    private m fk;
    private String fp;
    private kc fs;
    private boolean fv;
    private int fz;
    private JSONObject g;
    private ln gq;
    private rh gr;
    private JSONObject gs;
    private int h;
    private tj hh;
    private vl hk;
    private e hl;
    private k hu;
    private String hw;
    private String i;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private ol f146if;
    private int ig;
    private a ih;
    private s ij;
    private String ik;
    private int im;
    public xp j;
    private ws ja;
    private int jl;
    private boolean ju;
    private int k;
    private String ka;
    private String ki;
    private int kj;
    private az kk;
    private String l;
    private int la;
    private String lg;
    private boolean ll;
    private String lo;
    private la lw;
    private int lx;
    private String m;
    private int mc;
    private int mm;
    private boolean mp;
    private volatile JSONObject mz;
    private l nv;
    private int nw;
    private boolean ol;
    private JSONObject oq;
    private kt os;
    private v ot;
    private uf ov;
    private String oy;
    private long p;
    private JSONObject pm;
    private JSONObject pz;
    private int qa;
    private int qe;
    private String qf;
    private int qg;
    private int qn;
    private String qo;
    private int r;
    private int rf;
    private long ri;
    private int rn;
    private JSONObject rr;
    private int rs;
    private String ry;
    private String s;
    private qb sf;
    private String sh;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt sm;
    private gq so;
    private String t;
    private up tj;
    private String tl;
    private xq to;
    private com.bytedance.sdk.openadsdk.core.ugeno.g.j tv;
    private String u;
    private String ua;
    private boolean uf;
    private String uh;
    private JSONObject uo;
    private h up;
    private boolean uq;
    private i v;
    private String ve;
    private String vl;
    private String vm;
    private String vu;
    private String w;
    private long wo;
    private boolean wq;
    private int x;
    private boolean xa;
    private boolean xc;
    private int xj;
    private int xq;
    public String xt;
    private ff y;
    private int yb;
    private String yl;
    private int ym;
    private hh yu;
    private int yv;
    private Map<String, Object> z;
    private int zd;
    private int zi;
    private c zk;
    private zz zs;
    private JSONObject zw;
    private int ae = -1;
    private List<h> qv = new ArrayList();
    private List<String> jy = new ArrayList();
    private List<String> ws = new ArrayList();
    private String mi = "0";
    private String kt = "0";
    private int ed = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8167c = -1;
    private long gx = -1;
    private long n = System.currentTimeMillis();
    private String nd = UUID.randomUUID().toString();
    private String rh = "";
    private int q = -200;
    private int qb = 0;
    private g ya = new g();
    private int ff = 1;
    private int zz = 0;
    private int kc = 0;
    private int aq = 0;
    private int st = 1;
    private int wf = 0;
    private int ln = 0;
    private int xp = 0;
    private int nt = 1;
    private boolean uc = false;
    private int px = 1;
    private float xw = 100.0f;
    private int wi = 0;
    private int tk = 2;
    private int fx = 0;
    private int na = 100;
    private int nu = 2;
    private int om = 2;
    private float o = 0.07f;
    private float el = 0.0f;
    private int vr = -1;
    private long id = 0;
    private boolean ay = true;
    private int lc = -1;
    private int lv = 0;
    private int sj = 0;
    private long si = 0;
    private int km = 0;

    private float qc() {
        if (this.y == null) {
            return 5.0f;
        }
        return r0.az();
    }

    public long a() {
        return this.by;
    }

    public JSONObject ag() {
        return this.rr;
    }

    public xp al() {
        return this.j;
    }

    public g aq() {
        return this.ya;
    }

    public JSONObject ar() {
        return this.gs;
    }

    public int at() {
        return this.lx;
    }

    public w av() {
        return this.ek;
    }

    public boolean ay() {
        return (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.rn.uf.oq(this)) || TextUtils.isEmpty(this.rh) || com.bytedance.sdk.openadsdk.core.rn.uf.oq(this).contains(this.rh)) ? false : true;
    }

    public boolean az() {
        return ws() == 1;
    }

    public boolean b() {
        return this.zz == 1;
    }

    public float bh() {
        float f = this.o;
        if (f < 0.07f || f > 0.175f) {
            this.o = 0.07f;
        }
        return this.o;
    }

    public z bl() {
        return this.f8166b;
    }

    public kc bw() {
        return this.fs;
    }

    public up by() {
        return this.tj;
    }

    public long c() {
        return this.wo;
    }

    public int cb() {
        return this.ln;
    }

    public long ch() {
        return this.ri;
    }

    public int cr() {
        return this.wi;
    }

    public boolean cw() {
        return this.zd == 1;
    }

    public int d() {
        k kVar = this.hu;
        if (kVar == null) {
            return 0;
        }
        return kVar.j();
    }

    public List<String> dj() {
        return this.jy;
    }

    public ol e() {
        return this.f146if;
    }

    public String ed() {
        return this.u;
    }

    public String ej() {
        return this.l;
    }

    public String ek() {
        if (!TextUtils.isEmpty(this.d)) {
            this.d = this.d.trim();
        }
        return this.d;
    }

    public String el() {
        return this.tl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            n nVar = (n) obj;
            if (this.mi.equals(nVar.mi) && this.s.equals(nVar.s)) {
                return true;
            }
        }
        return false;
    }

    public boolean er() {
        return this.xc;
    }

    public m et() {
        return this.fk;
    }

    public String f() {
        return this.vm;
    }

    public int ff() {
        return this.lc;
    }

    public String fj() {
        return this.oy;
    }

    public String fk() {
        try {
            return ot().optString("convert_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public List<h> fp() {
        return this.qv;
    }

    public String fs() {
        return this.mi;
    }

    public int fv() {
        return kt.tl(this);
    }

    public boolean fw() {
        return this.ay;
    }

    public tj fx() {
        return this.hh;
    }

    public int fz() {
        return this.h;
    }

    public boolean g() {
        return tl() == 1;
    }

    public boolean gq() {
        return this.uq;
    }

    public ff gr() {
        return this.y;
    }

    public com.bytedance.sdk.openadsdk.core.dislike.cw.xt gs() {
        com.bytedance.sdk.openadsdk.core.dislike.xt.j();
        return this.cw;
    }

    public int gx() {
        return this.kj;
    }

    public com.bytedance.sdk.openadsdk.core.ugeno.g.j h() {
        return this.tv;
    }

    public int hashCode() {
        return (this.mi.hashCode() * 31) + this.s.hashCode();
    }

    public e hh() {
        return this.hl;
    }

    public boolean hi() {
        return this.uc;
    }

    public String hk() {
        return this.rh;
    }

    public int hl() {
        return this.zz;
    }

    public String hm() {
        return hashCode() + ej() + a();
    }

    public int ho() {
        if (this.r == 4 && TextUtils.isEmpty(this.ry)) {
            return this.jl;
        }
        return 0;
    }

    public JSONObject hu() {
        return this.g;
    }

    public String hw() {
        return this.az;
    }

    public boolean i() {
        return this.xa;
    }

    public long id() {
        return this.n;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public i m125if() {
        return this.v;
    }

    public h ig() {
        return this.up;
    }

    public boolean ih() {
        int iWs = com.bytedance.sdk.openadsdk.core.rn.uf.ws(this);
        return iWs == 3 || iWs == 6;
    }

    public String ij() {
        return this.xt;
    }

    public String ik() {
        ff ffVar = this.y;
        return ffVar == null ? "#008DEA" : ffVar.oq();
    }

    public int im() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 1;
        }
        return ffVar.j();
    }

    public boolean j() {
        return this.fv;
    }

    public long ja() {
        return this.av;
    }

    public int jl() {
        return this.r;
    }

    public gq jm() {
        return this.so;
    }

    public int ju() {
        JSONObject jSONObject = this.g;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public a jv() {
        return this.ih;
    }

    public boolean jy() {
        return vl() == 1;
    }

    public int k() {
        return this.aq;
    }

    public String ka() {
        ff ffVar = this.y;
        return ffVar == null ? "点击查看" : ffVar.qv();
    }

    public String kb() {
        return this.hw;
    }

    public int kc() {
        if (uo() != 100.0f || hh.j(this) == 2) {
            return 0;
        }
        return this.qb;
    }

    public String kg() {
        return this.bh;
    }

    public int ki() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 82;
        }
        return ffVar.m();
    }

    public String kj() {
        return this.nd;
    }

    public List<String> kk() {
        return this.ws;
    }

    public int km() {
        return this.rs;
    }

    public int kt() {
        return this.ag;
    }

    public int l() {
        if (kt.r(this)) {
            return 0;
        }
        return this.rf;
    }

    public String la() {
        return this.t;
    }

    public long lc() {
        return this.gx;
    }

    public Map<String, Object> lg() {
        return this.z;
    }

    public int li() {
        return this.ym;
    }

    public ff.xt ll() {
        ff ffVar = this.y;
        if (ffVar != null) {
            return ffVar.vl();
        }
        return null;
    }

    public int ln() {
        return this.qa;
    }

    public boolean lo() {
        return this.wq;
    }

    public JSONObject lr() {
        return this.uo;
    }

    public rh lv() {
        return this.gr;
    }

    public long lw() {
        return this.id;
    }

    public JSONObject lx() {
        return this.oq;
    }

    public int ly() {
        return this.fx;
    }

    public int m() {
        return this.vr;
    }

    public s mc() {
        return this.ij;
    }

    public String mi() {
        return this.lg;
    }

    public ws ml() {
        return this.ja;
    }

    public boolean mm() {
        return zi() != 1;
    }

    public int mp() {
        return this.wf;
    }

    public JSONObject mt() {
        return this.fj;
    }

    public boolean mz() {
        return mp() == 1;
    }

    public int n() {
        return this.om;
    }

    public JSONObject na() {
        return this.pm;
    }

    public int nd() {
        return this.nu;
    }

    public v ne() {
        return this.ot;
    }

    public l ng() {
        return this.nv;
    }

    public boolean nt() {
        ff ffVar = this.y;
        return ffVar == null || ffVar.cw();
    }

    public int nu() {
        return this.xj;
    }

    public String nv() {
        return this.lo;
    }

    public int nw() {
        return this.na;
    }

    public int o() {
        return this.ae;
    }

    public String of() {
        return this.uh;
    }

    public int ol() {
        return this.xp;
    }

    public int om() {
        return this.fz;
    }

    public int oq() {
        return this.nw;
    }

    public String os() {
        return this.s;
    }

    public JSONObject ot() {
        if (this.f8165a == null) {
            try {
                if (!TextUtils.isEmpty(this.s)) {
                    this.f8165a = new JSONObject(this.s);
                }
            } catch (JSONException unused) {
            }
        }
        return this.f8165a;
    }

    public String ov() {
        return this.ve;
    }

    public ff.xt oy() {
        ff ffVar = this.y;
        if (ffVar != null) {
            return ffVar.jy();
        }
        return null;
    }

    public int oz() {
        return this.lv;
    }

    public com.bytedance.sdk.openadsdk.core.ugeno.m.j p() {
        return this.al;
    }

    public vl pa() {
        return this.hk;
    }

    public int pm() {
        return this.ed;
    }

    public zz pq() {
        return this.zs;
    }

    public int px() {
        zz zzVar = this.zs;
        if (zzVar == null) {
            return 16;
        }
        return zzVar.xt();
    }

    public int pz() {
        return this.k;
    }

    public hh q() {
        return this.yu;
    }

    public int qa() {
        return this.q;
    }

    public String qb() {
        return this.ua;
    }

    public int qe() {
        zz zzVar = this.zs;
        if (zzVar == null) {
            return 2;
        }
        return zzVar.j();
    }

    public JSONObject qf() {
        return this.pz;
    }

    public int qg() {
        return this.rn;
    }

    public ch qn() {
        return this.cb;
    }

    public int qo() {
        return this.yb;
    }

    public boolean qv() {
        return this.nw == 1;
    }

    public boolean r() {
        return this.ju && jy();
    }

    public String re() {
        return this.fp;
    }

    public float rf() {
        float f = this.el;
        if (f < 0.0f || f > 50.0f) {
            this.el = 0.0f;
        }
        return this.el;
    }

    public int rh() {
        return this.la;
    }

    public int ri() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 236;
        }
        return ffVar.up();
    }

    public String rn() {
        return this.ik;
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt rr() {
        return this.sm;
    }

    public String rs() {
        return this.ch;
    }

    public int ry() {
        return this.kc;
    }

    public String s() {
        return this.ki;
    }

    public String sf() {
        return this.w;
    }

    public boolean sh() {
        return cb() == 1;
    }

    public int si() {
        return this.qg;
    }

    public boolean sj() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this)) {
            return true;
        }
        if (this.qv.isEmpty()) {
            return false;
        }
        if (this.x == 4 && this.qv.size() < 3) {
            return false;
        }
        Iterator<h> it = this.qv.iterator();
        while (it.hasNext()) {
            if (!it.next().up()) {
                return false;
            }
        }
        return true;
    }

    public kt sm() {
        return this.os;
    }

    public String so() {
        return this.kt;
    }

    public int st() {
        return this.xq;
    }

    public String sz() {
        return this.vu;
    }

    public int t() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 56;
        }
        return ffVar.ae();
    }

    public String tj() {
        return this.qf;
    }

    public int tk() {
        k kVar = this.hu;
        if (kVar == null) {
            return 90;
        }
        return kVar.cw();
    }

    public int to() {
        return this.im;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public JSONObject tv() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s_sig_ts", nv());
            jSONObject.put("ad_rec_stamp", lw());
            jSONObject.put("interaction_type", jl());
            jSONObject.put("target_url", yb());
            jSONObject.put("use_media_video_player", ol());
            jSONObject.put("landing_scroll_percentage", o());
            jSONObject.put("gecko_id", el());
            jSONObject.put("extension", hu());
            jSONObject.put("overlay", lx());
            jSONObject.put(MediationConstant.EXTRA_ADID, fs());
            jSONObject.put("source", rs());
            jSONObject.put("package_name", ij());
            jSONObject.put("screenshot", lo());
            jSONObject.put("play_bar_style", kc());
            jSONObject.put("play_bar_show_time", qa());
            jSONObject.put("if_block_lp", hl());
            jSONObject.put("cache_sort", wf());
            jSONObject.put("if_sp_cache", ln());
            jSONObject.put("splash_timeout_stage", xp());
            jSONObject.put("is_from_local_cache", vr());
            jSONObject.put("is_from_cache_type", pm());
            jSONObject.put("correct_action_code", xc());
            jSONObject.put("correct_result_code", lc());
            jSONObject.put("meta_hashcode", ae());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", nd());
            jSONObject2.put("other", n());
            jSONObject.put("set_click_type", jSONObject2);
            h hVarIg = ig();
            if (hVarIg != null && !TextUtils.isEmpty(hVarIg.j())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", hVarIg.j());
                jSONObject3.put(MediaFormat.KEY_HEIGHT, hVarIg.cw());
                jSONObject3.put(MediaFormat.KEY_WIDTH, hVarIg.xt());
                jSONObject.put(RemoteMessageConst.Notification.ICON, jSONObject3);
            }
            Object objAg = ag();
            if (objAg != null) {
                jSONObject.put("session_params", objAg);
            }
            Object objQf = qf();
            if (objQf != null) {
                jSONObject.put("cache_control", objQf);
            }
            g gVarAq = aq();
            if (gVarAq != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("click_upper_content_area", gVarAq.j);
                jSONObject4.put("click_upper_non_content_area", gVarAq.xt);
                jSONObject4.put("click_lower_content_area", gVarAq.cw);
                jSONObject4.put("click_lower_non_content_area", gVarAq.r);
                jSONObject4.put("click_button_area", gVarAq.up);
                jSONObject4.put("click_video_area", gVarAq.m);
                jSONObject.put("click_area", jSONObject4);
            }
            com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = rr();
            if (xtVarRr != null) {
                jSONObject.put("adslot", com.bytedance.sdk.openadsdk.core.rn.a.j(xtVarRr));
            }
            List<h> listFp = fp();
            if (listFp != null) {
                JSONArray jSONArray = new JSONArray();
                for (h hVar : listFp) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("url", hVar.j());
                    jSONObject5.put(MediaFormat.KEY_HEIGHT, hVar.cw());
                    jSONObject5.put(MediaFormat.KEY_WIDTH, hVar.xt());
                    jSONObject5.put("image_preview", hVar.m());
                    jSONObject5.put("image_key", hVar.ae());
                    jSONArray.put(jSONObject5);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listDj = dj();
            if (listDj != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listDj.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listKk = kk();
            if (listKk != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listKk.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            jSONObject.put("phone_num", ym());
            jSONObject.put("title", hw());
            jSONObject.put("download_num", ja());
            jSONObject.put("description", zk());
            jSONObject.put("ext", os());
            jSONObject.put("req_id", ej());
            jSONObject.put("image_mode", ve());
            jSONObject.put("intercept_flag", st());
            jSONObject.put("web_inspector", pz());
            jSONObject.put("button_text", sf());
            jSONObject.put("ad_logo", zz());
            jSONObject.put("video_adaptation", ry());
            jSONObject.put("feed_video_opentype", k());
            jSONObject.put("feed_reward_type", ff());
            jSONObject.put("orientation", zw());
            jSONObject.put("aspect_ratio", uo());
            jSONObject.put("aspect_margin", bh());
            jSONObject.put("corner_radius", rf());
            up upVarBy = by();
            if (upVarBy != null) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, upVarBy.cw());
                jSONObject6.put("package_name", upVarBy.r());
                jSONObject6.put("download_url", upVarBy.xt());
                jSONObject6.put("score", upVarBy.up());
                jSONObject6.put("comment_num", upVarBy.m());
                jSONObject6.put("quick_app_url", upVarBy.j());
                jSONObject6.put("app_size", upVarBy.ae());
                jSONObject.put("app", jSONObject6);
            }
            f fVarYu = yu();
            if (fVarYu != null) {
                jSONObject.put("download_sdk_conf", fVarYu.cw());
            }
            if (hh() != null) {
                hh().xt(jSONObject);
            }
            if (bl() != null) {
                bl().j(jSONObject);
            }
            if (m125if() != null) {
                m125if().j(jSONObject);
            }
            if (gs() != null) {
                gs().j(jSONObject);
            }
            if (q() != null) {
                q().j(jSONObject);
            }
            if (e() != null) {
                e().j(jSONObject);
            }
            if (sm() != null) {
                sm().j(jSONObject);
            }
            if (lv() != null) {
                lv().j(jSONObject);
            }
            if (xq() != null) {
                xq().j(jSONObject);
            }
            if (uh() != null) {
                uh().j(jSONObject);
            }
            if (zd() != null) {
                zd().j(jSONObject);
            }
            if (z() != null) {
                z().xt(jSONObject);
            }
            jSONObject.put("count_down", fz());
            jSONObject.put("expiration_time", xj());
            jSONObject.put("_child_metas", kg());
            jSONObject.put("src_req_id", hk());
            jSONObject.put("player_type", ly());
            jSONObject.put("video_encode_type", qg());
            jSONObject.put("feed_video_finish_type", rh());
            if (zs() != null) {
                zs().j(jSONObject);
            }
            if (fx() != null) {
                fx().j(jSONObject);
            }
            jSONObject.put("if_both_open", mp());
            jSONObject.put("if_double_deeplink", cb());
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("splash_clickarea", im());
            jSONObject7.put("splash_clicktext", y());
            jSONObject7.put("area_height", uc());
            jSONObject7.put("area_width", ri());
            jSONObject7.put("area_blank_height", ki());
            jSONObject7.put("half_blank_height", t());
            jSONObject7.put("splash_style_id", uq());
            jSONObject7.put("btn_background_dest_color", ik());
            jSONObject7.put("top_splash_clicktext", ka());
            jSONObject7.put("splash_load_time_optimization", u());
            jSONObject7.put("text_config", ll() != null ? ll().j() : null);
            jSONObject7.put("top_text_config", oy() != null ? oy().j() : null);
            jSONObject7.put("sliding_distance", qc());
            jSONObject7.put("slide_area", yl() != null ? yl().up() : null);
            jSONObject.put("splash_control", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("position", qe());
            jSONObject8.put("left_or_right_margin", px());
            jSONObject8.put("top_or_bottom_margin", xw());
            zz zzVar = this.zs;
            jSONObject8.put("skip_style", zzVar == null ? 1 : zzVar.r());
            zz zzVar2 = this.zs;
            jSONObject8.put("hide_native_skip_logo", zzVar2 == null ? 0 : zzVar2.up());
            jSONObject.put("skip_control", jSONObject8);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("show_type", d());
            jSONObject9.put("blank", wi());
            jSONObject9.put("half_blank", tk());
            jSONObject.put("splash_compliance_bar", jSONObject9);
            if (lg() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = lg().entrySet();
                if (setEntrySet != null && !setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            jSONObject.put("isDirectDownload", i());
            jSONObject.put("page_render_type", l());
            jSONObject.put("promotion_type", gx());
            jSONObject.put("if_lpua_package", this.zi);
            jSONObject.put("click_freq", this.sj);
            com.bytedance.sdk.openadsdk.core.ugeno.m.j jVarP = p();
            if (jVarP != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", jVarP.j());
                jSONObject11.put(FileAttachment.KEY_MD5, jVarP.xt());
                jSONObject11.put("url", jVarP.cw());
                jSONObject11.put(com.umeng.ccg.a.j, jVarP.r());
                jSONObject.put("ugeno", jSONObject11);
            }
            com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH = h();
            if (jVarH != null) {
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("product_infos", jVarH.j());
                jSONObject12.put("coupon", jVarH.xt());
                jSONObject12.put("render_config", jVarH.cw());
                jSONObject12.put("live_room_data", jVarH.r());
                jSONObject12.putOpt("ec_mall_conf", jVarH.up());
                jSONObject.put("dylite_info", jSONObject12);
            }
            jSONObject.put("native_lp_data", mi());
            jSONObject.put("native_lp_tpl_id", kt());
            jSONObject.put("native_lp_ugen_url", tj());
            jSONObject.put("native_lp_ugen_md5", f());
            jSONObject.put("download_url", w());
            jSONObject.put("native_lp_is_preload", v());
            if (v()) {
                jSONObject.put("native_lp_content", x());
            }
            jSONObject.put("market_url", vm());
            jSONObject.put("close_on_dislike", hi());
            m mVarEt = et();
            if (mVarEt != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("developer_name", mVarEt.ae());
                jSONObject13.put("app_version", mVarEt.up());
                jSONObject13.put("permissions", mVarEt.vl());
                jSONObject13.put("privacy_policy_url", mVarEt.tl());
                jSONObject13.put("package_name", mVarEt.jy());
                jSONObject13.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, mVarEt.ws());
                jSONObject13.put("score", mVarEt.cw());
                jSONObject13.put("creative_tags", mVarEt.r());
                jSONObject13.put("permissions_url", mVarEt.xt());
                jSONObject13.put("desc_url", mVarEt.g());
                jSONObject13.put("reg_number", mVarEt.oq());
                jSONObject13.put("reg_url", mVarEt.qv());
                jSONObject.put("app_manage", jSONObject13);
            }
            ch chVarQn = qn();
            if (chVarQn != null) {
                JSONObject jSONObject14 = new JSONObject();
                jSONObject14.put("ugen_dialog_url", chVarQn.xt());
                jSONObject14.put("ugen_dialog_md5", chVarQn.cw());
                jSONObject14.put("dialog_style", chVarQn.j());
                jSONObject.put("easy_dl_dialog", jSONObject14);
            }
            if (ar() != null) {
                jSONObject.put("easy_pl_material", ar());
            }
            jSONObject.put("micro_app_type", m());
            jSONObject.put("app_manage_type", nu());
            jSONObject.put("lp_down_rule", om() == 1 ? 1 : 0);
            jSONObject.put("auction_price", ua());
            jSONObject.put("price", ed());
            jSONObject.put("ad_info", fj());
            jSONObject.put("adx_name", ek());
            jSONObject.put("no_default_ttdsp_price", zi());
            jSONObject.put("endcard_close_time", cr());
            jSONObject.put("proportion_watching", nw());
            jSONObject.put("video_skip_result", tz());
            jSONObject.put("shake_value", si());
            jSONObject.put("deep_shake_value", ho());
            jSONObject.put("rotation_angle", km());
            jSONObject.put("calculation_method", wo());
            jSONObject.put("calculation_method_twist", qo());
            jSONObject.put("show_poll_time", at());
            jSONObject.put("dynamic_join_type", to());
            jSONObject.put("cache_ext", s());
            jSONObject.put("cache_time", ch());
            jSONObject.put("req_id", la());
            jSONObject.put("is_cache", gq());
            jSONObject.put("log_ext", rn());
            jSONObject.put("material_key", wq());
            jSONObject.put("need_get_materials", uf());
            jSONObject.put("s_send_ts", c());
            jSONObject.put("parse_material_ts", a());
            xp xpVar = this.j;
            if (xpVar != null) {
                jSONObject.put("wc_miniapp_info", xpVar.g());
            }
            vl vlVarPa = pa();
            if (vlVarPa != null) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("click_trigger_type", vlVarPa.j());
                jSONObject15.put("shake_start_time", vlVarPa.xt());
                jSONObject15.put("shake_end_time", vlVarPa.cw());
                jSONObject.put("click_trigger_config", jSONObject15);
            }
            jSONObject.put("web_monitor_rate", xt());
        } catch (Exception unused) {
        }
        if (xg() != null) {
            xg().j(jSONObject);
        }
        try {
            jSONObject.put("live_room_id", re());
            jSONObject.put("ad_type", li());
            jSONObject.put("live_interaction_type", ww());
            jSONObject.put("ec_schema", qb());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            jSONObject.put("ecom_live_params", kb());
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        gq gqVarJm = jm();
        if (gqVarJm != null) {
            gqVarJm.j(jSONObject);
        }
        v vVarNe = ne();
        if (vVarNe != null) {
            vVarNe.j(jSONObject);
        }
        uf ufVarYv = yv();
        if (ufVarYv != null) {
            try {
                JSONObject jSONObject16 = new JSONObject();
                jSONObject16.put("reward_live_deep_link_user_id", ufVarYv.j());
                jSONObject16.put("reward_live_deep_link_request_id", ufVarYv.m());
                jSONObject16.put("reward_live_deep_link_room_id", ufVarYv.xt());
                jSONObject16.put("reward_live_last_time", ufVarYv.up());
                jSONObject16.put("reawrd_live_short_touch_params", ufVarYv.cw());
                jSONObject16.put("reawrd_live_extra_pangle_scheme_params", ufVarYv.r());
                jSONObject.put("reward_live_deep_link_params", jSONObject16);
            } catch (Exception unused2) {
            }
        }
        az azVarVd = vd();
        if (azVarVd != null) {
            try {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("style_type", azVarVd.j());
                jSONObject17.put("image_url", azVarVd.xt());
                jSONObject17.put("position", azVarVd.cw());
                jSONObject17.put("image_height", azVarVd.r());
                jSONObject17.put("image_scale_rate", azVarVd.m());
                jSONObject17.put("image_gif_url", azVarVd.up());
                jSONObject17.put("image_gif_aspect_ratio", azVarVd.ae());
                jSONObject.put("dynamic_join_coupon_style", jSONObject17);
            } catch (Exception unused3) {
            }
        }
        ws wsVarMl = ml();
        if (wsVarMl != null) {
            try {
                jSONObject.put("coupon", wsVarMl.j());
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.vl.j(e3);
            }
        }
        c cVarYx = yx();
        if (cVarYx != null) {
            try {
                jSONObject.put("live_info", cVarYx.j());
            } catch (JSONException unused4) {
            }
        }
        qb qbVarUw = uw();
        if (qbVarUw != null) {
            try {
                jSONObject.put("saas_info", qbVarUw.j());
            } catch (JSONException unused5) {
            }
        }
        Object objNa = na();
        if (objNa != null) {
            try {
                jSONObject.put(com.umeng.analytics.pro.f.K, objNa);
            } catch (Exception unused6) {
            }
        }
        kc kcVarBw = bw();
        if (kcVarBw != null) {
            try {
                JSONObject jSONObject18 = new JSONObject();
                jSONObject18.put("video_adapter_type", kcVarBw.j());
                jSONObject18.put("video_mute_type", kcVarBw.xt());
                jSONObject.put("video_config", jSONObject18);
            } catch (Exception unused7) {
            }
        }
        try {
            jSONObject.put("not_valid_download_url", er());
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.vl.j(e4);
        }
        try {
            jSONObject.put("dynamic_configs", sz());
            String strOf = of();
            if (!TextUtils.isEmpty(strOf)) {
                jSONObject.put("gnd_prefetch_cache_key", strOf);
                jSONObject.put("gnd_prefetch_timing", oz());
            }
        } catch (JSONException e5) {
            com.bytedance.sdk.component.utils.vl.j(e5);
        }
        try {
            jSONObject.put("twist_config", mt());
            jSONObject.put("shake_interact_conf", xn());
            jSONObject.put("twist_interact_conf", lr());
        } catch (JSONException e6) {
            com.bytedance.sdk.component.utils.vl.j(e6);
        }
        try {
            l lVar = this.nv;
            if (lVar != null) {
                lVar.xt(jSONObject);
            }
        } catch (Throwable unused8) {
        }
        try {
            la laVar = this.lw;
            if (laVar != null) {
                laVar.xt(jSONObject);
            }
        } catch (Throwable unused9) {
        }
        w wVarAv = av();
        if (wVarAv != null) {
            try {
                JSONObject jSONObject19 = new JSONObject();
                jSONObject19.put("lottie_tmp_url", wVarAv.cw());
                JSONArray jSONArray4 = new JSONArray();
                List<h> listJ = wVarAv.j();
                if (listJ != null) {
                    for (h hVar2 : listJ) {
                        if (hVar2 != null) {
                            JSONObject jSONObject20 = new JSONObject();
                            jSONObject20.put(MediaFormat.KEY_WIDTH, hVar2.xt());
                            jSONObject20.put(MediaFormat.KEY_HEIGHT, hVar2.cw());
                            jSONObject20.put("url", hVar2.j());
                            jSONArray4.put(jSONObject20);
                        }
                    }
                }
                JSONArray jSONArray5 = new JSONArray();
                List<com.bykv.vk.openvk.component.video.api.cw.cw> listXt = wVarAv.xt();
                if (listXt != null) {
                    for (com.bykv.vk.openvk.component.video.api.cw.cw cwVar : listXt) {
                        if (cwVar != null) {
                            JSONObject jSONObject21 = new JSONObject();
                            jSONObject21.put("file_hash", cwVar.az());
                            jSONObject21.put("resolution", cwVar.g());
                            jSONObject21.put("video_duration", cwVar.m());
                            jSONObject21.put("video_url", cwVar.vl());
                            jSONArray5.put(jSONObject21);
                        }
                    }
                }
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("bg_anim_img_android", jSONArray4);
                jSONObject22.put("bg_videos", jSONArray5);
                JSONObject jSONObject23 = new JSONObject();
                jSONObject23.put("sdk_template_info", jSONObject19);
                jSONObject23.put("aigc", jSONObject22);
                jSONObject.put("sdk_derive_info", jSONObject23);
            } catch (JSONException unused10) {
            }
        }
        try {
            jSONObject.put("disable_video_join", tl());
            jSONObject.put("disable_top_bar", vl());
            jSONObject.put("disable_rtn_button", ws());
            jSONObject.put("disable_safe_area", r());
            jSONObject.put("disable_slide_return", oq());
        } catch (Throwable unused11) {
        }
        return jSONObject;
    }

    public int tz() {
        return this.tk;
    }

    public int u() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 0;
        }
        return ffVar.tl();
    }

    public String ua() {
        return this.yl;
    }

    public int uc() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 50;
        }
        return ffVar.r();
    }

    public boolean uf() {
        return this.ll;
    }

    public rn uh() {
        return this.ej;
    }

    public float uo() {
        if (this.xw <= 0.0f) {
            this.xw = 100.0f;
        }
        return (this.xw * 1000.0f) / 1000.0f;
    }

    public boolean up() {
        return this.vr == 3;
    }

    public int uq() {
        ff ffVar = this.y;
        if (ffVar == null) {
            return 0;
        }
        return ffVar.g();
    }

    public String uv() {
        JSONObject jSONObject = this.rr;
        String strOptString = jSONObject != null ? jSONObject.optString("session_id") : "";
        return TextUtils.isEmpty(strOptString) ? hm() : strOptString;
    }

    public qb uw() {
        return this.sf;
    }

    public boolean v() {
        return this.mp;
    }

    public az vd() {
        return this.kk;
    }

    public int ve() {
        return this.x;
    }

    public k vi() {
        return this.hu;
    }

    public int vl() {
        return this.ar;
    }

    public String vm() {
        return this.ry;
    }

    public boolean vr() {
        return this.uf;
    }

    public boolean vu() {
        return this.ol;
    }

    public String w() {
        return this.sh;
    }

    public int wf() {
        return this.st;
    }

    public int wi() {
        k kVar = this.hu;
        if (kVar == null) {
            return 90;
        }
        return kVar.xt();
    }

    public int wo() {
        return this.ig;
    }

    public String wq() {
        return this.qo;
    }

    public int ws() {
        return this.qn;
    }

    public int ww() {
        return this.dj;
    }

    public JSONObject x() {
        return this.mz;
    }

    public boolean xa() {
        if (gs() != null) {
            return gs().up();
        }
        return false;
    }

    public long xc() {
        return this.f8167c;
    }

    public ed xg() {
        return this.e;
    }

    public long xj() {
        return this.p;
    }

    public JSONObject xn() {
        return this.zw;
    }

    public int xp() {
        return this.nt;
    }

    public xq xq() {
        return this.to;
    }

    public int xt() {
        return this.mc;
    }

    public int xw() {
        zz zzVar = this.zs;
        if (zzVar == null) {
            return 30;
        }
        return zzVar.cw();
    }

    public String y() {
        ff ffVar = this.y;
        return ffVar == null ? "" : ffVar.xt();
    }

    public int ya() {
        return this.mm;
    }

    public String yb() {
        return this.m;
    }

    public ff.j yl() {
        ff ffVar = this.y;
        if (ffVar != null) {
            return ffVar.ws();
        }
        return null;
    }

    public String ym() {
        return this.vl;
    }

    public f yu() {
        return this.f;
    }

    public uf yv() {
        return this.ov;
    }

    public c yx() {
        return this.zk;
    }

    public la z() {
        return this.lw;
    }

    public hl zd() {
        return this.et;
    }

    public int zi() {
        return this.qe;
    }

    public String zk() {
        return this.i;
    }

    public ln zs() {
        return this.gq;
    }

    public int zw() {
        if (this.px != 2) {
            this.px = 1;
        }
        return this.px;
    }

    public int zz() {
        return this.ff;
    }

    public void a(int i) {
        this.ig = i;
    }

    public int ae() {
        return this.yv;
    }

    public void av(int i) {
        this.aq = i;
    }

    public void az(int i) {
        this.mm = i;
    }

    public void b(int i) {
        this.fx = i;
    }

    public void c(int i) {
        this.ed = i;
    }

    public void ch(int i) {
        this.qa = i;
    }

    public void cw(int i) {
        this.vr = i;
    }

    public void e(int i) {
        int i2 = 500;
        if (i == Integer.MIN_VALUE) {
            i = com.bytedance.sdk.openadsdk.core.rn.uf.tl(this) == 3 ? 500 : 1000;
        }
        if (i >= 500) {
            i2 = 3000;
            if (i <= 3000) {
                i2 = i;
            }
        }
        this.lx = i2;
    }

    public void ed(int i) {
        this.h = i;
    }

    public void f(int i) {
        this.k = i;
    }

    public void ff(int i) {
        this.zi = i;
    }

    public void g(int i) {
        this.ag = i;
    }

    public void gq(int i) {
        this.r = i;
    }

    public void gx(int i) {
        this.wf = i;
    }

    public void h(int i) {
        if (i != 1) {
            i = 0;
        }
        this.fz = i;
    }

    public void hh(int i) {
        if (i < 0 || i > 180) {
            this.rs = 50;
        } else {
            this.rs = i;
        }
    }

    public void hl(int i) {
        if (i < 0 || i > 100) {
            return;
        }
        this.na = i;
    }

    public void i(int i) {
        this.lc = i;
    }

    public void j(boolean z) {
        this.fv = z;
    }

    public void jy(int i) {
        this.xp = i;
    }

    public void k(int i) {
        this.sj = i;
    }

    public void kt(int i) {
        this.qb = i;
    }

    public void la(int i) {
        this.rn = i;
    }

    public void m(int i) {
        this.nw = i;
    }

    public void mi(int i) {
        this.ff = i;
    }

    public void n(int i) {
        this.ln = i;
    }

    public void nd(int i) {
        this.qe = i;
    }

    public void ol(int i) {
        if (i < 12) {
            i = 12;
        }
        if (i > 20) {
            i = 20;
        }
        this.qg = i;
    }

    public void oq(int i) {
        this.rf = i;
    }

    public void p(int i) {
        this.xj = i;
    }

    public void q(int i) {
        this.ym = i;
    }

    public void qb(int i) {
        this.dj = i;
    }

    public void qv(int i) {
        this.kj = i;
    }

    public void r(int i) {
        this.cr = i;
    }

    public void rh(int i) {
        this.px = i;
    }

    public void rn(int i) {
        this.ae = i;
    }

    public void s(int i) {
        this.nt = i;
    }

    public void sm(int i) {
        this.jl = i;
    }

    public void tj(int i) {
        this.xq = i;
    }

    public int tl() {
        return this.cr;
    }

    public void uf(int i) {
        this.x = i;
    }

    public void up(int i) {
        if (this.yv == 0) {
            this.yv = i;
        }
    }

    public void v(int i) {
        this.q = i;
    }

    public void vl(int i) {
        this.la = i;
    }

    public void w(int i) {
        this.kc = i;
    }

    public void wq(int i) {
        this.im = i;
    }

    public void ws(int i) {
        this.zz = i;
    }

    public void x(int i) {
        this.st = i;
    }

    public void xq(int i) {
        this.lv = i;
    }

    public void xt(int i) {
        this.zd = i;
    }

    public void ya(int i) {
        if (i <= 0 || i > 9) {
            this.tk = 3;
        } else {
            this.tk = i;
        }
    }

    public void z(int i) {
        this.wi = i;
    }

    public void a(String str) {
        this.xt = str;
    }

    public void ae(int i) {
        this.ar = i;
    }

    public void av(String str) {
        this.vl = str;
    }

    public void az(String str) {
        this.tl = str;
    }

    public void ch(String str) {
        this.rh = str;
    }

    public void cw(boolean z) {
        this.xa = z;
    }

    public void ed(String str) {
        this.uh = str;
    }

    public void f(String str) {
        this.l = str;
    }

    public void g(String str) {
        this.u = str;
    }

    public void gq(String str) {
        this.vu = str;
    }

    public void h(String str) {
        this.lo = str;
    }

    public void i(String str) {
        this.az = str;
    }

    public void j(int i) {
        this.mc = i;
    }

    public void jy(String str) {
        this.ch = str;
    }

    public void kt(String str) {
        this.mi = str;
    }

    public void l(int i) {
        this.yb = i;
    }

    public void la(String str) {
        this.d = str;
    }

    public void m(String str) {
        this.t = str;
    }

    public void mi(String str) {
        this.w = str;
    }

    public void oq(String str) {
        this.ka = str;
    }

    public void p(String str) {
        this.oy = str;
    }

    public void qv(String str) {
        this.ua = str;
    }

    public void r(String str) {
        this.vm = str;
    }

    public void rn(String str) {
        this.fp = str;
    }

    public void s(String str) {
        this.ry = str;
    }

    public void tj(String str) {
        this.s = str;
    }

    public void tl(int i) {
        this.qn = i;
    }

    public void uf(String str) {
        this.bh = str;
    }

    public void v(String str) {
        this.kt = str;
    }

    public void vl(String str) {
        this.ve = str;
    }

    public void w(String str) {
        this.i = str;
    }

    public void wq(String str) {
        this.hw = str;
    }

    public void ws(String str) {
        this.m = str;
    }

    public void x(String str) {
        this.nd = str;
    }

    public void xt(boolean z) {
        this.ju = z;
    }

    public void ae(String str) {
        this.ik = str;
    }

    public void cw(String str) {
        this.qf = str;
    }

    public void g(boolean z) {
        this.ol = z;
    }

    public void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.ek = new w();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_template_info");
            if (jSONObjectOptJSONObject != null) {
                this.ek.j(jSONObjectOptJSONObject.optString("lottie_tmp_url"));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aigc");
            if (jSONObjectOptJSONObject2 != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("bg_anim_img_android");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    this.ek.j(arrayList);
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject3 != null) {
                            h hVar = new h();
                            hVar.j(jSONObjectOptJSONObject3.optInt(MediaFormat.KEY_WIDTH));
                            hVar.xt(jSONObjectOptJSONObject3.optInt(MediaFormat.KEY_HEIGHT));
                            hVar.j(jSONObjectOptJSONObject3.optString("url"));
                            arrayList.add(hVar);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("bg_videos");
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    this.ek.xt(arrayList2);
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                        if (jSONObjectOptJSONObject4 != null) {
                            com.bykv.vk.openvk.component.video.api.cw.cw cwVar = new com.bykv.vk.openvk.component.video.api.cw.cw();
                            cwVar.up(jSONObjectOptJSONObject4.optString("file_hash"));
                            cwVar.j(jSONObjectOptJSONObject4.optString("resolution"));
                            cwVar.j(jSONObjectOptJSONObject4.optDouble("video_duration"));
                            cwVar.cw(jSONObjectOptJSONObject4.optString("video_url"));
                            arrayList2.add(cwVar);
                        }
                    }
                }
            }
        }
    }

    public void l(String str) {
        this.yl = str;
    }

    public void m(boolean z) {
        this.ll = z;
    }

    public void oq(boolean z) {
        this.xc = z;
    }

    public void qv(boolean z) {
        this.uc = z;
    }

    public void r(boolean z) {
        this.mp = z;
    }

    public void tl(String str) {
        this.qo = str;
    }

    public void up(String str) {
        this.ki = str;
    }

    public void vl(boolean z) {
        this.ay = z;
    }

    public void xt(String str) {
        this.lg = str;
    }

    public static boolean cw(n nVar) {
        try {
            if (nVar.ag() != null) {
                if (nVar.ag().optInt("parent_type") == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void ae(boolean z) {
        this.wq = z;
    }

    public void g(long j) {
        if (j != 0) {
            this.id = j;
        } else {
            this.id = System.currentTimeMillis() / 1000;
        }
    }

    public void m(long j) {
        this.n = j;
    }

    public void oq(JSONObject jSONObject) {
        this.zw = jSONObject;
    }

    public void qv(JSONObject jSONObject) {
        this.uo = jSONObject;
    }

    public void r(JSONObject jSONObject) {
        this.g = jSONObject;
    }

    public void tl(boolean z) {
        this.uf = z;
    }

    public void up(boolean z) {
        this.uq = z;
    }

    public void xt(JSONObject jSONObject) {
        this.mz = jSONObject;
    }

    public static boolean xt(n nVar) {
        if (nVar == null) {
            return false;
        }
        return nVar.ve() == 5 || nVar.ve() == 15 || nVar.ve() == 166;
    }

    public void ae(long j) {
        this.f8167c = j;
    }

    public void cw(long j) {
        this.wo = j;
    }

    public void m(JSONObject jSONObject) {
        this.rr = jSONObject;
    }

    public void r(long j) {
        this.av = j;
    }

    public void tl(long j) {
        this.gx = j;
    }

    public void up(JSONObject jSONObject) {
        this.oq = jSONObject;
    }

    public static void m(n nVar) {
        if (nVar == null) {
            return;
        }
        nVar.si = System.currentTimeMillis();
    }

    public static boolean r(n nVar) {
        return nVar != null && nVar.zi == 1;
    }

    public void ae(JSONObject jSONObject) {
        this.pz = jSONObject;
    }

    public void cw(JSONObject jSONObject) {
        this.pm = jSONObject;
    }

    public void g(JSONObject jSONObject) {
        this.fj = jSONObject;
    }

    public void tl(JSONObject jSONObject) {
        this.gs = jSONObject;
    }

    public void up(long j) {
        this.p = j;
    }

    public static boolean up(n nVar) {
        if (nVar == null || nVar.si <= 0 || nVar.sj <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - nVar.si < ((long) nVar.sj);
        if (z) {
            nVar.km++;
            com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.tj.n.1
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("count", n.this.km);
                    jSONObject.put("click_freq", n.this.sj);
                    return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("click_intercept").tl(n.this.os()).xt(jSONObject.toString());
                }
            }, "click_intercept");
        }
        return z;
    }

    public void cw(float f) {
        this.el = f;
    }

    public void xt(long j) {
        this.by = j;
    }

    public void xt(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.nu = 2;
        } else {
            this.nu = (int) d;
        }
    }

    public void xt(h hVar) {
        this.qv.add(hVar);
    }

    public void xt(float f) {
        this.o = f;
    }

    public void j(String str) {
        this.sh = str;
    }

    public static boolean j(n nVar) {
        return nVar != null && nVar.ol() == 1;
    }

    public void j(long j) {
        this.ri = j;
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar) {
        this.al = jVar;
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.g.j jVar) {
        this.tv = jVar;
    }

    public void j(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.om = 2;
        } else {
            this.om = (int) d;
        }
    }

    public void j(e eVar) {
        this.hl = eVar;
    }

    public void j(la laVar) {
        this.lw = laVar;
    }

    public void j(ol olVar) {
        this.f146if = olVar;
    }

    public void j(hh hhVar) {
        this.yu = hhVar;
    }

    public void j(kt ktVar) {
        this.os = ktVar;
    }

    public void j(xq xqVar) {
        this.to = xqVar;
    }

    public void j(g gVar) {
        this.ya = gVar;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (xtVar == null) {
            com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2 = this.sm;
            if (xtVar2 != null) {
                this.sm = new cw(xtVar2);
                return;
            }
            return;
        }
        this.sm = xtVar;
    }

    public void j(tj tjVar) {
        this.hh = tjVar;
    }

    public void j(ff ffVar) {
        this.y = ffVar;
    }

    public void j(m mVar) {
        this.fk = mVar;
    }

    public void j(ln lnVar) {
        this.gq = lnVar;
    }

    public void j(h hVar) {
        this.up = hVar;
    }

    public void j(up upVar) {
        this.tj = upVar;
    }

    public void j(f fVar) {
        this.f = fVar;
    }

    public void j(i iVar) {
        this.v = iVar;
    }

    public void j(Map<String, Object> map) {
        this.z = map;
    }

    public void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar) {
        this.cw = xtVar;
    }

    public void j(rh rhVar) {
        this.gr = rhVar;
    }

    public void j(rn rnVar) {
        this.ej = rnVar;
    }

    public void j(float f) {
        this.xw = f;
    }

    public void j(ch chVar) {
        this.cb = chVar;
        if (chVar != null) {
            String strXt = chVar.xt();
            String strCw = this.cb.cw();
            if (TextUtils.isEmpty(strXt)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.ugeno.oq.j(strXt, strCw);
        }
    }

    public void j(s sVar) {
        this.ij = sVar;
    }

    public void j(hl hlVar) {
        this.et = hlVar;
    }

    public void j(uf ufVar) {
        this.ov = ufVar;
    }

    public void j(xp xpVar) {
        this.j = xpVar;
    }

    public void j(zz zzVar) {
        this.zs = zzVar;
    }

    public void j(k kVar) {
        this.hu = kVar;
    }

    public void j(z zVar) {
        this.f8166b = zVar;
    }

    public void j(ws wsVar) {
        this.ja = wsVar;
    }

    public void j(c cVar) {
        this.zk = cVar;
    }

    public void j(qb qbVar) {
        this.sf = qbVar;
    }

    public void j(az azVar) {
        this.kk = azVar;
    }

    public void j(kc kcVar) {
        this.fs = kcVar;
    }

    public void j(vl vlVar) {
        this.hk = vlVar;
    }

    public void j(ed edVar) {
        this.e = edVar;
    }

    public void j(com.bykv.vk.openvk.component.video.api.cw.cw cwVar) {
        if (this.gq == null) {
            this.gq = new ln();
        }
        this.gq.j(cwVar);
    }

    public void j(gq gqVar) {
        this.so = gqVar;
    }

    public void j(v vVar) {
        this.ot = vVar;
    }

    public void j(l lVar) {
        this.nv = lVar;
    }

    public void j(a aVar) {
        this.ih = aVar;
    }
}
