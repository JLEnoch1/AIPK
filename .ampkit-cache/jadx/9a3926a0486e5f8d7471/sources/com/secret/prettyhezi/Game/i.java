package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class i extends com.secret.prettyhezi.View.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TextView f6682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f6683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f6684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f6685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f6686q;

    public i(Yclh4J3zF yclh4J3zF, boolean z5) {
        super(yclh4J3zF, 0);
        this.f6686q = z5;
        this.f8158b = g4.h.r(60.0f);
        setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(30.0f)));
        TextView textViewA = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f6682m = textViewA;
        linearLayout.addView(textViewA, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewA2 = g4.d.a(yclh4J3zF, 16.0f, -16777216);
        this.f6684o = textViewA2;
        linearLayout.addView(textViewA2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textViewA3 = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        this.f6683n = textViewA3;
        linearLayout2.addView(textViewA3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewA4 = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#888888"));
        this.f6685p = textViewA4;
        linearLayout2.addView(textViewA4, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(20.0f));
        layoutParams.bottomMargin = g4.h.r(10.0f);
        addView(linearLayout2, layoutParams);
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        TextView textView;
        String strGetType;
        TextView textView2;
        StringBuilder sb;
        String str;
        h hVar = (h) nVar;
        if (this.f6686q && hVar.f6670t == 1) {
            textView = this.f6682m;
            strGetType = "系统赠送";
        } else {
            textView = this.f6682m;
            strGetType = hVar.GetType();
        }
        textView.setText(strGetType);
        this.f6683n.setText(g4.h.v(hVar.created_at));
        this.f6685p.setText("余额 " + g4.h.F(hVar.overvalue));
        if (hVar.isAdd()) {
            this.f6684o.setTextColor(Color.parseColor("#ff0000"));
            textView2 = this.f6684o;
            sb = new StringBuilder();
            str = k5.d.ANY_NON_NULL_MARKER;
        } else {
            this.f6684o.setTextColor(-16711936);
            textView2 = this.f6684o;
            sb = new StringBuilder();
            str = "-";
        }
        sb.append(str);
        sb.append(g4.h.F(hVar.value));
        textView2.setText(sb.toString());
    }
}
