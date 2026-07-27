package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
final class dx implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19422a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f451a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19423b;

    dx(Context context, String str, int i, String str2) {
        this.f451a = context;
        this.f452a = str;
        this.f19422a = i;
        this.f19423b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        dw.c(this.f451a, this.f452a, this.f19422a, this.f19423b);
    }
}
