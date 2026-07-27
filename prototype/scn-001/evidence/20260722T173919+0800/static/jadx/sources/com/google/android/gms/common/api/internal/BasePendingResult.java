package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.f83;
import defpackage.fp5;
import defpackage.i83;
import defpackage.ip5;
import defpackage.mz2;
import defpackage.qr2;
import defpackage.z43;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public abstract class BasePendingResult<R extends f83> extends qr2<R> {
    static final ThreadLocal n = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    protected final a f10357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    protected final WeakReference f10358c;
    private final CountDownLatch d;
    private final ArrayList e;

    @Nullable
    private i83 f;
    private final AtomicReference g;

    @Nullable
    private f83 h;
    private Status i;
    private volatile boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    @KeepName
    private p0 resultGuardian;

    @VisibleForTesting
    public static class a<R extends f83> extends ip5 {
        public a(@NonNull Looper looper) {
            super(looper);
        }

        public final void a(@NonNull i83 i83Var, @NonNull f83 f83Var) {
            ThreadLocal threadLocal = BasePendingResult.n;
            sendMessage(obtainMessage(1, new Pair((i83) mz2.k(i83Var), f83Var)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    ((BasePendingResult) message.obj).d(Status.i);
                    return;
                }
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i, new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            i83 i83Var = (i83) pair.first;
            f83 f83Var = (f83) pair.second;
            try {
                i83Var.a(f83Var);
            } catch (RuntimeException e) {
                BasePendingResult.j(f83Var);
                throw e;
            }
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f10356a = new Object();
        this.d = new CountDownLatch(1);
        this.e = new ArrayList();
        this.g = new AtomicReference();
        this.m = false;
        this.f10357b = new a(Looper.getMainLooper());
        this.f10358c = new WeakReference(null);
    }

    private final f83 f() {
        f83 f83Var;
        synchronized (this.f10356a) {
            mz2.o(!this.j, "Result has already been consumed.");
            mz2.o(e(), "Result is not ready.");
            f83Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        if (((e0) this.g.getAndSet(null)) == null) {
            return (f83) mz2.k(f83Var);
        }
        throw null;
    }

    private final void g(f83 f83Var) {
        this.h = f83Var;
        this.i = f83Var.getStatus();
        this.d.countDown();
        fp5 fp5Var = null;
        if (this.k) {
            this.f = null;
        } else {
            i83 i83Var = this.f;
            if (i83Var != null) {
                this.f10357b.removeMessages(2);
                this.f10357b.a(i83Var, f());
            } else if (this.h instanceof z43) {
                this.resultGuardian = new p0(this, fp5Var);
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qr2.a) arrayList.get(i)).a(this.i);
        }
        this.e.clear();
    }

    public static void j(@Nullable f83 f83Var) {
        if (f83Var instanceof z43) {
            try {
                ((z43) f83Var).release();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(f83Var)), e);
            }
        }
    }

    @Override // defpackage.qr2
    public final void a(@NonNull qr2.a aVar) {
        mz2.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f10356a) {
            if (e()) {
                aVar.a(this.i);
            } else {
                this.e.add(aVar);
            }
        }
    }

    @Override // defpackage.qr2
    @NonNull
    @ResultIgnorabilityUnspecified
    public final R b(long j, @NonNull TimeUnit timeUnit) {
        if (j > 0) {
            mz2.j("await must not be called on the UI thread when time is greater than zero.");
        }
        mz2.o(!this.j, "Result has already been consumed.");
        mz2.o(true, "Cannot await if then() has been called.");
        try {
            if (!this.d.await(j, timeUnit)) {
                d(Status.i);
            }
        } catch (InterruptedException unused) {
            d(Status.g);
        }
        mz2.o(e(), "Result is not ready.");
        return (R) f();
    }

    @NonNull
    protected abstract R c(@NonNull Status status);

    @Deprecated
    public final void d(@NonNull Status status) {
        synchronized (this.f10356a) {
            if (!e()) {
                setResult(c(status));
                this.l = true;
            }
        }
    }

    public final boolean e() {
        return this.d.getCount() == 0;
    }

    public final void i() {
        boolean z = true;
        if (!this.m && !((Boolean) n.get()).booleanValue()) {
            z = false;
        }
        this.m = z;
    }

    public final void setResult(@NonNull R r) {
        synchronized (this.f10356a) {
            if (this.l || this.k) {
                j(r);
                return;
            }
            e();
            mz2.o(!e(), "Results have already been set");
            mz2.o(!this.j, "Result has already been consumed");
            g(r);
        }
    }

    protected BasePendingResult(@Nullable com.google.android.gms.common.api.c cVar) {
        this.f10356a = new Object();
        this.d = new CountDownLatch(1);
        this.e = new ArrayList();
        this.g = new AtomicReference();
        this.m = false;
        this.f10357b = new a(cVar != null ? cVar.b() : Looper.getMainLooper());
        this.f10358c = new WeakReference(cVar);
    }
}
