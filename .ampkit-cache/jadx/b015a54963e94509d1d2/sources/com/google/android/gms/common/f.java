package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import defpackage.ip5;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"HandlerLeak"})
final class f extends ip5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f10464c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f10464c = aVar;
        this.f10463b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        a aVar = this.f10464c;
        int iG = aVar.g(this.f10463b);
        if (aVar.j(iG)) {
            this.f10464c.o(this.f10463b, iG);
        }
    }
}
