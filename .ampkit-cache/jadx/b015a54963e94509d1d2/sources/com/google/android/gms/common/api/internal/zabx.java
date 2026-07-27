package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;
import defpackage.ym5;

/* JADX INFO: loaded from: classes3.dex */
public final class zabx extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    Context f10442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ym5 f10443b;

    public zabx(ym5 ym5Var) {
        this.f10443b = ym5Var;
    }

    public final void a(Context context) {
        this.f10442a = context;
    }

    public final synchronized void b() {
        Context context = this.f10442a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.f10442a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f10443b.a();
            b();
        }
    }
}
