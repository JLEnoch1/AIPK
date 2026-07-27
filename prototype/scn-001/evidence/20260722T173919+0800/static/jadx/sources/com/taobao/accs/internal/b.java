package com.taobao.accs.internal;

import android.content.Context;
import com.taobao.accs.ConnectionListener;

/* JADX INFO: loaded from: classes5.dex */
class b implements ConnectionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f17957a;

    b(a aVar) {
        this.f17957a = aVar;
    }

    @Override // com.taobao.accs.ConnectionListener
    public void onConnect() {
        if (this.f17957a.f17956c.f17949a.j().e(this.f17957a.f17955b.getPackageName()) && this.f17957a.f17956c.f17951c) {
            a aVar = this.f17957a;
            ACCSManagerImpl aCCSManagerImpl = aVar.f17956c;
            Context context = aVar.f17955b;
            com.taobao.accs.net.b bVar = aCCSManagerImpl.f17949a;
            aCCSManagerImpl.a(context, bVar.f17984b, bVar.f17983a);
        }
    }

    @Override // com.taobao.accs.ConnectionListener
    public void onDisconnect(int i, String str) {
    }
}
