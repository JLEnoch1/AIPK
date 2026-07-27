package com.secret.AD;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Yclh4J3zF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.secret.AD.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f6032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    View f6033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f6034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6035i;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            d.this.setVisibility(8);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f6020b == g4.h.j() && d.this.getVisibility() == 0) {
                d dVar = d.this;
                int i6 = dVar.f6034h + 1;
                dVar.f6034h = i6;
                if (i6 == dVar.f6032f.size()) {
                    d.this.f6034h = 0;
                }
                d dVar2 = d.this;
                dVar2.c((g.a) dVar2.f6032f.get(dVar2.f6034h));
            }
            d dVar3 = d.this;
            if (dVar3.f6023e) {
                return;
            }
            dVar3.h();
        }
    }

    public d(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF);
        this.f6033g = null;
        this.f6034h = 0;
        this.f6035i = 5000;
        ArrayList arrayListA = c.a(i6);
        this.f6032f = arrayListA;
        if (arrayListA.size() == 0) {
            setVisibility(8);
            return;
        }
        TextView textViewC = g4.d.c(yclh4J3zF, 16, -1, "X", 17);
        this.f6033g = textViewC;
        textViewC.setBackground(g4.h.b(-12303292, 12.0f));
        this.f6033g.setOnClickListener(new a());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(24.0f));
        layoutParams.addRule(11, -1);
        layoutParams.addRule(10, -1);
        addView(this.f6033g, layoutParams);
        int iRandom = (int) (Math.random() * ((double) this.f6032f.size()));
        this.f6034h = iRandom;
        c((g.a) this.f6032f.get(iRandom));
        if (this.f6032f.size() > 1) {
            h();
        }
    }

    @Override // com.secret.AD.a
    public RelativeLayout.LayoutParams a() {
        return new RelativeLayout.LayoutParams(-1, f());
    }

    public int f() {
        g.a aVar = this.f6021c;
        if (aVar == null) {
            return 1;
        }
        if (aVar.width <= 0) {
            return g4.h.r(aVar.height);
        }
        int i6 = g4.h.j().o().x;
        g.a aVar2 = this.f6021c;
        return (i6 * aVar2.height) / aVar2.width;
    }

    public void g() {
        View view = this.f6033g;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    void h() {
        postDelayed(new b(), this.f6035i);
    }
}
