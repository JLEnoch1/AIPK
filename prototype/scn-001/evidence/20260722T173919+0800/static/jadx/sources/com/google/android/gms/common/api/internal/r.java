package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes3.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f10419a;

    r(s sVar) {
        this.f10419a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f10419a.f10423a;
        tVar.f10425b.a(tVar.f10425b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
