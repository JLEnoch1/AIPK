package com.vivo.push;

import android.text.TextUtils;
import com.vivo.push.util.z;

/* JADX INFO: loaded from: classes5.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f19092b;

    f(e eVar, String str) {
        this.f19092b = eVar;
        this.f19091a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f19092b.h == null || TextUtils.isEmpty(this.f19091a) || !z.b(this.f19092b.h, this.f19092b.h.getPackageName(), this.f19091a)) {
            return;
        }
        this.f19092b.i();
    }
}
