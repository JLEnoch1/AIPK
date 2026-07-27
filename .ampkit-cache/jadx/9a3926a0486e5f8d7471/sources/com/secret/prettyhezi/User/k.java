package com.secret.prettyhezi.User;

import android.view.View;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;

/* JADX INFO: loaded from: classes.dex */
class k extends com.secret.prettyhezi.controls.PullToRefresh.h {

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void f(String str) {
            super.f(str);
            k.this.X();
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            j jVar = (j) com.secret.prettyhezi.f.d(str, j.class);
            if (jVar.code == 200) {
                k.this.h0(jVar.data, false);
            } else {
                f(jVar.err);
            }
        }
    }

    public k(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8383y.setDividerHeight(g4.h.r(0.5f));
        this.f8383y.setBackgroundColor(-1);
        W();
        V("暂时没有经验值变动信息");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public void b0(int i6) {
        com.secret.prettyhezi.j.o(v.f7323a + "user/exp/record/json", true, new a((Yclh4J3zF) getContext()));
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    public boolean d0() {
        return true;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.h
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public i Y(View view, h hVar) {
        i iVar = (view == null || !(view instanceof i)) ? new i((Yclh4J3zF) getContext()) : (i) view;
        iVar.b(hVar);
        return iVar;
    }
}
