package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19258a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f242a;

    x(Context context, Intent intent) {
        this.f19258a = context;
        this.f242a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f19258a.startService(this.f242a);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a(e.getMessage());
        }
    }
}
