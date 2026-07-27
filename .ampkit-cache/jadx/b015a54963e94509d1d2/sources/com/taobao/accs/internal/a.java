package com.taobao.accs.internal;

import android.content.Context;
import com.taobao.accs.ACCSClient;

/* JADX INFO: loaded from: classes5.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f17955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ACCSManagerImpl f17956c;

    a(ACCSManagerImpl aCCSManagerImpl, String str, Context context) {
        this.f17956c = aCCSManagerImpl;
        this.f17954a = str;
        this.f17955b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ACCSClient.getAccsClient(this.f17954a).addConnectionListener(new b(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
