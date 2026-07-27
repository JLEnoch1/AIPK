package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.EkHbSOqG;
import com.secret.prettyhezi.Upload.p;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class h extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    p f7604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f7605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f7606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f7607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f7608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f7609r;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7610d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f7610d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            Class clsA1 = EkHbSOqG.a1(h.this.f7604m.f7620t);
            Yclh4J3zF yclh4J3zF = this.f7610d;
            p pVar = h.this.f7604m;
            yclh4J3zF.P0(clsA1, pVar.id, pVar.f7620t);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7612d;

        b(Yclh4J3zF yclh4J3zF) {
            this.f7612d = yclh4J3zF;
        }

        @Override // g4.e
        protected void a(View view) {
            p pVar = h.this.f7604m;
            if (pVar.st == -6) {
                p.a aVar = pVar.rp;
                String str = HttpUrl.FRAGMENT_ENCODE_SET;
                String str2 = aVar == null ? HttpUrl.FRAGMENT_ENCODE_SET : aVar.la;
                if (str2 != null) {
                    str = str2;
                }
                Yclh4J3zF yclh4J3zF = this.f7612d;
                if (yclh4J3zF instanceof WThecgSfT) {
                    ((WThecgSfT) yclh4J3zF).f7520w = true;
                }
                V7WyqI.T0(yclh4J3zF, str, pVar.f7620t, pVar.id);
            }
        }
    }

    public h(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setBackground(g4.h.f(-1, Color.parseColor("#f0f0f0")));
        setPadding(g4.h.r(12.0f), g4.h.r(4.0f), g4.h.r(12.0f), g4.h.r(4.0f));
        TextView textViewA = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f7605n = textViewA;
        addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, g4.h.r(4.0f), 0, 0);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA2 = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#555555"));
        this.f7607p = textViewA2;
        linearLayout.addView(textViewA2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 13, -1, "查看内容", 17);
        this.f7609r = textViewC;
        textViewC.setBackground(g4.h.b(-16777216, 5.0f));
        this.f7609r.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = g4.h.r(12.0f);
        linearLayout.addView(this.f7609r, layoutParams);
        this.f7609r.setOnClickListener(new a(yclh4J3zF));
        TextView textViewA3 = g4.d.a(yclh4J3zF, 13.0f, -1);
        this.f7606o = textViewA3;
        textViewA3.setGravity(17);
        this.f7606o.setBackground(g4.h.b(-16777216, 5.0f));
        this.f7606o.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.f7606o.setMinWidth(g4.h.r(120.0f));
        linearLayout.addView(this.f7606o, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewA4 = g4.d.a(yclh4J3zF, 12.0f, -65536);
        this.f7608q = textViewA4;
        textViewA4.setPadding(0, g4.h.r(4.0f), 0, g4.h.r(4.0f));
        addView(this.f7608q, new LinearLayout.LayoutParams(-1, -2));
        this.f7606o.setOnClickListener(new b(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        TextView textView;
        int i6;
        String str;
        p pVar = (p) nVar;
        this.f7604m = pVar;
        this.f7605n.setText(pVar.na);
        this.f7606o.setText(this.f7604m.Status());
        TextView textView2 = this.f7609r;
        int i7 = this.f7604m.st;
        textView2.setVisibility((i7 == -6 || i7 == -8) ? 0 : 4);
        int i8 = this.f7604m.st;
        if (i8 == 0) {
            textView = this.f7606o;
            i6 = -16777216;
        } else if (i8 == -2 || i8 == -3) {
            textView = this.f7606o;
            i6 = -7829368;
        } else {
            textView = this.f7606o;
            i6 = -65536;
        }
        textView.setBackground(g4.h.b(i6, 5.0f));
        this.f7607p.setText(g4.h.v(this.f7604m.ct));
        p.a aVar = this.f7604m.rp;
        if (aVar == null || (str = aVar.la) == null || str.isEmpty()) {
            this.f7608q.setVisibility(8);
            return;
        }
        this.f7608q.setVisibility(0);
        this.f7608q.setText("被举报：" + this.f7604m.rp.la);
    }
}
