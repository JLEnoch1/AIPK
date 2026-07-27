package com.secret.prettyhezi.Game;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class ShvRu5E extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    l0 f6556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f6557v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f6558w;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            ShvRu5E.this.f6554s.scrollTo(0, 0);
        }
    }

    public void T0(int i6) {
        l0 l0Var = this.f6556u;
        if (l0Var != null) {
            l0Var.D(i6);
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
        if (this.f6558w == i6) {
            return;
        }
        this.f6558w = i6;
        T0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6557v = extras.getLong("id") == 1;
        } else {
            this.f6557v = false;
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6553r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, this.f6557v ? "玩币记录" : "金币记录");
        this.f6555t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        x0.a aVar = new x0.a(this);
        this.f6554s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6553r.addView(this.f6554s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        l0 l0Var = new l0(this, this.f6557v);
        this.f6556u = l0Var;
        this.f6554s.addView(l0Var);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        l0 l0Var = this.f6556u;
        if (l0Var != null) {
            l0Var.b();
        }
    }
}
