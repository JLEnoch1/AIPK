package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.s;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.controls.x;

/* JADX INFO: loaded from: classes.dex */
public class AJVbdjmiL extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f7387s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public x0.a f7391w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f7393y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f7386r = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int[] f7388t = {1, 6, 2, 5};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int[] f7389u = {R.string.Image, R.string.Gallery, R.string.ShortVideo, R.string.LongVideo};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f7390v = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.Upload.a f7392x = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            AJVbdjmiL.this.U0();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            AJVbdjmiL.this.N0(CIb31BSF.class);
        }
    }

    class c implements n.b {
        c() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            AJVbdjmiL aJVbdjmiL = AJVbdjmiL.this;
            aJVbdjmiL.f7390v = i6;
            com.secret.prettyhezi.Upload.a aVar = aJVbdjmiL.f7392x;
            if (aVar != null) {
                aJVbdjmiL.f7391w.removeView(aVar);
            }
            AJVbdjmiL aJVbdjmiL2 = AJVbdjmiL.this;
            int i7 = aJVbdjmiL2.f7388t[i6];
            if (i7 != 3 && i7 != 7) {
                AJVbdjmiL aJVbdjmiL3 = AJVbdjmiL.this;
                aJVbdjmiL2.f7392x = new com.secret.prettyhezi.Upload.a(aJVbdjmiL3, aJVbdjmiL3.f7388t[i6], aJVbdjmiL3.f7386r);
                AJVbdjmiL aJVbdjmiL4 = AJVbdjmiL.this;
                aJVbdjmiL4.f7391w.addView(aJVbdjmiL4.f7392x, new LinearLayout.LayoutParams(-1, -2));
            }
            AJVbdjmiL.this.U0();
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
        }
    }

    public void T0() {
        com.secret.prettyhezi.Upload.a aVar = this.f7392x;
        if (aVar != null) {
            aVar.V();
        }
    }

    void U0() {
        s.a aVarGetItem = com.secret.prettyhezi.Server.s.GetItem(k.a(this.f7388t[this.f7390v]));
        if (aVarGetItem != null) {
            x xVarF = F(aVarGetItem.name, aVarGetItem.content, null, false);
            xVarF.b();
            xVarF.f8604f.setGravity(3);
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
        if (this.f7393y == i6) {
            return;
        }
        this.f7393y = i6;
        com.secret.prettyhezi.Upload.a aVar = this.f7392x;
        if (aVar != null) {
            aVar.D(i6);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7386r = extras.getLong("id") > 0;
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7387s = linearLayoutD0;
        RelativeLayout relativeLayoutO = O(linearLayoutD0, abc.ams(this.f7386r ? "s0" : "s5"), "规则", new a());
        if (!this.f7386r) {
            TextView textViewB = g4.d.b(this, 16.0f, Color.parseColor("#333333"), abc.ams("s6"));
            textViewB.setTextColor(g4.h.q(Color.parseColor("#333333"), -16777216, -7829368, -7829368));
            textViewB.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
            textViewB.setGravity(17);
            textViewB.setTextAlignment(4);
            textViewB.setBackground(g4.h.f(0, Color.parseColor("#f0f0f0")));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(11, -1);
            layoutParams.rightMargin = g4.h.r(60.0f);
            relativeLayoutO.addView(textViewB, layoutParams);
            textViewB.setId(13);
            textViewB.setOnClickListener(new b());
        }
        com.secret.prettyhezi.View.n nVar = new com.secret.prettyhezi.View.n(this, this.f7389u, new c());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams2.topMargin = g4.h.r(1.0f);
        this.f7387s.addView(nVar, layoutParams2);
        x0.a aVar = new x0.a(this);
        this.f7391w = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f7387s.addView(this.f7391w, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        nVar.setCurrentTab(0);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.Upload.a aVar = this.f7392x;
        if (aVar != null) {
            aVar.b();
        }
    }
}
