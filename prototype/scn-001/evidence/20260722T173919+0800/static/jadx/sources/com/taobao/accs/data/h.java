package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f17941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.taobao.accs.net.b f17942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Intent f17943c;

    h(Context context, com.taobao.accs.net.b bVar, Intent intent) {
        this.f17941a = context;
        this.f17942b = bVar;
        this.f17943c = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.a().b(this.f17941a, this.f17942b, this.f17943c);
    }
}
