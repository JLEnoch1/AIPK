package com.vivo.push.d;

import com.vivo.push.model.UnvarnishedMessage;

/* JADX INFO: loaded from: classes5.dex */
final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ UnvarnishedMessage f19068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f19069b;

    q(p pVar, UnvarnishedMessage unvarnishedMessage) {
        this.f19069b = pVar;
        this.f19068a = unvarnishedMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f19069b;
        ((z) pVar).f19081b.onTransmissionMessage(((com.vivo.push.l) pVar).f19104a, this.f19068a);
    }
}
