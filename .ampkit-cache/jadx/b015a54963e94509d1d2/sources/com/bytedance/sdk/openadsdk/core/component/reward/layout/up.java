package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private String ae;
    private FullRewardExpressView g;
    com.bytedance.sdk.openadsdk.core.qv.xt.cw j;
    private n m;
    private ViewGroup tl;
    private final TTBaseVideoActivity up;
    boolean xt = false;
    boolean cw = false;
    boolean r = false;

    public up(TTBaseVideoActivity tTBaseVideoActivity) {
        this.up = tTBaseVideoActivity;
    }

    public void ae() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.av();
    }

    public boolean cw() {
        return this.cw;
    }

    public int g() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getDynamicShowType();
        }
        return 0;
    }

    public void jy() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null && fullRewardExpressView.getJsObject() != null) {
            this.g.getJsObject().ae(true);
        }
        j("isVerifyReward", (JSONObject) null);
    }

    public boolean m() {
        FullRewardExpressView fullRewardExpressView = this.g;
        return (fullRewardExpressView == null || fullRewardExpressView.tj()) ? false : true;
    }

    public boolean oq() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null) {
            return true;
        }
        return fullRewardExpressView.ws();
    }

    public ws qv() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null) {
            return null;
        }
        return fullRewardExpressView.getRenderResult();
    }

    public void r() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.jy();
        }
    }

    public void tl() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.i();
            this.g.w();
        }
    }

    public void up() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.w();
        }
    }

    public FullRewardExpressView vl() {
        return this.g;
    }

    public boolean xt() {
        return this.xt;
    }

    public void cw(boolean z) {
        ViewGroup viewGroup = this.tl;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    public void j(n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str, boolean z) {
        if (this.r) {
            return;
        }
        this.r = true;
        this.m = nVar;
        this.ae = str;
        this.g = new FullRewardExpressView(this.up, nVar, xtVar, str, z);
        FrameLayout expressFrameContainer = this.up.gq().getExpressFrameContainer();
        this.tl = expressFrameContainer;
        expressFrameContainer.addView(this.g, new FrameLayout.LayoutParams(-2, -2));
        this.g.setEasyPlayableContainer(this.up.gq().getEasyPlayableContainer());
    }

    public void xt(boolean z) {
        this.cw = z;
    }

    public void j(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.g == null || !m()) {
            return;
        }
        this.g.j(charSequence, i, i2, z);
    }

    public FrameLayout j() {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getVideoFrameLayout();
        }
        return null;
    }

    public void j(boolean z) {
        this.xt = z;
    }

    public void j(com.bytedance.sdk.openadsdk.core.nativeexpress.m mVar, com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar) {
        n nVar;
        if (this.g == null || (nVar = this.m) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ = j(nVar);
        this.j = cwVarJ;
        if (cwVarJ != null) {
            cwVarJ.j();
            if (this.g.getContext() != null && (this.g.getContext() instanceof Activity)) {
                this.j.j((Activity) this.g.getContext());
            }
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m);
        EmptyView emptyViewJ = j((ViewGroup) this.g);
        if (emptyViewJ == null) {
            n nVar2 = this.m;
            EmptyView emptyView = new EmptyView(this.up, this.g, nVar2 != null ? nVar2.at() : 1000);
            emptyView.j(this.m, this.ae);
            this.g.addView(emptyView);
            emptyViewJ = emptyView;
        }
        emptyViewJ.setNeedCheckingShow(false);
        emptyViewJ.setCallback(new EmptyView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.up.1
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(View view, Map<String, Object> map) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(boolean z) {
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = up.this.j;
                if (cwVar == null || !z) {
                    return;
                }
                cwVar.j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void xt() {
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = up.this.j;
                if (cwVar != null) {
                    cwVar.xt();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j() {
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = up.this.j;
                if (cwVar != null) {
                    cwVar.j(false);
                }
            }
        });
        mVar.j(this.g);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.j);
        this.g.setClickListener(mVar);
        upVar.j(this.g);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.j);
        this.g.setClickCreativeListener(upVar);
        emptyViewJ.setNeedCheckingShow(false);
        j(this.j, this.g);
    }

    private void j(com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar, NativeExpressView nativeExpressView) {
        if (cwVar == null || nativeExpressView == null) {
            return;
        }
        n nVar = this.m;
        final String strFs = nVar != null ? nVar.fs() : "";
        cwVar.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.up.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void cw(long j, long j2, String str, String str2) {
                up.this.up.j("下载失败");
                if (j > 0) {
                    j.C0308j.j(strFs, 4, (int) ((j2 * 100) / j));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j() {
                up.this.up.j("点击开始下载");
                j.C0308j.j(strFs, 1, 0);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void xt(long j, long j2, String str, String str2) {
                up.this.up.j("下载暂停");
                if (j > 0) {
                    j.C0308j.j(strFs, 2, (int) ((j2 * 100) / j));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, long j2, String str, String str2) {
                if (j > 0) {
                    int i = (int) ((j2 * 100) / j);
                    up.this.up.j("已下载" + i + "%");
                    j.C0308j.j(strFs, 3, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, String str, String str2) {
                up.this.up.j("点击安装");
                j.C0308j.j(strFs, 5, 100);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(String str, String str2) {
                up.this.up.j("点击打开");
                j.C0308j.j(strFs, 6, 100);
            }
        });
    }

    private com.bytedance.sdk.openadsdk.core.qv.xt.cw j(n nVar) {
        if (nVar.jl() == 4) {
            return com.bytedance.sdk.openadsdk.core.qv.tl.j((Context) this.up, nVar, this.ae, false);
        }
        return null;
    }

    private EmptyView j(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    public void j(qv qvVar) {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressVideoListenerProxy(qvVar);
    }

    public void j(com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar) {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressInteractionListener(jVar);
    }

    public void j(com.bykv.vk.openvk.component.video.api.r.cw cwVar) {
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.setVideoController(cwVar);
        }
    }

    public void j(String str, JSONObject jSONObject) {
        rn jsObject;
        FullRewardExpressView fullRewardExpressView = this.g;
        if (fullRewardExpressView == null || (jsObject = fullRewardExpressView.getJsObject()) == null || this.up.isFinishing()) {
            return;
        }
        jsObject.j(str, jSONObject);
    }

    public void j(j.InterfaceC0343j interfaceC0343j) {
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(interfaceC0343j);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.component.reward.up.cw cwVar) {
        if (this.g != null) {
            this.g.j((int) (cwVar.j() / 1000), cwVar.cw(), cwVar.r(), cwVar.m());
        }
    }
}
