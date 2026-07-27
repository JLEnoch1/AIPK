package com.bytedance.sdk.openadsdk.core.component.splash.countdown;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class TTCountdownViewForBtn extends LinearLayout implements l.j, r {
    private int ae;
    private TextView cw;
    private boolean g;
    protected final l j;
    private AtomicBoolean m;
    private TextView r;
    private int tl;
    private j up;
    private Context xt;

    public TTCountdownViewForBtn(Context context) {
        super(context);
        this.m = new AtomicBoolean(true);
        this.j = new l(Looper.getMainLooper(), this);
        this.ae = 5;
        this.tl = 1;
        this.g = false;
        this.xt = context;
        r();
    }

    private void ae() {
        if (this.cw != null) {
            StringBuilder sb = new StringBuilder();
            int i = this.tl;
            int i2 = this.ae;
            sb.append(i <= i2 ? i2 - i : 0);
            sb.append("s");
            this.cw.setText(sb.toString());
        }
    }

    private void m() {
        try {
            if (this.g || this.cw == null) {
                return;
            }
            ae();
            int i = this.tl;
            if (i < this.ae + 1) {
                this.tl = i + 1;
                this.j.sendEmptyMessageDelayed(1, 1000L);
            } else {
                j jVar = this.up;
                if (jVar != null) {
                    jVar.j();
                }
            }
        } catch (Exception unused) {
        }
    }

    private void r() {
        setOrientation(0);
        setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#99333333"));
        int iCw = ed.cw(this.xt, 14.0f);
        gradientDrawable.setCornerRadius(iCw);
        int i = iCw * 2;
        gradientDrawable.setSize(i, i);
        setBackground(gradientDrawable);
        this.cw = new TextView(this.xt);
        int iCw2 = ed.cw(this.xt, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.cw.setTextColor(-1);
        this.cw.setTextSize(2, 14.0f);
        addView(this.cw, layoutParams);
        View view = new View(this.xt);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.width = ed.cw(this.xt, 1.0f);
        layoutParams2.height = ed.cw(this.xt, 12.0f);
        layoutParams2.leftMargin = iCw2;
        layoutParams2.rightMargin = iCw2;
        view.setBackgroundColor(-1);
        addView(view, layoutParams2);
        this.r = new TextView(this.xt);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        this.r.setTextColor(-1);
        this.r.setTextSize(2, 14.0f);
        this.r.setText("跳过");
        addView(this.r, layoutParams3);
    }

    private void up() {
        l lVar = this.j;
        if (lVar != null) {
            lVar.removeMessages(1);
        }
        this.tl = 1;
    }

    public void cw() {
        try {
            m();
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public View getView() {
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void j() {
        if (this.g) {
            return;
        }
        up();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        up();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.m.set(z);
        if (this.g) {
            return;
        }
        if (this.m.get()) {
            cw();
        } else {
            xt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void setCountDownTime(int i) {
        this.ae = i;
        ae();
        up();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void setCountdownListener(j jVar) {
        this.up = jVar;
        this.m.get();
    }

    public void xt() {
        try {
            l lVar = this.j;
            if (lVar != null) {
                lVar.removeMessages(1);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void j(boolean z) {
        this.g = z;
        if (z) {
            up();
        }
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 1) {
            m();
        }
    }
}
