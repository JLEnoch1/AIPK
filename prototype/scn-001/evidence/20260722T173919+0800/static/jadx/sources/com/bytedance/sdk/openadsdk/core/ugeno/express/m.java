package com.bytedance.sdk.openadsdk.core.ugeno.express;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.adsdk.ugeno.up.xt.j;
import com.bytedance.sdk.component.adexpress.xt.ae;
import com.bytedance.sdk.component.adexpress.xt.tl;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn.gq;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.rr;
import com.bytedance.sdk.openadsdk.core.tj.x;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends r implements j {
    private com.bytedance.adsdk.ugeno.xt.cw f;
    private com.bytedance.adsdk.ugeno.xt.cw kt;
    private com.bytedance.adsdk.ugeno.xt.cw mi;
    private com.bytedance.adsdk.ugeno.xt.cw tj;
    private com.bytedance.adsdk.ugeno.xt.cw v;
    private qv x;

    public m(Context context, n nVar, xt xtVar, ViewGroup viewGroup) {
        super(context, nVar, xtVar, viewGroup);
    }

    private void ws() {
        ws wsVar = new ws();
        HashMap map = new HashMap();
        map.put("shake_value", Integer.valueOf(this.ae.w()));
        map.put("calculation_method", Integer.valueOf(this.ae.x()));
        map.put("rotation_angle", Integer.valueOf(this.ae.kt()));
        map.put("calculation_method_twist", Integer.valueOf(this.ae.ch()));
        map.put("twist_config", this.ae.tj());
        map.put("image_info", this.ae.ws());
        map.put("cache_dir", this.ae.i());
        map.put("shake_interact_conf", this.ae.f());
        map.put("twist_interact_conf", this.ae.v());
        wsVar.j(map);
        wsVar.j(this.xt);
        wsVar.j(this.r);
        wsVar.xt(this.up);
        this.j.j("ad", wsVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r, com.bytedance.sdk.component.adexpress.dynamic.r
    public void j(CharSequence charSequence, int i, int i2, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r
    protected JSONObject oq() {
        return this.ae.up();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r
    protected com.bytedance.adsdk.ugeno.xt.cw up() {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null) {
            return null;
        }
        return cwVar.up("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r
    protected void xt(ae aeVar) {
        ws();
        this.j.j((w) this);
        this.j.j((kt) this);
        rr rrVarAe = hh.ae(this.m);
        try {
            if (rrVarAe != null) {
                this.cw = this.j.j(this.r, this.up, rrVarAe.up());
            } else {
                this.cw = this.j.j(this.r, this.up, (JSONObject) null);
            }
            if (this.j.j()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("component_not_exist", new JSONArray((Collection) this.j.xt()));
                this.ae.rn().j(jSONObject);
                aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, "ugen unknown component");
                return;
            }
            com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
            if (cwVar != null) {
                com.bytedance.adsdk.ugeno.xt.cw<T> cwVarUp = cwVar.up("RVCountdown");
                this.mi = cwVarUp;
                if (cwVarUp == 0) {
                    this.mi = this.cw.up("FVCountdown");
                }
                com.bytedance.adsdk.ugeno.xt.cw<T> cwVarUp2 = this.cw.up("RVSkip");
                this.tj = cwVarUp2;
                if (cwVarUp2 == 0) {
                    this.tj = this.cw.up("FVSkip");
                }
                this.kt = this.cw.up("CycleCountDownView");
                this.f = this.cw.up("RewardClickCountdown");
                this.v = this.cw.up("CycleSkip");
                if (this.w == null) {
                    this.w = new com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.ae.up());
                }
                this.w.j(this.j, this.cw);
                this.w.j(this.mi, this.tj, this.kt, this.f, this.v);
            }
            this.ae.rn().xt();
            this.ae.rn().cw();
        } catch (NoClassDefFoundError unused) {
            if (aeVar != null) {
                aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, "ugen no class def found error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (aeVar != null) {
                aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, "ugen yoga so load fail");
            }
        } catch (Throwable unused3) {
            if (aeVar != null) {
                aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, "ugen other fail");
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r
    protected JSONObject j() {
        return this.ae.up().optJSONObject("xTemplate");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.r, com.bytedance.adsdk.ugeno.cw.w
    public void j(final com.bytedance.adsdk.ugeno.xt.cw cwVar, final String str, final m.j jVar) {
        if (jVar == null) {
            return;
        }
        if (!TextUtils.equals(str, "shake") && !TextUtils.equals(str, "twist")) {
            xt(cwVar, str, jVar);
            return;
        }
        WeakReference<ViewGroup> weakReference = this.jy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        gq.j(this.jy, new com.bytedance.sdk.openadsdk.core.xt.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.m.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.cw
            public void j() {
                WeakReference<ViewGroup> weakReference2 = m.this.jy;
                if (weakReference2 == null || weakReference2.get() == null || !gq.j(m.this.jy.get())) {
                    return;
                }
                m.this.xt(cwVar, str, jVar);
            }
        });
    }

    public void j(String str, Map<String, String> map) {
        if (this.cw == null) {
            return;
        }
        m.j jVar = new m.j();
        jVar.j("custom");
        jVar.xt("emit");
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("name", str);
        jVar.j(map2);
        j.C0202j.j(this.cw, "jsb", jVar).j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.express.j
    public void j(qv qvVar) {
        this.x = qvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
        int i;
        CharSequence text;
        String strXt = jVar.xt();
        if (com.bytedance.sdk.openadsdk.core.ugeno.express.j.j.j.contains(strXt)) {
            com.bytedance.sdk.openadsdk.core.ugeno.express.j.j.j(this.x, this.m, strXt, jVar);
            return;
        }
        strXt.hashCode();
        i = 5;
        switch (strXt) {
            case "openAppPermission":
                i = 10;
                break;
            case "openCommonUrl":
                i = 13;
                break;
            case "openPrivacy":
                i = 7;
                break;
            case "resumeVideo":
                qv qvVar = this.x;
                if (qvVar != null) {
                    qvVar.j(3);
                    return;
                }
                return;
            case "pauseVideo":
                qv qvVar2 = this.x;
                if (qvVar2 != null) {
                    qvVar2.j(2);
                    return;
                }
                return;
            case "skip":
                i = 6;
                break;
            case "close":
                i = 8;
                break;
            case "openAppFunction":
                i = 12;
                break;
            case "videoControl":
                i = 4;
                break;
            case "convert":
                i = 2;
                break;
            case "muteVideo":
                break;
            case "openAppPolicy":
                i = 9;
                break;
            case "dislike":
                i = 3;
                break;
            default:
                i = 0;
                break;
        }
        x.j jVarJ = new x.j().r(this.vl.ws()).cw(this.vl.az()).xt(this.vl.av()).j(this.vl.i()).j(cwVar.la()).xt(this.vl.vl()).j(this.vl.jy());
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.equals(str, "shake") || TextUtils.equals(str, "twist")) {
            try {
                jSONObject.put("convertActionType", 1);
            } catch (Throwable unused) {
            }
        }
        try {
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j((String) jVar.cw().getOrDefault("webUrl", ""), oq());
            String strJ2 = com.bytedance.adsdk.ugeno.r.xt.j((String) jVar.cw().getOrDefault("webTitle", ""), oq());
            jSONObject.put("openCommonWebUrl", strJ);
            jSONObject.put("openCommonWebTitle", strJ2);
        } catch (JSONException unused2) {
        }
        View viewG = cwVar.g();
        try {
            if ((viewG instanceof TextView) && (text = ((TextView) viewG).getText()) != null && text.toString().contains("下载")) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused3) {
        }
        jVarJ.j(jSONObject);
        x xVarJ = jVarJ.j();
        tl tlVar = this.g;
        if (tlVar != null) {
            tlVar.j(viewG, i, xVarJ);
        }
    }
}
