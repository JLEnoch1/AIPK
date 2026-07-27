package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class XUDZFR extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6598s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6599t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i0 f6600u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6601v;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            XUDZFR.this.f6598s.scrollTo(0, 0);
        }
    }

    public void T0(int i6) {
        i0 i0Var = this.f6600u;
        if (i0Var != null) {
            i0Var.D(i6);
        }
    }

    @Override // x0.b
    public void a(x0.c cVar) {
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.f6601v == i6) {
            return;
        }
        this.f6601v = i6;
        T0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6597r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, "我的夺宝订单");
        this.f6599t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        X(this.f6597r, Color.parseColor("#888888"), 0.5f, 0, 0, 0);
        x0.a aVar = new x0.a(this);
        this.f6598s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6597r.addView(this.f6598s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        i0 i0Var = new i0(this);
        this.f6600u = i0Var;
        this.f6598s.addView(i0Var);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        i0 i0Var = this.f6600u;
        if (i0Var != null) {
            i0Var.b();
        }
    }
}
