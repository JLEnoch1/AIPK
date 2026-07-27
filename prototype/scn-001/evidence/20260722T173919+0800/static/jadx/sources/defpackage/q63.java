package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import anet.channel.util.HttpConstant;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class q63<R> implements m41<R>, t63<R> {
    private static final a k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25468c;
    private final a d;

    @Nullable
    @GuardedBy("this")
    private R e;

    @Nullable
    @GuardedBy("this")
    private n63 f;

    @GuardedBy("this")
    private boolean g;

    @GuardedBy("this")
    private boolean h;

    @GuardedBy("this")
    private boolean i;

    @Nullable
    @GuardedBy("this")
    private GlideException j;

    @VisibleForTesting
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public q63(int i, int i2) {
        this(i, i2, true, k);
    }

    private synchronized R c(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f25468c && !isDone()) {
            o54.a();
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.h) {
            return this.e;
        }
        if (l == null) {
            this.d.b(this, 0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                this.d.b(this, jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (!this.h) {
            throw new TimeoutException();
        }
        return this.e;
    }

    @Override // defpackage.t63
    public synchronized boolean a(@Nullable GlideException glideException, Object obj, is3<R> is3Var, boolean z) {
        this.i = true;
        this.j = glideException;
        this.d.a(this);
        return false;
    }

    @Override // defpackage.t63
    public synchronized boolean b(R r, Object obj, is3<R> is3Var, DataSource dataSource, boolean z) {
        this.h = true;
        this.e = r;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.g = true;
            this.d.a(this);
            n63 n63Var = null;
            if (z) {
                n63 n63Var2 = this.f;
                this.f = null;
                n63Var = n63Var2;
            }
            if (n63Var != null) {
                n63Var.clear();
            }
            return true;
        }
    }

    @Override // defpackage.is3
    @Nullable
    public synchronized n63 g() {
        return this.f;
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return c(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.is3
    public void h(@NonNull mm3 mm3Var) {
        mm3Var.d(this.f25466a, this.f25467b);
    }

    @Override // defpackage.is3
    public synchronized void i(@NonNull R r, @Nullable f04<? super R> f04Var) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.g     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.h     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.i     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q63.isDone():boolean");
    }

    @Override // defpackage.is3
    public void j(@Nullable Drawable drawable) {
    }

    @Override // defpackage.is3
    public void k(@Nullable Drawable drawable) {
    }

    @Override // defpackage.is3
    public synchronized void l(@Nullable n63 n63Var) {
        this.f = n63Var;
    }

    @Override // defpackage.is3
    public void m(@NonNull mm3 mm3Var) {
    }

    @Override // defpackage.is3
    public synchronized void n(@Nullable Drawable drawable) {
    }

    @Override // defpackage.mu1
    public void onDestroy() {
    }

    @Override // defpackage.mu1
    public void onStart() {
    }

    @Override // defpackage.mu1
    public void onStop() {
    }

    public String toString() {
        n63 n63Var;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            n63Var = null;
            if (this.g) {
                str = "CANCELLED";
            } else if (this.i) {
                str = "FAILURE";
            } else if (this.h) {
                str = HttpConstant.SUCCESS;
            } else {
                str = "PENDING";
                n63Var = this.f;
            }
        }
        if (n63Var == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + n63Var + "]]";
    }

    q63(int i, int i2, boolean z, a aVar) {
        this.f25466a = i;
        this.f25467b = i2;
        this.f25468c = z;
        this.d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return c(Long.valueOf(timeUnit.toMillis(j)));
    }
}
