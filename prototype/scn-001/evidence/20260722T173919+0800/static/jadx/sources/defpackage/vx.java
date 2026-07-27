package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vx implements Closeable, xi1 {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        su0.w("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public b33 h() {
        return mk1.d;
    }

    public abstract boolean isClosed();

    public abstract int q();

    public boolean w() {
        return false;
    }
}
