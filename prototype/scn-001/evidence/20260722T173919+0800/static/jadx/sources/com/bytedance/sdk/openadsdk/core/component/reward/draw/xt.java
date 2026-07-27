package com.bytedance.sdk.openadsdk.core.component.reward.draw;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bykv.vk.openvk.component.video.api.up.j;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.s;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.video.xt.j;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private com.bytedance.sdk.openadsdk.core.nativeexpress.up ae;
    private boolean az;
    protected final String cw;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw g;
    protected final TTBaseVideoActivity j;
    private final AtomicBoolean jy = new AtomicBoolean(false);
    private m m;
    private ViewGroup oq;
    private boolean qv;
    public boolean r;
    private com.bytedance.sdk.openadsdk.core.xt.j tl;
    private int up;
    private long vl;
    private final boolean ws;
    protected final n xt;

    public xt(final TTBaseVideoActivity tTBaseVideoActivity, n nVar, String str, boolean z, boolean z2) {
        this.g = null;
        this.j = tTBaseVideoActivity;
        this.xt = nVar;
        this.cw = str;
        this.ws = z;
        this.az = z2;
        m mVar = new m(tTBaseVideoActivity, nVar, str, uf.xt(str)) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.m, com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, qv qvVar) {
                super.j(view, qvVar);
                tTBaseVideoActivity.j(2);
            }
        };
        this.m = mVar;
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(tTBaseVideoActivity.nd());
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.up(tTBaseVideoActivity, nVar, str, uf.xt(str)) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.up, com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, qv qvVar) {
                super.j(view, qvVar);
                com.bytedance.sdk.openadsdk.core.xt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.xt.j.xt) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.xt.class);
                if (xtVar == null || !xtVar.xt(view)) {
                    return;
                }
                tTBaseVideoActivity.j(2);
            }
        };
        this.ae = upVar;
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(tTBaseVideoActivity.nd());
        com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(tTBaseVideoActivity, nVar, str, 7);
        this.tl = jVar;
        tTBaseVideoActivity.j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(tTBaseVideoActivity.nd());
        if (nVar.jl() == 4) {
            this.g = tl.j((Context) tTBaseVideoActivity, nVar, str, false);
            final String strFs = j().fs();
            this.g.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.xt.3
                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void cw(long j, long j2, String str2, String str3) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 4, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j() {
                    j.C0308j.j(strFs, 1, 0);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void xt(long j, long j2, String str2, String str3) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 2, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j, long j2, String str2, String str3) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 3, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j, String str2, String str3) {
                    j.C0308j.j(strFs, 5, 100);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(String str2, String str3) {
                    j.C0308j.j(strFs, 6, 100);
                }
            });
        }
    }

    public void ae() {
        if (Build.VERSION.SDK_INT < 23 || this.az) {
            return;
        }
        this.az = true;
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarJ = a.j(7);
        if (ln.ws(this.xt) != null) {
            com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(1, this.xt);
            rVarJ.j("material_meta", this.xt);
            rVarJ.j("ad_slot", Integer.valueOf(xtVarJ != null ? xtVarJ.kt() : 0));
            com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVarJ, (j.InterfaceC0185j) null);
        }
    }

    public com.bytedance.sdk.openadsdk.core.xt.j cw() {
        return this.tl;
    }

    public void g() {
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.g;
        if (cwVar != null) {
            cwVar.xt();
        }
        n nVar = this.xt;
        rn.xt(nVar != null ? nVar.ae() : 0);
    }

    public boolean m() {
        return this.r;
    }

    public void oq() {
        if (this.ws) {
            this.j.j(this.xt, this.tl);
        }
    }

    public com.bykv.vk.openvk.component.video.api.cw.r qv() {
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(1, this.xt);
        rVarJ.xt(this.xt.fs());
        rVarJ.xt(100);
        rVarJ.cw(100);
        rVarJ.cw(this.xt.os());
        rVarJ.xt(this.r);
        return rVarJ;
    }

    public int r() {
        if (this.qv) {
            int iXt = z.xt(this.xt) - this.up;
            this.up = z.xt(this.xt);
            return iXt;
        }
        if (this.up >= z.xt(this.xt)) {
            return 0;
        }
        this.up++;
        return 1;
    }

    public void tl() {
        ed.j((View) this.oq, 0);
        this.j.vl();
    }

    public j.InterfaceC0371j up() {
        return new j.InterfaceC0371j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.xt.4
            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void cw() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j() {
                xt.this.qv = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void xt() {
                xt.this.tl();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j(int i, String str) {
                xt.this.tl();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j(long j, long j2) {
                ed.j((View) xt.this.oq, 8);
                xt.this.vl = j;
            }
        };
    }

    public long vl() {
        return this.vl;
    }

    public String xt() {
        return this.cw;
    }

    public void xt(boolean z) {
        this.xt.vl(z);
    }

    public n j() {
        return this.xt;
    }

    public void j(ViewGroup viewGroup, ViewGroup viewGroup2, FullRewardExpressView fullRewardExpressView) {
        this.oq = viewGroup2;
        if (viewGroup == null || fullRewardExpressView == null || j() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.g;
        if (cwVar != null) {
            cwVar.j();
            if (fullRewardExpressView.getContext() != null && (fullRewardExpressView.getContext() instanceof Activity)) {
                this.g.j((Activity) fullRewardExpressView.getContext());
            }
        }
        this.m.j(fullRewardExpressView);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.m.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.g);
        fullRewardExpressView.setClickListener(this.m);
        this.ae.j(fullRewardExpressView);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.ae.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.g);
        fullRewardExpressView.setClickCreativeListener(this.ae);
        this.tl.j(viewGroup);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.g);
        ae();
        ImageView imageView = new ImageView(this.j);
        com.bytedance.sdk.openadsdk.g.xt.j(this.xt.fp().get(0)).j(imageView);
        this.oq.addView(imageView);
    }

    public void j(boolean z) {
        this.r = z;
    }

    public void j(NativeExpressView nativeExpressView) {
        if (this.jy.getAndSet(true)) {
            return;
        }
        Map<String, Object> mapNd = this.j.nd();
        s.j(mapNd, this.xt, nativeExpressView);
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.xt, this.cw, mapNd, this.j.rh());
        com.bytedance.sdk.openadsdk.core.a.j.j().r();
        n nVar = this.xt;
        rn.j(nVar != null ? nVar.ae() : 0);
    }
}
