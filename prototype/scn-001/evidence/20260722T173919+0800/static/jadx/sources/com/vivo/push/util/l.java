package com.vivo.push.util;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f19158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k f19159b;

    l(k kVar, List list) {
        this.f19159b = kVar;
        this.f19158a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f19159b.f19156b != null) {
            w.b().a("com.vivo.push.notify_key", this.f19159b.f19157c);
            NotifyAdapterUtil.pushNotification(this.f19159b.f19155a, this.f19158a, this.f19159b.f19156b, this.f19159b.f19157c, this.f19159b.e, this.f19159b.f);
        }
    }
}
