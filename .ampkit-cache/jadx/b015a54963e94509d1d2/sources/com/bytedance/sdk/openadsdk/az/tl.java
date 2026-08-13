package com.bytedance.sdk.openadsdk.az;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.agoo.a.a.b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8110a;
    private final String ae;
    private long aq;
    private boolean av;
    private xt az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8112c;
    private boolean ch;
    public final String cw;
    private int d;
    private List<JSONObject> dj;
    private int e;
    private long ed;
    private String el;
    private int et;
    private boolean f;
    private int ff;
    private String fp;
    private int fx;
    private Runnable g;
    private long gq;
    private int gr;
    private long gx;
    private long h;
    private int hh;
    private boolean hl;
    private String hu;
    private boolean i;
    private boolean ig;
    private String ik;
    private m im;
    public final String j;
    private boolean jl;
    private Runnable jy;
    private int k;
    private Map<String, String> ka;
    private long kc;
    private JSONObject ki;
    private ViewTreeObserver.OnGlobalLayoutListener kk;
    private String kt;
    private long l;
    private long la;
    private String ll;
    private com.bytedance.sdk.component.jy.cw ln;
    private String lx;
    private final String m;
    private Set<String> mi;
    private String n;
    private int na;
    private String nd;
    private cw nt;
    private int nu;
    private boolean o;
    private String ol;
    private int om;
    private Runnable oq;
    private int ov;
    private String oy;
    private int p;
    private float px;
    private int pz;
    private int q;
    private j qa;
    private int qb;
    private float qe;
    private boolean qg;
    private String qo;
    private Runnable qv;
    public final String r;
    private String rh;
    private int ri;
    private long rn;
    private JSONObject rr;
    private boolean rs;
    private int ry;
    private String s;
    private String sm;
    private int st;
    private String t;
    private String tj;
    private int tk;
    private final Handler tl;
    private JSONObject u;
    private int uc;
    private long uf;
    public final String up;
    private String uq;
    private boolean v;
    private final Handler vl;
    private boolean w;
    private Context wf;
    private int wi;
    private String wo;
    private long wq;
    private Runnable ws;
    private boolean x;
    private WeakReference<View> xp;
    private boolean xq;
    public final String xt;
    private float xw;
    private com.bytedance.sdk.openadsdk.az.j y;
    private int ya;
    private boolean yb;
    private JSONObject yl;
    private boolean ym;
    private int z;
    private String zs;
    private int zz;

    public enum j {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private tl(Context context, com.bytedance.sdk.component.jy.cw cwVar, cw cwVar2, com.bytedance.sdk.openadsdk.az.j jVar, j jVar2, boolean z) {
        this.m = "playable_stuck_check_ping";
        this.ae = "playable_apply_media_permission_callback";
        this.tl = new Handler(Looper.getMainLooper());
        this.vl = new Handler(Looper.getMainLooper());
        this.av = true;
        this.i = true;
        this.w = true;
        this.j = "PL_sdk_playable_global_viewable";
        this.xt = "PL_sdk_page_screen_blank";
        this.cw = "PL_sdk_playable_destroy_analyze_summary";
        this.r = "PL_sdk_playable_hardware_dialog_cancel";
        this.up = "PL_sdk_playable_hardware_dialog_setting";
        this.mi = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.kt = null;
        this.tj = "embeded_ad";
        this.f = true;
        this.v = true;
        this.x = true;
        this.ch = false;
        this.s = "";
        this.f8110a = 10L;
        this.l = 10L;
        this.p = 700;
        this.h = 0L;
        this.la = 0L;
        this.gq = -1L;
        this.rn = -1L;
        this.wq = -1L;
        this.uf = -1L;
        this.ed = -1L;
        this.f8112c = -1L;
        this.gx = -1L;
        this.n = "";
        this.nd = "";
        this.rh = "";
        this.ol = "";
        this.hh = 0;
        this.z = 0;
        this.hl = false;
        this.f8111b = 0;
        this.e = -1;
        this.q = 0;
        this.qb = 0;
        this.ya = 0;
        this.sm = null;
        this.xq = false;
        this.k = 0;
        this.ff = 0;
        this.ry = 0;
        this.zz = 0;
        this.kc = 0L;
        this.aq = 0L;
        this.st = -2;
        this.pz = 0;
        this.uc = 0;
        this.ri = 0;
        this.ki = new JSONObject();
        this.ka = new HashMap();
        this.u = new JSONObject();
        this.oy = "";
        this.qe = 0.0f;
        this.px = 0.0f;
        this.jl = false;
        this.o = false;
        this.ym = false;
        this.dj = new ArrayList();
        this.kk = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.az.tl.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) tl.this.xp.get();
                    if (view == null) {
                        return;
                    }
                    tl.this.xt(view);
                } catch (Throwable th) {
                    ae.j("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.st = 0;
        this.qa = jVar2;
        this.ln = cwVar;
        g.j(cwVar);
        if (!z) {
            j(cwVar.getView());
        }
        j(context, cwVar2, jVar);
    }

    private void c() {
        Runnable runnable;
        Runnable runnable2;
        this.az.j(System.currentTimeMillis());
        Handler handler = this.vl;
        if (handler != null) {
            int i = this.st;
            if (i == 0 && (runnable2 = this.jy) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.ws) != null) {
                handler.post(runnable);
            }
            this.az.j(500);
        }
    }

    private void ed() {
        String str;
        if (this.u == null || (str = this.wo) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.u.optString("cid");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.wo).getHost();
        if (TextUtils.isEmpty(host)) {
            this.wo += "/cid_" + strOptString;
            return;
        }
        this.wo = this.wo.replace(host, host + "/cid_" + strOptString);
    }

    static /* synthetic */ int jy(tl tlVar) {
        int i = tlVar.z;
        tlVar.z = i + 1;
        return i;
    }

    private void uf() {
        this.az = new xt(this, this.p);
        this.g = new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.3
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (tl.this.v) {
                    tl.this.v = false;
                    tl.this.tl.removeCallbacks(tl.this.oq);
                    tl.this.j(2, "容器加载超时");
                }
            }
        };
        this.oq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.4
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (tl.this.v) {
                    tl.this.v = false;
                    tl.this.tl.removeCallbacks(tl.this.g);
                    tl.this.j(3, "JSSDK加载超时");
                }
            }
        };
        this.jy = new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (tl.this.ln != null) {
                    tl.this.ln.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.az.tl.5.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (tl.this.az != null) {
                                tl.this.az.j(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (tl.this.vl != null) {
                    tl.this.vl.postDelayed(this, 500L);
                }
            }
        };
        this.ws = new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.6
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                tl.this.j("playable_stuck_check_ping", new JSONObject());
                if (tl.this.vl != null) {
                    tl.this.vl.postDelayed(this, 500L);
                }
            }
        };
        this.qv = new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.7
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (tl.this.aq <= 0) {
                    tl.this.xt(1, "点击热区卡死");
                } else {
                    if (tl.this.aq - tl.this.kc > tl.this.p) {
                        tl.this.xt(1, "点击热区卡死");
                        return;
                    }
                    tl.this.h();
                    tl.this.kc = 0L;
                    tl.this.aq = 0L;
                }
            }
        };
    }

    static /* synthetic */ int vl(tl tlVar) {
        int i = tlVar.hh;
        tlVar.hh = i + 1;
        return i;
    }

    public void a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.ed > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.ed);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.wq > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.wq);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            cw("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String av() {
        com.bytedance.sdk.openadsdk.az.j jVar;
        if (TextUtils.isEmpty(this.rh) && (jVar = this.y) != null) {
            this.rh = jVar.r().toString();
        }
        return this.rh;
    }

    public Intent az() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File fileJ = up.j();
        if (fileJ == null) {
            return null;
        }
        intent.putExtra("output", FileProvider.getUriForFile(this.wf, this.wf.getPackageName() + ".playable.fileProvider", fileJ));
        return intent;
    }

    public void ch() {
        if (this.y != null) {
            j jVar = j.LAND_PAGE;
        }
    }

    public void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.ed > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.ed);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.wq > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.wq;
                this.gx = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            cw("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public Context getContext() {
        return this.wf;
    }

    public void gq() {
        this.uc = 0;
        this.ri = 0;
        this.xw = 0.0f;
        this.d = 0;
        this.wi = 0;
        this.tk = 0;
        this.fx = 0;
        this.na = 0;
        this.gr = 0;
        this.et = 0;
        this.ov = 0;
        this.nu = 0;
        this.om = 0;
    }

    public void h() {
        if (this.x) {
            this.f8112c = System.currentTimeMillis();
            if (this.qa == j.FEED_AWEME) {
                if (this.rs && this.pz == 3) {
                    xt xtVar = this.az;
                    if (xtVar != null && xtVar.xt()) {
                        c();
                        return;
                    } else {
                        if (this.az == null) {
                            this.az = new xt(this, this.p);
                            c();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.rs && this.pz == 2) {
                xt xtVar2 = this.az;
                if (xtVar2 != null && xtVar2.xt()) {
                    c();
                } else if (this.az == null) {
                    this.az = new xt(this, this.p);
                    c();
                }
            }
        }
    }

    public com.bytedance.sdk.openadsdk.az.j i() {
        return this.y;
    }

    public JSONObject kt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.xw);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(MediaFormat.KEY_WIDTH, this.d);
            jSONObject2.put(MediaFormat.KEY_HEIGHT, this.wi);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.fx);
            jSONObject3.put("y", this.tk);
            jSONObject3.put(MediaFormat.KEY_WIDTH, this.na);
            jSONObject3.put(MediaFormat.KEY_HEIGHT, this.gr);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.ov);
            jSONObject4.put("y", this.et);
            jSONObject4.put(MediaFormat.KEY_WIDTH, this.nu);
            jSONObject4.put(MediaFormat.KEY_HEIGHT, this.om);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, jSONObject4);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    public void l() {
        xt xtVar;
        this.aq = System.currentTimeMillis();
        int i = this.st;
        if ((i == 1 || i == 2) && (xtVar = this.az) != null) {
            xtVar.j(System.currentTimeMillis());
        }
    }

    public void la() {
        try {
            xt xtVar = this.az;
            if (xtVar != null) {
                xtVar.j();
            }
            Handler handler = this.vl;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    public JSONObject mi() {
        return this.u;
    }

    public void p() {
        this.tl.removeCallbacks(this.g);
        this.tl.removeCallbacks(this.oq);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.wq > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.wq);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            cw("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public void rn() {
        if (this.ym) {
            return;
        }
        this.ym = true;
        this.la = 0L;
        this.i = true;
        gq();
        try {
            View view = this.xp.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.kk);
            }
        } catch (Throwable unused) {
        }
        try {
            this.im.xt();
        } catch (Throwable unused2) {
        }
        try {
            xt xtVar = this.az;
            if (xtVar != null) {
                xtVar.j();
                this.az = null;
            }
            Handler handler = this.vl;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.wo)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.hh);
                jSONObject.put("playable_hit_times", this.z);
                int i = this.hh;
                if (i > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.z) / (((double) i) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                cw("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (!TextUtils.isEmpty(this.wo)) {
                if (this.gq != -1) {
                    this.h += System.currentTimeMillis() - this.gq;
                    this.gq = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.h);
                cw("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused5) {
        }
        this.tl.removeCallbacks(this.g);
        this.tl.removeCallbacks(this.oq);
        this.tl.removeCallbacksAndMessages(null);
    }

    public void s() {
        if (this.y != null) {
            j jVar = j.LAND_PAGE;
        }
    }

    public void tj() {
        com.bytedance.sdk.openadsdk.az.j jVar = this.y;
        if (jVar != null) {
            jVar.j();
        }
    }

    public void v() {
        this.e = 2;
    }

    public JSONObject w() {
        if (this.ki.isNull(MediaFormat.KEY_WIDTH)) {
            View view = this.xp.get();
            if (view == null) {
                return this.ki;
            }
            xt(view);
        }
        return this.ki;
    }

    public String wq() {
        return "function playable_callJS(){return \"Android调用了JS的callJS方法\";}";
    }

    public JSONObject ws() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.qa.ordinal());
            jSONObject.put("safe_area_top_height", this.qe);
            jSONObject.put("safe_area_bottom_height", this.px);
            jSONObject.put("playable_enter_from", this.qb);
            jSONObject.put("playable_retry_count", this.q);
            jSONObject.put("playable_card_session", this.n);
            jSONObject.put("playable_video_session", this.nd);
            jSONObject.put("playable_network_type", av());
            jSONObject.put("aweme_id", this.ol);
            return jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void x() {
        this.xq = true;
    }

    private boolean oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public boolean ae() {
        return this.qg;
    }

    public String cw() {
        return this.uq;
    }

    public JSONObject g() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ig);
            return jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public JSONObject jy() {
        boolean zJ;
        boolean zJ2;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zJ = up.j(this.wf, "android.permission.READ_MEDIA_IMAGES");
                zJ2 = true;
            } else {
                zJ = up.j(this.wf, "android.permission.READ_EXTERNAL_STORAGE");
                zJ2 = up.j(this.wf, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zJ);
            jSONObject.put("isHasWrite", zJ2);
            if (!zJ || !zJ2) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public String m() {
        return this.zs;
    }

    public JSONObject qv() {
        try {
            boolean zJ = up.j(this.wf, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zJ);
            return jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public String r() {
        return this.t;
    }

    public boolean tl() {
        return this.rs;
    }

    public String up() {
        return this.ik;
    }

    public JSONObject vl() {
        try {
            boolean zJ = up.j(this.wf, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zJ);
            return jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.uc == view.getWidth() && this.ri == view.getHeight()) {
                return;
            }
            this.uc = view.getWidth();
            this.ri = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MediaFormat.KEY_WIDTH, this.uc);
            jSONObject.put(MediaFormat.KEY_HEIGHT, this.ri);
            j("resize", jSONObject);
            this.ki = jSONObject;
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public void ae(JSONObject jSONObject) {
        this.rr = jSONObject;
        this.ya++;
        la();
        this.tl.removeCallbacks(this.qv);
        if (this.x) {
            this.f8112c = System.currentTimeMillis();
            this.kc = System.currentTimeMillis();
            this.aq = 0L;
            int i = this.st;
            if (i == 0) {
                com.bytedance.sdk.component.jy.cw cwVar = this.ln;
                if (cwVar != null) {
                    cwVar.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.az.tl.8
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            tl.this.aq = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                j("playable_stuck_check_ping", new JSONObject());
            }
            this.tl.postDelayed(this.qv, this.p);
        }
    }

    public tl cw(String str) {
        this.ik = str;
        return this;
    }

    public void m(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.sm = jSONObject.optString("section");
        }
    }

    public Set<String> oq() {
        Set<String> setJ = this.im.j();
        Set<String> set = this.mi;
        if (set == null || set.size() <= 0) {
            return setJ;
        }
        HashSet hashSet = new HashSet();
        for (String str : setJ) {
            if (!this.mi.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public tl r(String str) {
        this.zs = str;
        return this;
    }

    public void tl(JSONObject jSONObject) {
        xt(2, jSONObject != null ? jSONObject.optString("error_msg", "素材直接调用端上异常兜底蒙层") : "素材直接调用端上异常兜底蒙层");
    }

    public tl up(JSONObject jSONObject) {
        this.u = jSONObject;
        return this;
    }

    public tl cw(boolean z) {
        this.ig = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ig);
            j("change_playable_click", jSONObject);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public void m(String str) throws JSONException {
        int i;
        int i2;
        this.pz = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.wq = jCurrentTimeMillis;
            long j2 = this.rn;
            jSONObject.put("playable_page_show_duration", j2 != -1 ? jCurrentTimeMillis - j2 : 0L);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        cw("PL_sdk_html_load_start", jSONObject);
        if (this.f && ((i = this.st) == 0 || i == 1 || i == 2)) {
            this.tl.postDelayed(this.g, this.f8110a * 1000);
            if (oq(this.wo) || (i2 = this.st) == 1 || i2 == 2) {
                this.tl.postDelayed(this.oq, this.l * 1000);
            }
            this.f = false;
        }
        if (this.i) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (up.j(this.wf, up.vl)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (up.xt(this.wf, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (up.j(this.wf, up.qv)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (up.j(this.wf, up.oq)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (up.j(this.wf, up.g)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (up.j(this.wf, up.tl)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (up.xt(this.wf, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (up.j(this.wf, up.ae)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (up.j(this.wf)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                cw("PL_sdk_hardware_detect", jSONObject2);
                this.i = false;
            } catch (Throwable th2) {
                ae.j("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public void r(JSONObject jSONObject) {
        if (this.y != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public tl up(String str) {
        int iIndexOf;
        String strDecode;
        this.oy = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                String host = uri.getHost();
                if (!"webview".equalsIgnoreCase(host) && (host == null || !host.contains("webview"))) {
                    if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                        if (this.st == -1) {
                            xt(2);
                        } else {
                            xt(1);
                        }
                    }
                } else {
                    xt(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                }
            } else {
                xt(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            }
        } catch (Throwable unused) {
        }
        this.wo = str;
        return this;
    }

    private void j(Context context, cw cwVar, com.bytedance.sdk.openadsdk.az.j jVar) {
        this.kt = UUID.randomUUID().toString();
        this.wf = context;
        this.y = jVar;
        this.nt = cwVar;
        oq.j(jVar);
        this.im = new m(this);
        uf();
    }

    public void tl(String str) {
        this.tl.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.10
            @Override // java.lang.Runnable
            public void run() {
                tl.vl(tl.this);
            }
        });
    }

    public JSONObject g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return qv();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : jy();
        }
        return vl();
    }

    public void qv(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean(b.JSON_SUCCESS, true);
            if (zOptBoolean) {
                this.pz = 3;
                h();
            } else {
                this.pz = -2;
            }
            if (zOptBoolean || !this.v) {
                return;
            }
            this.v = false;
            this.tl.removeCallbacks(this.g);
            this.tl.removeCallbacks(this.oq);
            j(4, "素材渲染失败");
        }
    }

    public tl r(boolean z) {
        this.x = z;
        return this;
    }

    private String r(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.ll) && !TextUtils.isEmpty(this.oy)) {
            Uri uri = Uri.parse(this.oy);
            String host = uri.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.ll = builderAppendQueryParameter.toString();
        }
        return this.ll;
    }

    public void cw(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.az.j jVar = this.y;
        if (jVar == null || jVar.j(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            xt(strOptString2, strOptString);
        } else if (iOptInt == 2) {
            cw(strOptString2, strOptString);
        }
    }

    public JSONObject oq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        jSONObject2.put("result", up.j(this.wf));
                    } else {
                        jSONObject2.put("result", false);
                    }
                }
                return jSONObject2;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject2.put("result", up.xt(this.wf, "android.permission.CAMERA"));
            } else {
                jSONObject2.put("result", false);
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            jSONObject2.put("result", up.xt(this.wf, "android.permission.RECORD_AUDIO"));
        } else {
            jSONObject2.put("result", false);
        }
        return jSONObject2;
    }

    public void g(String str) {
        this.tl.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.tl.2
            @Override // java.lang.Runnable
            public void run() {
                tl.jy(tl.this);
            }
        });
    }

    public void j(View view) {
        if (view == null) {
            return;
        }
        try {
            this.xp = new WeakReference<>(view);
            xt(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.kk);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public tl xt(String str) {
        this.uq = str;
        return this;
    }

    public JSONObject xt() {
        return this.yl;
    }

    public tl xt(long j2) {
        if (j2 <= 0) {
            this.l = 10L;
        } else {
            this.l = j2;
        }
        return this;
    }

    public void ae(String str) throws JSONException {
        com.bytedance.sdk.component.jy.cw cwVar;
        this.pz = 2;
        this.qo = str;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.uf = jCurrentTimeMillis;
            long j2 = this.wq;
            jSONObject.put("playable_html_load_start_duration", j2 != -1 ? jCurrentTimeMillis - j2 : 0L);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "reportUrlLoadFinish error", th);
        }
        cw("PL_sdk_html_load_finish", jSONObject);
        this.tl.removeCallbacks(this.g);
        try {
            if (this.st == 0) {
                if (this.av && (cwVar = this.ln) != null) {
                    this.av = false;
                    cwVar.evaluateJavascript(wq(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.az.tl.9
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                h();
            }
        } catch (Throwable th2) {
            ae.j("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public tl j(String str, String str2) {
        this.ka.put(str, str2);
        return this;
    }

    public tl xt(boolean z) throws JSONException {
        if (this.rs == z) {
            return this;
        }
        this.rs = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.rs) {
                jSONObject.put("playable_background_show_type", this.ff);
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        cw(this.rs ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.rn == -1 && this.rs) {
            this.rn = System.currentTimeMillis();
            cw("PL_sdk_page_show", (JSONObject) null);
        }
        if (this.rn != -1 && !this.rs && !this.jl) {
            this.jl = true;
        }
        if (this.rs) {
            this.gq = System.currentTimeMillis();
        } else if (this.gq != -1) {
            this.h += System.currentTimeMillis() - this.gq;
            this.gq = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.rs);
            j("viewableChange", jSONObject2);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "setViewable error", th);
        }
        if (this.rs) {
            h();
        } else {
            la();
        }
        return this;
    }

    public void cw(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.wf, "视频保存失败", 0).show();
            return;
        }
        File fileJ = up.j(str, str2);
        if (fileJ != null && fileJ.exists()) {
            Uri uriFromFile = Uri.fromFile(fileJ);
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uriFromFile);
            this.wf.sendBroadcast(intent);
            Toast.makeText(this.wf, "视频已保存到相册", 0).show();
            return;
        }
        Toast.makeText(this.wf, "视频保存失败", 0).show();
    }

    public Map<String, String> j() {
        return this.ka;
    }

    public tl j(String str) {
        this.t = str;
        return this;
    }

    public tl j(boolean z) {
        this.qg = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.qg);
            j("volumeChange", jSONObject);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public JSONObject r(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        JSONObject jSONObjectJ = this.im.j(str, jSONObject);
        if (ae.j()) {
            System.currentTimeMillis();
        }
        return jSONObjectJ;
    }

    private String up(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.wo = str3;
        return str3;
    }

    public tl j(long j2) {
        if (j2 <= 0) {
            this.f8110a = 10L;
        } else {
            this.f8110a = j2;
        }
        return this;
    }

    private void up(String str, JSONObject jSONObject) {
        try {
            int i = this.st;
            if (i == 0) {
                if (this.qa != j.LAND_PAGE && !oq(this.wo)) {
                    ed();
                }
                jSONObject.put("playable_url", this.wo);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", up(this.lx, this.fp));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", r(this.el, this.hu));
            }
            jSONObject.put("playable_render_type", this.st);
            if (this.y != null && this.st == 0 && this.qa == j.LAND_PAGE) {
                oq(this.wo);
            }
        } catch (JSONException unused) {
        }
    }

    public void j(JSONObject jSONObject) {
        if (this.y != null) {
            az();
        }
    }

    private void cw(int i, String str) {
        com.bytedance.sdk.openadsdk.az.j jVar = this.y;
        if (jVar != null) {
            jVar.j(i, str);
        }
    }

    public Intent j(int i) {
        Intent intent = new Intent("android.intent.action.PICK");
        if (i == 0) {
            intent.setType("*/*");
        } else if (i == 1) {
            intent.setType("image/*");
        } else if (i == 2) {
            intent.setType("video/mp4");
        } else {
            intent.setType("*/*");
        }
        return intent;
    }

    public void cw(String str, JSONObject jSONObject) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.hl && this.z > 0) {
                this.hl = true;
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.rs);
            jSONObject.put("playable_session_id", this.kt);
            int i = this.st;
            if (i == 0) {
                if (this.qa != j.LAND_PAGE && !oq(this.wo)) {
                    ed();
                }
                jSONObject.put("playable_url", this.wo);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", up(this.lx, this.fp));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", r(this.el, this.hu));
            }
            jSONObject.put("playable_full_url", this.oy);
            jSONObject.put("playable_replay_count", this.f8111b);
            jSONObject.put("playable_is_prerender", this.yb);
            jSONObject.put("playable_is_preload", this.hl);
            jSONObject.put("playable_render_type", this.st);
            jSONObject.put("playable_scenes_type", this.qa.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.el) ? "" : this.el);
            if (!TextUtils.isEmpty(this.hu)) {
                str2 = this.hu;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.5.1");
            jSONObject.put("playable_minigamelite_id", this.lx);
            jSONObject.put("playable_minigamelite_schema", this.fp);
            jSONObject.put("playable_is_debug", this.o);
            jSONObject.put("playable_retry_count", this.q);
            jSONObject.put("playable_enter_from", this.qb);
            jSONObject.put("playable_sequence", this.ya);
            jSONObject.put("playable_current_section", this.sm);
            jSONObject.put("is_playable_finish", this.xq);
            jSONObject.put("playable_card_session", this.n);
            jSONObject.put("playable_video_session", this.nd);
            jSONObject.put("playable_network_type", av());
            jSONObject.put("playable_lynx_version", this.s);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put(RemoteMessageConst.Notification.TAG, this.tj);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.u.opt("cid"));
            jSONObject2.put(MediationConstant.EXTRA_LOG_EXTRA, this.u.opt(MediationConstant.EXTRA_LOG_EXTRA));
            int i2 = this.st;
            if (i2 != -1 && i2 != -2) {
                if (this.y != null) {
                    List<JSONObject> list = this.dj;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.dj.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.st);
                                jSONObjectOptJSONObject.put("playable_url", this.wo);
                            }
                        }
                        this.dj.clear();
                    }
                    if (this.st == 0 && this.qa == j.LAND_PAGE) {
                        oq(this.wo);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.dj == null) {
                this.dj = new ArrayList();
            }
            this.dj.add(jSONObject2);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "reportEvent error", th);
        }
    }

    public void j(String str, JSONObject jSONObject) {
        cw cwVar = this.nt;
        if (cwVar != null) {
            cwVar.j(str, jSONObject);
        }
    }

    protected void j(int i, String str) throws JSONException {
        la();
        cw(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "reportRenderFatal error", th);
        }
        cw("PL_sdk_global_faild", jSONObject);
    }

    public void xt(JSONObject jSONObject) {
        int iOptInt = 0;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("resource_type", 0);
            up.cw = jSONObject.optInt("video_min_duration", 1);
            up.r = jSONObject.optInt("video_max_duration", 20);
            up.up = Math.min(jSONObject.optLong("video_max_size", 15360L), 15360L);
        }
        if (this.y != null) {
            j(iOptInt);
        }
    }

    public void j(int i, String str, String str2) throws JSONException {
        this.pz = -1;
        this.qo = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
        } catch (Throwable th) {
            ae.j("PlayablePlugin", "onWebReceivedError error", th);
        }
        cw("PL_sdk_html_load_error", jSONObject);
        if (this.v) {
            this.v = false;
            this.tl.removeCallbacks(this.g);
            this.tl.removeCallbacks(this.oq);
            j(1, "容器加载失败");
        }
    }

    public void xt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.wf, "照片保存失败", 0).show();
            return;
        }
        Bitmap bitmapXt = up.xt(str2);
        if (bitmapXt != null) {
            MediaStore.Images.Media.insertImage(this.wf.getContentResolver(), bitmapXt, str, "");
            Toast.makeText(this.wf, "照片已保存到相册", 0).show();
        } else {
            Toast.makeText(this.wf, "照片保存失败", 0).show();
        }
    }

    public tl xt(int i) {
        this.st = i;
        return this;
    }

    public void j(boolean z, String str, int i) throws JSONException {
        if (z) {
            this.pz = -1;
            this.qo = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
            } catch (Throwable th) {
                ae.j("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            cw("PL_sdk_html_load_error", jSONObject);
            if (this.v) {
                this.v = false;
                this.tl.removeCallbacks(this.g);
                this.tl.removeCallbacks(this.oq);
                j(1, "容器加载失败");
            }
        }
    }

    public void xt(int i, String str) throws JSONException {
        this.e = i;
        if (this.rr == null) {
            this.rr = new JSONObject();
        }
        try {
            this.rr.put("playable_stuck_type", i);
            this.rr.put("playable_stuck_reason", str);
            if (this.f8112c > 0) {
                this.rr.put("playable_stuck_duration", System.currentTimeMillis() - this.f8112c);
            } else {
                this.rr.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        cw("PL_sdk_page_stuck", this.rr);
        la();
        if (this.y == null || i != 2) {
            return;
        }
        this.rr = new JSONObject();
    }

    public static tl j(Context context, com.bytedance.sdk.component.jy.cw cwVar, cw cwVar2, com.bytedance.sdk.openadsdk.az.j jVar, Set<String> set, j jVar2, boolean z) {
        if (cwVar == null || cwVar2 == null || jVar == null) {
            return null;
        }
        return new tl(context, cwVar, cwVar2, jVar, set, jVar2, z);
    }

    protected void xt(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        up(str, jSONObject);
    }

    private tl(Context context, com.bytedance.sdk.component.jy.cw cwVar, cw cwVar2, com.bytedance.sdk.openadsdk.az.j jVar, Set<String> set, j jVar2, boolean z) {
        this(context, cwVar, cwVar2, jVar, jVar2, z);
        this.mi = set;
    }
}
