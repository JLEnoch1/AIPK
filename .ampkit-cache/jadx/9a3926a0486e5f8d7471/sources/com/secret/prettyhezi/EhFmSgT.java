package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.User.CfTs9fWO;
import e4.c;

/* JADX INFO: loaded from: classes.dex */
public class EhFmSgT extends EkHbSOqG {
    c N;
    e4.c O;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Cache.a f6259a;

        a(com.secret.prettyhezi.Cache.a aVar) {
            this.f6259a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6 = this.f6259a.pageIndex;
            EhFmSgT ehFmSgT = EhFmSgT.this;
            EM3E4sXX.a1(ehFmSgT.f6264s, i6, ehFmSgT.N.ts[i6 - 1]);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6261d;

        b(int i6) {
            this.f6261d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            if (MainApplication.f6868r.r() == null) {
                CfTs9fWO.T0("查看小说内容需要登录");
                return;
            }
            EhFmSgT ehFmSgT = EhFmSgT.this;
            c cVar = ehFmSgT.N;
            if (cVar != null) {
                long j6 = ehFmSgT.f6264s;
                int i6 = this.f6261d;
                EM3E4sXX.a1(j6, i6, cVar.ts[i6 - 1]);
            }
        }
    }

    static class c extends com.secret.prettyhezi.Server.j {
        public int am;
        public String[] ts;

        c() {
        }
    }

    class d extends com.secret.prettyhezi.Server.w {
        public c data;

        d() {
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void Y0() {
        e4.c cVar = new e4.c(this);
        this.O = cVar;
        cVar.setPadding(g4.h.r(8.0f), g4.h.r(10.0f), 0, 0);
        this.f6268w.addView(this.O, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void i1(String str) {
        int i6;
        d dVar = (d) f.d(str, d.class);
        if (dVar.code != 200) {
            x0(dVar);
            return;
        }
        this.N = dVar.data;
        com.secret.prettyhezi.Cache.a aVarGetLastItem = com.secret.prettyhezi.Cache.a.GetLastItem();
        if (aVarGetLastItem == null || aVarGetLastItem.id != this.f6264s || (i6 = aVarGetLastItem.pageIndex) <= 0 || i6 > this.N.ts.length) {
            c cVar = this.N;
            com.secret.prettyhezi.Cache.a.SetBook(cVar.id, cVar.na);
        } else {
            this.f6268w.postDelayed(new a(aVarGetLastItem), 2L);
        }
        z1();
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6271z.setSingleLine(false);
        this.f6271z.setTextSize(16.0f);
    }

    void z1() {
        super.w1(this.N);
        this.O.removeAllViews();
        int iR = (((o().x - g4.h.r(8.0f)) / ((o().x - g4.h.r(8.0f)) / (g4.h.r(92.0f) + g4.h.r(8.0f)))) - g4.h.r(8.0f)) - 1;
        for (int i6 = 1; i6 <= this.N.am; i6++) {
            TextView textViewB = g4.d.b(this, 14.0f, -16777216, String.format(t0(R.string.SectionFormat), Integer.valueOf(i6)));
            textViewB.setGravity(17);
            c.a aVar = new c.a(iR, g4.h.r(40.0f));
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = g4.h.r(8.0f);
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(12.0f);
            this.O.addView(textViewB, aVar);
            textViewB.setBackground(g4.h.d(g4.h.b(Color.parseColor("#aaaa00"), 6.0f), g4.h.b(Color.parseColor("#ffff00"), 6.0f)));
            textViewB.setOnClickListener(new b(i6));
        }
    }
}
