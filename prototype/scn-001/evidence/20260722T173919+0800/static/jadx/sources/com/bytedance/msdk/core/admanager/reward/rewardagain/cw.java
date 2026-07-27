package com.bytedance.msdk.core.admanager.reward.rewardagain;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.gromore.R;
import com.bytedance.msdk.core.tl.jy;
import com.bytedance.msdk.core.up.xt.r;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.up.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static final Map<String, xt> oq = new ConcurrentHashMap();
    private static final Map<String, com.bytedance.msdk.core.admanager.reward.rewardagain.j> qv = new ConcurrentHashMap();
    private static j vl = new j();
    private String ae;
    private com.bytedance.msdk.api.r.j.tl.j cw;
    private final SoftReference<Context> j;
    private Object m;
    private com.bytedance.msdk.api.r.j.tl.j r;
    private Activity up;
    private final com.bytedance.msdk.api.j.xt xt;
    private volatile boolean tl = false;
    private volatile boolean g = false;

    public static class j {
        public Runnable cw;
        public xt j;
        public Runnable xt;
    }

    public cw(Context context, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.j.tl.j jVar, com.bytedance.msdk.api.r.j.tl.j jVar2) {
        this.j = new SoftReference<>(context);
        this.xt = xtVar;
        if (jVar != null) {
            this.cw = jVar;
        }
        if (jVar2 != null) {
            this.r = jVar2;
        }
    }

    public static com.bytedance.msdk.core.admanager.reward.rewardagain.j g(String str) {
        return qv.get(str);
    }

    public static void oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qv.remove(str);
    }

    private static String ae() {
        return new SimpleDateFormat("dd-MM-yyyy HH", Locale.getDefault()).format(new Date());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar, com.bytedance.msdk.xt.cw cwVar) {
        int iJ = j(this.xt, jVar, cwVar);
        m.cw(this.xt, iJ);
        if (iJ == 0) {
            j();
            return;
        }
        com.bytedance.msdk.api.r.j.tl.j jVar2 = this.cw;
        if (jVar2 != null) {
            jVar2.cw();
        }
    }

    private static String m() {
        return new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
    }

    public static double tl(String str) {
        com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar = qv.get(str);
        if (jVar != null) {
            return jVar.m();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        com.bytedance.msdk.api.r.j.tl.j jVar = this.cw;
        if (jVar != null) {
            jVar.cw();
        }
        m.xt(this.xt);
    }

    public void xt(com.bytedance.msdk.api.r.j.tl.j jVar) {
        if (jVar != null) {
            this.r = jVar;
        }
    }

    public static void r(String str) {
        l lVarJ = l.j((String) null, com.bytedance.msdk.core.xt.getContext());
        String strXt = lVarJ.xt("ra_show_count_in_hour");
        if (!TextUtils.isEmpty(strXt)) {
            try {
                JSONObject jSONObject = new JSONObject(strXt);
                String strAe = ae();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strAe);
                if (jSONObjectOptJSONObject == null) {
                    lVarJ.j("ra_show_count_in_hour", "");
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.put(str, jSONObjectOptJSONObject.optInt(str, 0) + 1);
                jSONObject.put(strAe, jSONObjectOptJSONObject);
                lVarJ.j("ra_show_count_in_hour", jSONObject.toString());
                return;
            } catch (JSONException e) {
                vl.j(e);
                return;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, 1);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(ae(), jSONObject2);
            lVarJ.j("ra_show_count_in_hour", jSONObject3.toString());
        } catch (JSONException e2) {
            vl.j(e2);
        }
    }

    private void xt(final com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar, final com.bytedance.msdk.xt.cw cwVar) {
        j jVar2 = new j();
        vl = jVar2;
        jVar2.j = oq.get(jVar.r());
        vl.xt = new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.3
            @Override // java.lang.Runnable
            public void run() {
                cw.this.cw(jVar, cwVar);
                cw.tl();
            }
        };
        vl.cw = new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.4
            @Override // java.lang.Runnable
            public void run() {
                cw.this.up();
                cw.tl();
            }
        };
        Intent intent = new Intent(com.bytedance.msdk.core.xt.getContext(), (Class<?>) GMRewardAgainDialogActivity.class);
        intent.setFlags(268435456);
        com.bytedance.msdk.core.xt.getContext().startActivity(intent);
    }

    public static double ae(String str) {
        com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar = qv.get(str);
        if (jVar == null) {
            return -1.0d;
        }
        double dCw = jVar.cw();
        if (dCw < 0.0d || dCw > 1.0d) {
            return -1.0d;
        }
        return dCw;
    }

    public static long m(String str) {
        String strXt = l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt("ra_play_rit_ts");
        try {
            if (!TextUtils.isEmpty(strXt)) {
                return new JSONObject(strXt).optLong(str, -1L);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tl() {
        j jVar = vl;
        jVar.j = null;
        jVar.xt = null;
        jVar.cw = null;
    }

    public void j(Activity activity, Object obj, String str) {
        this.up = activity;
        this.m = obj;
        this.ae = str;
    }

    public static void up(String str) {
        JSONObject jSONObject;
        l lVarJ = l.j((String) null, com.bytedance.msdk.core.xt.getContext());
        String strXt = lVarJ.xt("ra_play_rit_ts");
        try {
            if (TextUtils.isEmpty(strXt)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strXt);
            }
            jSONObject.put(str, System.currentTimeMillis());
            lVarJ.j("ra_play_rit_ts", jSONObject.toString());
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static int cw(String str) {
        String strXt = l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt("ra_show_count_in_hour");
        if (!TextUtils.isEmpty(strXt)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strXt).optJSONObject(ae());
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optInt(str, 0);
                }
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return 0;
    }

    public void j(com.bytedance.msdk.api.r.j.tl.j jVar) {
        if (jVar != null) {
            this.cw = jVar;
        }
    }

    public void j(final com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar, final com.bytedance.msdk.xt.cw cwVar) {
        Activity activity = this.up;
        if (activity != null && !activity.isFinishing() && !this.up.isDestroyed()) {
            final Dialog dialog = new Dialog(this.up);
            View viewInflate = LayoutInflater.from(this.up.getApplicationContext()).inflate(R.layout.reward_again_dialog, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ra_pic);
            TextView textView = (TextView) viewInflate.findViewById(R.id.ra_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.ra_btn_ok);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.ra_btn_cancel);
            xt xtVar = oq.get(jVar.r());
            if (xtVar != null) {
                textView.setText(xtVar.xt());
                textView2.setText(xtVar.r());
                textView3.setText(xtVar.up());
                if (!TextUtils.isEmpty(xtVar.cw())) {
                    new com.bytedance.msdk.j.up.xt(imageView).j((Object[]) new String[]{xtVar.cw()});
                }
            }
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    cw.this.cw(jVar, cwVar);
                    dialog.dismiss();
                }
            });
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    cw.this.up();
                    dialog.dismiss();
                }
            });
            dialog.setContentView(viewInflate);
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            dialog.show();
            return;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- reward again show activity dialog");
        xt(jVar, cwVar);
    }

    public void xt() {
        this.g = true;
    }

    public static void xt(String str) {
        l lVarJ = l.j((String) null, com.bytedance.msdk.core.xt.getContext());
        String strXt = lVarJ.xt("ra_show_count");
        if (!TextUtils.isEmpty(strXt)) {
            try {
                JSONObject jSONObject = new JSONObject(strXt);
                String strM = m();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strM);
                if (jSONObjectOptJSONObject == null) {
                    lVarJ.j("ra_show_count", "");
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.put(str, jSONObjectOptJSONObject.optInt(str, 0) + 1);
                jSONObject.put(strM, jSONObjectOptJSONObject);
                lVarJ.j("ra_show_count", jSONObject.toString());
                return;
            } catch (JSONException e) {
                vl.j(e);
                return;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, 1);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m(), jSONObject2);
            lVarJ.j("ra_show_count", jSONObject3.toString());
        } catch (JSONException e2) {
            vl.j(e2);
        }
    }

    public static j cw() {
        return vl;
    }

    public void j() {
        Context context = this.j.get();
        if (context != null) {
            this.xt.up(1);
            final com.bytedance.msdk.cw.r.vl vlVar = new com.bytedance.msdk.cw.r.vl(context);
            j(vlVar);
            vlVar.j(this.xt, new com.bytedance.msdk.api.r.j.tl.xt() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.5
                @Override // com.bytedance.msdk.api.r.j.tl.xt
                public void j(com.bytedance.msdk.api.j jVar) {
                    if (cw.this.tl) {
                        return;
                    }
                    cw.this.tl = true;
                    if (cw.this.cw != null) {
                        cw.this.cw.cw();
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.tl.xt
                public void xt() {
                    if (cw.this.tl) {
                        return;
                    }
                    cw.this.tl = true;
                    vlVar.j(cw.this.up, cw.this.m, cw.this.ae);
                }

                @Override // com.bytedance.msdk.api.r.j.tl.xt
                public void j() {
                    if (cw.this.tl) {
                        return;
                    }
                    cw.this.tl = true;
                    vlVar.j(cw.this.up, cw.this.m, cw.this.ae);
                }
            });
            com.bytedance.msdk.j.up.m.xt(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.6
                @Override // java.lang.Runnable
                public void run() {
                    if (cw.this.tl) {
                        return;
                    }
                    cw.this.tl = true;
                    if (cw.this.cw != null) {
                        cw.this.cw.cw();
                    }
                }
            }, 500L);
        }
    }

    private void j(com.bytedance.msdk.cw.r.vl vlVar) {
        vlVar.j(new com.bytedance.msdk.api.r.j.tl.j() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.7
            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void cw() {
                if (cw.this.cw != null) {
                    cw.this.cw.cw();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void i_() {
                String strV = cw.this.xt != null ? cw.this.xt.v() : "";
                cw.xt(strV);
                cw.r(strV);
                cw.up(strV);
                if (cw.this.r != null) {
                    cw.this.r.i_();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                if (cw.this.r != null) {
                    cw.this.r.j(jVar);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j_() {
                if (cw.this.r != null) {
                    cw.this.r.j_();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void m() {
                if (cw.this.r != null) {
                    cw.this.r.m();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void r() {
                if (cw.this.r != null) {
                    cw.this.r.r();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void up() {
                if (cw.this.r != null) {
                    cw.this.r.up();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
                if (cw.this.r != null) {
                    cw.this.r.j(jVar);
                }
            }
        });
        vlVar.xt(new com.bytedance.msdk.api.r.j.tl.j() { // from class: com.bytedance.msdk.core.admanager.reward.rewardagain.cw.8
            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void cw() {
                if (cw.this.cw != null) {
                    cw.this.cw.cw();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void i_() {
                if (cw.this.r != null) {
                    cw.this.r.i_();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(@NonNull com.bytedance.msdk.api.j jVar) {
                if (cw.this.r != null) {
                    cw.this.r.j(jVar);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j_() {
                if (cw.this.r != null) {
                    cw.this.r.j_();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void m() {
                if (cw.this.r != null) {
                    cw.this.r.m();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void r() {
                if (cw.this.r != null) {
                    cw.this.r.r();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void up() {
                if (cw.this.r != null) {
                    cw.this.r.up();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
                if (cw.this.r != null) {
                    cw.this.r.j(jVar);
                }
            }
        });
    }

    public int j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar, com.bytedance.msdk.xt.cw cwVar) {
        if (!this.g) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 还未触发rewardVerify");
            return 1;
        }
        String strV = xtVar.v();
        int iUp = jVar.up();
        int iJ = j(strV);
        if (iJ >= iUp) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得展示次数超过天级别限制，限制: " + iUp + ", 已经展示: " + iJ);
            return 2;
        }
        if (oq.get(jVar.r()) == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得样式为空");
            return 3;
        }
        if (com.bytedance.msdk.core.ae.j.j().xt()) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 命中请求熔断");
            return 4;
        }
        if (!jy.j().tl(strV)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 命中展示频控");
            return 5;
        }
        if (!jy.j().cw(strV)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 命中展示间隔");
            return 6;
        }
        double dXt = r.j().xt(strV, xtVar);
        if (dXt <= -1.0d) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得无缓存可用");
            return 7;
        }
        if (dXt < tl(strV)) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得有缓存，但是ecpm不符合");
            return 8;
        }
        int iJ2 = jVar.j();
        int iCw = cw(strV);
        if (iCw >= iJ2) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得展示次数超过小时级别限制，限制: " + iJ2 + ", 已经展示: " + iCw);
            return 9;
        }
        long jXt = jVar.xt();
        long jM = m(strV);
        long jCurrentTimeMillis = System.currentTimeMillis() - jM;
        if (jM != -1 && jCurrentTimeMillis < jXt) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得展示间隔超过限制，config间隔: " + jXt + ", 实际间隔: " + jCurrentTimeMillis);
            return 10;
        }
        double dAe = ae(strV);
        if (cwVar == null || dAe == -1.0d || dXt >= cwVar.t() * dAe) {
            return 0;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得ecpm下探期间不满足");
        return 11;
    }

    public static int j(String str) {
        String strXt = l.j((String) null, com.bytedance.msdk.core.xt.getContext()).xt("ra_show_count");
        if (!TextUtils.isEmpty(strXt)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strXt).optJSONObject(m());
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject.optInt(str, 0);
                }
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return 0;
    }

    public static void j(String str, com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar) {
        if (TextUtils.isEmpty(str) || jVar == null) {
            return;
        }
        qv.put(str, jVar);
    }

    public static void j(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                xt xtVar = new xt();
                xtVar.j(jSONObjectOptJSONObject.optString("ra_id"));
                xtVar.xt(jSONObjectOptJSONObject.optString("title"));
                xtVar.cw(jSONObjectOptJSONObject.optString("pic_url"));
                xtVar.r(jSONObjectOptJSONObject.optString("btn_ok"));
                xtVar.up(jSONObjectOptJSONObject.optString("btn_cancel"));
                oq.put(xtVar.j(), xtVar);
            }
        }
    }
}
