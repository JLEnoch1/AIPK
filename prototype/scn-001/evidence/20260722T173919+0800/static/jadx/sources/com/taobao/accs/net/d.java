package com.taobao.accs.net;

import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f17989a;

    d(b bVar) {
        this.f17989a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f17989a.e.c()) {
            ALog.e(this.f17989a.d(), "receive ping time out! ", new Object[0]);
            f.a(this.f17989a.d).c();
            this.f17989a.a("", false, "receive ping timeout");
            this.f17989a.e.a(AccsErrorCode.SPDY_PING_TIME_OUT.copy().detail(AccsErrorCode.getAllDetails(null)).build());
        }
    }
}
