package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class RAWYIzrC extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6547r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6548s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6549t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    q f6550u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6551v;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            RAWYIzrC.this.f6548s.scrollTo(0, 0);
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6547r.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#333333"), "期号");
        TextView textViewC = g4.d.c(this, 12, Color.parseColor("#000000"), "数字", 17);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(0, -2, 1.0f));
        String[] strArr = {"大", "小", "单", "双", "组3", "组6"};
        for (int i6 = 0; i6 < 6; i6++) {
            linearLayout.addView(g4.d.c(this, 12, Color.parseColor("#333333"), strArr[i6], 17), new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(7.0f), -1);
        layoutParams.leftMargin = g4.h.r(6.0f);
        linearLayout.addView(view, layoutParams);
    }

    public void U0(int i6) {
        q qVar = this.f6550u;
        if (qVar != null) {
            qVar.D(i6);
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
        if (this.f6551v == i6) {
            return;
        }
        this.f6551v = i6;
        U0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6547r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, "数字游戏往期回顾");
        this.f6549t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        T0();
        X(this.f6547r, Color.parseColor("#888888"), 0.5f, 0, 0, 0);
        x0.a aVar = new x0.a(this);
        this.f6548s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6547r.addView(this.f6548s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        q qVar = new q(this);
        this.f6550u = qVar;
        this.f6548s.addView(qVar);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        q qVar = this.f6550u;
        if (qVar != null) {
            qVar.b();
        }
    }
}
