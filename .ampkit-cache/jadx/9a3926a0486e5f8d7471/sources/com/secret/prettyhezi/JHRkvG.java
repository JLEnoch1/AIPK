package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.t;
import com.secret.prettyhezi.View.c0;
import com.secret.prettyhezi.View.y;
import com.secret.prettyhezi.controls.z;
import java.io.Serializable;
import java.util.HashSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class JHRkvG extends EkHbSOqG {
    static HashSet S = new HashSet();
    com.secret.prettyhezi.Server.t N;
    RelativeLayout O;
    com.secret.prettyhezi.View.y Q;
    com.secret.prettyhezi.controls.a P = null;
    boolean R = false;

    class a implements y.d {
        a() {
        }

        @Override // com.secret.prettyhezi.View.y.d
        public void a(int i6, boolean z5) {
            if (z5) {
                JHRkvG.this.k1();
                return;
            }
            JHRkvG jHRkvG = JHRkvG.this;
            int i7 = jHRkvG.f6263r;
            long j6 = jHRkvG.f6264s;
            String[] strArrImages = jHRkvG.N.images();
            JHRkvG jHRkvG2 = JHRkvG.this;
            HjGjS6Q.T0(jHRkvG, i7, j6, strArrImages, i6, jHRkvG2.R ? jHRkvG2.e1() : null);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z f6830d;

        b(z zVar) {
            this.f6830d = zVar;
        }

        @Override // g4.e
        protected void a(View view) {
            JHRkvG.this.Q.T();
            JHRkvG.this.O.setLayoutParams(new LinearLayout.LayoutParams(-1, JHRkvG.this.Q.getViewHeight()));
            this.f6830d.a(JHRkvG.this.Q.U ? R.drawable.collapse_icn : R.drawable.expand_icn);
        }
    }

    public static class c extends com.secret.prettyhezi.Server.w {
        public a data;

        public static class a implements Serializable {
            public boolean st;
            public t.a[] ts;
        }
    }

    void A1() {
        super.w1(this.N);
        com.secret.prettyhezi.controls.a aVar = this.P;
        if (aVar != null) {
            aVar.a();
        }
        this.O.removeAllViews();
        if (this.f6263r != 1) {
            c0 c0Var = new c0(this, this.N.uc);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12, -1);
            layoutParams.bottomMargin = g4.h.r(10.0f);
            layoutParams.leftMargin = g4.h.r(6.0f);
            c0Var.setScaleX(1.1f);
            c0Var.setScaleY(1.1f);
            this.O.addView(c0Var, layoutParams);
            if (this.R) {
                u1();
            } else {
                m1();
            }
        }
        t.a[] aVarArr = this.N.ts;
        if (aVarArr == null || aVarArr.length == 0) {
            q("数据不存在");
            return;
        }
        if (!z1()) {
            this.O.setLayoutParams(new LinearLayout.LayoutParams(-1, c1()));
            com.secret.prettyhezi.controls.a aVar2 = new com.secret.prettyhezi.controls.a(this, this.f6263r, this.f6264s, this.N.images(), this.R ? e1() : null);
            this.P = aVar2;
            this.O.addView(aVar2, 0, new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        this.Q = new com.secret.prettyhezi.View.y(this, this.N.ts, this.f6267v.getHeight(), new a());
        this.O.setLayoutParams(new LinearLayout.LayoutParams(-1, this.Q.getViewHeight()));
        this.O.addView(this.Q, 0, new RelativeLayout.LayoutParams(-1, -1));
        TextView textViewC = g4.d.c(this, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET + this.N.ts.length, 17);
        textViewC.setBackground(Yclh4J3zF.h0(Color.parseColor("#8c000000"), 12.5f, Color.parseColor("#8cffffff"), 0.5f));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(20.0f));
        layoutParams2.addRule(11, -1);
        layoutParams2.topMargin = g4.h.r(10.0f);
        layoutParams2.rightMargin = g4.h.r(6.0f);
        this.O.addView(textViewC, layoutParams2);
        if (this.Q.T) {
            z zVar = new z(this, R.drawable.expand_icn);
            com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(zVar, 36, 36);
            uVarA.setBackground(g4.h.d(Yclh4J3zF.h0(Color.parseColor("#80ffffff"), 5.0f, -16777216, 1.0f), Yclh4J3zF.h0(Color.parseColor("#30ffffff"), 5.0f, -16777216, 1.0f)));
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
            layoutParams3.addRule(11, -1);
            layoutParams3.addRule(12, -1);
            layoutParams3.bottomMargin = g4.h.r(10.0f);
            layoutParams3.rightMargin = g4.h.r(6.0f);
            this.O.addView(uVarA, layoutParams3);
            uVarA.setOnClickListener(new b(zVar));
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void Y0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.O = relativeLayout;
        this.f6268w.addView(relativeLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    String f1() {
        return "查看全部" + this.N.am + "张";
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void i1(String str) {
        com.secret.prettyhezi.Server.t tVarDetail;
        if (this.f6263r == 1) {
            l lVar = (l) f.d(str, l.class);
            if (lVar.code != 200) {
                x0(lVar);
                return;
            }
            tVarDetail = lVar.data;
        } else {
            m mVar = (m) f.d(str, m.class);
            if (mVar.code != 200) {
                x0(mVar);
                return;
            } else {
                this.R = !mVar.data.st;
                tVarDetail = mVar.detail();
            }
        }
        this.N = tVarDetail;
        A1();
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void l1(String str) {
        c cVar = (c) f.d(str, c.class);
        if (cVar.code != 200) {
            t.d(this, cVar.err);
            return;
        }
        if (cVar.data.st) {
            y1();
            this.N.ts = cVar.data.ts;
            this.R = false;
            A1();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (S == null) {
            S = new HashSet();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.P != null) {
            this.O.removeAllViews();
            this.P.a();
            this.P = null;
        }
    }

    boolean z1() {
        t.a[] aVarArr = this.N.ts;
        String str = aVarArr.length > 0 ? aVarArr[0].f7322m : null;
        return (str == null || str.isEmpty()) ? false : true;
    }
}
