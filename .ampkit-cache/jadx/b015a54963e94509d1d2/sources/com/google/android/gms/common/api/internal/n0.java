package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import defpackage.ip5;
import defpackage.j03;
import defpackage.lu1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f10409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference f10410c;
    private final Handler d;
    protected final com.google.android.gms.common.a e;

    @VisibleForTesting
    n0(lu1 lu1Var, com.google.android.gms.common.a aVar) {
        super(lu1Var);
        this.f10410c = new AtomicReference(null);
        this.d = new ip5(Looper.getMainLooper());
        this.e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(ConnectionResult connectionResult, int i) {
        this.f10410c.set(null);
        l(connectionResult, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        this.f10410c.set(null);
        m();
    }

    private static final int o(@Nullable k0 k0Var) {
        if (k0Var == null) {
            return -1;
        }
        return k0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void d(int i, int i2, Intent intent) {
        k0 k0Var = (k0) this.f10410c.get();
        if (i != 1) {
            if (i == 2) {
                int iG = this.e.g(getActivity());
                if (iG == 0) {
                    n();
                    return;
                } else {
                    if (k0Var == null) {
                        return;
                    }
                    if (k0Var.b().q() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            n();
            return;
        } else if (i2 == 0) {
            if (k0Var != null) {
                k(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, k0Var.b().toString()), o(k0Var));
                return;
            }
            return;
        }
        if (k0Var != null) {
            k(k0Var.b(), k0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(@Nullable Bundle bundle) {
        super.e(bundle);
        if (bundle != null) {
            this.f10410c.set(bundle.getBoolean("resolving_error", false) ? new k0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h(Bundle bundle) {
        super.h(bundle);
        k0 k0Var = (k0) this.f10410c.get();
        if (k0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", k0Var.a());
        bundle.putInt("failed_status", k0Var.b().q());
        bundle.putParcelable("failed_resolution", k0Var.b().A());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void i() {
        super.i();
        this.f10409b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f10409b = false;
    }

    protected abstract void l(ConnectionResult connectionResult, int i);

    protected abstract void m();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        k(new ConnectionResult(13, null), o((k0) this.f10410c.get()));
    }

    public final void r(ConnectionResult connectionResult, int i) {
        AtomicReference atomicReference;
        k0 k0Var = new k0(connectionResult, i);
        do {
            atomicReference = this.f10410c;
            if (j03.a(atomicReference, null, k0Var)) {
                this.d.post(new m0(this, k0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
