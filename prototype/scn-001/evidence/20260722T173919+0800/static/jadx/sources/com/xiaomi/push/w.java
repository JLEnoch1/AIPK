package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
final class w extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f19854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f19854a = runnable;
    }

    @Override // com.xiaomi.push.v
    protected void a(Context context) {
        Runnable runnable = this.f19854a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
