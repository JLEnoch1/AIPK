package com.bytedance.sdk.openadsdk.core.component.reward.view.lp;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.view.SlideUpLoadMoreArrow;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class RewardLpBottomView extends LinearLayout {
    private RewardLandingPageAppInfoView cw;
    private boolean j;
    private SlideUpLoadMoreArrow xt;

    public RewardLpBottomView(Context context) {
        super(context);
        this.j = false;
    }

    private void cw() {
        this.xt = new SlideUpLoadMoreArrow(getContext(), this.j ? 12 : 48, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        addView(this.xt, layoutParams);
    }

    private void r() {
        if (this.cw == null) {
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.lp.RewardLpBottomView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RewardLpBottomView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (RewardLpBottomView.this.cw == null) {
                    return;
                }
                int measuredHeight = RewardLpBottomView.this.cw.getMeasuredHeight();
                View viewFindViewById = RewardLpBottomView.this.getRootView().findViewById(2114387664);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.bottomMargin = measuredHeight;
                    viewFindViewById.setLayoutParams(layoutParams2);
                }
            }
        });
    }

    public void setDownLoadClickListener(View.OnClickListener onClickListener) {
        RewardLandingPageAppInfoView rewardLandingPageAppInfoView = this.cw;
        if (rewardLandingPageAppInfoView == null || onClickListener == null) {
            return;
        }
        rewardLandingPageAppInfoView.setDownLoadClickListener(onClickListener);
    }

    public void xt() {
        SlideUpLoadMoreArrow slideUpLoadMoreArrow;
        if (getVisibility() == 0 && (slideUpLoadMoreArrow = this.xt) != null) {
            slideUpLoadMoreArrow.xt();
            this.xt.setVisibility(8);
        }
    }

    public void j(n nVar, String str) {
        if (nVar == null) {
            return;
        }
        this.j = j(nVar);
        cw();
        if (!kt.cw(nVar)) {
            xt(nVar, str);
        }
        setOrientation(1);
        setVisibility(8);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -2013265920}));
    }

    private void xt(n nVar, String str) {
        if (this.j) {
            RewardLandingPageAppInfoView rewardLandingPageAppInfoView = new RewardLandingPageAppInfoView(getContext());
            this.cw = rewardLandingPageAppInfoView;
            rewardLandingPageAppInfoView.j(nVar, str);
            addView(this.cw, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    private boolean j(n nVar) {
        return nVar.jl() == 4;
    }

    public void j() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = this.xt;
        if (slideUpLoadMoreArrow != null) {
            slideUpLoadMoreArrow.j();
        }
        r();
    }
}
