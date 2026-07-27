package com.bytedance.sdk.openadsdk.core.component.reward.xt;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.top.RewardBrowserMixTopLayoutImpl;
import com.bytedance.sdk.openadsdk.core.component.reward.top.TopLayoutImpl;
import com.bytedance.sdk.openadsdk.core.component.reward.view.ugen.UgenBanner;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.widget.TopProxyLayout;
import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private com.bytedance.sdk.openadsdk.core.component.reward.top.m ae;
    private com.bytedance.sdk.openadsdk.core.component.reward.top.j cw;
    private com.bytedance.sdk.openadsdk.core.component.reward.top.up g;
    private final TTBaseVideoActivity j;
    private com.bytedance.sdk.openadsdk.core.xt.xt m;
    private TextView r;
    private com.bytedance.sdk.openadsdk.core.component.reward.top.r tl;
    private UgenBanner up;
    private n xt;

    public up(TTBaseVideoActivity tTBaseVideoActivity) {
        this.j = tTBaseVideoActivity;
    }

    private void tl() {
        TopProxyLayout topProxyLayout = (TopProxyLayout) this.j.findViewById(2114387727);
        if (topProxyLayout != null) {
            j(topProxyLayout);
        }
        this.r = (TextView) this.j.findViewById(2114387807);
        this.up = (UgenBanner) this.j.findViewById(2114387907);
    }

    public void ae(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setShowAgain(z);
        }
    }

    public void cw(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setDislikeLeft(z);
        }
    }

    public void m(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setShowBack(z);
        }
    }

    public void r(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setSoundMute(z);
        }
    }

    public void up(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setShowSound(z);
        }
    }

    public void xt(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setShowDislike(z);
        }
    }

    public void j(n nVar, xt xtVar, boolean z, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
        this.xt = nVar;
        this.m = xtVar2;
        tl();
        this.ae = new com.bytedance.sdk.openadsdk.core.component.reward.top.m(this.j, this.xt, xtVar, this, z);
        this.g = new com.bytedance.sdk.openadsdk.core.component.reward.top.up(this.j, this.xt, xtVar, this, z);
        this.tl = new com.bytedance.sdk.openadsdk.core.component.reward.top.r(this.j, this.xt, xtVar, this, z);
        j(1);
    }

    public void ae() {
        UgenBanner ugenBanner = this.up;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.j();
    }

    public void cw() {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.cw();
        }
    }

    public void m() {
        UgenBanner ugenBanner = this.up;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.j(this.xt, this.m);
    }

    public View r() {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            return jVar.getCloseButton();
        }
        return null;
    }

    public boolean up() {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            return jVar.getSkipOrCloseVisible();
        }
        return false;
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.xt();
        }
    }

    public void xt(String str) {
        TextView textView = this.r;
        if (textView != null) {
            textView.setText(str);
            this.r.setVisibility(0);
            this.r.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.up.1
                @Override // java.lang.Runnable
                public void run() {
                    up.this.r.setVisibility(8);
                }
            }, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.bytedance.sdk.openadsdk.core.component.reward.top.j] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.sdk.openadsdk.core.component.reward.xt.up] */
    public void j(TopProxyLayout topProxyLayout) {
        ?? J;
        if (kt.qv(this.xt)) {
            J = new RewardBrowserMixTopLayoutImpl(topProxyLayout.getContext()).j(this.xt);
        } else {
            J = new TopLayoutImpl(topProxyLayout.getContext()).j(this.xt);
        }
        if (J != 0) {
            this.cw = J;
        } else {
            vl.r("RewardFullTopProxyManager", "view not implements ITopLayout interface");
        }
        ViewParent parent = topProxyLayout.getParent();
        if (parent instanceof ViewGroup) {
            j(topProxyLayout, J, (ViewGroup) parent);
        }
    }

    private void j(TopProxyLayout topProxyLayout, View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(topProxyLayout);
        viewGroup.removeViewInLayout(topProxyLayout);
        ViewGroup.LayoutParams layoutParams = topProxyLayout.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public void j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setVisible(z);
        }
    }

    public void j(boolean z, String str, String str2, boolean z2, boolean z3) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.j(z, str, str2, z2, z3);
        }
    }

    public void j() {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.j();
        }
    }

    public void j(int i) {
        if (i == 2) {
            j(this.tl);
        } else if (i != 4) {
            j(this.ae);
        } else {
            j(this.g);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.component.reward.top.xt xtVar) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setListener(xtVar);
        }
    }

    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.component.reward.top.j jVar = this.cw;
        if (jVar != null) {
            jVar.setPlayAgainEntranceText(str);
        }
    }
}
