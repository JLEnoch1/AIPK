package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;
import defpackage.n63;

/* JADX INFO: loaded from: classes2.dex */
public class c implements RequestCoordinator, n63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final RequestCoordinator f7929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile n63 f7931c;
    private volatile n63 d;

    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState e;

    @GuardedBy("requestLock")
    private RequestCoordinator.RequestState f;

    @GuardedBy("requestLock")
    private boolean g;

    public c(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.e = requestState;
        this.f = requestState;
        this.f7930b = obj;
        this.f7929a = requestCoordinator;
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f7929a;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f7929a;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f7929a;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, defpackage.n63
    public boolean a() {
        boolean z;
        synchronized (this.f7930b) {
            z = this.d.a() || this.f7931c.a();
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean b(n63 n63Var) {
        boolean z;
        synchronized (this.f7930b) {
            z = k() && n63Var.equals(this.f7931c) && this.e != RequestCoordinator.RequestState.PAUSED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(n63 n63Var) {
        synchronized (this.f7930b) {
            if (!n63Var.equals(this.f7931c)) {
                this.f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f7929a;
            if (requestCoordinator != null) {
                requestCoordinator.c(this);
            }
        }
    }

    @Override // defpackage.n63
    public void clear() {
        synchronized (this.f7930b) {
            this.g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.e = requestState;
            this.f = requestState;
            this.d.clear();
            this.f7931c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void d(n63 n63Var) {
        synchronized (this.f7930b) {
            if (n63Var.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f7929a;
            if (requestCoordinator != null) {
                requestCoordinator.d(this);
            }
            if (!this.f.isComplete()) {
                this.d.clear();
            }
        }
    }

    @Override // defpackage.n63
    public boolean e() {
        boolean z;
        synchronized (this.f7930b) {
            z = this.e == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(n63 n63Var) {
        boolean z;
        synchronized (this.f7930b) {
            z = l() && n63Var.equals(this.f7931c) && !a();
        }
        return z;
    }

    @Override // defpackage.n63
    public boolean g() {
        boolean z;
        synchronized (this.f7930b) {
            z = this.e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f7930b) {
            RequestCoordinator requestCoordinator = this.f7929a;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // defpackage.n63
    public boolean h(n63 n63Var) {
        if (!(n63Var instanceof c)) {
            return false;
        }
        c cVar = (c) n63Var;
        if (this.f7931c == null) {
            if (cVar.f7931c != null) {
                return false;
            }
        } else if (!this.f7931c.h(cVar.f7931c)) {
            return false;
        }
        if (this.d == null) {
            if (cVar.d != null) {
                return false;
            }
        } else if (!this.d.h(cVar.d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean i(n63 n63Var) {
        boolean z;
        synchronized (this.f7930b) {
            z = m() && (n63Var.equals(this.f7931c) || this.e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z;
    }

    @Override // defpackage.n63
    public boolean isRunning() {
        boolean z;
        synchronized (this.f7930b) {
            z = this.e == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // defpackage.n63
    public void j() {
        synchronized (this.f7930b) {
            this.g = true;
            try {
                if (this.e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f = requestState2;
                        this.d.j();
                    }
                }
                if (this.g) {
                    RequestCoordinator.RequestState requestState3 = this.e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.e = requestState4;
                        this.f7931c.j();
                    }
                }
            } finally {
                this.g = false;
            }
        }
    }

    public void n(n63 n63Var, n63 n63Var2) {
        this.f7931c = n63Var;
        this.d = n63Var2;
    }

    @Override // defpackage.n63
    public void pause() {
        synchronized (this.f7930b) {
            if (!this.f.isComplete()) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
            if (!this.e.isComplete()) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.f7931c.pause();
            }
        }
    }
}
