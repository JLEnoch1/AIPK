package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.h;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class h extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RelativeLayout f8057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.secret.prettyhezi.controls.r f8058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f8059p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c0 f8060q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f8061r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f8062s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f8063t;

    class a implements h.b {
        a() {
        }

        @Override // com.secret.prettyhezi.controls.h.b
        public void a(int i6, String str, String str2, String str3) {
            com.secret.prettyhezi.Server.l lVar;
            com.secret.prettyhezi.Server.h hVar = h.this.f8066m;
            if (hVar == null || (lVar = hVar.co) == null || !lVar.f7319p.equals(str)) {
                return;
            }
            com.secret.prettyhezi.controls.r rVar = h.this.f8058o;
            com.secret.prettyhezi.Server.h hVar2 = h.this.f8066m;
            rVar.f(i6, hVar2.f7303t, hVar2.id, str2, str3);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            h.this.p();
        }
    }

    public h(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f8057n = relativeLayout;
        addView(relativeLayout, new LinearLayout.LayoutParams(i6, 100));
        com.secret.prettyhezi.controls.r rVar = new com.secret.prettyhezi.controls.r(yclh4J3zF, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f8058o = rVar;
        rVar.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f8057n.addView(this.f8058o, new RelativeLayout.LayoutParams(-1, -1));
        this.f8058o.a(new a());
        this.f8059p = new com.secret.prettyhezi.controls.z((Yclh4J3zF) getContext(), R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams.addRule(13, -1);
        this.f8057n.addView(this.f8059p, layoutParams);
        x xVar = new x(yclh4J3zF, 0);
        this.f8063t = xVar;
        xVar.setId(999);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
        layoutParams2.addRule(10, -1);
        this.f8057n.addView(this.f8063t, layoutParams2);
        this.f8060q = new c0(yclh4J3zF, 0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
        layoutParams3.addRule(10, -1);
        layoutParams3.addRule(1, this.f8063t.getId());
        layoutParams3.leftMargin = g4.h.r(6.0f);
        this.f8057n.addView(this.f8060q, layoutParams3);
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8061r = textViewC;
        textViewC.setBackgroundColor(Color.parseColor("#55000000"));
        this.f8061r.setPadding(g4.h.r(4.0f), 0, g4.h.r(4.0f), 0);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, g4.h.r(18.0f));
        layoutParams4.addRule(21, -1);
        layoutParams4.addRule(10, -1);
        this.f8057n.addView(this.f8061r, layoutParams4);
        TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, -1, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f8062s = textViewB;
        textViewB.setBackgroundColor(Color.parseColor("#55000000"));
        this.f8062s.setPadding(g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(4.0f));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12, -1);
        this.f8057n.addView(this.f8062s, layoutParams5);
        this.f8062s.setMaxLines(2);
        this.f8057n.setOnClickListener(new b());
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        this.f8066m = (com.secret.prettyhezi.Server.h) nVar;
        this.f8058o.setBackgroundColor(Color.parseColor("#cccccc"));
        com.secret.prettyhezi.Server.l lVar = this.f8066m.co;
        this.f8058o.b(lVar.f7319p);
        this.f8158b = (lVar.f7318h * this.f8160d) / lVar.f7320w;
        this.f8057n.setLayoutParams(new LinearLayout.LayoutParams(this.f8160d, this.f8158b));
        if (com.secret.prettyhezi.g.c(this.f8066m.f7303t)) {
            this.f8061r.setText(HttpUrl.FRAGMENT_ENCODE_SET + this.f8066m.am);
            this.f8059p.setVisibility(8);
        } else {
            this.f8061r.setText(g4.h.I(this.f8066m.dur));
            this.f8059p.setVisibility(0);
        }
        if (com.secret.prettyhezi.g.d(this.f8066m.f7303t)) {
            this.f8060q.a(this.f8066m.uc);
            this.f8060q.setVisibility(0);
            if (this.f8066m.ut == 100) {
                View viewC = c();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewC.getLayoutParams();
                layoutParams.removeRule(11);
                viewC.setLayoutParams(layoutParams);
            }
        } else {
            this.f8060q.setVisibility(8);
        }
        String str = this.f8066m.na;
        if (str == null || str.isEmpty()) {
            this.f8062s.setVisibility(8);
        } else {
            this.f8062s.setVisibility(0);
            this.f8062s.setText(this.f8066m.na);
        }
        this.f8063t.a(this.f8066m.fc);
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8057n;
    }

    @Override // com.secret.prettyhezi.View.u
    public View i() {
        return this.f8159c ? e() : c();
    }
}
