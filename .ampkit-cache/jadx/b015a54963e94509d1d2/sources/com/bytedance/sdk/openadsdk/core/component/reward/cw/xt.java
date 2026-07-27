package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.component.qv.j.xt;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import com.bytedance.sdk.openadsdk.core.ugeno.ae.up;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt {
    protected n ae;
    protected Map<String, Object> av;
    protected String az;
    protected qa g;
    protected j jy;
    protected az oq;
    protected String qv;
    protected Activity tl;
    protected String vl;
    protected AtomicBoolean ws;

    public xt(Activity activity, n nVar) {
        this.jy = new j(false, 0, "");
        this.ws = new AtomicBoolean(false);
        this.tl = activity;
        this.ae = nVar;
    }

    public int ae() {
        return 0;
    }

    public void cw() {
    }

    public void cw(String str) {
        this.vl = str;
    }

    protected String g() {
        return !TextUtils.isEmpty(this.az) ? this.az : j();
    }

    public j j(oq oqVar) {
        return new j(false, 0, "");
    }

    public abstract String j();

    public boolean m() {
        return true;
    }

    public void r() {
    }

    public void r(String str) {
        this.qv = str;
    }

    protected float tl() {
        return 0.55f;
    }

    public void up() {
    }

    public j xt(oq oqVar) {
        return new j(false, 0, "");
    }

    public boolean xt() {
        return false;
    }

    protected j cw(final oq oqVar) {
        if (!m()) {
            return new j(false, 0, "");
        }
        final com.bytedance.sdk.openadsdk.core.widget.m mVar = new com.bytedance.sdk.openadsdk.core.widget.m(this.tl);
        j(mVar);
        final FrameLayout frameLayout = new FrameLayout(this.tl);
        mVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.xt.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                az azVar = xt.this.oq;
                if (azVar != null) {
                    azVar.j((w) null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
        jVar.j(this.g.r());
        jVar.xt(this.g.up());
        jVar.cw(this.g.r());
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j(jVar, new up.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j
            public void j(JSONObject jSONObject) {
                if (xt.this.ws.get()) {
                    return;
                }
                if (jSONObject == null) {
                    xt.this.jy = new j(false, 0, "");
                    countDownLatch.countDown();
                } else {
                    xt.this.j(mVar, frameLayout, oqVar, jSONObject);
                    xt xtVar = xt.this;
                    xtVar.jy = new j(true, xtVar.ae(), xt.this.g.r(), mVar);
                    countDownLatch.countDown();
                }
            }
        });
        try {
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        this.ws.set(true);
        return this.jy;
    }

    public void j(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Map<String, Object> map2 = this.av;
        if (map2 == null) {
            this.av = map;
        } else {
            map2.putAll(map);
        }
    }

    protected void r(oq oqVar) {
        if (oqVar != null) {
            oqVar.j();
        }
    }

    public void xt(String str) {
        this.az = str;
    }

    public static class j {
        private String cw;
        private boolean j;
        private Dialog r;
        private int xt;

        public j(boolean z, int i, String str, Dialog dialog) {
            this.j = z;
            this.xt = i;
            this.cw = str;
            this.r = dialog;
        }

        public boolean cw() {
            return this.j;
        }

        public int j() {
            return this.xt;
        }

        public boolean r() {
            Dialog dialog = this.r;
            if (dialog == null) {
                return false;
            }
            return dialog.isShowing();
        }

        public void up() {
            Dialog dialog = this.r;
            if (dialog != null) {
                dialog.dismiss();
            }
        }

        public String xt() {
            return this.cw;
        }

        public j(boolean z, int i, String str) {
            this(z, i, str, null);
        }
    }

    public void j(final com.bytedance.sdk.openadsdk.core.widget.m mVar, final ViewGroup viewGroup, final oq oqVar, final JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = new JSONObject(g());
        } catch (JSONException unused) {
            jSONObject2 = new JSONObject();
        }
        final View viewJ = j(jSONObject, jSONObject2, new w() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.xt.3
            @Override // com.bytedance.adsdk.ugeno.cw.w
            public void j(av avVar, w.xt xtVar, w.j jVar) {
                JSONObject jSONObjectCw = avVar.cw();
                if (jSONObjectCw == null) {
                    return;
                }
                String strOptString = jSONObjectCw.optString("type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_template");
                boolean zOptBoolean = jSONObjectCw.optBoolean("uchain", false);
                if (jSONObjectOptJSONObject != null && zOptBoolean && xt.this.ae != null) {
                    mVar.dismiss();
                    uf.a();
                    com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(jSONObjectOptJSONObject);
                    HashMap map = new HashMap();
                    map.put("reward_dialog_callback", oqVar);
                    new xt.j(strOptString).j(xt.this.ae.tv()).j(map).j().j();
                    return;
                }
                strOptString.hashCode();
                if (!strOptString.equals("exit_watch")) {
                    if (strOptString.equals("continue_watch")) {
                        mVar.dismiss();
                        xt.this.r(oqVar);
                        return;
                    }
                    return;
                }
                mVar.dismiss();
                oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
            }

            @Override // com.bytedance.adsdk.ugeno.cw.w
            public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
            }
        });
        if (viewJ == null) {
            return;
        }
        this.tl.getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.xt.4
            @Override // java.lang.Runnable
            public void run() {
                viewGroup.addView(viewJ);
                xt xtVar = xt.this;
                xtVar.j(mVar, viewJ, xtVar.tl());
                mVar.j(viewGroup);
                mVar.show();
            }
        });
    }

    public xt(Activity activity, n nVar, qa qaVar) {
        this(activity, nVar);
        this.g = qaVar;
    }

    protected void j(com.bytedance.sdk.openadsdk.core.widget.m mVar) {
        mVar.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    public View j(JSONObject jSONObject, JSONObject jSONObject2, w wVar) {
        az azVar = new az(this.tl);
        this.oq = azVar;
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVarJ = azVar.j(jSONObject);
        this.oq.j(wVar);
        this.oq.xt(jSONObject2);
        if (cwVarJ == null) {
            return null;
        }
        return cwVarJ.g();
    }

    public void j(Dialog dialog, View view, float f) {
        if (dialog == null || view == null) {
            return;
        }
        if (this.ae.zw() == 1) {
            WindowManager.LayoutParams attributes = dialog.getWindow().getAttributes();
            attributes.y = ed.cw(this.tl, -20.0f);
            dialog.getWindow().setAttributes(attributes);
        }
        if (this.ae.zw() == 2) {
            view.setScaleX(f);
            view.setScaleY(f);
            view.setPivotY(0.0f);
            view.measure(0, 0);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, view.getMeasuredHeight());
            layoutParams.leftMargin = (int) (view.getMeasuredWidth() * (1.0f - f));
            layoutParams.topMargin = (int) Math.max(((ed.up((Context) this.tl) - (view.getMeasuredHeight() * f)) / 2.0f) - ed.qv((Context) this.tl), ed.qv((Context) this.tl));
            view.setLayoutParams(layoutParams);
        }
    }
}
