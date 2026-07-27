package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.a;

/* JADX INFO: loaded from: classes3.dex */
final class o implements a.InterfaceC0445a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f10411a;

    o(c cVar) {
        this.f10411a = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.a.InterfaceC0445a
    public final void a(boolean z) {
        c cVar = this.f10411a;
        cVar.n.sendMessage(cVar.n.obtainMessage(1, Boolean.valueOf(z)));
    }
}
