package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class l extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RelativeLayout f8070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c0 f8071o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f8072p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f8073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x f8074r;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            l.this.p();
        }
    }

    public l(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, 0);
        this.f8071o = null;
        int i7 = i6 == 7 ? 88 : 55;
        this.f8070n = new RelativeLayout(yclh4J3zF);
        setBackground(null);
        setPadding(g4.h.r(6.0f), g4.h.r(1.0f), g4.h.r(6.0f), g4.h.r(1.0f));
        this.f8070n.setBackground(g4.h.c(-1, 4.0f, -16777216, 1.0f));
        addView(this.f8070n, new LinearLayout.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        relativeLayout.setBackgroundColor(Color.parseColor("#888888"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(i7), -1);
        layoutParams.addRule(11, -1);
        this.f8070n.addView(relativeLayout, layoutParams);
        relativeLayout.setPadding(0, g4.h.r(2.0f), 0, g4.h.r(2.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8072p = textViewC;
        textViewC.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        relativeLayout.addView(this.f8072p, new RelativeLayout.LayoutParams(-2, -2));
        this.f8074r = new x(yclh4J3zF, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
        layoutParams2.addRule(12, -1);
        relativeLayout.addView(this.f8074r, layoutParams2);
        this.f8074r.setBackgroundColor(0);
        if (i6 == 7) {
            c0 c0Var = new c0(yclh4J3zF, 0);
            this.f8071o = c0Var;
            c0Var.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), 0, g4.h.r(2.0f));
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
            layoutParams3.addRule(12, -1);
            layoutParams3.leftMargin = g4.h.r(44.0f);
            relativeLayout.addView(this.f8071o, layoutParams3);
            this.f8071o.setBackgroundColor(0);
        }
        this.f8073q = g4.d.c(yclh4J3zF, 14, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.rightMargin = g4.h.r(i7 + 2);
        layoutParams4.leftMargin = g4.h.r(4.0f);
        this.f8070n.addView(this.f8073q, layoutParams4);
        this.f8073q.setMaxLines(2);
        this.f8070n.setOnClickListener(new a());
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        this.f8158b = g4.h.r(50.0f);
        com.secret.prettyhezi.Server.h hVar = (com.secret.prettyhezi.Server.h) nVar;
        this.f8066m = hVar;
        this.f8072p.setText(hVar.f7303t == 7 ? g4.h.I(hVar.dur) : String.format("共%d节", Integer.valueOf(hVar.am)));
        c0 c0Var = this.f8071o;
        if (c0Var != null) {
            c0Var.a(this.f8066m.uc);
            if (this.f8066m.ut == 100) {
                View viewC = c();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                layoutParams.removeRule(11);
                viewC.setLayoutParams(layoutParams);
            }
        }
        String str = this.f8066m.na;
        if (str == null || str.isEmpty()) {
            this.f8073q.setVisibility(8);
        } else {
            this.f8073q.setVisibility(0);
            this.f8073q.setText(this.f8066m.na);
        }
        this.f8074r.a(this.f8066m.fc);
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8070n;
    }

    @Override // com.secret.prettyhezi.View.u
    public View i() {
        return this.f8159c ? new View(getContext()) : c();
    }
}
