package com.bytedance.sdk.openadsdk.core.ugeno.tl;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.openadsdk.core.rn.v;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.ugeno.ae;
import com.bytedance.sdk.openadsdk.core.ugeno.webview.PageWebView;
import com.bytedance.sdk.openadsdk.core.v.xt;
import com.bytedance.sdk.openadsdk.core.xt.xt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements kt, w {
    private xt ae;
    private com.bytedance.sdk.openadsdk.core.ugeno.m.j cw;
    private JSONObject g;
    private Context j;
    private com.bytedance.sdk.openadsdk.core.ugeno.r.j m;
    private Map<String, Object> oq;
    private n r;
    private qv tl;
    private cw up;
    private ViewGroup xt;

    public j(Context context, ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar, n nVar) {
        this.j = context;
        this.xt = viewGroup;
        this.cw = jVar;
        this.r = nVar;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(cw cwVar, String str, m.j jVar) {
    }

    public void xt() {
        PageWebView.j(this.g);
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar) {
        this.m = jVar;
    }

    public void j(DownloadListener downloadListener) {
        PageWebView.j(this.g, downloadListener);
    }

    public void j() {
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = this.cw;
        if (jVar == null) {
            com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar2 = this.m;
            if (jVar2 != null) {
                jVar2.j(-1);
                return;
            }
            return;
        }
        JSONObject jSONObjectJ = ae.j().j(jVar.j(), this.cw.xt());
        if (jSONObjectJ == null) {
            com.bytedance.sdk.openadsdk.core.v.xt.j(this.cw, new xt.InterfaceC0367xt() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.tl.j.1
                @Override // com.bytedance.sdk.openadsdk.core.v.xt.InterfaceC0367xt
                public void j(JSONObject jSONObject) {
                    j.this.j(jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.core.v.xt.InterfaceC0367xt
                public void j() {
                    if (j.this.m != null) {
                        j.this.m.j(-1);
                    }
                }
            });
        } else {
            j(jSONObjectJ);
        }
    }

    public void j(final JSONObject jSONObject) {
        final az azVar = new az(this.j);
        final JSONObject jSONObjectTv = this.r.tv();
        this.g = jSONObjectTv;
        ws wsVar = new ws();
        wsVar.j(this.j);
        HashMap map = new HashMap();
        map.put("key_reward_page", this.oq);
        wsVar.j(map);
        azVar.j("reward_page", wsVar);
        azVar.j((w) this);
        tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.tl.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.up = azVar.j(jSONObject);
                if (j.this.up == null) {
                    if (j.this.m != null) {
                        j.this.m.j(-1);
                    }
                } else {
                    azVar.xt(jSONObjectTv);
                    j.this.xt.addView(j.this.up.g(), new FrameLayout.LayoutParams(j.this.up.rn(), j.this.up.wq()));
                    if (j.this.m != null) {
                        j.this.m.j(j.this.up.g());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(av avVar, w.xt xtVar, w.j jVar) {
        if (avVar != null && avVar.xt() == 1) {
            j(avVar, avVar.cw());
        }
    }

    private void j(av avVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        strOptString.hashCode();
        if (!strOptString.equals("clickEvent")) {
            if (strOptString.equals("openPolicy")) {
                com.bytedance.sdk.openadsdk.core.rn.m.j(this.j, this.r);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.xt.xt xtVar = this.ae;
            if (xtVar != null) {
                xtVar.j(avVar.j().g(), this.tl);
            }
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        this.ae = xtVar;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.kt
    public void j(cw cwVar, MotionEvent motionEvent) {
        this.tl.cw(motionEvent.getDeviceId());
        this.tl.xt(motionEvent.getToolType(0));
        this.tl.r(motionEvent.getSource());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.tl.cw(motionEvent.getRawX());
                this.tl.r(motionEvent.getRawY());
                this.tl.xt(System.currentTimeMillis());
                return;
            } else {
                if (actionMasked != 2) {
                    return;
                }
                this.tl.cw(motionEvent.getRawX());
                this.tl.r(motionEvent.getRawY());
                return;
            }
        }
        this.tl.up((int) motionEvent.getRawX());
        this.tl.m((int) motionEvent.getRawY());
        this.tl.j(motionEvent.getRawX());
        this.tl.xt(motionEvent.getRawY());
        this.tl.j(System.currentTimeMillis());
        this.tl.xt(motionEvent.getToolType(0));
        this.tl.cw(motionEvent.getDeviceId());
        this.tl.r(motionEvent.getSource());
        this.tl.j(true);
        v.j(motionEvent);
    }

    public void j(Map<String, Object> map) {
        this.oq = map;
    }
}
