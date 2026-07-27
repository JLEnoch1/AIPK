package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class i0 extends com.secret.prettyhezi.View.t {
    public i0(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, g0.class);
        this.f8150w = false;
        this.f8134g = g4.h.r(2.0f);
        d();
        g("loot/record/all/json?page=999");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public h0 l(Yclh4J3zF yclh4J3zF, g0 g0Var, int i6) {
        return new h0(yclh4J3zF);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }
}
