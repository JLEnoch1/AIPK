package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f7965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f7966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f7968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.secret.prettyhezi.controls.y f7970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LinearLayout f7971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f7972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f7973j;

    public a0(Yclh4J3zF yclh4J3zF, String str) {
        super(yclh4J3zF);
        this.f7967d = Color.parseColor("#333333");
        int color = Color.parseColor("#666666");
        this.f7968e = color;
        this.f7969f = false;
        this.f7970g = null;
        this.f7971h = null;
        this.f7972i = null;
        this.f7973j = null;
        TextView textViewB = g4.d.b(yclh4J3zF, 16.0f, color, str);
        this.f7965b = textViewB;
        textViewB.setId(1011);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        addView(this.f7965b, layoutParams);
        this.f7966c = new View(yclh4J3zF);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, g4.h.r(2.0f));
        layoutParams2.addRule(12, -1);
        this.f7966c.setBackgroundColor(this.f7967d);
        addView(this.f7966c, layoutParams2);
        setBackground(g4.h.f(0, Color.parseColor("#f0f0f0")));
    }

    public long a() {
        com.secret.prettyhezi.controls.y yVar = this.f7970g;
        if (yVar == null) {
            return 0L;
        }
        return yVar.a();
    }

    public void b(boolean z5) {
        this.f7969f = z5;
        this.f7965b.setTextColor(z5 ? this.f7967d : this.f7968e);
        this.f7966c.setVisibility(z5 ? 0 : 8);
    }

    public void c(String str) {
        TextView textView = this.f7973j;
        if (textView != null) {
            textView.setText(str);
            return;
        }
        f();
        this.f7973j = g4.d.c(getContext(), 12, -65536, str, 17);
        this.f7971h.addView(this.f7973j, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
    }

    public void d(int i6) {
        if (this.f7970g == null) {
            this.f7970g = new com.secret.prettyhezi.controls.y(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(20.0f));
            layoutParams.addRule(13, -1);
            layoutParams.leftMargin = g4.h.r(1.0f);
            layoutParams.addRule(1, this.f7965b.getId());
            addView(this.f7970g, layoutParams);
        }
        this.f7970g.b(i6);
    }

    public void e(String str) {
        TextView textView = this.f7972i;
        if (textView != null) {
            textView.setText(str);
            return;
        }
        f();
        this.f7972i = g4.d.c(getContext(), 12, -65536, str, 17);
        this.f7971h.addView(this.f7972i, new LinearLayout.LayoutParams(0, -2, 1.0f));
    }

    void f() {
        if (this.f7971h == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f7971h = linearLayout;
            linearLayout.setOrientation(0);
            this.f7971h.setGravity(5);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12, -1);
            addView(this.f7971h, layoutParams);
        }
    }
}
