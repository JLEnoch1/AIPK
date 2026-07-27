package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.b;
import defpackage.pb;
import defpackage.qn5;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class w implements b.c, qn5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.f f10431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pb f10432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private com.google.android.gms.common.internal.e f10433c = null;

    @Nullable
    private Set d = null;
    private boolean e = false;
    final /* synthetic */ c f;

    public w(c cVar, a.f fVar, pb pbVar) {
        this.f = cVar;
        this.f10431a = fVar;
        this.f10432b = pbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void i() {
        com.google.android.gms.common.internal.e eVar;
        if (!this.e || (eVar = this.f10433c) == null) {
            return;
        }
        this.f10431a.i(eVar, this.d);
    }

    @Override // com.google.android.gms.common.internal.b.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        this.f.n.post(new v(this, connectionResult));
    }

    @Override // defpackage.qn5
    @WorkerThread
    public final void b(@Nullable com.google.android.gms.common.internal.e eVar, @Nullable Set set) {
        if (eVar == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new ConnectionResult(4));
        } else {
            this.f10433c = eVar;
            this.d = set;
            i();
        }
    }

    @Override // defpackage.qn5
    @WorkerThread
    public final void c(ConnectionResult connectionResult) {
        t tVar = (t) this.f.j.get(this.f10432b);
        if (tVar != null) {
            tVar.I(connectionResult);
        }
    }

    @Override // defpackage.qn5
    @WorkerThread
    public final void d(int i) {
        t tVar = (t) this.f.j.get(this.f10432b);
        if (tVar != null) {
            if (tVar.i) {
                tVar.I(new ConnectionResult(17));
            } else {
                tVar.onConnectionSuspended(i);
            }
        }
    }
}
