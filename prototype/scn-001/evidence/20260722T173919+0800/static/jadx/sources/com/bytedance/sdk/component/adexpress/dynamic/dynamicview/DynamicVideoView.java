package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.google.android.material.badge.BadgeDrawable;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicVideoView extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.up {
    TextView j;
    boolean kt;
    FrameLayout xt;

    public DynamicVideoView(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        this.kt = false;
        View view = new View(context);
        this.az = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.j = new TextView(context);
        this.xt = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.r.tl.j(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.r.tl.j(context, 15.0f));
        layoutParams.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.j.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.j.setBackground(gradientDrawable);
        this.j.setTextSize(10.0f);
        this.j.setGravity(17);
        this.j.setTextColor(-1);
        this.j.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            addView(this.xt, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.j);
        addView(this.az, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.r.j()) {
            addView(this.xt, getWidgetLayoutParams());
        }
        dynamicRootView.cw = this.xt;
        dynamicRootView.setVideoListener(this);
    }

    private void cw(View view) {
        if (view == this.j || view == ((DynamicBaseWidgetImp) this).mi) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.j.m)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            cw(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public boolean r() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up
    public void setTimeUpdate(int i) {
        if (!this.jy.oq().up().na() || i <= 0 || this.kt) {
            this.kt = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                cw(getChildAt(i2));
            }
            this.j.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "0" + (i / 60) : "" + RobotMsgType.WELCOME) + Constants.COLON_SEPARATOR;
        int i3 = i % 60;
        this.j.setText(i3 > 9 ? str + i3 : str + "0" + i3);
        this.j.setVisibility(0);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.r
    public boolean tl() {
        super.tl();
        double dUp = 0.0d;
        double dR = 0.0d;
        for (tl tlVarVl = this.jy; tlVarVl != null; tlVarVl = tlVarVl.vl()) {
            double dM = dR + ((double) tlVarVl.m());
            double dAe = dUp + ((double) tlVarVl.ae());
            dR = dM - ((double) tlVarVl.r());
            dUp = dAe - ((double) tlVarVl.up());
        }
        try {
            float f = (float) dR;
            int iJ = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), f);
            int iJ2 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), f + this.up);
            if (com.bytedance.sdk.component.adexpress.r.cw.j(getContext())) {
                int dynamicWidth = ((DynamicRoot) this.ws.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iJ2;
                iJ2 = dynamicWidth - iJ;
                iJ = i;
            }
            if ("open_ad".equals(this.ws.getRenderRequest().m())) {
                this.ws.cw = this.xt;
            } else {
                float f2 = (float) dUp;
                ((DynamicRoot) this.ws.getChildAt(0)).j.update(iJ, (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), f2), iJ2, (int) com.bytedance.sdk.component.adexpress.r.tl.j(getContext(), f2 + this.m));
            }
        } catch (Exception unused) {
        }
        this.ws.j(dR, dUp, this.up, this.m, this.vl.az());
        return true;
    }
}
