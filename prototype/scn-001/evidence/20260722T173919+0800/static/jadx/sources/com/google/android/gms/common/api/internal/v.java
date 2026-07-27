package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ConnectionResult f10429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f10430b;

    v(w wVar, ConnectionResult connectionResult) {
        this.f10430b = wVar;
        this.f10429a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f10430b;
        t tVar = (t) wVar.f.j.get(wVar.f10432b);
        if (tVar == null) {
            return;
        }
        if (!this.f10429a.E()) {
            tVar.H(this.f10429a, null);
            return;
        }
        this.f10430b.e = true;
        if (this.f10430b.f10431a.f()) {
            this.f10430b.i();
            return;
        }
        try {
            w wVar2 = this.f10430b;
            wVar2.f10431a.i(null, wVar2.f10431a.h());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.f10430b.f10431a.a("Failed to get service from broker.");
            tVar.H(new ConnectionResult(10), null);
        }
    }
}
