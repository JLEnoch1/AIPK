package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class d extends u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f7579o = Color.parseColor("#333333");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f7580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f7581n;

    public d(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        setOrientation(0);
        setGravity(17);
        int i6 = f7579o;
        TextView textViewC = g4.d.c(yclh4J3zF, 14, i6, HttpUrl.FRAGMENT_ENCODE_SET, 5);
        this.f7580m = textViewC;
        addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
        this.f7581n = g4.d.c(yclh4J3zF, 16, i6, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(100.0f), -2);
        layoutParams.leftMargin = g4.h.r(40.0f);
        addView(this.f7581n, layoutParams);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        b bVar = (b) nVar;
        TextView textView = this.f7581n;
        StringBuilder sb = new StringBuilder();
        sb.append(bVar.score < 0.0d ? "-" : k5.d.ANY_NON_NULL_MARKER);
        sb.append(g4.h.F(Math.abs(bVar.score)));
        textView.setText(sb.toString());
        this.f7580m.setText(g4.h.u(bVar.today));
    }
}
