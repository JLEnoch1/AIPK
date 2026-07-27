package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class ZMGlL extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f6619u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f6620v = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    b0 f6621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f6622x;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            ZMGlL.this.f6617s.scrollTo(0, 0);
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(g4.h.r(12.0f), 0, g4.h.r(10.0f), 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f6616r.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#666666"), "期号");
        TextView textViewC = g4.d.c(this, 12, Color.parseColor("#666666"), "中奖号码", 17);
        TextView textViewC2 = g4.d.c(this, 12, Color.parseColor("#666666"), "剩余人数", 17);
        TextView textViewC3 = g4.d.c(this, 12, Color.parseColor("#666666"), "状态", 17);
        TextView textViewC4 = g4.d.c(this, 12, Color.parseColor("#666666"), "详情", 17);
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewC2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewC3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewC4, new LinearLayout.LayoutParams(0, -2, 1.0f));
    }

    public void U0(int i6) {
        b0 b0Var = this.f6621w;
        if (b0Var != null) {
            b0Var.D(i6);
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
        if (this.f6622x == i6) {
            return;
        }
        this.f6622x = i6;
        U0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6616r = C0(3, 4);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6619u = extras.getLong("id");
            this.f6620v = extras.getString("extra");
        }
        RelativeLayout relativeLayoutN = N(this.f6616r, this.f6620v + "-往期回顾");
        this.f6618t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        T0();
        X(this.f6616r, Color.parseColor("#888888"), 0.5f, 0, 0, 0);
        x0.a aVar = new x0.a(this);
        this.f6617s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6616r.addView(this.f6617s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        b0 b0Var = new b0(this, this.f6619u);
        this.f6621w = b0Var;
        this.f6617s.addView(b0Var);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        b0 b0Var = this.f6621w;
        if (b0Var != null) {
            b0Var.b();
        }
    }
}
