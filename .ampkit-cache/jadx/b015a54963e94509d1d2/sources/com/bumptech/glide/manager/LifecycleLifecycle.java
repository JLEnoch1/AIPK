package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import defpackage.iu1;
import defpackage.mu1;
import defpackage.o54;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class LifecycleLifecycle implements iu1, LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Set<mu1> f7901a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Lifecycle f7902b;

    LifecycleLifecycle(Lifecycle lifecycle) {
        this.f7902b = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // defpackage.iu1
    public void a(@NonNull mu1 mu1Var) {
        this.f7901a.add(mu1Var);
        if (this.f7902b.getCurrentState() == Lifecycle.State.DESTROYED) {
            mu1Var.onDestroy();
        } else if (this.f7902b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            mu1Var.onStart();
        } else {
            mu1Var.onStop();
        }
    }

    @Override // defpackage.iu1
    public void b(@NonNull mu1 mu1Var) {
        this.f7901a.remove(mu1Var);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = o54.j(this.f7901a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = o54.j(this.f7901a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = o54.j(this.f7901a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onStop();
        }
    }
}
