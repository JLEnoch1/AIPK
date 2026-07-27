package com.secret.prettyhezi.share;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class j extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f9218m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f9219n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f9220o;

    public j(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setOrientation(1);
        setBackground(null);
        this.f8158b = g4.h.r(33.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(yclh4J3zF);
        view.setBackgroundColor(Color.parseColor("#888888"));
        addView(view, new LinearLayout.LayoutParams(-1, g4.h.r(0.5f)));
        this.f9218m = g4.d.c(yclh4J3zF, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, g4.h.r(32.0f));
        this.f9219n = g4.d.c(yclh4J3zF, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, g4.h.r(32.0f), 1.0f);
        this.f9220o = g4.d.c(yclh4J3zF, 16, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, g4.h.r(32.0f));
        linearLayout.addView(this.f9218m, layoutParams);
        linearLayout.addView(this.f9219n, layoutParams2);
        linearLayout.addView(this.f9220o, layoutParams3);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        i iVar = (i) nVar;
        this.f9218m.setText(g4.h.u(iVar.today));
        this.f9219n.setText("邀请人数：" + iVar.invite_count);
        this.f9220o.setText("获得积分：" + g4.h.F(iVar.invite_score));
    }
}
