package com.bytedance.sdk.openadsdk.core.dislike.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes3.dex */
public class TTDislikeToast extends FrameLayout {
    private Handler j;
    private TextView xt;

    public TTDislikeToast(Context context) {
        this(context, null);
    }

    public void cw() {
        setVisibility(8);
        this.j.removeCallbacksAndMessages(null);
    }

    public void xt() {
        try {
            j(kt.j(getContext(), "tt_dislike_feedback_repeat"));
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void j(Context context) {
        TextView textView = new TextView(context);
        this.xt = textView;
        textView.setClickable(false);
        this.xt.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int iJ = com.bytedance.sdk.openadsdk.core.dislike.j.j.xt().j(getContext(), 20.0f);
        int iJ2 = com.bytedance.sdk.openadsdk.core.dislike.j.j.xt().j(getContext(), 12.0f);
        this.xt.setPadding(iJ, iJ2, iJ, iJ2);
        this.xt.setLayoutParams(layoutParams);
        this.xt.setTextColor(-1);
        this.xt.setTextSize(16.0f);
        this.xt.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(com.bytedance.sdk.openadsdk.core.dislike.j.j.xt().j(getContext(), 6.0f));
        this.xt.setBackgroundDrawable(gradientDrawable);
        addView(this.xt);
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        j(context);
    }

    public void j(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j.removeCallbacksAndMessages(null);
        this.j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.TTDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTDislikeToast.this.xt != null) {
                    TTDislikeToast.this.xt.setText(String.valueOf(str));
                }
                TTDislikeToast.this.setVisibility(0);
            }
        });
        this.j.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.TTDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                TTDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }

    public void j() {
        j(kt.j(getContext(), "tt_dislike_feedback_success"));
    }
}
