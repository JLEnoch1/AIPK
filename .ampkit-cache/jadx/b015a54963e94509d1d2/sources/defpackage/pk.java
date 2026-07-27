package defpackage;

import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public abstract class pk<T> implements w20<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25262a = false;

    public static boolean d(int i) {
        return (i & 1) == 1;
    }

    public static boolean e(int i) {
        return !d(i);
    }

    public static int k(boolean z) {
        return z ? 1 : 0;
    }

    public static boolean l(int i, int i2) {
        return (i & i2) != 0;
    }

    public static boolean m(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int n(int i, int i2) {
        return i & (~i2);
    }

    @Override // defpackage.w20
    public synchronized void a() {
        if (this.f25262a) {
            return;
        }
        this.f25262a = true;
        try {
            f();
        } catch (Exception e) {
            j(e);
        }
    }

    @Override // defpackage.w20
    public synchronized void b(@Nullable T t, int i) {
        if (this.f25262a) {
            return;
        }
        this.f25262a = d(i);
        try {
            h(t, i);
        } catch (Exception e) {
            j(e);
        }
    }

    @Override // defpackage.w20
    public synchronized void c(float f) {
        if (this.f25262a) {
            return;
        }
        try {
            i(f);
        } catch (Exception e) {
            j(e);
        }
    }

    protected abstract void f();

    protected abstract void g(Throwable th);

    protected abstract void h(T t, int i);

    protected abstract void i(float f);

    protected void j(Exception exc) {
        su0.x(getClass(), "unhandled exception", exc);
    }

    @Override // defpackage.w20
    public synchronized void onFailure(Throwable th) {
        if (this.f25262a) {
            return;
        }
        this.f25262a = true;
        try {
            g(th);
        } catch (Exception e) {
            j(e);
        }
    }
}
