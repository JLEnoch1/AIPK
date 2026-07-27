package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class y extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f8610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f8611c;

    public y(Context context) {
        super(context);
        setGravity(16);
        TextView textViewA = g4.d.a(context, 10.0f, -1);
        this.f8610b = textViewA;
        textViewA.setGravity(17);
        this.f8611c = 0L;
        addView(this.f8610b, new LinearLayout.LayoutParams(-1, -1));
        this.f8610b.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-65536);
        gradientDrawable.setCornerRadius(g4.h.s(8.0f));
        this.f8610b.setBackground(gradientDrawable);
    }

    public long a() {
        return this.f8611c;
    }

    public void b(long j6) {
        String str;
        TextView textView = this.f8610b;
        if (j6 == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.f8610b.setLayoutParams(j6 < 10 ? new LinearLayout.LayoutParams(g4.h.r(16.0f), g4.h.r(16.0f)) : new LinearLayout.LayoutParams(-1, g4.h.r(16.0f)));
            TextView textView2 = this.f8610b;
            if (j6 <= 99) {
                str = HttpUrl.FRAGMENT_ENCODE_SET + j6;
            } else {
                str = "99+";
            }
            textView2.setText(str);
        }
        this.f8611c = j6;
    }
}
