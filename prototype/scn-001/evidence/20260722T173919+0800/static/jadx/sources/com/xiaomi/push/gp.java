package com.xiaomi.push;

import com.xiaomi.push.al;

/* JADX INFO: loaded from: classes5.dex */
final class gp extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f19539a;

    gp(Runnable runnable) {
        this.f19539a = runnable;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        this.f19539a.run();
    }
}
