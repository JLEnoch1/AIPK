package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19259a;

    y(Context context) {
        this.f19259a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.c(this.f19259a);
    }
}
