package com.secret.prettyhezi.Game;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class GdIsbP extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    g f6329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6330v;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            GdIsbP.this.f6327s.scrollTo(0, 0);
        }
    }

    public void T0(int i6) {
        g gVar = this.f6329u;
        if (gVar != null) {
            gVar.D(i6);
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
        if (this.f6330v == i6) {
            return;
        }
        this.f6330v = i6;
        T0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6326r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, "赢家榜");
        this.f6328t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        x0.a aVar = new x0.a(this);
        this.f6327s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6326r.addView(this.f6327s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        g gVar = new g(this);
        this.f6329u = gVar;
        this.f6327s.addView(gVar);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        g gVar = this.f6329u;
        if (gVar != null) {
            gVar.b();
        }
    }
}
