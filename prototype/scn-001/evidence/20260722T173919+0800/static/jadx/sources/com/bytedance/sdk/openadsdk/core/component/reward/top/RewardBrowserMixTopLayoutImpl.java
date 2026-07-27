package com.bytedance.sdk.openadsdk.core.component.reward.top;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RewardBrowserMixTopLayoutImpl extends FrameLayout implements j<RewardBrowserMixTopLayoutImpl> {
    private xt cw;
    private View j;
    private n r;
    private Context up;
    private View xt;

    public RewardBrowserMixTopLayoutImpl(Context context) {
        this(context, null);
    }

    private void r() {
        ed.j(this.j, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.top.RewardBrowserMixTopLayoutImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("topListener", RewardBrowserMixTopLayoutImpl.this.cw);
                    jSONObject.put("topImpl", 2);
                } catch (Throwable unused) {
                }
                ws.j().j(RewardBrowserMixTopLayoutImpl.this.r, "stats_reward_full_click_native_close", jSONObject);
                if (RewardBrowserMixTopLayoutImpl.this.cw != null) {
                    RewardBrowserMixTopLayoutImpl.this.cw.j(view);
                }
            }
        }, "top_skip_border");
        ed.j(this.xt, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.top.RewardBrowserMixTopLayoutImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RewardBrowserMixTopLayoutImpl.this.cw != null) {
                    RewardBrowserMixTopLayoutImpl.this.cw.cw(view);
                }
            }
        }, "top_dislike_button");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void cw() {
        View view = this.xt;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public View getCloseButton() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public boolean getSkipOrCloseVisible() {
        return ed.r(this.j);
    }

    public xt getTopListener() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void j(boolean z, String str, String str2, boolean z2, boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setDislikeLeft(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setListener(xt xtVar) {
        this.cw = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setPlayAgainEntranceText(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setShowAgain(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setShowBack(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setShowDislike(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setShowSound(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setSoundMute(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void xt() {
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardBrowserMixTopLayoutImpl j(n nVar) {
        this.r = nVar;
        addView(com.bytedance.sdk.openadsdk.res.up.ae(getContext()));
        this.j = findViewById(2114387875);
        View viewFindViewById = findViewById(2114387459);
        this.xt = findViewById(2114387460);
        if (kt.jy(nVar)) {
            this.j = findViewById(2114387875);
            this.xt.setVisibility(8);
            viewFindViewById.setVisibility(8);
            com.bytedance.sdk.component.utils.kt.j(this.up, "tt_ad_skip_btn_bg", this.j);
        } else if (kt.ws(nVar)) {
            findViewById(2114387744).setVisibility(8);
            this.j = findViewById(2114387875);
        } else {
            this.j = findViewById(2114387719);
            this.xt.setVisibility(8);
            viewFindViewById.setVisibility(8);
        }
        if (this.j != null) {
            if (nVar.az()) {
                this.j.setVisibility(8);
            } else {
                this.j.setVisibility(0);
                this.j.setEnabled(true);
                this.j.setClickable(true);
            }
        }
        r();
        return this;
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.up = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.j
    public void j() {
        View view = this.j;
        if (view != null) {
            view.performClick();
        }
    }
}
