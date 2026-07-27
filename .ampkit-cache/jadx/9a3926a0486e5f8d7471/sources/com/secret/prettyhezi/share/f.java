package com.secret.prettyhezi.share;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class f extends u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f9213p = Color.parseColor("#333333");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f9214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f9215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f9216o;

    public f(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setPadding(g4.h.r(0.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        setOrientation(0);
        setGravity(80);
        int i6 = f9213p;
        this.f9214m = g4.d.c(yclh4J3zF, 14, i6, HttpUrl.FRAGMENT_ENCODE_SET, 21);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(110.0f), -2);
        layoutParams.rightMargin = g4.h.r(12.0f);
        addView(this.f9214m, layoutParams);
        TextView textViewA = g4.d.a(yclh4J3zF, 14.0f, i6);
        this.f9215n = textViewA;
        addView(textViewA, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewA2 = g4.d.a(yclh4J3zF, 12.0f, i6);
        this.f9216o = textViewA2;
        addView(textViewA2, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        e eVar = (e) nVar;
        TextView textView = this.f9214m;
        StringBuilder sb = new StringBuilder();
        sb.append(eVar.value < 0.0d ? "-" : k5.d.ANY_NON_NULL_MARKER);
        sb.append(g4.h.F(Math.abs(eVar.value)));
        textView.setText(sb.toString());
        this.f9215n.setText(eVar.GetType());
        this.f9216o.setText(g4.h.z(eVar.created_at));
    }
}
