package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import defpackage.mz2;
import defpackage.nq5;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class r extends nq5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private b f10515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10516b;

    public r(@NonNull b bVar, int i) {
        this.f10515a = bVar;
        this.f10516b = i;
    }

    @Override // defpackage.if1
    @BinderThread
    public final void F0(int i, @NonNull IBinder iBinder, @NonNull zzk zzkVar) {
        b bVar = this.f10515a;
        mz2.l(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        mz2.k(zzkVar);
        b.W(bVar, zzkVar);
        r(i, iBinder, zzkVar.f10533a);
    }

    @Override // defpackage.if1
    @BinderThread
    public final void b0(int i, @Nullable Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // defpackage.if1
    @BinderThread
    public final void r(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
        mz2.l(this.f10515a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f10515a.I(i, iBinder, bundle, this.f10516b);
        this.f10515a = null;
    }
}
