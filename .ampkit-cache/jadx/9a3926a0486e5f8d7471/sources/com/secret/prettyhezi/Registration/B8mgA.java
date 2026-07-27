package com.secret.prettyhezi.Registration;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;

/* JADX INFO: loaded from: classes.dex */
public class B8mgA extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7072r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    e f7073s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f7074t = false;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            B8mgA.this.N0(RC31m6p2J.class);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            B8mgA b8mgA = B8mgA.this;
            b8mgA.f7074t = true;
            b8mgA.N0(O1VMGyaW.class);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7072r = linearLayoutD0;
        linearLayoutD0.setGravity(1);
        O(this.f7072r, "注册码", "已使用", new a());
        TextView textViewC = g4.d.c(this, 16, -1, "兑换注册码", 17);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#111111"), 5.0f)));
        textViewC.setOnClickListener(new b());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f));
        int iR = g4.h.r(12.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f7072r.addView(textViewC, layoutParams);
        e eVar = new e(this, 1);
        this.f7073s = eVar;
        this.f7072r.addView(eVar, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f7074t) {
            this.f7074t = false;
            this.f7073s.p(true, 0L);
        }
    }
}
