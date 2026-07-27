package com.bytedance.sdk.openadsdk.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public class TTLoadingProgressBar extends LinearLayout {
    private View cw;
    private View j;
    private ImageView xt;

    private int j(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public View getProgressBar() {
        return this.j;
    }

    public ImageView getProgressIcon() {
        return this.xt;
    }

    public void setProgress(int i) {
        if (this.xt.getVisibility() == 0 && i > 3) {
            ((LinearLayout.LayoutParams) this.xt.getLayoutParams()).leftMargin = j(this.j.getContext(), -7.0f);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        float f = i / 100.0f;
        layoutParams.weight = f;
        this.j.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.cw.getLayoutParams();
        layoutParams2.weight = 1.0f - f;
        this.cw.setLayoutParams(layoutParams2);
        requestLayout();
    }
}
