package com.vivo.push;

/* JADX INFO: loaded from: classes5.dex */
final class i implements IPushActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f19098a;

    i(e eVar) {
        this.f19098a = eVar;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            this.f19098a.k = null;
            this.f19098a.j.b("APP_TOKEN");
        } else {
            this.f19098a.k = "";
            this.f19098a.j.a("APP_TOKEN", "");
            this.f19098a.m();
            this.f19098a.j.b("APP_TAGS");
        }
    }
}
