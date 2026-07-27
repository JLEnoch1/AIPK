package com.secret.prettyhezi.Game;

import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
class l0 extends com.secret.prettyhezi.View.t {
    boolean Q;

    public l0(Yclh4J3zF yclh4J3zF, boolean z5) {
        super(yclh4J3zF, h.class);
        this.Q = z5;
        this.f8150w = false;
        this.f8134g = g4.h.r(4.0f);
        d();
        g(z5 ? "demo/record/integral/json?page=999" : "record/integral/json?page=999");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.secret.prettyhezi.View.t
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public i l(Yclh4J3zF yclh4J3zF, h hVar, int i6) {
        return new i(yclh4J3zF, this.Q);
    }

    @Override // com.secret.prettyhezi.View.t
    protected int a() {
        return 1;
    }
}
