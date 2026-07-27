package com.vivo.push.d;

import com.vivo.push.model.UPSNotificationMessage;

/* JADX INFO: loaded from: classes5.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f19077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f19078b;

    w(u uVar, UPSNotificationMessage uPSNotificationMessage) {
        this.f19078b = uVar;
        this.f19077a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f19078b;
        ((z) uVar).f19081b.onNotificationMessageClicked(((com.vivo.push.l) uVar).f19104a, this.f19077a);
    }
}
