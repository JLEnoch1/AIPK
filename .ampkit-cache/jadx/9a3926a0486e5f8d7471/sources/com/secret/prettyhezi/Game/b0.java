package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class b0 extends com.secret.prettyhezi.View.t {
    public b0(Yclh4J3zF yclh4J3zF, long j6) {
        super(yclh4J3zF, c0.class);
        this.f8150w = false;
        this.f8134g = g4.h.r(2.0f);
        d();
        g("loot/list/json?ltyid=" + j6 + "&page=999");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public a0 l(Yclh4J3zF yclh4J3zF, c0 c0Var, int i6) {
        return new a0(yclh4J3zF);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }
}
