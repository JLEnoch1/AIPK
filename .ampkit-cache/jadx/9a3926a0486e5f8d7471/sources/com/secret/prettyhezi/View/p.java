package com.secret.prettyhezi.View;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class p extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8096b;

    public p(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        setGravity(16);
        View zVar = new com.secret.prettyhezi.controls.z(yclh4J3zF, i6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(12.0f), g4.h.r(12.0f));
        layoutParams.rightMargin = g4.h.r(4.0f);
        addView(zVar, layoutParams);
        TextView textViewA = g4.d.a(yclh4J3zF, 12.0f, -16777216);
        this.f8096b = textViewA;
        addView(textViewA, new LinearLayout.LayoutParams(-2, g4.h.r(16.0f)));
    }

    public void a(String str) {
        this.f8096b.setText(str);
    }
}
