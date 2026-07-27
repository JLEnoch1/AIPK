package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import defpackage.mz2;

/* JADX INFO: loaded from: classes3.dex */
final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f10405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n0 f10406b;

    m0(n0 n0Var, k0 k0Var) {
        this.f10406b = n0Var;
        this.f10405a = k0Var;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.f10406b.f10409b) {
            ConnectionResult connectionResultB = this.f10405a.b();
            if (connectionResultB.D()) {
                n0 n0Var = this.f10406b;
                n0Var.f10359a.startActivityForResult(GoogleApiActivity.a(n0Var.getActivity(), (PendingIntent) mz2.k(connectionResultB.A()), this.f10405a.a(), false), 1);
                return;
            }
            n0 n0Var2 = this.f10406b;
            if (n0Var2.e.b(n0Var2.getActivity(), connectionResultB.q(), null) != null) {
                n0 n0Var3 = this.f10406b;
                n0Var3.e.v(n0Var3.getActivity(), n0Var3.f10359a, connectionResultB.q(), 2, this.f10406b);
                return;
            }
            if (connectionResultB.q() != 18) {
                this.f10406b.k(connectionResultB, this.f10405a.a());
                return;
            }
            n0 n0Var4 = this.f10406b;
            Dialog dialogQ = n0Var4.e.q(n0Var4.getActivity(), n0Var4);
            n0 n0Var5 = this.f10406b;
            n0Var5.e.r(n0Var5.getActivity().getApplicationContext(), new l0(this, dialogQ));
        }
    }
}
