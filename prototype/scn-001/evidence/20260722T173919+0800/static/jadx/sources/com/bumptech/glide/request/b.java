package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;
import defpackage.n63;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements RequestCoordinator, n63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final RequestCoordinator f7927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile n63 f7928c;
    private volatile n63 d;

    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState e;

    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.e = requestState;
        this.f = requestState;
        this.f7926a = obj;
        this.f7927b = requestCoordinator;
    }

    @GuardedBy("requestLock")
    private boolean k(n63 n63Var) {
        RequestCoordinator.RequestState requestState;
        RequestCoordinator.RequestState requestState2 = this.e;
        RequestCoordinator.RequestState requestState3 = RequestCoordinator.RequestState.FAILED;
        return requestState2 != requestState3 ? n63Var.equals(this.f7928c) : n63Var.equals(this.d) && ((requestState = this.f) == RequestCoordinator.RequestState.SUCCESS || requestState == requestState3);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7927b;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7927b;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    @GuardedBy("requestLock")
    private boolean n() {
        RequestCoordinator requestCoordinator = this.f7927b;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, defpackage.n63
    public boolean a() {
        boolean z;
        synchronized (this.f7926a) {
            z = this.f7928c.a() || this.d.a();
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean b(n63 n63Var) {
        boolean z;
        synchronized (this.f7926a) {
            z = l() && n63Var.equals(this.f7928c);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(n63 n63Var) {
        synchronized (this.f7926a) {
            if (n63Var.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f7927b;
                if (requestCoordinator != null) {
                    requestCoordinator.c(this);
                }
                return;
            }
            this.e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator.RequestState requestState = this.f;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f = requestState2;
                this.d.j();
            }
        }
    }

    @Override // defpackage.n63
    public void clear() {
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.e = requestState;
            this.f7928c.clear();
            if (this.f != requestState) {
                this.f = requestState;
                this.d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void d(n63 n63Var) {
        synchronized (this.f7926a) {
            if (n63Var.equals(this.f7928c)) {
                this.e = RequestCoordinator.RequestState.SUCCESS;
            } else if (n63Var.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f7927b;
            if (requestCoordinator != null) {
                requestCoordinator.d(this);
            }
        }
    }

    @Override // defpackage.n63
    public boolean e() {
        boolean z;
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z = requestState == requestState2 && this.f == requestState2;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(n63 n63Var) {
        boolean z;
        synchronized (this.f7926a) {
            z = m() && k(n63Var);
        }
        return z;
    }

    @Override // defpackage.n63
    public boolean g() {
        boolean z;
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z = requestState == requestState2 || this.f == requestState2;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f7926a) {
            RequestCoordinator requestCoordinator = this.f7927b;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // defpackage.n63
    public boolean h(n63 n63Var) {
        if (!(n63Var instanceof b)) {
            return false;
        }
        b bVar = (b) n63Var;
        return this.f7928c.h(bVar.f7928c) && this.d.h(bVar.d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(n63 n63Var) {
        boolean zN;
        synchronized (this.f7926a) {
            zN = n();
        }
        return zN;
    }

    @Override // defpackage.n63
    public boolean isRunning() {
        boolean z;
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z = requestState == requestState2 || this.f == requestState2;
        }
        return z;
    }

    @Override // defpackage.n63
    public void j() {
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.e = requestState2;
                this.f7928c.j();
            }
        }
    }

    public void o(n63 n63Var, n63 n63Var2) {
        this.f7928c = n63Var;
        this.d = n63Var2;
    }

    @Override // defpackage.n63
    public void pause() {
        synchronized (this.f7926a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.f7928c.pause();
            }
            if (this.f == requestState2) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
        }
    }
}
