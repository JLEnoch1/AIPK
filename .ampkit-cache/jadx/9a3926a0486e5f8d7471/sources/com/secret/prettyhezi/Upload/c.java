package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
class c extends com.secret.prettyhezi.controls.PullToRefresh.h {

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            c.this.X();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            e eVar = (e) com.secret.prettyhezi.f.d(str, e.class);
            if (eVar.code == 200) {
                c.this.h0(eVar.data, false);
            } else {
                f(eVar.err);
            }
        }
    }

    public c(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -16777216, abc.ams("s9"), 17);
        textViewC.setBackgroundColor(Color.parseColor("#cccccc"));
        textViewC.setPadding(0, g4.h.r(10.0f), 0, g4.h.r(10.0f));
        U(textViewC);
        V(abc.ams("s8"));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "report/audit/income/json", true, new a((Yclh4J3zF) getContext()));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public d Y(View view, b bVar) {
        d dVar = (view == null || !(view instanceof d)) ? new d((Yclh4J3zF) getContext()) : (d) view;
        dVar.b(bVar);
        return dVar;
    }
}
