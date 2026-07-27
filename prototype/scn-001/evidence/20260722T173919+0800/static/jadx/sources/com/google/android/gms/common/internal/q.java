package com.google.android.gms.common.internal;

import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private Object f10512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10513b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ b f10514c;

    public q(b bVar, Object obj) {
        this.f10514c = bVar;
        this.f10512a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            obj = this.f10512a;
            if (this.f10513b) {
                Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
            }
        }
        if (obj != null) {
            try {
                a(obj);
            } catch (RuntimeException e) {
                throw e;
            }
        }
        synchronized (this) {
            this.f10513b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f10512a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f10514c.r) {
            this.f10514c.r.remove(this);
        }
    }
}
