package com.secret.prettyhezi.message;

import android.graphics.Color;
import android.widget.LinearLayout;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class k extends LinearLayout {
    public k(Yclh4J3zF yclh4J3zF, String str) {
        super(yclh4J3zF);
        setPadding(g4.h.r(12.0f), g4.h.r(10.0f), g4.h.r(12.0f), g4.h.r(10.0f));
        addView(g4.d.b(yclh4J3zF, 16.0f, Color.parseColor("#333333"), str), new LinearLayout.LayoutParams(-1, -2));
        setBackground(g4.h.f(0, Color.parseColor("#aaaaaa")));
    }
}
