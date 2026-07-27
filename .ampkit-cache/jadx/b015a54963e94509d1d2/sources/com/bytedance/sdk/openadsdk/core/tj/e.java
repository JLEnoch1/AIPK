package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.cj;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    private static int cw = 0;
    private static long j = 27000;
    private static int xt;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8164a;
    private boolean ae;
    private boolean av;
    private int az;
    private ArrayList<qa> ch;
    private int f;
    private boolean g;
    private boolean h;
    private double i;
    private int jy;
    private int kt;
    private boolean l;
    private int la;
    private boolean m;
    private double mi;
    private double oq;
    private int p;
    private String qv;
    private String r;
    private q s;
    private int tj;
    private double tl;
    private int up;
    private boolean v;
    private int vl;
    private boolean w;
    private int ws;
    private boolean x;

    public e(JSONObject jSONObject) {
        this.f = 0;
        this.v = false;
        this.x = false;
        this.ch = new ArrayList<>();
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward");
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("retain_dialog_config");
            if (jSONArrayOptJSONArray != null) {
                this.ch = new ArrayList<>();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        this.ch.add(new qa(jSONObjectOptJSONObject2));
                    }
                }
            }
            this.s = new q(jSONObjectOptJSONObject);
            this.l = jSONObjectOptJSONObject.optBoolean("endcard_transform_enabled", false);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject3 != null) {
            this.up = jSONObjectOptJSONObject3.optInt(MediationConstant.REWARD_AMOUNT, 0);
            this.r = jSONObjectOptJSONObject3.optString(MediationConstant.REWARD_NAME, "");
            this.m = jSONObjectOptJSONObject3.optBoolean("reward_info_show", false);
            this.jy = jSONObjectOptJSONObject3.optInt("reward_back_type", 0);
            this.ws = jSONObjectOptJSONObject3.optInt("reward_backup_timing", 0);
            this.az = jSONObjectOptJSONObject3.optInt("reward_backup_duration", Integer.MAX_VALUE);
            this.p = jSONObjectOptJSONObject3.optInt("reward_is_callback", 0);
            this.h = jSONObjectOptJSONObject3.optBoolean("reward_need_click", false);
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("reward_advanced_config");
            if (jSONObjectOptJSONObject4 != null) {
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("easy_playable");
                if (jSONObjectOptJSONObject5 != null) {
                    this.ae = jSONObjectOptJSONObject5.optBoolean(cj.q);
                    double dOptDouble = jSONObjectOptJSONObject5.optDouble("propose_reward", 0.0d);
                    this.tl = dOptDouble;
                    if (dOptDouble < 0.0d) {
                        this.tl = 0.0d;
                    }
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("play_complete");
                if (jSONObjectOptJSONObject6 != null) {
                    this.g = jSONObjectOptJSONObject6.optBoolean(cj.q);
                    double dOptDouble2 = jSONObjectOptJSONObject6.optDouble("propose_reward", 0.0d);
                    this.oq = dOptDouble2;
                    if (dOptDouble2 < 0.0d) {
                        this.oq = 0.0d;
                    }
                    this.qv = jSONObjectOptJSONObject6.optString("tip_toast");
                    this.vl = jSONObjectOptJSONObject6.optInt("min_duration");
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("playable_interactive");
                if (jSONObjectOptJSONObject7 != null) {
                    this.av = jSONObjectOptJSONObject7.optBoolean(cj.q);
                    this.i = jSONObjectOptJSONObject7.optDouble("propose_reward", 0.0d);
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("click_landing");
                if (jSONObjectOptJSONObject8 != null) {
                    this.w = jSONObjectOptJSONObject8.optBoolean(cj.q);
                    this.mi = jSONObjectOptJSONObject8.optDouble("propose_reward", 0.0d);
                    this.kt = jSONObjectOptJSONObject8.optInt("landing_view_time", 5);
                }
            }
        }
        this.tj = jSONObject.optInt("reward_full_play_time", 30);
        this.f = jSONObject.optInt("reward_full_time_type", 0);
        this.f8164a = jSONObject.optBoolean("interstitial_bg_transparent", false);
        this.la = jSONObject.optInt("template_sign", 0);
        this.v = jSONObject.optBoolean("__is_use_local_time", false);
        this.x = jSONObject.optBoolean("__is_click_landing_reward", false);
    }

    public static int a(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0;
        }
        return eVarL.la;
    }

    public static boolean ae(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.g;
    }

    public static int av(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0;
        }
        return eVarL.f;
    }

    public static int az(n nVar) {
        int i;
        e eVarL = l(nVar);
        if (eVarL != null && (i = eVarL.tj) >= 10 && i <= 60) {
            return i;
        }
        return 30;
    }

    public static boolean ch(n nVar) {
        e eVarL = l(nVar);
        return eVarL != null && eVarL.p == 1;
    }

    public static boolean cw(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.m;
    }

    public static q f(n nVar) {
        e eVarL = l(nVar);
        if (eVarL != null) {
            return eVarL.s;
        }
        return null;
    }

    public static String g(n nVar) {
        e eVarL = l(nVar);
        return eVarL == null ? "" : TextUtils.isEmpty(eVarL.qv) ? "别急着跳过，继续观看完整视频，可获得更多额外奖励～" : eVarL.qv;
    }

    public static boolean i(n nVar) {
        e eVarL = l(nVar);
        if (eVarL != null && eVarL.v) {
            return kt.r(nVar) || av(nVar) == 1 || av(nVar) == 2;
        }
        return false;
    }

    public static void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                j = jSONObjectOptJSONObject.optLong("reward_time_limited", 27000L);
                xt = jSONObjectOptJSONObject.optInt("reward_force_close_max_count", 0);
                cw = jSONObjectOptJSONObject.optInt("reward_local_countdown_close_style", 0);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean jy(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.w;
    }

    public static ArrayList<qa> kt(n nVar) {
        e eVarL = l(nVar);
        return eVarL != null ? eVarL.ch : new ArrayList<>();
    }

    private static e l(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.hh();
    }

    public static double m(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0.0d;
        }
        return eVarL.tl;
    }

    public static boolean mi(n nVar) {
        e eVarL = l(nVar);
        if (eVarL != null && eVarL.x) {
            return jy(nVar);
        }
        return false;
    }

    public static int oq(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 30000;
        }
        int iMax = Math.max(eVarL.vl, 30);
        return (iMax <= 60 ? iMax : 30) * 1000;
    }

    public static boolean qv(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.av;
    }

    public static boolean r(n nVar) {
        e eVarL = l(nVar);
        return eVarL != null && eVarL.jy == 1;
    }

    public static boolean s(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.h;
    }

    public static boolean tj(n nVar) {
        e eVarL = l(nVar);
        return eVarL != null && eVarL.ws == 1;
    }

    public static double tl(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0.0d;
        }
        return eVarL.oq;
    }

    public static boolean up(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.ae;
    }

    public static boolean v(n nVar) {
        e eVarL = l(nVar);
        if (eVarL != null) {
            return eVarL.f8164a;
        }
        return false;
    }

    public static double vl(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0.0d;
        }
        return eVarL.i;
    }

    public static boolean w(n nVar) {
        e eVarL = l(nVar);
        return eVarL != null && eVarL.v && av(nVar) == 1;
    }

    public static int ws(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 5;
        }
        return Math.max(5, eVarL.kt);
    }

    public static boolean x(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return false;
        }
        return eVarL.l;
    }

    public static void xt(com.bytedance.sdk.component.r.j.xt xtVar) {
        j = xtVar.xt("reward_time_limited", 27000L);
        xt = xtVar.xt("reward_force_close_max_count", 0);
        cw = xtVar.xt("reward_local_countdown_close_style", 0);
    }

    public static boolean cw() {
        return cw == 1;
    }

    public void xt(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            ArrayList<qa> arrayList = this.ch;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<qa> it = this.ch.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().j());
                }
            }
            jSONObject2.put("retain_dialog_config", jSONArray);
            q qVar = this.s;
            if (qVar != null) {
                qVar.j(jSONObject2);
            }
            jSONObject2.put("endcard_transform_enabled", this.l);
            jSONObject.put("reward", jSONObject2);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(MediationConstant.REWARD_NAME, this.r);
            jSONObject3.put(MediationConstant.REWARD_AMOUNT, this.up);
            jSONObject3.put("reward_info_show", this.m);
            jSONObject3.put("reward_back_type", this.jy);
            jSONObject3.put("reward_backup_timing", this.ws);
            jSONObject3.put("reward_backup_duration", this.az);
            jSONObject3.put("reward_is_callback", this.p);
            jSONObject3.put("reward_need_click", this.h);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(cj.q, this.ae);
            jSONObject5.put("propose_reward", this.tl);
            jSONObject4.put("easy_playable", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(cj.q, this.g);
            jSONObject6.put("propose_reward", this.oq);
            jSONObject6.put("tip_toast", this.qv);
            jSONObject6.put("min_duration", this.vl);
            jSONObject4.put("play_complete", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put(cj.q, this.av);
            jSONObject7.put("propose_reward", this.i);
            jSONObject4.put("playable_interactive", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put(cj.q, this.w);
            jSONObject8.put("propose_reward", this.mi);
            jSONObject8.put("landing_view_time", this.kt);
            jSONObject4.put("click_landing", jSONObject8);
            jSONObject3.put("reward_advanced_config", jSONObject4);
            jSONObject.put("reward_data", jSONObject3);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            jSONObject.put("reward_full_play_time", this.tj);
            jSONObject.put("reward_full_time_type", this.f);
            jSONObject.put("interstitial_bg_transparent", this.f8164a);
            jSONObject.put("template_sign", this.la);
            jSONObject.put("__is_use_local_time", this.v);
            jSONObject.put("__is_click_landing_reward", this.x);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
    }

    public static void j(com.bytedance.sdk.component.r.j.xt xtVar) {
        xtVar.j("reward_time_limited", j);
        xtVar.j("reward_force_close_max_count", xt);
        xtVar.j("reward_local_countdown_close_style", cw);
    }

    public static String j(n nVar) {
        e eVarL = l(nVar);
        return eVarL == null ? "" : eVarL.r;
    }

    public static long j() {
        return j;
    }

    public static float j(n nVar, int i) {
        double dM;
        if (i == 0) {
            return 1.0f;
        }
        if (i == 1) {
            dM = m(nVar);
        } else if (i == 2) {
            dM = tl(nVar);
        } else {
            if (i != 3) {
                return 0.0f;
            }
            dM = vl(nVar);
        }
        return (float) dM;
    }

    public static void j(n nVar, boolean z) {
        e eVarL = l(nVar);
        if (eVarL != null) {
            eVarL.v = z;
        }
    }

    public static int xt(n nVar) {
        e eVarL = l(nVar);
        if (eVarL == null) {
            return 0;
        }
        return eVarL.up;
    }

    public static long xt() {
        return xt;
    }

    public static void xt(n nVar, boolean z) {
        e eVarL = l(nVar);
        if (eVarL != null) {
            eVarL.x = z;
        }
    }

    public static int xt(n nVar, int i) {
        int i2;
        e eVarL = l(nVar);
        return (eVarL != null && (i2 = eVarL.az) > 0) ? Math.min(i, i2) : i;
    }
}
