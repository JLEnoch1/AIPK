package defpackage;

import com.facebook.common.references.SharedReference;
import com.facebook.infer.annotation.PropagatesNullable;
import java.io.Closeable;
import java.io.IOException;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class yx<T> implements Cloneable, Closeable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<yx> f28540c = yx.class;
    private static final p73<Closeable> d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private boolean f28541a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedReference<T> f28542b;

    static class a implements p73<Closeable> {
        a() {
        }

        @Override // defpackage.p73
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void release(Closeable closeable) {
            try {
                ay.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    private yx(SharedReference<T> sharedReference) {
        this.f28542b = (SharedReference) kz2.g(sharedReference);
        sharedReference.b();
    }

    public static boolean F(@Nullable yx<?> yxVar) {
        return yxVar != null && yxVar.E();
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;)Lyx<TT;>; */
    public static yx H(@PropagatesNullable Closeable closeable) {
        if (closeable == null) {
            return null;
        }
        return new yx(closeable, d);
    }

    public static <T> yx<T> I(@PropagatesNullable T t, p73<T> p73Var) {
        if (t == null) {
            return null;
        }
        return new yx<>(t, p73Var);
    }

    @Nullable
    public static <T> yx<T> r(@Nullable yx<T> yxVar) {
        if (yxVar != null) {
            return yxVar.q();
        }
        return null;
    }

    public static void w(@Nullable yx<?> yxVar) {
        if (yxVar != null) {
            yxVar.close();
        }
    }

    public synchronized T A() {
        kz2.i(!this.f28541a);
        return this.f28542b.f();
    }

    public int D() {
        if (E()) {
            return System.identityHashCode(this.f28542b.f());
        }
        return 0;
    }

    public synchronized boolean E() {
        return !this.f28541a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (this.f28541a) {
                return;
            }
            this.f28541a = true;
            this.f28542b.d();
        }
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f28541a) {
                    return;
                }
                su0.u(f28540c, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f28542b)), this.f28542b.f().getClass().getName());
                close();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public synchronized yx<T> clone() {
        kz2.i(E());
        return new yx<>(this.f28542b);
    }

    @Nullable
    public synchronized yx<T> q() {
        if (!E()) {
            return null;
        }
        return clone();
    }

    private yx(T t, p73<T> p73Var) {
        this.f28542b = new SharedReference<>(t, p73Var);
    }
}
