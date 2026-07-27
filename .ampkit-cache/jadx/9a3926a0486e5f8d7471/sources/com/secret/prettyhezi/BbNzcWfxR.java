package com.secret.prettyhezi;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.c0;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class BbNzcWfxR extends EkHbSOqG {
    static HashSet T = new HashSet();
    com.secret.prettyhezi.a N;
    RelativeLayout O;
    com.secret.prettyhezi.View.c P;
    c0 Q;
    TextView R;
    boolean S = false;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
        }
    }

    public static class b extends com.secret.prettyhezi.Server.w {
        public a data;

        public static class a implements Serializable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public String f6123p;
            public boolean st;
        }
    }

    public static void z1(Yclh4J3zF yclh4J3zF) {
        for (int size = Yclh4J3zF.f8217n.size() - 1; size >= 0; size--) {
            Activity activity = (Activity) Yclh4J3zF.f8217n.get(size);
            if (activity != yclh4J3zF && (activity instanceof BbNzcWfxR)) {
                ((BbNzcWfxR) activity).P.f();
            }
        }
    }

    public void A1() {
        if (T.contains(new Long(this.f6264s))) {
            return;
        }
        j.o(com.secret.prettyhezi.Server.v.f7323a + "audio/try/json?id=" + this.f6264s, true, new a(this));
        T.add(new Long(this.f6264s));
    }

    void B1() {
        super.w1(this.N);
        this.Q.a(this.N.uc);
        this.R.setText(g4.h.I(this.N.dur));
        this.P.b(this.N.f8325p, this.S);
        C1();
    }

    void C1() {
        if (this.S) {
            u1();
        } else {
            m1();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void Y0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.O = relativeLayout;
        relativeLayout.setBackgroundColor(-16777216);
        this.f6268w.addView(this.O, new LinearLayout.LayoutParams(-1, g4.h.r(200.0f)));
        this.Q = new c0(this, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10, -1);
        this.O.addView(this.Q, layoutParams);
        TextView textViewC = g4.d.c(this, 12, -1, "0", 16);
        this.R = textViewC;
        textViewC.setBackgroundColor(Color.parseColor("#55000000"));
        this.R.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(21, -1);
        layoutParams2.addRule(10, -1);
        this.O.addView(this.R, layoutParams2);
        com.secret.prettyhezi.View.c cVar = new com.secret.prettyhezi.View.c(this, this.f6264s);
        this.P = cVar;
        this.O.addView(cVar, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void i1(String str) {
        com.secret.prettyhezi.b bVar = (com.secret.prettyhezi.b) f.d(str, com.secret.prettyhezi.b.class);
        if (bVar.code != 200) {
            x0(bVar);
            return;
        }
        this.N = bVar.data.vv;
        this.S = !r3.st;
        B1();
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void l1(String str) {
        b bVar = (b) f.d(str, b.class);
        if (bVar.code != 200) {
            t.d(this, bVar.err);
            return;
        }
        if (bVar.data.st) {
            y1();
            this.N.f8325p = bVar.data.f6123p;
            this.S = false;
            B1();
            this.P.g();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (T == null) {
            T = new HashSet();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.P.h();
    }
}
