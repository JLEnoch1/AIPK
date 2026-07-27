package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.FCd0Bs2CH;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.secret.prettyhezi.Server.c0 f8011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Yclh4J3zF f8012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f8013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f8014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f8015q;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8016d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f8016d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            this.f8016d.O0(FCd0Bs2CH.class, d0.this.f8011m.uu);
        }
    }

    class b extends Yclh4J3zF.s {

        class a implements t.f {
            a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                d0.this.j().z(d0.this.f8011m, d0.this);
            }
        }

        b() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.t.g(d0.this.f8011m.id, d0.this.f8012n, new a());
        }
    }

    public d0(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
        this.f8012n = yclh4J3zF;
        setGravity(1);
        int iR = g4.h.r(160.0f);
        double d6 = ((double) i6) * 0.6d;
        int i7 = ((double) iR) > d6 ? (int) d6 : iR;
        this.f8013o = new RelativeLayout(yclh4J3zF);
        d dVar = new d(yclh4J3zF);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i7, i7);
        layoutParams.addRule(13, -1);
        layoutParams.topMargin = g4.h.r(20.0f);
        layoutParams.bottomMargin = g4.h.r(10.0f);
        this.f8013o.addView(dVar, layoutParams);
        addView(this.f8013o, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -16777216, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8014p = textViewC;
        addView(textViewC, new LinearLayout.LayoutParams(-2, g4.h.r(20.0f)));
        yclh4J3zF.X(this, Color.parseColor("#cccccc"), 0.5f, 10, 10, 10);
        TextView textViewC2 = g4.d.c(yclh4J3zF, 12, Color.parseColor("#888888"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8015q = textViewC2;
        addView(textViewC2, new LinearLayout.LayoutParams(-2, g4.h.r(40.0f)));
        this.f8158b = i7 + g4.h.r(100.0f);
        setBackground(g4.h.d(g4.h.c(-1, 5.0f, Color.parseColor("#cccccc"), 0.5f), g4.h.c(-256, 5.0f, Color.parseColor("#cccccc"), 0.5f)));
        setOnClickListener(new a(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        com.secret.prettyhezi.Server.c0 c0Var = (com.secret.prettyhezi.Server.c0) nVar;
        this.f8011m = c0Var;
        this.f8014p.setText(c0Var.nk);
        this.f8015q.setText(this.f8011m.tj.box + this.f8012n.t0(R.string.Boxes));
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8013o;
    }

    @Override // com.secret.prettyhezi.View.u
    public void k() {
        this.f8012n.C(this.f8012n.t0(R.string.UnfollowUser) + "：" + this.f8011m.nk + "?", new b(), true);
    }
}
