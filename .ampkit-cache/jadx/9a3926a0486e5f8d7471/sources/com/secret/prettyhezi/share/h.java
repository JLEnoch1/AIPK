package com.secret.prettyhezi.share;

import android.view.View;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
class h extends com.secret.prettyhezi.controls.PullToRefresh.h {

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            h.this.X();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            g gVar = (g) com.secret.prettyhezi.f.d(str, g.class);
            if (gVar.code == 200) {
                h.this.h0(gVar.data, false);
            } else {
                f(gVar.err);
            }
        }
    }

    public h(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
        W();
        V("暂时没有积分变动信息");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "user/integral/record/json", true, new a((Yclh4J3zF) getContext()));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public f Y(View view, e eVar) {
        f fVar = (view == null || !(view instanceof f)) ? new f((Yclh4J3zF) getContext()) : (f) view;
        fVar.b(eVar);
        return fVar;
    }
}
