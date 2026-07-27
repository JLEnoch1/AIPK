package com.bytedance.sdk.openadsdk.core.ugeno.component.video;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.r;
import com.bytedance.sdk.openadsdk.l.oq;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class NativeVideoView extends NativeVideoTsView {
    private boolean f;
    private int j;
    private cw tj;
    private j xt;

    public NativeVideoView(Context context) {
        super(context);
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.j(true);
        }
        this.kt.set(true);
        setNeedNativeVideoPlayBtnVisible(false);
        setEnableBlur(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void B_() {
        super.B_();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, com.bytedance.sdk.openadsdk.core.video.nativevideo.r.j
    public void C_() {
        ed.j((View) this.oq, 8);
        super.C_();
    }

    public void M_() {
        j jVar = this.xt;
        if (jVar != null) {
            jVar.tl();
            ed.j((View) this.oq, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected com.bykv.vk.openvk.component.video.api.r.cw j(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2, boolean z3) {
        j jVar = new j(context, viewGroup, nVar, str, z, z2, z3);
        this.xt = jVar;
        return jVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.tj;
        if (cwVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrJ = cwVar.j(i, i2);
            super.onMeasure(iArrJ[0], iArrJ[1]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (!this.f && i == 8) {
            up();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void r() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null) {
            B_();
        } else if ((cwVar instanceof r) && !av()) {
            ((r) this.up).z();
        }
        if (this.up == null || !this.kt.get()) {
            return;
        }
        this.kt.set(false);
        ae();
        if (!ws()) {
            if (this.up.kt()) {
                ed.j((View) this.oq, 0);
                return;
            }
            vl.j("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
            qv();
            ed.j((View) this.oq, 0);
            return;
        }
        ed.j((View) this.oq, 0);
        ImageView imageView = this.vl;
        if (imageView != null) {
            ed.j((View) imageView, 8);
        }
        if (ln.ws(this.r) == null) {
            vl.r("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
        rVarJ.xt(this.r.fs());
        rVarJ.xt(this.m.getWidth());
        rVarJ.cw(this.m.getHeight());
        rVarJ.cw(this.r.os());
        this.r.b(this.j);
        rVarJ.up(this.j);
        rVarJ.j(oq.j(this.r));
        rVarJ.j(this.up.qv());
        rVarJ.xt(this.up.mi());
        ((r) this.up).up(this.j);
        ((r) this.up).j(this.r);
        j(rVarJ);
        this.up.cw(false);
    }

    public void setExtraMap(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.xt(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void setIsAutoPlay(boolean z) {
        super.setIsAutoPlay(z);
        ed.j((View) this.oq, 0);
    }

    public void setLp(boolean z) {
        this.f = z;
    }

    public void setPlayerType(int i) {
        this.j = i;
    }

    public void tl() {
        j jVar = this.xt;
        if (jVar != null) {
            jVar.m();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public void up() {
        super.up();
        ed.j((View) this.oq, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, com.bykv.vk.openvk.component.video.api.r.cw.j
    public void xt(long j, int i) {
        super.xt(j, i);
        ed.j((View) this.oq, 0);
    }

    public void j(boolean z, boolean z2) {
        qv();
        ed.j((View) this.oq, 0);
        ed.j((View) this.jy, z ? 0 : 8);
        ed.j((View) this.qv, z2 ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    public boolean j(long j, boolean z, boolean z2) {
        this.m.setVisibility(0);
        if (this.up == null) {
            this.up = new r(getContext(), this.ae, this.r, this.az, false, false);
        }
        if (vl() || this.g) {
            j(this.cw, 25, ln.xt(this.r));
        }
        return false;
    }

    public void j(cw cwVar) {
        this.tj = cwVar;
    }
}
