package com.bytedance.sdk.openadsdk.core.ugeno.component.video;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj.ed;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends cw<NativeVideoView> {
    private j d;
    private boolean j;
    private String ll;
    private String oy;
    private n px;
    private com.bykv.vk.openvk.component.video.api.cw.cw qe;
    private boolean xw;
    private String yl;

    public xt(Context context) {
        super(context);
        this.xw = false;
    }

    private void zz() {
        if (!this.j) {
            this.px = new n();
            this.qe = new com.bykv.vk.openvk.component.video.api.cw.cw();
            return;
        }
        if (!TextUtils.isEmpty(this.yl)) {
            try {
                this.px = com.bytedance.sdk.openadsdk.core.j.j(new JSONObject(this.yl));
                this.yl = null;
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        n nVar = this.px;
        if (nVar == null) {
            this.px = new n();
            this.qe = new com.bykv.vk.openvk.component.video.api.cw.cw();
            return;
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(nVar);
        this.qe = cwVarWs;
        if (cwVarWs == null) {
            this.qe = new com.bykv.vk.openvk.component.video.api.cw.cw();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public NativeVideoView j() {
        NativeVideoView nativeVideoView = new NativeVideoView(this.xt);
        nativeVideoView.j(this);
        return nativeVideoView;
    }

    public boolean ff() {
        com.bykv.vk.openvk.component.video.api.j jVarI;
        T t = this.up;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (jVarI = ((NativeVideoView) this.up).getNativeVideoController().i()) == null) {
            return false;
        }
        return jVarI.g();
    }

    public boolean k() {
        com.bykv.vk.openvk.component.video.api.j jVarI;
        T t = this.up;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null || (jVarI = ((NativeVideoView) this.up).getNativeVideoController().i()) == null) {
            return false;
        }
        return jVarI.jy();
    }

    public void qb() {
        j((com.bytedance.sdk.openadsdk.core.multipro.xt.j) null);
    }

    public void ry() {
        if (ff()) {
            T t = this.up;
            if (t != 0) {
                ((NativeVideoView) t).w();
                return;
            }
            return;
        }
        if (k()) {
            sm();
        } else {
            ya();
        }
    }

    public void sm() {
        T t = this.up;
        if (t != 0) {
            ((NativeVideoView) t).tl();
            if (this.j) {
                ((NativeVideoView) this.up).j(true, false);
            } else {
                ((NativeVideoView) this.up).j(this.oy);
            }
        }
    }

    public boolean tl() {
        T t = this.up;
        return (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null) ? this.xw : ((NativeVideoView) this.up).getNativeVideoController().mi();
    }

    public void xq() {
        T t = this.up;
        if (t != 0) {
            ((NativeVideoView) t).up();
            ((NativeVideoView) this.up).j(this.oy);
        }
    }

    public void ya() {
        T t = this.up;
        if (t != 0) {
            ((NativeVideoView) t).M_();
        }
    }

    public void r(boolean z) {
        this.xw = z;
        T t = this.up;
        if (t == 0 || ((NativeVideoView) t).getNativeVideoController() == null) {
            return;
        }
        ((NativeVideoView) this.up).getNativeVideoController().xt(z);
    }

    public void up(boolean z) {
        T t = this.up;
        if (t != 0) {
            ((NativeVideoView) t).setNeedNativeVideoPlayBtnVisible(z);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        zz();
        this.qe.cw(this.ll);
        this.qe.j(this.jy + "x" + this.ws);
        this.qe.xt(this.oy);
        this.px.j(this.qe);
        ((NativeVideoView) this.up).setMaterialMeta(this.px);
        ((NativeVideoView) this.up).setIsAutoPlay(true);
        ((NativeVideoView) this.up).setIsQuiet(this.xw);
        ((NativeVideoView) this.up).setVisibility(0);
        ((NativeVideoView) this.up).setEnableAutoCheck(false);
        ((NativeVideoView) this.up).j(this.xt, 25, this.oy);
        ((NativeVideoView) this.up).j(0L, true, false);
        ((NativeVideoView) this.up).j(this.oy);
        com.bykv.vk.openvk.component.video.api.r.cw nativeVideoController = ((NativeVideoView) this.up).getNativeVideoController();
        if (nativeVideoController != null) {
            j jVar = new j();
            this.d = jVar;
            nativeVideoController.j(jVar);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar) {
        n nVar;
        if (oq() != null && (nVar = this.px) != null) {
            if (nVar.ve() == 0) {
                int iOptInt = oq().optInt("image_mode");
                this.px.uf(iOptInt);
                this.px.j(new ed(oq()));
                if (iOptInt == 166) {
                    this.px.b(-2);
                    ((NativeVideoView) this.up).setPlayerType(-2);
                }
            }
        } else {
            ((NativeVideoView) this.up).setPlayerType(0);
        }
        if (jVar != null) {
            com.bykv.vk.openvk.component.video.api.r.cw nativeVideoController = ((NativeVideoView) this.up).getNativeVideoController();
            nativeVideoController.r(jVar.r);
            nativeVideoController.xt(jVar.tl);
            if (jVar.j) {
                nativeVideoController.xt(0L);
            } else {
                nativeVideoController.xt(jVar.ae);
            }
        }
        ((NativeVideoView) this.up).r();
    }

    private class j implements cw.j {
        cw.j j;

        private j() {
        }

        @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
        public void j(long j, int i) {
            if (xt.this.j) {
                if (((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up != null) {
                    ((NativeVideoView) ((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up).setComplete(true);
                }
                if (((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up != null) {
                    ((NativeVideoView) ((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up).j(true, true);
                }
            }
            cw.j jVar = this.j;
            if (jVar != null) {
                jVar.j(j, i);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
        public void xt(long j, int i) {
            cw.j jVar = this.j;
            if (jVar != null) {
                jVar.xt(j, i);
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
        public void j() {
            cw.j jVar = this.j;
            if (jVar != null) {
                jVar.j();
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
        public void j(long j, long j2) {
            cw.j jVar = this.j;
            if (jVar != null) {
                jVar.j(j, j2);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(JSONObject jSONObject) {
        super.j(jSONObject);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "coverSrc":
                this.oy = str2;
                break;
            case "src":
                this.ll = str2;
                break;
            case "isLp":
                try {
                    boolean zBooleanValue = Boolean.valueOf(str2).booleanValue();
                    this.j = zBooleanValue;
                    T t = this.up;
                    if (t != 0) {
                        ((NativeVideoView) t).setLp(zBooleanValue);
                    }
                    break;
                } catch (Exception unused) {
                    return;
                }
                break;
            case "mate":
                this.yl = str2;
                break;
        }
    }

    public void j(Map<String, Object> map) {
        T t = this.up;
        if (t != 0) {
            ((NativeVideoView) t).setExtraMap(map);
        }
    }
}
