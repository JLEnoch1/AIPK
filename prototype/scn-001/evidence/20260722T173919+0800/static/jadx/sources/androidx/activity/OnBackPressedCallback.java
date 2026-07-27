package androidx.activity;

import androidx.annotation.MainThread;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnBackPressedCallback {
    private final CopyOnWriteArrayList<Cancellable> cancellables = new CopyOnWriteArrayList<>();
    private c31<k34> enabledChangedCallback;
    private boolean isEnabled;

    public OnBackPressedCallback(boolean z) {
        this.isEnabled = z;
    }

    public final void addCancellable(Cancellable cancellable) {
        pn1.f(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    public final c31<k34> getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    @MainThread
    public abstract void handleOnBackPressed();

    @MainThread
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @MainThread
    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((Cancellable) it.next()).cancel();
        }
    }

    public final void removeCancellable(Cancellable cancellable) {
        pn1.f(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    @MainThread
    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        c31<k34> c31Var = this.enabledChangedCallback;
        if (c31Var != null) {
            c31Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(c31<k34> c31Var) {
        this.enabledChangedCallback = c31Var;
    }
}
