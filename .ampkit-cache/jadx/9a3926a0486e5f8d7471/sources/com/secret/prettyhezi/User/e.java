package com.secret.prettyhezi.User;

import android.view.View;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
class e extends com.secret.prettyhezi.controls.PullToRefresh.h {

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            e.this.X();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            d dVar = (d) com.secret.prettyhezi.f.d(str, d.class);
            if (dVar.code != 200) {
                f(dVar.err);
                return;
            }
            DGrteWQ.f7658v = null;
            a0 a0VarR = MainApplication.f6868r.r();
            b[] bVarArr = dVar.data;
            if (bVarArr != null && bVarArr.length > 0) {
                for (b bVar : bVarArr) {
                    bVar.isMe = bVar.cert_id == a0VarR.token.cert;
                    if (bVar.bind) {
                        DGrteWQ.f7658v = bVar;
                    }
                }
                ((DGrteWQ) e.this.getContext()).W0();
            }
            e.this.h0(dVar.data, false);
        }
    }

    public e(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "user/cert/json", true, new a((Yclh4J3zF) getContext()));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public c Y(View view, b bVar) {
        c cVar = (view == null || !(view instanceof c)) ? new c((Yclh4J3zF) getContext()) : (c) view;
        cVar.b(bVar);
        return cVar;
    }
}
