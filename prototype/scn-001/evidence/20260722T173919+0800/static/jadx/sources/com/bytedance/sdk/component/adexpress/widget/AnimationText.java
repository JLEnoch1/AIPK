package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.r.qv;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnimationText extends TextSwitcher implements ViewSwitcher.ViewFactory, l.j {
    private int ae;
    private int cw;
    private float g;
    Animation.AnimationListener j;
    private int jy;
    private TextView m;
    private int oq;
    private int qv;
    private final int r;
    private int tl;
    private Context up;
    private int vl;
    private Handler ws;
    private List<String> xt;

    public AnimationText(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.xt = new ArrayList();
        this.cw = 0;
        this.r = 1;
        this.ws = new l(Looper.getMainLooper(), this);
        this.j = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.widget.AnimationText.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AnimationText.this.m != null) {
                    AnimationText.this.m.setText("");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.up = context;
        this.tl = i;
        this.g = f;
        this.oq = i2;
        this.jy = i3;
        cw();
    }

    private void cw() {
        setFactory(this);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.m = textView;
        textView.setTextColor(this.tl);
        this.m.setTextSize(this.g);
        this.m.setMaxLines(this.oq);
        this.m.setTextAlignment(this.jy);
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ws.sendEmptyMessageDelayed(1, this.ae);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ws.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(qv.xt(this.xt.get(this.qv), this.g, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    public void setAnimationDuration(int i) {
        this.ae = i;
    }

    public void setAnimationText(List<String> list) {
        this.xt = list;
    }

    public void setAnimationType(int i) {
        this.vl = i;
    }

    public void setMaxLines(int i) {
        this.oq = i;
    }

    public void setTextColor(int i) {
        this.tl = i;
    }

    public void setTextSize(float f) {
        this.g = f;
    }

    public void xt() {
        List<String> list = this.xt;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = this.cw;
        this.cw = i + 1;
        this.qv = i;
        setText(this.xt.get(i));
        if (this.cw > this.xt.size() - 1) {
            this.cw = 0;
        }
    }

    public void j() {
        int i = this.vl;
        if (i == 1) {
            setInAnimation(getContext(), kt.vl(this.up, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), kt.vl(this.up, "tt_text_animation_y_out"));
        } else if (i == 0) {
            setInAnimation(getContext(), kt.vl(this.up, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), kt.vl(this.up, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.j);
            getOutAnimation().setAnimationListener(this.j);
        }
        this.ws.sendEmptyMessage(1);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what != 1) {
            return;
        }
        xt();
        this.ws.sendEmptyMessageDelayed(1, this.ae);
    }
}
