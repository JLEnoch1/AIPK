package com.secret.prettyhezi.message;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.y;

/* JADX INFO: loaded from: classes.dex */
public class b extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f8736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    y f8737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.secret.prettyhezi.message.a f8738e;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8739d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f8739d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            Yclh4J3zF yclh4J3zF = this.f8739d;
            com.secret.prettyhezi.message.a aVar = b.this.f8738e;
            LN8s2nY.T0(yclh4J3zF, 5, aVar.id, -1L, aVar.name);
        }
    }

    public b(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8735b = yclh4J3zF;
        setOrientation(1);
        setBackground(g4.h.d(g4.h.b(-1, 4.0f), g4.h.b(Color.parseColor("#cccccc"), 4.0f)));
        setPadding(g4.h.r(8.0f), g4.h.r(10.0f), g4.h.r(8.0f), g4.h.r(10.0f));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, g4.h.r(6.0f), 0, g4.h.r(6.0f));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA = g4.d.a(yclh4J3zF, 14.0f, -16777216);
        this.f8736c = textViewA;
        linearLayout.addView(textViewA, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f8737d = new y(yclh4J3zF);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(20.0f));
        layoutParams.leftMargin = g4.h.r(4.0f);
        linearLayout.addView(this.f8737d, layoutParams);
        setOnClickListener(new a(yclh4J3zF));
    }

    public void a(com.secret.prettyhezi.message.a aVar) {
        this.f8738e = aVar;
        this.f8736c.setText(aVar.name);
        this.f8737d.b(aVar.msgs);
    }
}
