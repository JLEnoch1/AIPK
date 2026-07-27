package com.vivo.push.d;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.i f19056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d f19057c;

    e(d dVar, String str, com.vivo.push.b.i iVar) {
        this.f19057c = dVar;
        this.f19055a = str;
        this.f19056b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!TextUtils.isEmpty(this.f19055a)) {
            d dVar = this.f19057c;
            ((z) dVar).f19081b.onReceiveRegId(((com.vivo.push.l) dVar).f19104a, this.f19055a);
        }
        d dVar2 = this.f19057c;
        ((z) dVar2).f19081b.onBind(((com.vivo.push.l) dVar2).f19104a, this.f19056b.h(), this.f19056b.d());
    }
}
