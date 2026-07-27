package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f8010b;

    public c0(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        setOrientation(0);
        setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        setGravity(16);
        setBackgroundColor(Color.parseColor("#55000000"));
        View zVar = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.icn_unlocked);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(12.0f), g4.h.r(12.0f));
        layoutParams.rightMargin = g4.h.r(2.0f);
        addView(zVar, layoutParams);
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET + i6, 17);
        this.f8010b = textViewC;
        addView(textViewC, new LinearLayout.LayoutParams(-2, -2));
    }

    public void a(int i6) {
        this.f8010b.setText(i6 + HttpUrl.FRAGMENT_ENCODE_SET);
    }
}
