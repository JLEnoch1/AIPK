package com.netease.nimlib.session;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16716a = false;

    public final k a(com.netease.nimlib.v2.i.a.a aVar) {
        if (com.netease.nimlib.search.b.g().a() && !this.f16716a) {
            this.f16716a = com.netease.nimlib.search.a.a.a(aVar);
        }
        return this;
    }

    public final void a() {
        if (com.netease.nimlib.search.b.g().a()) {
            boolean z = this.f16716a;
            this.f16716a = false;
            if (z) {
                com.netease.nimlib.search.b.g().c();
            }
        }
    }
}
