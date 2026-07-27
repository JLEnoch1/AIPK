package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class t extends com.secret.prettyhezi.View.t {
    public t(Yclh4J3zF yclh4J3zF, boolean z5) {
        super(yclh4J3zF, r.class);
        this.f8150w = false;
        this.f8134g = g4.h.r(2.0f);
        d();
        g(z5 ? "demo/order/record/json?page=999" : "order/record/json?page=999");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public s l(Yclh4J3zF yclh4J3zF, r rVar, int i6) {
        return new s(yclh4J3zF);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }
}
