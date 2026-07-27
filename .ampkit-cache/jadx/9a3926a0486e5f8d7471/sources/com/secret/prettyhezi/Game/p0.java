package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class p0 extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6719n;

    public p0(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setOrientation(0);
        setGravity(17);
        this.f8158b = g4.h.r(40.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        setBackground(g4.h.f(-1, Color.parseColor("#eeeeee")));
        this.f6719n = g4.d.a(yclh4J3zF, 12.0f, -65536);
        this.f6718m = g4.d.c(yclh4J3zF, 12, Color.parseColor("#888888"), HttpUrl.FRAGMENT_ENCODE_SET, 5);
        addView(this.f6719n, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6718m, new LinearLayout.LayoutParams(g4.h.r(90.0f), -2));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        o0 o0Var = (o0) nVar;
        this.f6718m.setText(g4.h.x(o0Var.created_at));
        this.f6719n.setText(o0Var.bonus);
    }
}
