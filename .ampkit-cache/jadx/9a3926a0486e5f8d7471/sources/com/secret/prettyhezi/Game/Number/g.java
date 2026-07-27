package com.secret.prettyhezi.Game.Number;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class g extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f6431d;

    public g(Context context) {
        super(context);
        setOrientation(0);
        setGravity(80);
        setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        addView(g4.d.b(context, 14.0f, Color.parseColor("#666666"), "当前游戏:  "), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB = g4.d.b(context, 16.0f, -16777216, "20230403-187");
        this.f6429b = textViewB;
        addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC = g4.d.c(context, 14, Color.parseColor("#666666"), "剩余时间:", 5);
        this.f6430c = textViewC;
        addView(textViewC, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC2 = g4.d.c(context, 16, -65536, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f6431d = textViewC2;
        textViewC2.setBackground(g4.h.c(-1, 5.0f, -65536, 2.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(28.0f));
        layoutParams.leftMargin = g4.h.r(6.0f);
        addView(this.f6431d, layoutParams);
    }
}
