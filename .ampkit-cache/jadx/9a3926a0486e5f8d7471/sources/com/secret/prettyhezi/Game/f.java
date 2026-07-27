package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.FCd0Bs2CH;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
class f extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6664o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f6665p;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6666d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f6666d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6666d.P0(FCd0Bs2CH.class, f.this.f6665p, 1);
        }
    }

    public f(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setOrientation(0);
        setGravity(17);
        this.f8158b = g4.h.r(40.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        setBackground(g4.h.f(-1, Color.parseColor("#eeeeee")));
        this.f6662m = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f6664o = g4.d.a(yclh4J3zF, 12.0f, -65536);
        this.f6662m.setSingleLine();
        this.f6663n = g4.d.c(yclh4J3zF, 12, Color.parseColor("#888888"), HttpUrl.FRAGMENT_ENCODE_SET, 5);
        addView(this.f6662m, new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
        addView(this.f6664o, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(this.f6663n, new LinearLayout.LayoutParams(g4.h.r(90.0f), -2));
        setOnClickListener(new a(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        e eVar = (e) nVar;
        this.f6662m.setText(eVar.nickname);
        this.f6663n.setText(g4.h.x(eVar.created_at));
        this.f6664o.setText(eVar.bonus);
        this.f6665p = eVar.user_id;
    }
}
