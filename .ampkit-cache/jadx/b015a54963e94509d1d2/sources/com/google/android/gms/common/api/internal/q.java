package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes3.dex */
final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f10414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f10415b;

    q(t tVar, int i) {
        this.f10415b = tVar;
        this.f10414a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10415b.k(this.f10414a);
    }
}
